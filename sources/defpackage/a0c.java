package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
public final class a0c implements ayb {
    public ayb a;
    public final SparseIntArray b = new SparseIntArray();
    public final wha c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final y0c g;
    public final y0c h;

    public a0c(y0c y0cVar) {
        this.h = y0cVar;
        this.g = y0cVar;
        wha whaVar = new wha();
        this.c = whaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(bm.M(Math.max(16, hoa.S0) - 2));
        textPaint2.setTextSize(bm.M(Math.max(16, hoa.S0) - 2));
        textPaint3.setTextSize(bm.M(15.0f));
        textPaint3.setTypeface(bm.o());
        whaVar.i(3).c.a(1073741824);
        if (whaVar.f != Integer.MAX_VALUE) {
            whaVar.f = Integer.MAX_VALUE;
            whaVar.j++;
        }
    }

    @Override
    public final boolean a() {
        q0c q0cVar = this.h.r1;
        if (q0cVar != null) {
            return q0cVar.a();
        }
        q0c q0cVar2 = this.g.r1;
        if (q0cVar2 != null) {
            return q0cVar2.a();
        }
        ayb aybVar = this.a;
        if (aybVar != null) {
            return aybVar.a();
        }
        return eyb.I.o();
    }

    @Override
    public final ColorFilter b() {
        return eyb.p3;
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
        wha whaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return whaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return whaVar.c(2);
            case 4:
                return this.d;
            default:
                ayb aybVar = this.a;
                if (aybVar != null) {
                    return aybVar.c(str);
                }
                return eyb.U0(str);
        }
    }

    @Override
    public final wha d() {
        return this.c;
    }

    @Override
    public final boolean e() {
        return hoa.C0;
    }

    @Override
    public final int f(int i) {
        return i(i);
    }

    @Override
    public final boolean g() {
        ayb aybVar = this.a;
        if (aybVar != null) {
            return aybVar.g();
        }
        return eyb.X.e();
    }

    @Override
    public final Drawable getDrawable(String str) {
        ayb aybVar = this.a;
        if (aybVar != null) {
            return aybVar.getDrawable(str);
        }
        return eyb.P0(str);
    }

    @Override
    public final int i(int i) {
        ayb aybVar = this.a;
        if (aybVar != null) {
            return aybVar.i(i);
        }
        return eyb.v0(null, i, false);
    }

    @Override
    public final int k(int i) {
        ayb aybVar = this.a;
        if (aybVar != null) {
            return aybVar.k(i);
        }
        return i(i);
    }

    public final void l(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        s89 s89Var;
        float f2;
        float f3;
        float f4;
        float f5;
        int i = eyb.Wc;
        int i2 = i(i);
        int i3 = i(eyb.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof yn7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        wha whaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && ze6.e(32)) {
            if (z) {
                yn7 yn7Var = (yn7) drawable;
                bitmap = yn7Var.h;
                s89Var = new s89(yn7Var, (byte) 17);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                s89Var = null;
            } else {
                bitmap = null;
                s89Var = null;
            }
            whaVar.h(bitmap, s89Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            whaVar.h(null, null);
            int i4 = eyb.Tc;
            textPaint2.setColor(i(i4));
            textPaint.setColor(i(i4));
            textPaint2.linkColor = i(eyb.Uc);
        }
        whaVar.i(1).c.a(i2);
        whaVar.i(2).c.a(i3);
        int i5 = 0;
        if (whaVar.a[0].g != null && (this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                float f6 = -0.06f;
                if (((yn7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    if (a()) {
                        f5 = 0.97f;
                    } else {
                        f5 = 0.92f;
                    }
                    bm.o2(colorMatrix, f5);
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
                    bm.o2(colorMatrix, f4);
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
                bm.o2(colorMatrix, f2);
                if (a()) {
                    f3 = -0.04f;
                } else {
                    f3 = 0.06f;
                }
                bm.h(colorMatrix, f3);
            }
            if (z) {
                float f7 = ((yn7) drawable).s;
                if (f != null) {
                    f7 = f.floatValue();
                }
                if (f7 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    bm.o2(colorMatrix, 0.97f);
                    bm.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    bm.o2(colorMatrix, 0.35f);
                    bm.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                bm.o2(colorMatrix, 0.97f);
                bm.h(colorMatrix, 0.06f);
            }
            whaVar.f(1, colorMatrix, 255);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            bm.o2(colorMatrix2, 0.85f);
            whaVar.f(2, colorMatrix2, 255);
        } else {
            whaVar.f(1, null, 255);
            whaVar.f(2, null, 255);
        }
        if (g()) {
            i5 = 352321536;
        }
        if (whaVar.g != i5) {
            whaVar.g = i5;
            whaVar.j++;
        }
    }

    @Override
    public final ayb h() {
        return this;
    }

    @Override
    public final void j(int i, int i2) {
    }
}
