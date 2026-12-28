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
public final class v92 extends Drawable {
    public final boolean a;
    public View b;
    public int c = 255;
    public final float d;
    public final tm e;
    public final wn7 f;
    public final s1d g;
    public boolean h;
    public boolean i;
    public final ArrayList j;

    public v92(s1d s1dVar, boolean z, boolean z2) {
        t1d t1dVar;
        String k;
        t1d t1dVar2;
        tm tmVar = new tm(this, (byte) 2);
        this.e = tmVar;
        this.j = new ArrayList();
        tmVar.N0 = true;
        boolean z3 = s1dVar.pattern;
        this.g = s1dVar;
        this.a = z;
        if (z && ((s1dVar.document != null || s1dVar.uploadingImage != null) && !z3 && (t1dVar2 = s1dVar.settings) != null)) {
            this.d = t1dVar2.intensity / 100.0f;
        }
        if ((z3 || s1dVar.document == null) && (t1dVar = s1dVar.settings) != null && t1dVar.background_color != 0) {
            wn7 wn7Var = new wn7();
            this.f = wn7Var;
            t1d t1dVar3 = s1dVar.settings;
            wn7Var.q(true, t1dVar3.background_color, t1dVar3.second_background_color, t1dVar3.third_background_color, t1dVar3.fourth_background_color);
            if (s1dVar.document != null) {
                x24.p(b6f.w0, s1dVar.id, s1dVar, new av1(this, s1dVar, (byte) 9));
                return;
            }
            return;
        }
        Point point = nm.q;
        int min = Math.min(point.x, point.y);
        int max = Math.max(point.x, point.y);
        if (z2) {
            k = "150_150_wallpaper";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / nm.p));
            sb.append("_");
            k = emb.k(sb, (int) (max / nm.p), "_wallpaper");
        }
        StringBuilder sb2 = new StringBuilder(k + s1dVar.id);
        sb2.append(e(s1dVar.settings));
        String sb3 = sb2.toString();
        Drawable b = b(s1dVar);
        String str = s1dVar.uploadingImage;
        if (str != null) {
            tmVar.b0(yt5.g(str), sb3, b, null, s1dVar, 1);
            return;
        }
        TLRPC.Document document = s1dVar.document;
        if (document != null) {
            tmVar.b0(yt5.b(document), sb3, b, null, s1dVar, 1);
        } else {
            tmVar.e0(b);
        }
    }

    public static BitmapDrawable a(Drawable drawable) {
        Bitmap createBitmap = Bitmap.createBitmap(20, 20, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, 20, 20);
        drawable.draw(canvas);
        return new BitmapDrawable(createBitmap);
    }

    public static Drawable b(s1d s1dVar) {
        BitmapDrawable a;
        Drawable drawable = s1dVar.thumbDrawable;
        if (drawable != null) {
            return drawable;
        }
        if (s1dVar.stripedThumb != null) {
            return new BitmapDrawable(s1dVar.stripedThumb);
        }
        if (s1dVar.pattern && s1dVar.settings == null) {
            return new ColorDrawable(-16777216);
        }
        int i = 0;
        if (s1dVar.document != null) {
            a = null;
            while (i < s1dVar.document.thumbs.size()) {
                if (s1dVar.document.thumbs.get(i) instanceof TLRPC.TL_photoStrippedSize) {
                    a = new BitmapDrawable(xt5.B("b", s1dVar.document.thumbs.get(i).bytes));
                }
                i++;
            }
        } else {
            t1d t1dVar = s1dVar.settings;
            if (t1dVar != null && t1dVar.intensity >= 0) {
                if (t1dVar.second_background_color == 0) {
                    a = a(new ColorDrawable(ro2.p(s1dVar.settings.background_color, 255)));
                } else {
                    int i2 = t1dVar.third_background_color;
                    int i3 = t1dVar.background_color;
                    if (i2 == 0) {
                        a = a(new GradientDrawable(wf0.c(s1dVar.settings.rotation), new int[]{ro2.p(i3, 255), ro2.p(s1dVar.settings.second_background_color, 255)}));
                    } else {
                        int p = ro2.p(i3, 255);
                        int p2 = ro2.p(s1dVar.settings.second_background_color, 255);
                        int p3 = ro2.p(s1dVar.settings.third_background_color, 255);
                        int i4 = s1dVar.settings.fourth_background_color;
                        if (i4 != 0) {
                            i = ro2.p(i4, 255);
                        }
                        int i5 = i;
                        wn7 wn7Var = new wn7();
                        wn7Var.q(true, p, p2, p3, i5);
                        a = new BitmapDrawable(wn7Var.h);
                    }
                }
            } else {
                a = a(new ColorDrawable(-16777216));
            }
        }
        s1dVar.thumbDrawable = a;
        return a;
    }

    public static v92 d(Drawable drawable, s1d s1dVar, boolean z) {
        t1d t1dVar;
        t1d t1dVar2;
        if (drawable instanceof v92) {
            v92 v92Var = (v92) drawable;
            boolean z2 = v92Var.a;
            s1d s1dVar2 = v92Var.g;
            String str = s1dVar.uploadingImage;
            if (str == null ? !(s1dVar.id != s1dVar2.id || !TextUtils.equals(e(s1dVar.settings), e(s1dVar2.settings)) || (s1dVar.document != null && !s1dVar.pattern && (t1dVar = s1dVar.settings) != null && t1dVar.intensity > 0 && z2 != z)) : !(!str.equals(s1dVar2.uploadingImage) || ((t1dVar2 = s1dVar.settings) != null && s1dVar2.settings != null && t1dVar2.intensity > 0 && z2 != z))) {
                return v92Var;
            }
        }
        return new v92(s1dVar, z, false);
    }

    public static String e(t1d t1dVar) {
        if (t1dVar == null) {
            return "";
        }
        return String.valueOf(Objects.hash(Boolean.valueOf(t1dVar.blur), Boolean.valueOf(t1dVar.motion), Integer.valueOf(t1dVar.intensity), Integer.valueOf(t1dVar.background_color), Integer.valueOf(t1dVar.second_background_color), Integer.valueOf(t1dVar.third_background_color), Integer.valueOf(t1dVar.fourth_background_color)));
    }

    public final Drawable c(boolean z) {
        Drawable drawable;
        wn7 wn7Var = this.f;
        if (wn7Var != null) {
            return wn7Var;
        }
        tm tmVar = this.e;
        if (z && (drawable = tmVar.q0) != null) {
            return drawable;
        }
        Drawable drawable2 = tmVar.e0;
        if (drawable2 != null) {
            return drawable2;
        }
        if (tmVar.s() != null) {
            return tmVar.s();
        }
        return tmVar.q0;
    }

    @Override
    public final void draw(Canvas canvas) {
        wn7 wn7Var = this.f;
        if (wn7Var != null) {
            wn7Var.setBounds(getBounds());
            wn7Var.x = this.c;
            wn7Var.draw(canvas);
            return;
        }
        tm tmVar = this.e;
        boolean B = tmVar.B();
        float f = this.d;
        boolean z = true;
        if (B && tmVar.l1 == 1.0f) {
            if (!this.h) {
                this.h = true;
                tmVar.r1 = new PorterDuffColorFilter(ro2.p(-16777216, (int) (f * 255.0f)), PorterDuff.Mode.DARKEN);
            }
            z = false;
        }
        tmVar.h0(getBounds());
        tmVar.setAlpha(this.c / 255.0f);
        tmVar.g(canvas);
        if (z && f != 0.0f) {
            canvas.drawColor(ro2.p(-16777216, (int) (f * 255.0f)));
        }
    }

    public final void f(View view) {
        ArrayList arrayList = this.j;
        if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
        int size = arrayList.size();
        tm tmVar = this.e;
        if (size > 0 && !this.i) {
            this.i = true;
            tmVar.H();
        } else if (arrayList.size() <= 0 && this.i) {
            this.i = false;
            tmVar.J();
        }
        wn7 wn7Var = this.f;
        if (wn7Var != null) {
            wn7Var.m();
        }
    }

    public final void g(View view) {
        ArrayList arrayList = this.j;
        arrayList.remove(view);
        int size = arrayList.size();
        tm tmVar = this.e;
        if (size > 0 && !this.i) {
            this.i = true;
            tmVar.H();
        } else if (arrayList.size() <= 0 && this.i) {
            this.i = false;
            tmVar.J();
        }
        wn7 wn7Var = this.f;
        if (wn7Var != null) {
            wn7Var.n();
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
