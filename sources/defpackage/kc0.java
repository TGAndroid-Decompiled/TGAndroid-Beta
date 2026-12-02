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
public abstract class kc0 extends FrameLayout {
    public float E;
    public float F;
    public final lc0 G;
    public long a;
    public TLRPC.Document b;
    public final jc0 c;
    public final y45 d;
    public final y45 e;
    public float f;
    public gc0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final tm s;
    public boolean w;
    public float x;
    public float y;

    public kc0(lc0 lc0Var, Activity activity) {
        super(activity);
        this.G = lc0Var;
        this.d = new y45();
        this.e = new y45();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new tm(200L, this, j63.g);
        this.x = -1.0f;
        jc0 jc0Var = new jc0((byte) 0, activity, this);
        this.c = jc0Var;
        jc0Var.getImageReceiver().N(1);
        jc0Var.getImageReceiver().S0 = true;
        setClipChildren(false);
        addView(jc0Var, tye.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float S1 = ol.S1(f3, 0.0f, f5);
        RectF rectF = ol.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, S1, S1, paint);
    }

    public final void b(gc0 gc0Var, boolean z) {
        gc0 gc0Var2 = this.h;
        if (gc0Var2 != null) {
            this.e.d(gc0Var2.c, gc0Var2.d, gc0Var2.e, gc0Var2.f);
            this.f = 0.0f;
            this.G.n = true;
        }
        this.h = gc0Var;
        this.n = z;
        es7.e().k(es7.u4, new Object[0]);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        float f;
        int i;
        kc0 kc0Var;
        Canvas canvas2;
        int M2;
        this.E = getMeasuredWidth() / 2.0f;
        this.F = getMeasuredHeight() / 2.0f;
        lc0 lc0Var = this.G;
        if (lc0Var.V) {
            M = getMeasuredWidth() * 0.3f;
        } else {
            M = ol.M(50.0f);
        }
        float f2 = M;
        if (this.w) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        tm tmVar = this.s;
        tmVar.e(false, f);
        float f3 = this.x;
        if (f3 >= 0.0f) {
            tmVar.e(true, f3);
        }
        float S1 = ol.S1(f2, getMeasuredWidth() / 2.0f, tmVar.c);
        this.y = S1;
        this.y = ol.S1(S1, ol.M(21.0f), lc0Var.O);
        this.E = ol.S1(this.E, (getMeasuredWidth() - ol.M(12.0f)) - ol.M(21.0f), lc0Var.O);
        canvas.save();
        canvas.clipRect(0.0f, (-i) / 2.0f, getMeasuredWidth(), (((lc0Var.d - lc0Var.c) / 2.0f) * lc0Var.F) + getMeasuredHeight());
        gc0 gc0Var = this.h;
        if (gc0Var != null) {
            int i2 = gc0Var.c;
            int i3 = gc0Var.d;
            int i4 = gc0Var.e;
            int i5 = gc0Var.f;
            y45 y45Var = this.d;
            y45Var.d(i2, i3, i4, i5);
            Paint paint = y45Var.c;
            float f4 = this.E;
            float f5 = this.y;
            float f6 = this.F;
            y45Var.b(f4 - f5, f6 - f5, f4 + f5, f6 + f5);
            if (this.f != 1.0f) {
                float f7 = this.E;
                float f8 = this.y;
                float f9 = f7 - f8;
                float f10 = this.F;
                float f11 = f10 - f8;
                float f12 = f7 + f8;
                float f13 = f10 + f8;
                y45 y45Var2 = this.e;
                y45Var2.b(f9, f11, f12, f13);
                Paint paint2 = y45Var2.c;
                paint2.setAlpha(255);
                kc0Var = this;
                kc0Var.a(canvas, this.E, this.F, f2, this.y, paint2);
                paint.setAlpha((int) (kc0Var.f * 255.0f));
                kc0Var.a(canvas, kc0Var.E, kc0Var.F, f2, kc0Var.y, paint);
                float f14 = kc0Var.f + 0.064f;
                kc0Var.f = f14;
                if (f14 > 1.0f) {
                    kc0Var.f = 1.0f;
                }
                kc0Var.invalidate();
                canvas2 = canvas;
            } else {
                kc0Var = this;
                paint.setAlpha(255);
                canvas2 = canvas;
                kc0Var.a(canvas2, kc0Var.E, kc0Var.F, f2, kc0Var.y, paint);
            }
        } else {
            kc0Var = this;
            canvas2 = canvas;
        }
        if (lc0Var.V) {
            M2 = (int) (f2 * 2.0f * 0.7f);
        } else {
            M2 = ol.M(70.0f);
        }
        float S12 = ol.S1(ol.V1(tmVar.c, M2, (int) (kc0Var.getMeasuredWidth() * 0.7f)), (int) (ol.M(42.0f) * 0.7f), lc0Var.O) / 2.0f;
        jc0 jc0Var = kc0Var.c;
        dm dmVar = jc0Var.e;
        if (dmVar != null) {
            ul ulVar = dmVar.k;
            if (ulVar != null) {
                ulVar.q0((int) (2.0f * S12 * 0.13f));
            }
            dm dmVar2 = jc0Var.e;
            float f15 = kc0Var.E;
            float f16 = kc0Var.F;
            dmVar2.setBounds((int) (f15 - S12), (int) (f16 - S12), (int) (f15 + S12), (int) (f16 + S12));
            jc0Var.e.setColorFilter(kc0Var.r);
            jc0Var.e.draw(canvas2);
            return;
        }
        ImageReceiver imageReceiver = jc0Var.a;
        float f17 = kc0Var.E - S12;
        float f18 = kc0Var.F - S12;
        float f19 = S12 * 2.0f;
        imageReceiver.i0(f17, f18, f19, f19);
        jc0Var.a.q0((int) (f19 * 0.13f));
        jc0Var.a.h(canvas2, null);
    }

    public long getDuration() {
        jc0 jc0Var = this.c;
        ImageReceiver imageReceiver = jc0Var.getImageReceiver();
        dm dmVar = jc0Var.e;
        if (dmVar != null) {
            imageReceiver = dmVar.k;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            return imageReceiver.y().m();
        }
        return 5000L;
    }

    public ImageReceiver getImageReceiver() {
        jc0 jc0Var = this.c;
        ImageReceiver imageReceiver = jc0Var.getImageReceiver();
        dm dmVar = jc0Var.e;
        if (dmVar != null) {
            ul ulVar = dmVar.k;
            dmVar.setColorFilter(this.r);
            return ulVar;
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
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(140.0f), 1073741824));
        }
    }

    public void setExpanded(boolean z) {
        ul ulVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            jc0 jc0Var = this.c;
            dm dmVar = jc0Var.e;
            if (dmVar != null && (ulVar = dmVar.k) != null) {
                ulVar.w0(false);
            }
            jc0Var.a.w0(false);
        }
        es7.e().k(es7.u4, new Object[0]);
        invalidate();
    }
}
