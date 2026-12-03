package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class li1 extends FrameLayout implements otb {
    public tra a;
    public mqb b;
    public bm c;
    public rtb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        pg7 pg7Var;
        og7 og7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = wtb.v0(wtb.r8[i2], this.d);
        } else {
            yg7 s1 = yg7.s1(i);
            if (z) {
                pg7Var = s1.F3;
            } else {
                pg7Var = s1.G3;
            }
            if (pg7Var != null) {
                og7Var = pg7Var.d(i2);
            }
            b(og7Var);
        }
        invalidate();
    }

    public final void b(og7 og7Var) {
        rtb rtbVar = this.d;
        if (og7Var == null) {
            int i = wtb.s8;
            if (ol.B(wtb.v0(i, rtbVar)) > 0.8f) {
                this.f = wtb.v0(wtb.n6, rtbVar);
                return;
            } else if (ol.B(wtb.v0(i, rtbVar)) < 0.2f) {
                this.f = wtb.p1(0.5f, wtb.v0(wtb.A8, rtbVar));
                return;
            } else {
                this.f = wtb.v(wtb.v0(wtb.d6, rtbVar), wtb.p1(0.7f, g98.z0(wtb.v0(i, rtbVar))));
                return;
            }
        }
        this.f = og7Var.e(0, rtbVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        bm bmVar = this.c;
        if (i == 0) {
            bmVar.g(null, z2);
            if (this.b == null) {
                this.b = new mqb(of6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            bmVar.j(j, z2);
            this.b = null;
        }
        bmVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        bm bmVar = this.c;
        if (document == null) {
            bmVar.g(null, false);
            if (this.b == null) {
                this.b = new mqb(of6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            bmVar.i(document, false);
            this.b = null;
        }
        bmVar.m(false, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        float M;
        int i;
        rtb rtbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        bm bmVar = this.c;
        bmVar.k(Integer.valueOf(this.f));
        mqb mqbVar = this.b;
        if (mqbVar != null) {
            canvas2 = canvas;
            mqbVar.c((getMeasuredWidth() - this.b.j()) - ol.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, wtb.v0(wtb.q6, rtbVar), canvas2);
        } else {
            canvas2 = canvas;
            bmVar.draw(canvas2);
        }
        if (this.e) {
            if (rtbVar != null) {
                paint = rtbVar.e("paintDivider");
            } else {
                paint = wtb.j0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (of6.a0) {
                    M = 0.0f;
                } else {
                    M = ol.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (of6.a0) {
                    i = ol.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        tra traVar = this.a;
        if (i <= 0) {
            traVar.i(null);
            return;
        }
        traVar.i(new oc(i, this.d, getContext(), false));
        traVar.setDrawablePadding(ol.M(6.0f));
    }

    public final void f() {
        bm bmVar = this.c;
        bmVar.setBounds((getWidth() - bmVar.s) - ol.M(21.0f), (getHeight() - bmVar.s) / 2, getWidth() - ol.M(21.0f), (getHeight() + bmVar.s) / 2);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        tra traVar = this.a;
        if (traVar != null) {
            traVar.setTextColor(wtb.v0(wtb.G6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
