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
public final class aa2 extends Drawable {
    public final boolean a;
    public View b;
    public int c = 255;
    public final float d;
    public final hm e;
    public final cp7 f;
    public final TLRPC.WallPaper g;
    public boolean h;
    public boolean i;
    public final ArrayList j;

    public aa2(TLRPC.WallPaper wallPaper, boolean z, boolean z2) {
        TLRPC.WallPaperSettings wallPaperSettings;
        String l;
        TLRPC.WallPaperSettings wallPaperSettings2;
        hm hmVar = new hm(this, (byte) 2);
        this.e = hmVar;
        this.j = new ArrayList();
        hmVar.K0 = true;
        boolean z3 = wallPaper.pattern;
        this.g = wallPaper;
        this.a = z;
        if (z && ((wallPaper.document != null || wallPaper.uploadingImage != null) && !z3 && (wallPaperSettings2 = wallPaper.settings) != null)) {
            this.d = wallPaperSettings2.intensity / 100.0f;
        }
        if ((z3 || wallPaper.document == null) && (wallPaperSettings = wallPaper.settings) != null && wallPaperSettings.background_color != 0) {
            cp7 cp7Var = new cp7();
            this.f = cp7Var;
            TLRPC.WallPaperSettings wallPaperSettings3 = wallPaper.settings;
            cp7Var.q(true, wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
            if (wallPaper.document != null) {
                e24.o(znc.t0, wallPaper.id, new nx1(this, wallPaper, (byte) 8), wallPaper);
                return;
            }
            return;
        }
        Point point = bm.q;
        int min = Math.min(point.x, point.y);
        int max = Math.max(point.x, point.y);
        if (z2) {
            l = "150_150_wallpaper";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / bm.p));
            sb.append("_");
            l = nu9.l(sb, (int) (max / bm.p), "_wallpaper");
        }
        StringBuilder sb2 = new StringBuilder(l + wallPaper.id);
        sb2.append(e(wallPaper.settings));
        String sb3 = sb2.toString();
        Drawable b = b(wallPaper);
        String str = wallPaper.uploadingImage;
        if (str != null) {
            hmVar.b0(gu5.g(str), sb3, b, null, wallPaper, 1);
            return;
        }
        TLRPC.Document document = wallPaper.document;
        if (document != null) {
            hmVar.b0(gu5.b(document), sb3, b, null, wallPaper, 1);
        } else {
            hmVar.e0(b);
        }
    }

    public static BitmapDrawable a(Drawable drawable) {
        Bitmap createBitmap = Bitmap.createBitmap(20, 20, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, 20, 20);
        drawable.draw(canvas);
        return new BitmapDrawable(createBitmap);
    }

    public static Drawable b(TLRPC.WallPaper wallPaper) {
        BitmapDrawable a;
        Drawable drawable = wallPaper.thumbDrawable;
        if (drawable != null) {
            return drawable;
        }
        if (wallPaper.stripedThumb != null) {
            return new BitmapDrawable(wallPaper.stripedThumb);
        }
        if (wallPaper.pattern && wallPaper.settings == null) {
            return new ColorDrawable(-16777216);
        }
        int i = 0;
        if (wallPaper.document != null) {
            a = null;
            while (i < wallPaper.document.thumbs.size()) {
                if (wallPaper.document.thumbs.get(i) instanceof TLRPC.TL_photoStrippedSize) {
                    a = new BitmapDrawable(fu5.B("b", wallPaper.document.thumbs.get(i).bytes));
                }
                i++;
            }
        } else {
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            if (wallPaperSettings != null && wallPaperSettings.intensity >= 0) {
                if (wallPaperSettings.second_background_color == 0) {
                    a = a(new ColorDrawable(fp2.p(wallPaper.settings.background_color, 255)));
                } else {
                    int i2 = wallPaperSettings.third_background_color;
                    int i3 = wallPaperSettings.background_color;
                    if (i2 == 0) {
                        a = a(new GradientDrawable(hf0.c(wallPaper.settings.rotation), new int[]{fp2.p(i3, 255), fp2.p(wallPaper.settings.second_background_color, 255)}));
                    } else {
                        int p = fp2.p(i3, 255);
                        int p2 = fp2.p(wallPaper.settings.second_background_color, 255);
                        int p3 = fp2.p(wallPaper.settings.third_background_color, 255);
                        int i4 = wallPaper.settings.fourth_background_color;
                        if (i4 != 0) {
                            i = fp2.p(i4, 255);
                        }
                        int i5 = i;
                        cp7 cp7Var = new cp7();
                        cp7Var.q(true, p, p2, p3, i5);
                        a = new BitmapDrawable(cp7Var.h);
                    }
                }
            } else {
                a = a(new ColorDrawable(-16777216));
            }
        }
        wallPaper.thumbDrawable = a;
        return a;
    }

    public static aa2 d(Drawable drawable, TLRPC.WallPaper wallPaper, boolean z) {
        TLRPC.WallPaperSettings wallPaperSettings;
        TLRPC.WallPaperSettings wallPaperSettings2;
        if (drawable instanceof aa2) {
            aa2 aa2Var = (aa2) drawable;
            boolean z2 = aa2Var.a;
            TLRPC.WallPaper wallPaper2 = aa2Var.g;
            String str = wallPaper.uploadingImage;
            if (str == null ? !(wallPaper.id != wallPaper2.id || !TextUtils.equals(e(wallPaper.settings), e(wallPaper2.settings)) || (wallPaper.document != null && !wallPaper.pattern && (wallPaperSettings = wallPaper.settings) != null && wallPaperSettings.intensity > 0 && z2 != z)) : !(!str.equals(wallPaper2.uploadingImage) || ((wallPaperSettings2 = wallPaper.settings) != null && wallPaper2.settings != null && wallPaperSettings2.intensity > 0 && z2 != z))) {
                return aa2Var;
            }
        }
        return new aa2(wallPaper, z, false);
    }

    public static String e(TLRPC.WallPaperSettings wallPaperSettings) {
        if (wallPaperSettings == null) {
            return "";
        }
        return String.valueOf(Objects.hash(Boolean.valueOf(wallPaperSettings.blur), Boolean.valueOf(wallPaperSettings.motion), Integer.valueOf(wallPaperSettings.intensity), Integer.valueOf(wallPaperSettings.background_color), Integer.valueOf(wallPaperSettings.second_background_color), Integer.valueOf(wallPaperSettings.third_background_color), Integer.valueOf(wallPaperSettings.fourth_background_color)));
    }

    public final Drawable c(boolean z) {
        Drawable drawable;
        cp7 cp7Var = this.f;
        if (cp7Var != null) {
            return cp7Var;
        }
        hm hmVar = this.e;
        if (z && (drawable = hmVar.n0) != null) {
            return drawable;
        }
        Drawable drawable2 = hmVar.b0;
        if (drawable2 != null) {
            return drawable2;
        }
        if (hmVar.s() != null) {
            return hmVar.s();
        }
        return hmVar.n0;
    }

    @Override
    public final void draw(Canvas canvas) {
        cp7 cp7Var = this.f;
        if (cp7Var != null) {
            cp7Var.setBounds(getBounds());
            cp7Var.x = this.c;
            cp7Var.draw(canvas);
            return;
        }
        hm hmVar = this.e;
        boolean B = hmVar.B();
        float f = this.d;
        boolean z = true;
        if (B && hmVar.i1 == 1.0f) {
            if (!this.h) {
                this.h = true;
                hmVar.o1 = new PorterDuffColorFilter(fp2.p(-16777216, (int) (f * 255.0f)), PorterDuff.Mode.DARKEN);
            }
            z = false;
        }
        hmVar.h0(getBounds());
        hmVar.setAlpha(this.c / 255.0f);
        hmVar.g(canvas);
        if (z && f != 0.0f) {
            canvas.drawColor(fp2.p(-16777216, (int) (f * 255.0f)));
        }
    }

    public final void f(View view) {
        ArrayList arrayList = this.j;
        if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
        int size = arrayList.size();
        hm hmVar = this.e;
        if (size > 0 && !this.i) {
            this.i = true;
            hmVar.H();
        } else if (arrayList.size() <= 0 && this.i) {
            this.i = false;
            hmVar.J();
        }
        cp7 cp7Var = this.f;
        if (cp7Var != null) {
            cp7Var.m();
        }
    }

    public final void g(View view) {
        ArrayList arrayList = this.j;
        arrayList.remove(view);
        int size = arrayList.size();
        hm hmVar = this.e;
        if (size > 0 && !this.i) {
            this.i = true;
            hmVar.H();
        } else if (arrayList.size() <= 0 && this.i) {
            this.i = false;
            hmVar.J();
        }
        cp7 cp7Var = this.f;
        if (cp7Var != null) {
            cp7Var.n();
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
