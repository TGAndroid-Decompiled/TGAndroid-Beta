package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class p82 extends Drawable {
    public final boolean a;
    public View b;
    public int c = 255;
    public final float d;
    public final vm e;
    public final vk7 f;
    public final ibd g;
    public boolean h;
    public boolean i;
    public final ArrayList j;

    public p82(ibd ibdVar, boolean z, boolean z2) {
        jbd jbdVar;
        String l;
        jbd jbdVar2;
        vm vmVar = new vm(this, (byte) 2);
        this.e = vmVar;
        this.j = new ArrayList();
        vmVar.N0 = true;
        boolean z3 = ibdVar.pattern;
        this.g = ibdVar;
        this.a = z;
        if (z && ((ibdVar.document != null || ibdVar.uploadingImage != null) && !z3 && (jbdVar2 = ibdVar.settings) != null)) {
            this.d = o3i.a(jbdVar2.intensity / 100.0f, 0.0f, 1.0f);
        }
        if ((z3 || ibdVar.document == null) && (jbdVar = ibdVar.settings) != null && jbdVar.background_color != 0) {
            vk7 vk7Var = new vk7();
            this.f = vk7Var;
            jbd jbdVar3 = ibdVar.settings;
            vk7Var.q(true, jbdVar3.background_color, jbdVar3.second_background_color, jbdVar3.third_background_color, jbdVar3.fourth_background_color);
            if (ibdVar.document != null) {
                e14.p(zhf.w0, ibdVar.id, ibdVar, new mw1(this, ibdVar, (byte) 8));
                return;
            }
            return;
        }
        Point point = pm.q;
        int min = Math.min(point.x, point.y);
        int max = Math.max(point.x, point.y);
        if (z2) {
            l = "150_150_wallpaper";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / pm.p));
            sb.append("_");
            l = loa.l(sb, (int) (max / pm.p), "_wallpaper");
        }
        StringBuilder sb2 = new StringBuilder(l + ibdVar.id);
        sb2.append(e(ibdVar.settings));
        String sb3 = sb2.toString();
        Drawable b = b(ibdVar);
        String str = ibdVar.uploadingImage;
        if (str != null) {
            vmVar.b0(tq5.g(str), sb3, b, null, ibdVar, 1);
            return;
        }
        TLRPC.Document document = ibdVar.document;
        if (document != null) {
            vmVar.b0(tq5.c(document), sb3, b, null, ibdVar, 1);
        } else {
            vmVar.e0(b);
        }
    }

    public static BitmapDrawable a(Drawable drawable) {
        Bitmap createBitmap = Bitmap.createBitmap(20, 20, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, 20, 20);
        drawable.draw(canvas);
        return new BitmapDrawable(createBitmap);
    }

    public static Drawable b(ibd ibdVar) {
        BitmapDrawable a;
        Drawable drawable = ibdVar.thumbDrawable;
        if (drawable != null) {
            return drawable;
        }
        if (ibdVar.stripedThumb != null) {
            return new BitmapDrawable(ibdVar.stripedThumb);
        }
        if (ibdVar.pattern && ibdVar.settings == null) {
            return new ColorDrawable(-16777216);
        }
        int i = 0;
        if (ibdVar.document != null) {
            a = null;
            while (i < ibdVar.document.thumbs.size()) {
                if (ibdVar.document.thumbs.get(i) instanceof TLRPC.TL_photoStrippedSize) {
                    a = new BitmapDrawable(sq5.B("b", ibdVar.document.thumbs.get(i).bytes));
                }
                i++;
            }
        } else {
            jbd jbdVar = ibdVar.settings;
            if (jbdVar != null && jbdVar.intensity >= 0) {
                if (jbdVar.second_background_color == 0) {
                    a = a(new ColorDrawable(en2.p(ibdVar.settings.background_color, 255)));
                } else {
                    int i2 = jbdVar.third_background_color;
                    int i3 = jbdVar.background_color;
                    if (i2 == 0) {
                        a = a(new GradientDrawable(qf0.c(ibdVar.settings.rotation), new int[]{en2.p(i3, 255), en2.p(ibdVar.settings.second_background_color, 255)}));
                    } else {
                        int p = en2.p(i3, 255);
                        int p2 = en2.p(ibdVar.settings.second_background_color, 255);
                        int p3 = en2.p(ibdVar.settings.third_background_color, 255);
                        int i4 = ibdVar.settings.fourth_background_color;
                        if (i4 != 0) {
                            i = en2.p(i4, 255);
                        }
                        int i5 = i;
                        vk7 vk7Var = new vk7();
                        vk7Var.q(true, p, p2, p3, i5);
                        a = new BitmapDrawable(vk7Var.h);
                    }
                }
            } else {
                a = a(new ColorDrawable(-16777216));
            }
        }
        ibdVar.thumbDrawable = a;
        return a;
    }

    public static p82 d(Drawable drawable, ibd ibdVar, boolean z) {
        jbd jbdVar;
        jbd jbdVar2;
        if (drawable instanceof p82) {
            p82 p82Var = (p82) drawable;
            boolean z2 = p82Var.a;
            ibd ibdVar2 = p82Var.g;
            String str = ibdVar.uploadingImage;
            if (str == null ? !(ibdVar.id != ibdVar2.id || !TextUtils.equals(e(ibdVar.settings), e(ibdVar2.settings)) || (ibdVar.document != null && !ibdVar.pattern && (jbdVar = ibdVar.settings) != null && jbdVar.intensity > 0 && z2 != z)) : !(!str.equals(ibdVar2.uploadingImage) || ((jbdVar2 = ibdVar.settings) != null && ibdVar2.settings != null && jbdVar2.intensity > 0 && z2 != z))) {
                return p82Var;
            }
        }
        return new p82(ibdVar, z, false);
    }

    public static String e(jbd jbdVar) {
        if (jbdVar == null) {
            return "";
        }
        return String.valueOf(Objects.hash(Boolean.valueOf(jbdVar.blur), Boolean.valueOf(jbdVar.motion), Integer.valueOf(jbdVar.intensity), Integer.valueOf(jbdVar.background_color), Integer.valueOf(jbdVar.second_background_color), Integer.valueOf(jbdVar.third_background_color), Integer.valueOf(jbdVar.fourth_background_color)));
    }

    public final Drawable c(boolean z) {
        Drawable drawable;
        vk7 vk7Var = this.f;
        if (vk7Var != null) {
            return vk7Var;
        }
        vm vmVar = this.e;
        if (z && (drawable = vmVar.q0) != null) {
            return drawable;
        }
        Drawable drawable2 = vmVar.e0;
        if (drawable2 != null) {
            return drawable2;
        }
        if (vmVar.s() != null) {
            return vmVar.s();
        }
        return vmVar.q0;
    }

    @Override
    public final void draw(Canvas canvas) {
        vk7 vk7Var = this.f;
        if (vk7Var != null) {
            vk7Var.setBounds(getBounds());
            vk7Var.x = this.c;
            vk7Var.draw(canvas);
            return;
        }
        vm vmVar = this.e;
        boolean B = vmVar.B();
        float f = this.d;
        boolean z = true;
        if (B && vmVar.l1 == 1.0f) {
            if (!this.h) {
                this.h = true;
                vmVar.r1 = new PorterDuffColorFilter(en2.p(-16777216, (int) (f * 255.0f)), PorterDuff.Mode.DARKEN);
            }
            z = false;
        }
        vmVar.h0(getBounds());
        vmVar.setAlpha(this.c / 255.0f);
        vmVar.g(canvas);
        if (z && f != 0.0f) {
            canvas.drawColor(en2.p(-16777216, (int) (f * 255.0f)));
        }
    }

    public final void f(View view) {
        ArrayList arrayList = this.j;
        if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
        int size = arrayList.size();
        vm vmVar = this.e;
        if (size > 0 && !this.i) {
            this.i = true;
            vmVar.H();
        } else if (arrayList.size() <= 0 && this.i) {
            this.i = false;
            vmVar.J();
        }
        vk7 vk7Var = this.f;
        if (vk7Var != null) {
            vk7Var.m();
        }
    }

    public final void g(View view) {
        ArrayList arrayList = this.j;
        arrayList.remove(view);
        int size = arrayList.size();
        vm vmVar = this.e;
        if (size > 0 && !this.i) {
            this.i = true;
            vmVar.H();
        } else if (arrayList.size() <= 0 && this.i) {
            this.i = false;
            vmVar.J();
        }
        vk7 vk7Var = this.f;
        if (vk7Var != null) {
            vk7Var.n();
        }
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void setAlpha(int i) {
        if (this.c != i) {
            this.c = i;
            invalidateSelf();
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
