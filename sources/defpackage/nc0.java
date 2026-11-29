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
public abstract class nc0 extends FrameLayout {
    public float E;
    public float F;
    public final oc0 G;
    public long a;
    public TLRPC.Document b;
    public final mc0 c;
    public final g35 d;
    public final g35 e;
    public float f;
    public jc0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final mn s;
    public boolean w;
    public float x;
    public float y;

    public nc0(oc0 oc0Var, Activity activity) {
        super(activity);
        this.G = oc0Var;
        this.d = new g35();
        this.e = new g35();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new mn(200L, this, r53.g);
        this.x = -1.0f;
        mc0 mc0Var = new mc0((byte) 0, activity, this);
        this.c = mc0Var;
        mc0Var.getImageReceiver().N(1);
        mc0Var.getImageReceiver().S0 = true;
        setClipChildren(false);
        addView(mc0Var, dve.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float R1 = hm.R1(f3, 0.0f, f5);
        RectF rectF = hm.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, R1, R1, paint);
    }

    public final void b(jc0 jc0Var, boolean z) {
        jc0 jc0Var2 = this.h;
        if (jc0Var2 != null) {
            this.e.d(jc0Var2.c, jc0Var2.d, jc0Var2.e, jc0Var2.f);
            this.f = 0.0f;
            this.G.n = true;
        }
        this.h = jc0Var;
        this.n = z;
        op7.e().k(op7.u4, new Object[0]);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float L;
        float f;
        int i;
        nc0 nc0Var;
        Canvas canvas2;
        int L2;
        this.E = getMeasuredWidth() / 2.0f;
        this.F = getMeasuredHeight() / 2.0f;
        oc0 oc0Var = this.G;
        if (oc0Var.V) {
            L = getMeasuredWidth() * 0.3f;
        } else {
            L = hm.L(50.0f);
        }
        float f2 = L;
        if (this.w) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        mn mnVar = this.s;
        mnVar.e(false, f);
        float f3 = this.x;
        if (f3 >= 0.0f) {
            mnVar.e(true, f3);
        }
        float R1 = hm.R1(f2, getMeasuredWidth() / 2.0f, mnVar.c);
        this.y = R1;
        this.y = hm.R1(R1, hm.L(21.0f), oc0Var.O);
        this.E = hm.R1(this.E, (getMeasuredWidth() - hm.L(12.0f)) - hm.L(21.0f), oc0Var.O);
        canvas.save();
        canvas.clipRect(0.0f, (-i) / 2.0f, getMeasuredWidth(), (((oc0Var.d - oc0Var.c) / 2.0f) * oc0Var.F) + getMeasuredHeight());
        jc0 jc0Var = this.h;
        if (jc0Var != null) {
            int i2 = jc0Var.c;
            int i3 = jc0Var.d;
            int i4 = jc0Var.e;
            int i5 = jc0Var.f;
            g35 g35Var = this.d;
            g35Var.d(i2, i3, i4, i5);
            Paint paint = g35Var.c;
            float f4 = this.E;
            float f5 = this.y;
            float f6 = this.F;
            g35Var.b(f4 - f5, f6 - f5, f4 + f5, f6 + f5);
            if (this.f != 1.0f) {
                float f7 = this.E;
                float f8 = this.y;
                float f9 = f7 - f8;
                float f10 = this.F;
                float f11 = f10 - f8;
                float f12 = f7 + f8;
                float f13 = f10 + f8;
                g35 g35Var2 = this.e;
                g35Var2.b(f9, f11, f12, f13);
                Paint paint2 = g35Var2.c;
                paint2.setAlpha(255);
                nc0Var = this;
                nc0Var.a(canvas, this.E, this.F, f2, this.y, paint2);
                paint.setAlpha((int) (nc0Var.f * 255.0f));
                nc0Var.a(canvas, nc0Var.E, nc0Var.F, f2, nc0Var.y, paint);
                float f14 = nc0Var.f + 0.064f;
                nc0Var.f = f14;
                if (f14 > 1.0f) {
                    nc0Var.f = 1.0f;
                }
                nc0Var.invalidate();
                canvas2 = canvas;
            } else {
                nc0Var = this;
                paint.setAlpha(255);
                canvas2 = canvas;
                nc0Var.a(canvas2, nc0Var.E, nc0Var.F, f2, nc0Var.y, paint);
            }
        } else {
            nc0Var = this;
            canvas2 = canvas;
        }
        if (oc0Var.V) {
            L2 = (int) (f2 * 2.0f * 0.7f);
        } else {
            L2 = hm.L(70.0f);
        }
        float R12 = hm.R1(hm.U1(mnVar.c, L2, (int) (nc0Var.getMeasuredWidth() * 0.7f)), (int) (hm.L(42.0f) * 0.7f), oc0Var.O) / 2.0f;
        mc0 mc0Var = nc0Var.c;
        wm wmVar = mc0Var.e;
        if (wmVar != null) {
            nm nmVar = wmVar.k;
            if (nmVar != null) {
                nmVar.q0((int) (2.0f * R12 * 0.13f));
            }
            wm wmVar2 = mc0Var.e;
            float f15 = nc0Var.E;
            float f16 = nc0Var.F;
            wmVar2.setBounds((int) (f15 - R12), (int) (f16 - R12), (int) (f15 + R12), (int) (f16 + R12));
            mc0Var.e.setColorFilter(nc0Var.r);
            mc0Var.e.draw(canvas2);
            return;
        }
        ImageReceiver imageReceiver = mc0Var.a;
        float f17 = nc0Var.E - R12;
        float f18 = nc0Var.F - R12;
        float f19 = R12 * 2.0f;
        imageReceiver.i0(f17, f18, f19, f19);
        mc0Var.a.q0((int) (f19 * 0.13f));
        mc0Var.a.h(canvas2, null);
    }

    public long getDuration() {
        mc0 mc0Var = this.c;
        ImageReceiver imageReceiver = mc0Var.getImageReceiver();
        wm wmVar = mc0Var.e;
        if (wmVar != null) {
            imageReceiver = wmVar.k;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            return imageReceiver.y().m();
        }
        return 5000L;
    }

    public ImageReceiver getImageReceiver() {
        mc0 mc0Var = this.c;
        ImageReceiver imageReceiver = mc0Var.getImageReceiver();
        wm wmVar = mc0Var.e;
        if (wmVar != null) {
            nm nmVar = wmVar.k;
            wmVar.setColorFilter(this.r);
            return nmVar;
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
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(140.0f), 1073741824));
        }
    }

    public void setExpanded(boolean z) {
        nm nmVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            mc0 mc0Var = this.c;
            wm wmVar = mc0Var.e;
            if (wmVar != null && (nmVar = wmVar.k) != null) {
                nmVar.w0(false);
            }
            mc0Var.a.w0(false);
        }
        op7.e().k(op7.u4, new Object[0]);
        invalidate();
    }
}
