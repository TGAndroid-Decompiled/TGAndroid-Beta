package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class de5 extends View implements otb {
    public cd5 E;
    public cd5 F;
    public int G;
    public float H;
    public final ee5 I;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final oc0 c;
    public final dl0 d;
    public final dl0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final cd5[] y;

    public de5(ee5 ee5Var, Context context) {
        super(context);
        this.I = ee5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new oc0((rtb) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new cd5[3];
        this.G = -1;
        this.H = 1.0f;
        dl0 dl0Var = new dl0(9);
        this.d = dl0Var;
        dl0 dl0Var2 = new dl0(12);
        this.e = dl0Var2;
        dl0Var.a = ol.M(76.0f);
        dl0Var.b = ol.M(92.0f);
        dl0Var.b();
        dl0Var2.a = ol.M(80.0f);
        dl0Var2.b = ol.M(95.0f);
        dl0Var2.b();
        paint.setColor(lo2.f(0.0f, wtb.w0(null, wtb.gh, false), wtb.w0(null, wtb.hh, false)));
        paint.setAlpha(102);
        paint2.setColor(lo2.o(-16777216, 127));
    }

    public final void a(boolean z) {
        int i;
        TLRPC.GroupCallParticipant groupCallParticipant;
        lf5 lf5Var = this.I.n0;
        if (!lf5Var.k && ((groupCallParticipant = lf5Var.h) == null || !groupCallParticipant.muted || groupCallParticipant.can_self_unmute)) {
            if (lf5Var.e) {
                i = 1;
            } else {
                i = 0;
            }
        } else {
            i = 2;
        }
        if (i == this.G) {
            return;
        }
        this.G = i;
        cd5[] cd5VarArr = this.y;
        if (cd5VarArr[i] == null) {
            cd5VarArr[i] = new cd5(i);
            int i2 = this.G;
            if (i2 == 2) {
                cd5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{wtb.w0(null, wtb.Zh, false), wtb.w0(null, wtb.bi, false), wtb.w0(null, wtb.ai, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                cd5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{wtb.w0(null, wtb.wh, false), wtb.w0(null, wtb.yh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                cd5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{wtb.w0(null, wtb.Ah, false), wtb.w0(null, wtb.zh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        cd5 cd5Var = cd5VarArr[this.G];
        cd5 cd5Var2 = this.E;
        if (cd5Var != cd5Var2) {
            this.F = cd5Var2;
            this.E = cd5Var;
            if (cd5Var2 != null && z) {
                this.H = 0.0f;
            } else {
                this.H = 1.0f;
                this.F = null;
            }
        }
        invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.I();
        this.b.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        this.b.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        cd5 cd5Var;
        float f;
        cd5 cd5Var2;
        super.onDraw(canvas);
        RectF rectF = ol.P;
        ae5 ae5Var = this.I.a;
        rectF.set(ae5Var.getX() + ae5Var.P, ae5Var.getY() + ae5Var.O, (ae5Var.getX() + ae5Var.getMeasuredWidth()) - ae5Var.P, ae5Var.getY() + ae5Var.getMeasuredHeight() + ae5Var.O);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, f3, width, height);
        imageReceiver.q0((int) ae5Var.b);
        imageReceiver.h(canvas, null);
        float f4 = ae5Var.b;
        canvas.drawRoundRect(rectF, f4, f4, this.h);
        float f5 = this.r;
        float f6 = this.n;
        if (f5 != f6) {
            float f7 = this.s;
            float f8 = (16.0f * f7) + f6;
            this.n = f8;
            if (f7 > 0.0f) {
                if (f8 > f5) {
                    this.n = f5;
                }
                f5 = f8;
            } else {
                if (f8 < f5) {
                    this.n = f5;
                }
                f5 = f8;
            }
        } else {
            f5 = f6;
        }
        float f9 = this.H;
        if (f9 != 1.0f) {
            if (this.F != null) {
                f9 += 0.07272727f;
                this.H = f9;
            }
            if (f9 >= 1.0f) {
                this.H = 1.0f;
                this.F = null;
            }
        }
        float f10 = (f5 * 0.8f) + 1.0f;
        canvas.save();
        canvas.scale(f10, f10, this.w, this.x);
        cd5 cd5Var3 = this.E;
        if (cd5Var3 != null) {
            cd5Var3.b((int) (this.x - ol.M(100.0f)), (int) (this.w - ol.M(100.0f)), ol.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        dl0 dl0Var = this.e;
        dl0Var.e(f11, 1.0f);
        float f12 = this.n;
        dl0 dl0Var2 = this.d;
        dl0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i == 0 && (cd5Var2 = this.F) != null) {
                paint.setShader(cd5Var2.g);
                f = 1.0f - this.H;
            } else {
                if (i == 1 && (cd5Var = this.E) != null) {
                    paint.setShader(cd5Var.g);
                    f = this.H;
                }
            }
            paint.setAlpha((int) (f * 76.0f));
            dl0Var.a(this.w, this.x, canvas, paint);
            dl0Var2.a(this.w, this.x, canvas, paint);
        }
        canvas.restore();
        float f13 = (this.n * 0.2f) + 1.0f;
        canvas.save();
        canvas.scale(f13, f13, this.w, this.x);
        this.a.h(canvas, null);
        canvas.restore();
        invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        super.onMeasure(i, i2);
        float M = ol.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        float measuredHeight = getMeasuredHeight() >> 1;
        if (dd5.q5) {
            f = 0.0f;
        } else {
            f = (-getMeasuredHeight()) * 0.12f;
        }
        this.x = measuredHeight + f;
        float f2 = M / 2.0f;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.q0((int) f2);
        imageReceiver.i0(this.w - f2, this.x - f2, M, M);
    }

    @Override
    public final void updateColors() {
        try {
            this.f.setColor(lo2.f(0.0f, wtb.w0(null, wtb.gh, false), wtb.w0(null, wtb.hh, false)));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
