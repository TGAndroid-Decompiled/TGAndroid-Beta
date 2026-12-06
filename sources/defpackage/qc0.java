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
public abstract class qc0 extends FrameLayout {
    public float E;
    public float F;
    public final rc0 G;
    public long a;
    public TLRPC.Document b;
    public final pc0 c;
    public final n55 d;
    public final n55 e;
    public float f;
    public mc0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final zm s;
    public boolean w;
    public float x;
    public float y;

    public qc0(rc0 rc0Var, Activity activity) {
        super(activity);
        this.G = rc0Var;
        this.d = new n55();
        this.e = new n55();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new zm(200L, this, n63.g);
        this.x = -1.0f;
        pc0 pc0Var = new pc0((byte) 0, activity, this);
        this.c = pc0Var;
        pc0Var.getImageReceiver().N(1);
        pc0Var.getImageReceiver().S0 = true;
        setClipChildren(false);
        addView(pc0Var, n0f.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float T1 = ul.T1(f3, 0.0f, f5);
        RectF rectF = ul.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, T1, T1, paint);
    }

    public final void b(mc0 mc0Var, boolean z) {
        mc0 mc0Var2 = this.h;
        if (mc0Var2 != null) {
            this.e.d(mc0Var2.c, mc0Var2.d, mc0Var2.e, mc0Var2.f);
            this.f = 0.0f;
            this.G.n = true;
        }
        this.h = mc0Var;
        this.n = z;
        yt7.e().k(yt7.w4, new Object[0]);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        float f;
        int i;
        qc0 qc0Var;
        Canvas canvas2;
        int M2;
        this.E = getMeasuredWidth() / 2.0f;
        this.F = getMeasuredHeight() / 2.0f;
        rc0 rc0Var = this.G;
        if (rc0Var.V) {
            M = getMeasuredWidth() * 0.3f;
        } else {
            M = ul.M(50.0f);
        }
        float f2 = M;
        if (this.w) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        zm zmVar = this.s;
        zmVar.e(false, f);
        float f3 = this.x;
        if (f3 >= 0.0f) {
            zmVar.e(true, f3);
        }
        float T1 = ul.T1(f2, getMeasuredWidth() / 2.0f, zmVar.c);
        this.y = T1;
        this.y = ul.T1(T1, ul.M(21.0f), rc0Var.O);
        this.E = ul.T1(this.E, (getMeasuredWidth() - ul.M(12.0f)) - ul.M(21.0f), rc0Var.O);
        canvas.save();
        canvas.clipRect(0.0f, (-i) / 2.0f, getMeasuredWidth(), (((rc0Var.d - rc0Var.c) / 2.0f) * rc0Var.F) + getMeasuredHeight());
        mc0 mc0Var = this.h;
        if (mc0Var != null) {
            int i2 = mc0Var.c;
            int i3 = mc0Var.d;
            int i4 = mc0Var.e;
            int i5 = mc0Var.f;
            n55 n55Var = this.d;
            n55Var.d(i2, i3, i4, i5);
            Paint paint = n55Var.c;
            float f4 = this.E;
            float f5 = this.y;
            float f6 = this.F;
            n55Var.b(f4 - f5, f6 - f5, f4 + f5, f6 + f5);
            if (this.f != 1.0f) {
                float f7 = this.E;
                float f8 = this.y;
                float f9 = f7 - f8;
                float f10 = this.F;
                float f11 = f10 - f8;
                float f12 = f7 + f8;
                float f13 = f10 + f8;
                n55 n55Var2 = this.e;
                n55Var2.b(f9, f11, f12, f13);
                Paint paint2 = n55Var2.c;
                paint2.setAlpha(255);
                qc0Var = this;
                qc0Var.a(canvas, this.E, this.F, f2, this.y, paint2);
                paint.setAlpha((int) (qc0Var.f * 255.0f));
                qc0Var.a(canvas, qc0Var.E, qc0Var.F, f2, qc0Var.y, paint);
                float f14 = qc0Var.f + 0.064f;
                qc0Var.f = f14;
                if (f14 > 1.0f) {
                    qc0Var.f = 1.0f;
                }
                qc0Var.invalidate();
                canvas2 = canvas;
            } else {
                qc0Var = this;
                paint.setAlpha(255);
                canvas2 = canvas;
                qc0Var.a(canvas2, qc0Var.E, qc0Var.F, f2, qc0Var.y, paint);
            }
        } else {
            qc0Var = this;
            canvas2 = canvas;
        }
        if (rc0Var.V) {
            M2 = (int) (f2 * 2.0f * 0.7f);
        } else {
            M2 = ul.M(70.0f);
        }
        float T12 = ul.T1(ul.W1(zmVar.c, M2, (int) (qc0Var.getMeasuredWidth() * 0.7f)), (int) (ul.M(42.0f) * 0.7f), rc0Var.O) / 2.0f;
        pc0 pc0Var = qc0Var.c;
        jm jmVar = pc0Var.e;
        if (jmVar != null) {
            am amVar = jmVar.k;
            if (amVar != null) {
                amVar.q0((int) (2.0f * T12 * 0.13f));
            }
            jm jmVar2 = pc0Var.e;
            float f15 = qc0Var.E;
            float f16 = qc0Var.F;
            jmVar2.setBounds((int) (f15 - T12), (int) (f16 - T12), (int) (f15 + T12), (int) (f16 + T12));
            pc0Var.e.setColorFilter(qc0Var.r);
            pc0Var.e.draw(canvas2);
            return;
        }
        ImageReceiver imageReceiver = pc0Var.a;
        float f17 = qc0Var.E - T12;
        float f18 = qc0Var.F - T12;
        float f19 = T12 * 2.0f;
        imageReceiver.i0(f17, f18, f19, f19);
        pc0Var.a.q0((int) (f19 * 0.13f));
        pc0Var.a.h(canvas2, null);
    }

    public long getDuration() {
        pc0 pc0Var = this.c;
        ImageReceiver imageReceiver = pc0Var.getImageReceiver();
        jm jmVar = pc0Var.e;
        if (jmVar != null) {
            imageReceiver = jmVar.k;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            return imageReceiver.y().n();
        }
        return 5000L;
    }

    public ImageReceiver getImageReceiver() {
        pc0 pc0Var = this.c;
        ImageReceiver imageReceiver = pc0Var.getImageReceiver();
        jm jmVar = pc0Var.e;
        if (jmVar != null) {
            am amVar = jmVar.k;
            jmVar.setColorFilter(this.r);
            return amVar;
        }
        return imageReceiver;
    }

    @Override
    public void invalidate() {
        super.invalidate();
        this.G.fragmentView.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.G.V) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(140.0f), 1073741824));
        }
    }

    public void setExpanded(boolean z) {
        am amVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            pc0 pc0Var = this.c;
            jm jmVar = pc0Var.e;
            if (jmVar != null && (amVar = jmVar.k) != null) {
                amVar.w0(false);
            }
            pc0Var.a.w0(false);
        }
        yt7.e().k(yt7.w4, new Object[0]);
        invalidate();
    }
}
