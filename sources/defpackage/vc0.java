package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public abstract class vc0 extends FrameLayout {
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public float N;
    public rc0 O;
    public final wc0 P;
    public long a;
    public TLRPC.Document b;
    public final uc0 c;
    public final r65 d;
    public final r65 e;
    public float f;
    public rc0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final fn s;
    public boolean w;
    public float x;
    public float y;

    public vc0(wc0 wc0Var, Activity activity) {
        super(activity);
        this.P = wc0Var;
        this.d = new r65();
        this.e = new r65();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new fn(200L, this, r63.g);
        this.x = -1.0f;
        this.I = Float.NaN;
        uc0 uc0Var = new uc0((byte) 0, activity, this);
        this.c = uc0Var;
        uc0Var.getImageReceiver().N(1);
        uc0Var.getImageReceiver().S0 = true;
        setClipChildren(false);
        addView(uc0Var, b1f.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float U1 = am.U1(f3, 0.0f, f5);
        RectF rectF = am.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, U1, U1, paint);
    }

    public final void b(rc0 rc0Var, boolean z) {
        rc0 rc0Var2 = this.h;
        if (rc0Var2 != null) {
            this.e.d(rc0Var2.c, rc0Var2.d, rc0Var2.e, rc0Var2.f);
            this.f = 0.0f;
            this.P.n = true;
        }
        this.h = rc0Var;
        this.n = z;
        ru7.e().k(ru7.w4, new Object[0]);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        float f;
        int i;
        vc0 vc0Var;
        Canvas canvas2;
        int M2;
        this.E = getMeasuredWidth() / 2.0f;
        this.F = getMeasuredHeight() / 2.0f;
        wc0 wc0Var = this.P;
        if (wc0Var.T) {
            M = getMeasuredWidth() * 0.3f;
        } else {
            M = am.M(50.0f);
        }
        float f2 = M;
        if (this.w) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        fn fnVar = this.s;
        fnVar.e(false, f);
        float f3 = this.x;
        if (f3 >= 0.0f) {
            fnVar.e(true, f3);
        }
        float U1 = am.U1(f2, getMeasuredWidth() / 2.0f, fnVar.c);
        this.y = U1;
        this.y = am.U1(U1, am.M(21.0f), wc0Var.N);
        this.E = am.U1(this.E, (getMeasuredWidth() - am.M(12.0f)) - am.M(21.0f), wc0Var.N);
        canvas.save();
        canvas.clipRect(0.0f, (-i) / 2.0f, getMeasuredWidth(), (((wc0Var.d - wc0Var.c) / 2.0f) * wc0Var.F) + getMeasuredHeight());
        rc0 rc0Var = this.h;
        if (rc0Var != null) {
            int i2 = rc0Var.c;
            int i3 = rc0Var.d;
            int i4 = rc0Var.e;
            int i5 = rc0Var.f;
            r65 r65Var = this.d;
            r65Var.d(i2, i3, i4, i5);
            Paint paint = r65Var.c;
            float f4 = this.E;
            float f5 = this.y;
            float f6 = this.F;
            r65Var.b(f4 - f5, f6 - f5, f4 + f5, f6 + f5);
            if (this.f != 1.0f) {
                float f7 = this.E;
                float f8 = this.y;
                float f9 = f7 - f8;
                float f10 = this.F;
                float f11 = f10 - f8;
                float f12 = f7 + f8;
                float f13 = f10 + f8;
                r65 r65Var2 = this.e;
                r65Var2.b(f9, f11, f12, f13);
                Paint paint2 = r65Var2.c;
                paint2.setAlpha(255);
                vc0Var = this;
                vc0Var.a(canvas, this.E, this.F, f2, this.y, paint2);
                paint.setAlpha((int) (vc0Var.f * 255.0f));
                vc0Var.a(canvas, vc0Var.E, vc0Var.F, f2, vc0Var.y, paint);
                float f14 = vc0Var.f + 0.064f;
                vc0Var.f = f14;
                if (f14 > 1.0f) {
                    vc0Var.f = 1.0f;
                }
                vc0Var.invalidate();
                canvas2 = canvas;
            } else {
                vc0Var = this;
                paint.setAlpha(255);
                canvas2 = canvas;
                vc0Var.a(canvas2, vc0Var.E, vc0Var.F, f2, vc0Var.y, paint);
            }
        } else {
            vc0Var = this;
            canvas2 = canvas;
        }
        if (wc0Var.T) {
            M2 = (int) (f2 * 2.0f * 0.7f);
        } else {
            M2 = am.M(70.0f);
        }
        float U12 = am.U1(am.X1(fnVar.c, M2, (int) (vc0Var.getMeasuredWidth() * 0.7f)), (int) (am.M(42.0f) * 0.7f), wc0Var.N) / 2.0f;
        uc0 uc0Var = vc0Var.c;
        pm pmVar = uc0Var.e;
        if (pmVar != null) {
            gm gmVar = pmVar.k;
            if (gmVar != null) {
                gmVar.q0((int) (2.0f * U12 * 0.13f));
            }
            pm pmVar2 = uc0Var.e;
            float f15 = vc0Var.E;
            float f16 = vc0Var.F;
            pmVar2.setBounds((int) (f15 - U12), (int) (f16 - U12), (int) (f15 + U12), (int) (f16 + U12));
            uc0Var.e.setColorFilter(vc0Var.r);
            uc0Var.e.draw(canvas2);
            return;
        }
        ImageReceiver imageReceiver = uc0Var.a;
        float f17 = vc0Var.E - U12;
        float f18 = vc0Var.F - U12;
        float f19 = U12 * 2.0f;
        imageReceiver.i0(f17, f18, f19, f19);
        uc0Var.a.q0((int) (f19 * 0.13f));
        uc0Var.a.h(canvas2, null);
    }

    public long getDuration() {
        uc0 uc0Var = this.c;
        ImageReceiver imageReceiver = uc0Var.getImageReceiver();
        pm pmVar = uc0Var.e;
        if (pmVar != null) {
            imageReceiver = pmVar.k;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            return imageReceiver.y().n();
        }
        return 5000L;
    }

    public ImageReceiver getImageReceiver() {
        uc0 uc0Var = this.c;
        ImageReceiver imageReceiver = uc0Var.getImageReceiver();
        pm pmVar = uc0Var.e;
        if (pmVar != null) {
            gm gmVar = pmVar.k;
            pmVar.setColorFilter(this.r);
            return gmVar;
        }
        return imageReceiver;
    }

    @Override
    public void invalidate() {
        super.invalidate();
        this.P.fragmentView.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.P.T) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(140.0f), 1073741824));
        }
    }

    public void setExpanded(boolean z) {
        gm gmVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            uc0 uc0Var = this.c;
            pm pmVar = uc0Var.e;
            if (pmVar != null && (gmVar = pmVar.k) != null) {
                gmVar.w0(false);
            }
            uc0Var.a.w0(false);
        }
        ru7.e().k(ru7.w4, new Object[0]);
        invalidate();
    }
}
