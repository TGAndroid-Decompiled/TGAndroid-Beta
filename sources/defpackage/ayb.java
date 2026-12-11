package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
public final class ayb implements ewb {
    public ewb a;
    public final SparseIntArray b = new SparseIntArray();
    public final Paint c = new Paint(3);
    public final Paint d = new Paint(3);
    public final Paint e;
    public final TextPaint f;
    public final TextPaint g;
    public final TextPaint h;
    public Bitmap i;
    public BitmapShader j;
    public Matrix k;
    public final zyb l;
    public final zyb m;

    public ayb(zyb zybVar) {
        this.m = zybVar;
        this.l = zybVar;
        Paint paint = new Paint(3);
        this.e = paint;
        TextPaint textPaint = new TextPaint();
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.g = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.h = textPaint3;
        textPaint.setTextSize(am.M(Math.max(16, uma.R0) - 2));
        textPaint2.setTextSize(am.M(Math.max(16, uma.R0) - 2));
        textPaint3.setTextSize(am.M(15.0f));
        textPaint3.setTypeface(am.o());
        paint.setColor(352321536);
    }

    public final void a(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        float f2;
        float f3;
        float f4;
        float f5;
        int i = jwb.cd;
        int j = j(i);
        int j2 = j(jwb.dd);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof xm7;
        TextPaint textPaint = this.g;
        TextPaint textPaint2 = this.f;
        if ((z || (drawable instanceof BitmapDrawable)) && uma.o() != 0 && ae6.e(32)) {
            if (z) {
                bitmap = ((xm7) drawable).h;
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
            } else {
                bitmap = null;
            }
            if (this.i != bitmap) {
                this.i = bitmap;
                Bitmap bitmap2 = this.i;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.j = new BitmapShader(bitmap2, tileMode, tileMode);
                if (this.k == null) {
                    this.k = new Matrix();
                }
            }
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.h.setColor(-1);
        } else {
            this.i = null;
            this.j = null;
            int i2 = jwb.Zc;
            textPaint2.setColor(j(i2));
            textPaint.setColor(j(i2));
            textPaint2.linkColor = j(jwb.ad);
        }
        Paint paint = this.c;
        paint.setColor(j);
        Paint paint2 = this.d;
        paint2.setColor(j2);
        if (this.j != null && (this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                float f6 = -0.06f;
                if (((xm7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    if (b()) {
                        f5 = 0.97f;
                    } else {
                        f5 = 0.92f;
                    }
                    am.o2(colorMatrix, f5);
                    if (b()) {
                        f6 = 0.12f;
                    }
                    am.h(colorMatrix, f6);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    if (b()) {
                        f4 = 0.4f;
                    } else {
                        f4 = 0.8f;
                    }
                    am.o2(colorMatrix, f4);
                    if (b()) {
                        f6 = 0.08f;
                    }
                    am.h(colorMatrix, f6);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                if (b()) {
                    f2 = 0.9f;
                } else {
                    f2 = 0.84f;
                }
                am.o2(colorMatrix, f2);
                if (b()) {
                    f3 = -0.04f;
                } else {
                    f3 = 0.06f;
                }
                am.h(colorMatrix, f3);
            }
            if (z) {
                float f7 = ((xm7) drawable).s;
                if (f != null) {
                    f7 = f.floatValue();
                }
                if (f7 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    am.o2(colorMatrix, 0.97f);
                    am.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    am.o2(colorMatrix, 0.35f);
                    am.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                am.o2(colorMatrix, 0.97f);
                am.h(colorMatrix, 0.06f);
            }
            paint.setShader(this.j);
            paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            paint.setAlpha(255);
            paint2.setShader(this.j);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            am.o2(colorMatrix2, 0.85f);
            paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
            paint2.setAlpha(255);
            return;
        }
        paint.setColorFilter(null);
        paint.setShader(null);
        paint2.setColorFilter(null);
        paint2.setShader(null);
    }

    @Override
    public final boolean b() {
        ryb rybVar = this.m.r1;
        if (rybVar != null) {
            return rybVar.b();
        }
        ryb rybVar2 = this.l.r1;
        if (rybVar2 != null) {
            return rybVar2.b();
        }
        ewb ewbVar = this.a;
        if (ewbVar != null) {
            return ewbVar.b();
        }
        return jwb.I.o();
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.i;
        if (bitmap != null && (bitmapShader = this.j) != null) {
            jwb.r(bitmap, bitmapShader, this.k, i, i2, f, f2);
        } else {
            jwb.q(f, f2, i, i2);
        }
    }

    @Override
    public final ColorFilter d() {
        return jwb.v3;
    }

    @Override
    public final Paint e(String str) {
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
            case 1790254137:
                if (str.equals("paintChatActionBackgroundDarken")) {
                    c = 3;
                    break;
                }
                break;
            case 1897339317:
                if (str.equals("paintChatActionBackgroundSelected")) {
                    c = 4;
                    break;
                }
                break;
            case 2030114297:
                if (str.equals("paintChatActionText")) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return this.g;
            case 1:
                return this.c;
            case 2:
                return this.h;
            case 3:
                return this.e;
            case 4:
                return this.d;
            case 5:
                return this.f;
            default:
                ewb ewbVar = this.a;
                if (ewbVar != null) {
                    return ewbVar.e(str);
                }
                return jwb.U0(str);
        }
    }

    @Override
    public final boolean f() {
        return uma.C0;
    }

    @Override
    public final int g(int i) {
        return j(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        ewb ewbVar = this.a;
        if (ewbVar != null) {
            return ewbVar.getDrawable(str);
        }
        return jwb.Q0(str);
    }

    @Override
    public final boolean h() {
        ewb ewbVar = this.a;
        if (ewbVar != null) {
            return ewbVar.h();
        }
        return jwb.d1();
    }

    @Override
    public final int j(int i) {
        ewb ewbVar = this.a;
        if (ewbVar != null) {
            return ewbVar.j(i);
        }
        return jwb.x0(null, i, false);
    }

    @Override
    public final int l(int i) {
        ewb ewbVar = this.a;
        if (ewbVar != null) {
            return ewbVar.l(i);
        }
        return j(i);
    }

    @Override
    public final ewb i() {
        return this;
    }

    @Override
    public final void k(int i, int i2) {
    }
}
