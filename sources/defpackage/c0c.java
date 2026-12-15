package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
public final class c0c implements cyb {
    public cyb a;
    public final SparseIntArray b = new SparseIntArray();
    public final yha c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final a1c g;
    public final a1c h;

    public c0c(a1c a1cVar) {
        this.h = a1cVar;
        this.g = a1cVar;
        yha yhaVar = new yha();
        this.c = yhaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(bm.M(Math.max(16, joa.S0) - 2));
        textPaint2.setTextSize(bm.M(Math.max(16, joa.S0) - 2));
        textPaint3.setTextSize(bm.M(15.0f));
        textPaint3.setTypeface(bm.o());
        yhaVar.i(3).c.a(1073741824);
        if (yhaVar.f != Integer.MAX_VALUE) {
            yhaVar.f = Integer.MAX_VALUE;
            yhaVar.j++;
        }
    }

    @Override
    public final boolean a() {
        s0c s0cVar = this.h.r1;
        if (s0cVar != null) {
            return s0cVar.a();
        }
        s0c s0cVar2 = this.g.r1;
        if (s0cVar2 != null) {
            return s0cVar2.a();
        }
        cyb cybVar = this.a;
        if (cybVar != null) {
            return cybVar.a();
        }
        return gyb.I.o();
    }

    @Override
    public final ColorFilter b() {
        return gyb.p3;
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
        yha yhaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return yhaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return yhaVar.c(2);
            case 4:
                return this.d;
            default:
                cyb cybVar = this.a;
                if (cybVar != null) {
                    return cybVar.c(str);
                }
                return gyb.U0(str);
        }
    }

    @Override
    public final yha d() {
        return this.c;
    }

    @Override
    public final boolean e() {
        return joa.C0;
    }

    @Override
    public final int f(int i) {
        return i(i);
    }

    @Override
    public final boolean g() {
        cyb cybVar = this.a;
        if (cybVar != null) {
            return cybVar.g();
        }
        return gyb.X.e();
    }

    @Override
    public final Drawable getDrawable(String str) {
        cyb cybVar = this.a;
        if (cybVar != null) {
            return cybVar.getDrawable(str);
        }
        return gyb.P0(str);
    }

    @Override
    public final int i(int i) {
        cyb cybVar = this.a;
        if (cybVar != null) {
            return cybVar.i(i);
        }
        return gyb.v0(null, i, false);
    }

    @Override
    public final int k(int i) {
        cyb cybVar = this.a;
        if (cybVar != null) {
            return cybVar.k(i);
        }
        return i(i);
    }

    public final void l(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        u89 u89Var;
        float f2;
        float f3;
        float f4;
        float f5;
        int i = gyb.Wc;
        int i2 = i(i);
        int i3 = i(gyb.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof ao7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        yha yhaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && bf6.e(32)) {
            if (z) {
                ao7 ao7Var = (ao7) drawable;
                bitmap = ao7Var.h;
                u89Var = new u89(ao7Var, (byte) 17);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                u89Var = null;
            } else {
                bitmap = null;
                u89Var = null;
            }
            yhaVar.h(bitmap, u89Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            yhaVar.h(null, null);
            int i4 = gyb.Tc;
            textPaint2.setColor(i(i4));
            textPaint.setColor(i(i4));
            textPaint2.linkColor = i(gyb.Uc);
        }
        yhaVar.i(1).c.a(i2);
        yhaVar.i(2).c.a(i3);
        int i5 = 0;
        if (yhaVar.a[0].g != null && (this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                float f6 = -0.06f;
                if (((ao7) drawable).s >= 0.0f) {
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
                float f7 = ((ao7) drawable).s;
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
            yhaVar.f(1, colorMatrix, 255);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            bm.o2(colorMatrix2, 0.85f);
            yhaVar.f(2, colorMatrix2, 255);
        } else {
            yhaVar.f(1, null, 255);
            yhaVar.f(2, null, 255);
        }
        if (g()) {
            i5 = 352321536;
        }
        if (yhaVar.g != i5) {
            yhaVar.g = i5;
            yhaVar.j++;
        }
    }

    @Override
    public final cyb h() {
        return this;
    }

    @Override
    public final void j(int i, int i2) {
    }
}
