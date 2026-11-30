package defpackage;

import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public class sy4 extends aq2 {
    public enb c;
    public enb d;
    public final lm e;
    private Path f;
    private final Path h;
    public final Paint n;
    public final Paint r;
    public final float s;
    public m2b w;
    public boolean x;
    public int y;

    public sy4(View view, float f) {
        super(view);
        this.e = new lm(new lm4(this, (byte) 16), 320L, t43.h, 0);
        this.f = new Path();
        this.h = new Path();
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.y = -1;
        Path path = this.f;
        this.s = f;
        d(path, f, false);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        ((Paint) this.b).setColor(-698031);
        ((Paint) this.b).setPathEffect(new CornerPathEffect(gl.M(2.33f)));
        paint2.setColor(0);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setStrokeCap(Paint.Cap.ROUND);
    }

    public static void d(Path path, float f, final boolean z) {
        hfc hfcVar = new hfc() {
            @Override
            public final Object a(Object obj) {
                float floatValue;
                Float f2 = (Float) obj;
                if (z) {
                    floatValue = 48.0f - f2.floatValue();
                } else {
                    floatValue = f2.floatValue();
                }
                return Float.valueOf(floatValue);
            }
        };
        path.rewind();
        float f2 = f * 24.5f;
        path.moveTo(me4.i((Float) hfcVar.a(Float.valueOf(46.83f)), f), gl.M(f2));
        path.lineTo(me4.i((Float) hfcVar.a(Float.valueOf(23.5f)), f), gl.M(1.17f * f));
        path.cubicTo(me4.i((Float) hfcVar.a(Float.valueOf(22.75f)), f), gl.M(0.42f * f), me4.i((Float) hfcVar.a(Float.valueOf(21.73f)), f), 0.0f, me4.i((Float) hfcVar.a(Float.valueOf(20.68f)), f), 0.0f);
        float f3 = f * 0.05f;
        path.cubicTo(me4.i((Float) hfcVar.a(Float.valueOf(19.62f)), f), 0.0f, me4.i((Float) hfcVar.a(Float.valueOf(2.73f)), f), gl.M(f3), me4.i((Float) hfcVar.a(Float.valueOf(1.55f)), f), gl.M(f3));
        path.cubicTo(me4.i((Float) hfcVar.a(Float.valueOf(0.36f)), f), gl.M(f3), me4.i((Float) hfcVar.a(Float.valueOf(-0.23f)), f), gl.M(1.4885f * f), me4.i((Float) hfcVar.a(Float.valueOf(0.6f)), f), gl.M(2.32f * f));
        path.lineTo(me4.i((Float) hfcVar.a(Float.valueOf(45.72f)), f), gl.M(47.44f * f));
        Float valueOf = Float.valueOf(48.0f);
        path.cubicTo(me4.i((Float) hfcVar.a(Float.valueOf(46.56f)), f), gl.M(48.28f * f), me4.i((Float) hfcVar.a(valueOf), f), gl.M(47.68f * f), me4.i((Float) hfcVar.a(valueOf), f), gl.M(46.5f * f));
        path.cubicTo(me4.i((Float) hfcVar.a(valueOf), f), gl.M(45.31f * f), me4.i((Float) hfcVar.a(valueOf), f), gl.M(28.38f * f), me4.i((Float) hfcVar.a(valueOf), f), gl.M(27.32f * f));
        path.cubicTo(me4.i((Float) hfcVar.a(valueOf), f), gl.M(26.26f * f), me4.i((Float) hfcVar.a(Float.valueOf(47.5f)), f), gl.M(25.24f * f), me4.i((Float) hfcVar.a(Float.valueOf(46.82f)), f), gl.M(f2));
        path.close();
    }

    public final void c(Canvas canvas, enb enbVar, float f) {
        float f2;
        float f3;
        canvas.save();
        canvas.translate(f, f);
        float width = getBounds().width() / 2.0f;
        float f4 = 6.0f;
        if (this.x) {
            f2 = -7.0f;
        } else {
            f2 = 6.0f;
        }
        float M = width + gl.M(f2);
        float height = getBounds().height() / 2.0f;
        if (this.x) {
            f4 = 5.0f;
        }
        float M2 = height - gl.M(f4);
        if (this.x) {
            f3 = -45.0f;
        } else {
            f3 = 45.0f;
        }
        canvas.rotate(f3, M, M2);
        float min = Math.min(1.0f, gl.M(40.0f) / enbVar.c);
        canvas.scale(min, min, M, M2);
        enbVar.c(M - (enbVar.j() / 2.0f), M2 + gl.M(1.0f), 1.0f, this.y, canvas);
        canvas.restore();
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        canvas.translate(getBounds().right - gl.M(48.0f), getBounds().top);
        Paint paint = this.r;
        if (paint.getAlpha() > 0) {
            paint.setStrokeWidth(gl.M(1.33f) << 1);
            canvas.drawPath(this.f, paint);
        }
        canvas.drawPath(this.f, (Paint) this.b);
        m2b m2bVar = this.w;
        float f = this.s;
        if (m2bVar != null) {
            float f2 = f * 48.0f;
            canvas2 = canvas;
            canvas2.saveLayer(0.0f, 0.0f, gl.M(f2), gl.M(f2), null);
            this.w.f(0, 0, gl.M(48.0f), gl.M(48.0f));
            this.w.d();
            this.w.a(canvas2, -1);
            this.h.set(this.f);
            this.h.toggleInverseFillType();
            canvas2.drawPath(this.h, this.n);
            canvas2.restore();
            invalidateSelf();
        } else {
            canvas2 = canvas;
        }
        if (this.c != null) {
            lm lmVar = this.e;
            float e = lmVar.e(false, 1.0f);
            if (!lmVar.i) {
                this.d = null;
            }
            canvas2.save();
            if (this.d != null && lmVar.i) {
                canvas2.clipPath(this.f);
                float M = gl.M(f * 64.0f);
                c(canvas2, this.d, M * e);
                c(canvas2, this.c, (1.0f - e) * (-M));
            } else {
                c(canvas2, this.c, 0.0f);
            }
            canvas2.restore();
        }
        canvas2.restore();
    }

    public final void e(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop, boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        float f3;
        Paint paint = (Paint) this.b;
        if (stargiftattributebackdrop == null) {
            paint.setShader(null);
            return;
        }
        if (this.x) {
            z3 = !z;
        } else {
            z3 = z;
        }
        float M = gl.M(48.0f);
        float M2 = gl.M(48.0f);
        int i = stargiftattributebackdrop.center_color | (-16777216);
        float f4 = -0.1f;
        float f5 = 0.05f;
        if (z3) {
            f = -0.15f;
            f2 = 0.07f;
        } else {
            f = -0.1f;
            f2 = 0.05f;
        }
        float f6 = 0.125f;
        float f7 = 0.0f;
        if (z2) {
            f3 = 0.125f;
        } else {
            f3 = 0.0f;
        }
        int a = pqb.a(f2, f - f3, i);
        int i2 = stargiftattributebackdrop.edge_color | (-16777216);
        if (z3) {
            f4 = -0.15f;
            f5 = 0.07f;
        }
        if (!z2) {
            f6 = 0.0f;
        }
        int[] iArr = {a, pqb.a(f5, f4 - f6, i2)};
        float f8 = 1.0f;
        if (!z3) {
            f7 = 1.0f;
            f8 = 0.0f;
        }
        paint.setShader(new LinearGradient(0.0f, 0.0f, M, M2, iArr, new float[]{f8, f7}, Shader.TileMode.CLAMP));
    }

    public final void f(int i) {
        Paint paint = (Paint) this.b;
        paint.setShader(null);
        paint.setColor(i);
    }

    public final void g() {
        Path path = this.f;
        this.x = true;
        d(path, this.s, true);
    }

    public final void h(int i, String str, boolean z) {
        Typeface typeface = null;
        this.d = null;
        this.e.e(true, 1.0f);
        float f = i;
        if (z) {
            typeface = gl.o();
        }
        this.c = new enb(str, f, typeface);
        invalidateSelf();
    }

    public final void i(int i, String str) {
        enb enbVar = this.c;
        if (enbVar == null) {
            h(i, str, true);
        } else if (TextUtils.equals(enbVar.i(), str)) {
        } else {
            this.d = this.c;
            this.c = new enb(str, i, gl.o());
            this.e.e(true, 0.0f);
            invalidateSelf();
        }
    }
}
