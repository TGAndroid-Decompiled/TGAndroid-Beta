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
public abstract class lc0 extends FrameLayout {
    public float E;
    public float F;
    public final mc0 G;
    public long a;
    public TLRPC.Document b;
    public final kc0 c;
    public final z45 d;
    public final z45 e;
    public float f;
    public hc0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final um s;
    public boolean w;
    public float x;
    public float y;

    public lc0(mc0 mc0Var, Activity activity) {
        super(activity);
        this.G = mc0Var;
        this.d = new z45();
        this.e = new z45();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new um(200L, this, k63.g);
        this.x = -1.0f;
        kc0 kc0Var = new kc0((byte) 0, activity, this);
        this.c = kc0Var;
        kc0Var.getImageReceiver().N(1);
        kc0Var.getImageReceiver().S0 = true;
        setClipChildren(false);
        addView(kc0Var, sye.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float T1 = pl.T1(f3, 0.0f, f5);
        RectF rectF = pl.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, T1, T1, paint);
    }

    public final void b(hc0 hc0Var, boolean z) {
        hc0 hc0Var2 = this.h;
        if (hc0Var2 != null) {
            this.e.d(hc0Var2.c, hc0Var2.d, hc0Var2.e, hc0Var2.f);
            this.f = 0.0f;
            this.G.n = true;
        }
        this.h = hc0Var;
        this.n = z;
        es7.e().k(es7.u4, new Object[0]);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        float f;
        int i;
        lc0 lc0Var;
        Canvas canvas2;
        int M2;
        this.E = getMeasuredWidth() / 2.0f;
        this.F = getMeasuredHeight() / 2.0f;
        mc0 mc0Var = this.G;
        if (mc0Var.V) {
            M = getMeasuredWidth() * 0.3f;
        } else {
            M = pl.M(50.0f);
        }
        float f2 = M;
        if (this.w) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        um umVar = this.s;
        umVar.e(false, f);
        float f3 = this.x;
        if (f3 >= 0.0f) {
            umVar.e(true, f3);
        }
        float T1 = pl.T1(f2, getMeasuredWidth() / 2.0f, umVar.c);
        this.y = T1;
        this.y = pl.T1(T1, pl.M(21.0f), mc0Var.O);
        this.E = pl.T1(this.E, (getMeasuredWidth() - pl.M(12.0f)) - pl.M(21.0f), mc0Var.O);
        canvas.save();
        canvas.clipRect(0.0f, (-i) / 2.0f, getMeasuredWidth(), (((mc0Var.d - mc0Var.c) / 2.0f) * mc0Var.F) + getMeasuredHeight());
        hc0 hc0Var = this.h;
        if (hc0Var != null) {
            int i2 = hc0Var.c;
            int i3 = hc0Var.d;
            int i4 = hc0Var.e;
            int i5 = hc0Var.f;
            z45 z45Var = this.d;
            z45Var.d(i2, i3, i4, i5);
            Paint paint = z45Var.c;
            float f4 = this.E;
            float f5 = this.y;
            float f6 = this.F;
            z45Var.b(f4 - f5, f6 - f5, f4 + f5, f6 + f5);
            if (this.f != 1.0f) {
                float f7 = this.E;
                float f8 = this.y;
                float f9 = f7 - f8;
                float f10 = this.F;
                float f11 = f10 - f8;
                float f12 = f7 + f8;
                float f13 = f10 + f8;
                z45 z45Var2 = this.e;
                z45Var2.b(f9, f11, f12, f13);
                Paint paint2 = z45Var2.c;
                paint2.setAlpha(255);
                lc0Var = this;
                lc0Var.a(canvas, this.E, this.F, f2, this.y, paint2);
                paint.setAlpha((int) (lc0Var.f * 255.0f));
                lc0Var.a(canvas, lc0Var.E, lc0Var.F, f2, lc0Var.y, paint);
                float f14 = lc0Var.f + 0.064f;
                lc0Var.f = f14;
                if (f14 > 1.0f) {
                    lc0Var.f = 1.0f;
                }
                lc0Var.invalidate();
                canvas2 = canvas;
            } else {
                lc0Var = this;
                paint.setAlpha(255);
                canvas2 = canvas;
                lc0Var.a(canvas2, lc0Var.E, lc0Var.F, f2, lc0Var.y, paint);
            }
        } else {
            lc0Var = this;
            canvas2 = canvas;
        }
        if (mc0Var.V) {
            M2 = (int) (f2 * 2.0f * 0.7f);
        } else {
            M2 = pl.M(70.0f);
        }
        float T12 = pl.T1(pl.W1(umVar.c, M2, (int) (lc0Var.getMeasuredWidth() * 0.7f)), (int) (pl.M(42.0f) * 0.7f), mc0Var.O) / 2.0f;
        kc0 kc0Var = lc0Var.c;
        em emVar = kc0Var.e;
        if (emVar != null) {
            vl vlVar = emVar.k;
            if (vlVar != null) {
                vlVar.q0((int) (2.0f * T12 * 0.13f));
            }
            em emVar2 = kc0Var.e;
            float f15 = lc0Var.E;
            float f16 = lc0Var.F;
            emVar2.setBounds((int) (f15 - T12), (int) (f16 - T12), (int) (f15 + T12), (int) (f16 + T12));
            kc0Var.e.setColorFilter(lc0Var.r);
            kc0Var.e.draw(canvas2);
            return;
        }
        ImageReceiver imageReceiver = kc0Var.a;
        float f17 = lc0Var.E - T12;
        float f18 = lc0Var.F - T12;
        float f19 = T12 * 2.0f;
        imageReceiver.i0(f17, f18, f19, f19);
        kc0Var.a.q0((int) (f19 * 0.13f));
        kc0Var.a.h(canvas2, null);
    }

    public long getDuration() {
        kc0 kc0Var = this.c;
        ImageReceiver imageReceiver = kc0Var.getImageReceiver();
        em emVar = kc0Var.e;
        if (emVar != null) {
            imageReceiver = emVar.k;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            return imageReceiver.y().n();
        }
        return 5000L;
    }

    public ImageReceiver getImageReceiver() {
        kc0 kc0Var = this.c;
        ImageReceiver imageReceiver = kc0Var.getImageReceiver();
        em emVar = kc0Var.e;
        if (emVar != null) {
            vl vlVar = emVar.k;
            emVar.setColorFilter(this.r);
            return vlVar;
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
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(140.0f), 1073741824));
        }
    }

    public void setExpanded(boolean z) {
        vl vlVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            kc0 kc0Var = this.c;
            em emVar = kc0Var.e;
            if (emVar != null && (vlVar = emVar.k) != null) {
                vlVar.w0(false);
            }
            kc0Var.a.w0(false);
        }
        es7.e().k(es7.u4, new Object[0]);
        invalidate();
    }
}
