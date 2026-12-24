package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
public final class l2c implements k0c {
    public k0c a;
    public final SparseIntArray b = new SparseIntArray();
    public final uja c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final k3c g;
    public final k3c h;

    public l2c(k3c k3cVar) {
        this.h = k3cVar;
        this.g = k3cVar;
        uja ujaVar = new uja();
        this.c = ujaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(bm.M(Math.max(16, hqa.T0) - 2));
        textPaint2.setTextSize(bm.M(Math.max(16, hqa.T0) - 2));
        textPaint3.setTextSize(bm.M(15.0f));
        textPaint3.setTypeface(bm.o());
        ujaVar.i(3).c.a(1073741824);
        if (ujaVar.f != Integer.MAX_VALUE) {
            ujaVar.f = Integer.MAX_VALUE;
            ujaVar.j++;
        }
    }

    @Override
    public final boolean a() {
        c3c c3cVar = this.h.r1;
        if (c3cVar != null) {
            return c3cVar.a();
        }
        c3c c3cVar2 = this.g.r1;
        if (c3cVar2 != null) {
            return c3cVar2.a();
        }
        k0c k0cVar = this.a;
        if (k0cVar != null) {
            return k0cVar.a();
        }
        return p0c.I.o();
    }

    @Override
    public final ColorFilter b() {
        return p0c.p3;
    }

    @Override
    public final Paint c(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1490966183:
                if (str.equals("paintChatActionText2")) {
                    c = 0;
                    break;
                }
                break;
            case 561929466:
                if (str.equals("paintChatActionBackground")) {
                    c = 1;
                    break;
                }
                break;
            case 1712385955:
                if (str.equals("paintChatBotButton")) {
                    c = 2;
                    break;
                }
                break;
            case 1897339317:
                if (str.equals("paintChatActionBackgroundSelected")) {
                    c = 3;
                    break;
                }
                break;
            case 2030114297:
                if (str.equals("paintChatActionText")) {
                    c = 4;
                    break;
                }
                break;
        }
        uja ujaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return ujaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return ujaVar.c(2);
            case 4:
                return this.d;
            default:
                k0c k0cVar = this.a;
                if (k0cVar != null) {
                    return k0cVar.c(str);
                }
                return p0c.V0(str);
        }
    }

    @Override
    public final uja d() {
        return this.c;
    }

    @Override
    public final boolean e() {
        return hqa.B0;
    }

    @Override
    public final int f(int i) {
        return h(i);
    }

    @Override
    public final boolean g() {
        k0c k0cVar = this.a;
        if (k0cVar != null) {
            return k0cVar.g();
        }
        return p0c.X.e();
    }

    @Override
    public final Drawable getDrawable(String str) {
        k0c k0cVar = this.a;
        if (k0cVar != null) {
            return k0cVar.getDrawable(str);
        }
        return p0c.Q0(str);
    }

    @Override
    public final int h(int i) {
        k0c k0cVar = this.a;
        if (k0cVar != null) {
            return k0cVar.h(i);
        }
        return p0c.v0(null, i, false);
    }

    @Override
    public final int j(int i) {
        k0c k0cVar = this.a;
        if (k0cVar != null) {
            return k0cVar.j(i);
        }
        return h(i);
    }

    public final void k(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        k59 k59Var;
        float f2;
        float f3;
        float f4;
        float f5;
        int i = p0c.Wc;
        int h = h(i);
        int h2 = h(p0c.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof cp7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        uja ujaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && nf6.e(32)) {
            if (z) {
                cp7 cp7Var = (cp7) drawable;
                bitmap = cp7Var.h;
                k59Var = new k59(cp7Var, (byte) 18);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                k59Var = null;
            } else {
                bitmap = null;
                k59Var = null;
            }
            ujaVar.h(bitmap, k59Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            ujaVar.h(null, null);
            int i2 = p0c.Tc;
            textPaint2.setColor(h(i2));
            textPaint.setColor(h(i2));
            textPaint2.linkColor = h(p0c.Uc);
        }
        ujaVar.i(1).c.a(h);
        ujaVar.i(2).c.a(h2);
        int i3 = 0;
        if (ujaVar.a[0].g != null && (this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                float f6 = -0.06f;
                if (((cp7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    if (a()) {
                        f5 = 0.97f;
                    } else {
                        f5 = 0.92f;
                    }
                    bm.p2(colorMatrix, f5);
                    if (a()) {
                        f6 = 0.12f;
                    }
                    bm.h(colorMatrix, f6);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    if (a()) {
                        f4 = 0.4f;
                    } else {
                        f4 = 0.8f;
                    }
                    bm.p2(colorMatrix, f4);
                    if (a()) {
                        f6 = 0.08f;
                    }
                    bm.h(colorMatrix, f6);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                if (a()) {
                    f2 = 0.9f;
                } else {
                    f2 = 0.84f;
                }
                bm.p2(colorMatrix, f2);
                if (a()) {
                    f3 = -0.04f;
                } else {
                    f3 = 0.06f;
                }
                bm.h(colorMatrix, f3);
            }
            if (z) {
                float f7 = ((cp7) drawable).s;
                if (f != null) {
                    f7 = f.floatValue();
                }
                if (f7 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    bm.p2(colorMatrix, 0.97f);
                    bm.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    bm.p2(colorMatrix, 0.35f);
                    bm.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                bm.p2(colorMatrix, 0.97f);
                bm.h(colorMatrix, 0.06f);
            }
            ujaVar.f(1, colorMatrix, 255);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            bm.p2(colorMatrix2, 0.85f);
            ujaVar.f(2, colorMatrix2, 255);
        } else {
            ujaVar.f(1, null, 255);
            ujaVar.f(2, null, 255);
        }
        if (g()) {
            i3 = 352321536;
        }
        if (ujaVar.g != i3) {
            ujaVar.g = i3;
            ujaVar.j++;
        }
    }

    @Override
    public final void i(int i, int i2) {
    }
}
