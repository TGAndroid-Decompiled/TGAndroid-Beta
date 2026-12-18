package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
public final class g8c implements f6c {
    public f6c a;
    public final SparseIntArray b = new SparseIntArray();
    public final vpa c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final f9c g;
    public final f9c h;

    public g8c(f9c f9cVar) {
        this.h = f9cVar;
        this.g = f9cVar;
        vpa vpaVar = new vpa();
        this.c = vpaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(cm.M(Math.max(16, hwa.S0) - 2));
        textPaint2.setTextSize(cm.M(Math.max(16, hwa.S0) - 2));
        textPaint3.setTextSize(cm.M(15.0f));
        textPaint3.setTypeface(cm.o());
        vpaVar.i(3).c.a(1073741824);
        if (vpaVar.f != Integer.MAX_VALUE) {
            vpaVar.f = Integer.MAX_VALUE;
            vpaVar.j++;
        }
    }

    @Override
    public final boolean a() {
        x8c x8cVar = this.h.u1;
        if (x8cVar != null) {
            return x8cVar.a();
        }
        x8c x8cVar2 = this.g.u1;
        if (x8cVar2 != null) {
            return x8cVar2.a();
        }
        f6c f6cVar = this.a;
        if (f6cVar != null) {
            return f6cVar.a();
        }
        return j6c.I.o();
    }

    @Override
    public final ColorFilter b() {
        return j6c.p3;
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
        vpa vpaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return vpaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return vpaVar.c(2);
            case 4:
                return this.d;
            default:
                f6c f6cVar = this.a;
                if (f6cVar != null) {
                    return f6cVar.c(str);
                }
                return j6c.U0(str);
        }
    }

    @Override
    public final vpa d() {
        return this.c;
    }

    @Override
    public final boolean e() {
        return hwa.C0;
    }

    @Override
    public final int f(int i) {
        return i(i);
    }

    @Override
    public final boolean g() {
        f6c f6cVar = this.a;
        if (f6cVar != null) {
            return f6cVar.g();
        }
        return j6c.X.e();
    }

    @Override
    public final Drawable getDrawable(String str) {
        f6c f6cVar = this.a;
        if (f6cVar != null) {
            return f6cVar.getDrawable(str);
        }
        return j6c.P0(str);
    }

    @Override
    public final int i(int i) {
        f6c f6cVar = this.a;
        if (f6cVar != null) {
            return f6cVar.i(i);
        }
        return j6c.v0(null, i, false);
    }

    @Override
    public final int k(int i) {
        f6c f6cVar = this.a;
        if (f6cVar != null) {
            return f6cVar.k(i);
        }
        return i(i);
    }

    public final void l(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        pf9 pf9Var;
        float f2;
        float f3;
        float f4;
        float f5;
        int i = j6c.Wc;
        int i2 = i(i);
        int i3 = i(j6c.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof rt7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        vpa vpaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && fk6.e(32)) {
            if (z) {
                rt7 rt7Var = (rt7) drawable;
                bitmap = rt7Var.h;
                pf9Var = new pf9(rt7Var, (byte) 17);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                pf9Var = null;
            } else {
                bitmap = null;
                pf9Var = null;
            }
            vpaVar.h(bitmap, pf9Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            vpaVar.h(null, null);
            int i4 = j6c.Tc;
            textPaint2.setColor(i(i4));
            textPaint.setColor(i(i4));
            textPaint2.linkColor = i(j6c.Uc);
        }
        vpaVar.i(1).c.a(i2);
        vpaVar.i(2).c.a(i3);
        int i5 = 0;
        if (vpaVar.a[0].g != null && (this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                float f6 = -0.06f;
                if (((rt7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    if (a()) {
                        f5 = 0.97f;
                    } else {
                        f5 = 0.92f;
                    }
                    cm.o2(colorMatrix, f5);
                    if (a()) {
                        f6 = 0.12f;
                    }
                    cm.h(colorMatrix, f6);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    if (a()) {
                        f4 = 0.4f;
                    } else {
                        f4 = 0.8f;
                    }
                    cm.o2(colorMatrix, f4);
                    if (a()) {
                        f6 = 0.08f;
                    }
                    cm.h(colorMatrix, f6);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                if (a()) {
                    f2 = 0.9f;
                } else {
                    f2 = 0.84f;
                }
                cm.o2(colorMatrix, f2);
                if (a()) {
                    f3 = -0.04f;
                } else {
                    f3 = 0.06f;
                }
                cm.h(colorMatrix, f3);
            }
            if (z) {
                float f7 = ((rt7) drawable).s;
                if (f != null) {
                    f7 = f.floatValue();
                }
                if (f7 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    cm.o2(colorMatrix, 0.97f);
                    cm.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    cm.o2(colorMatrix, 0.35f);
                    cm.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                cm.o2(colorMatrix, 0.97f);
                cm.h(colorMatrix, 0.06f);
            }
            vpaVar.f(1, colorMatrix, 255);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            cm.o2(colorMatrix2, 0.85f);
            vpaVar.f(2, colorMatrix2, 255);
        } else {
            vpaVar.f(1, null, 255);
            vpaVar.f(2, null, 255);
        }
        if (g()) {
            i5 = 352321536;
        }
        if (vpaVar.g != i5) {
            vpaVar.g = i5;
            vpaVar.j++;
        }
    }

    @Override
    public final f6c h() {
        return this;
    }

    @Override
    public final void j(int i, int i2) {
    }
}
