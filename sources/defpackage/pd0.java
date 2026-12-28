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
public abstract class pd0 extends FrameLayout {
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public ld0 R;
    public final qd0 S;
    public long a;
    public TLRPC.Document b;
    public final od0 c;
    public final a95 d;
    public final a95 e;
    public float f;
    public ld0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final sn s;
    public boolean w;
    public float x;
    public float y;

    public pd0(qd0 qd0Var, Activity activity) {
        super(activity);
        this.S = qd0Var;
        this.d = new a95();
        this.e = new a95();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new sn(200L, this, h63.g);
        this.x = -1.0f;
        this.L = Float.NaN;
        od0 od0Var = new od0((byte) 0, activity, this);
        this.c = od0Var;
        od0Var.getImageReceiver().M(1);
        od0Var.getImageReceiver().V0 = true;
        setClipChildren(false);
        addView(od0Var, nqh.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float V1 = nm.V1(f3, 0.0f, f5);
        RectF rectF = nm.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, V1, V1, paint);
    }

    public final void b(ld0 ld0Var, boolean z) {
        ld0 ld0Var2 = this.h;
        if (ld0Var2 != null) {
            this.e.d(ld0Var2.c, ld0Var2.d, ld0Var2.e, ld0Var2.f);
            this.f = 0.0f;
            this.S.n = true;
        }
        this.h = ld0Var;
        this.n = z;
        yv7.e().k(yv7.A4, new Object[0]);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        float f;
        int i;
        pd0 pd0Var;
        Canvas canvas2;
        int M2;
        this.H = getMeasuredWidth() / 2.0f;
        this.I = getMeasuredHeight() / 2.0f;
        qd0 qd0Var = this.S;
        if (qd0Var.W) {
            M = getMeasuredWidth() * 0.3f;
        } else {
            M = nm.M(50.0f);
        }
        float f2 = M;
        if (this.w) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        sn snVar = this.s;
        snVar.f(false, f);
        float f3 = this.x;
        if (f3 >= 0.0f) {
            snVar.f(true, f3);
        }
        float V1 = nm.V1(f2, getMeasuredWidth() / 2.0f, snVar.c);
        this.y = V1;
        this.y = nm.V1(V1, nm.M(21.0f), qd0Var.Q);
        this.H = nm.V1(this.H, (getMeasuredWidth() - nm.M(12.0f)) - nm.M(21.0f), qd0Var.Q);
        canvas.save();
        canvas.clipRect(0.0f, (-i) / 2.0f, getMeasuredWidth(), (((qd0Var.d - qd0Var.c) / 2.0f) * qd0Var.I) + getMeasuredHeight());
        ld0 ld0Var = this.h;
        if (ld0Var != null) {
            int i2 = ld0Var.c;
            int i3 = ld0Var.d;
            int i4 = ld0Var.e;
            int i5 = ld0Var.f;
            a95 a95Var = this.d;
            a95Var.d(i2, i3, i4, i5);
            Paint paint = a95Var.c;
            float f4 = this.H;
            float f5 = this.y;
            float f6 = this.I;
            a95Var.b(f4 - f5, f6 - f5, f4 + f5, f6 + f5);
            if (this.f != 1.0f) {
                float f7 = this.H;
                float f8 = this.y;
                float f9 = f7 - f8;
                float f10 = this.I;
                float f11 = f10 - f8;
                float f12 = f7 + f8;
                float f13 = f10 + f8;
                a95 a95Var2 = this.e;
                a95Var2.b(f9, f11, f12, f13);
                Paint paint2 = a95Var2.c;
                paint2.setAlpha(255);
                pd0Var = this;
                pd0Var.a(canvas, this.H, this.I, f2, this.y, paint2);
                paint.setAlpha((int) (pd0Var.f * 255.0f));
                pd0Var.a(canvas, pd0Var.H, pd0Var.I, f2, pd0Var.y, paint);
                float f14 = pd0Var.f + 0.064f;
                pd0Var.f = f14;
                if (f14 > 1.0f) {
                    pd0Var.f = 1.0f;
                }
                pd0Var.invalidate();
                canvas2 = canvas;
            } else {
                pd0Var = this;
                paint.setAlpha(255);
                canvas2 = canvas;
                pd0Var.a(canvas2, pd0Var.H, pd0Var.I, f2, pd0Var.y, paint);
            }
        } else {
            pd0Var = this;
            canvas2 = canvas;
        }
        if (qd0Var.W) {
            M2 = (int) (f2 * 2.0f * 0.7f);
        } else {
            M2 = nm.M(70.0f);
        }
        float V12 = nm.V1(nm.Y1(snVar.c, M2, (int) (pd0Var.getMeasuredWidth() * 0.7f)), (int) (nm.M(42.0f) * 0.7f), qd0Var.Q) / 2.0f;
        od0 od0Var = pd0Var.c;
        cn cnVar = od0Var.e;
        if (cnVar != null) {
            tm tmVar = cnVar.k;
            if (tmVar != null) {
                tmVar.o0((int) (2.0f * V12 * 0.13f));
            }
            cn cnVar2 = od0Var.e;
            float f15 = pd0Var.H;
            float f16 = pd0Var.I;
            cnVar2.setBounds((int) (f15 - V12), (int) (f16 - V12), (int) (f15 + V12), (int) (f16 + V12));
            od0Var.e.setColorFilter(pd0Var.r);
            od0Var.e.draw(canvas2);
            return;
        }
        ImageReceiver imageReceiver = od0Var.a;
        float f17 = pd0Var.H - V12;
        float f18 = pd0Var.I - V12;
        float f19 = V12 * 2.0f;
        imageReceiver.g0(f17, f18, f19, f19);
        od0Var.a.o0((int) (f19 * 0.13f));
        od0Var.a.g(canvas2);
    }

    public long getDuration() {
        od0 od0Var = this.c;
        ImageReceiver imageReceiver = od0Var.getImageReceiver();
        cn cnVar = od0Var.e;
        if (cnVar != null) {
            imageReceiver = cnVar.k;
        }
        if (imageReceiver != null && imageReceiver.x() != null) {
            return imageReceiver.x().n();
        }
        return 5000L;
    }

    public ImageReceiver getImageReceiver() {
        od0 od0Var = this.c;
        ImageReceiver imageReceiver = od0Var.getImageReceiver();
        cn cnVar = od0Var.e;
        if (cnVar != null) {
            tm tmVar = cnVar.k;
            cnVar.setColorFilter(this.r);
            return tmVar;
        }
        return imageReceiver;
    }

    @Override
    public void invalidate() {
        super.invalidate();
        this.S.fragmentView.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.S.W) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(140.0f), 1073741824));
        }
    }

    public void setExpanded(boolean z) {
        tm tmVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            od0 od0Var = this.c;
            cn cnVar = od0Var.e;
            if (cnVar != null && (tmVar = cnVar.k) != null) {
                tmVar.u0(false);
            }
            od0Var.a.u0(false);
        }
        yv7.e().k(yv7.A4, new Object[0]);
        invalidate();
    }
}
