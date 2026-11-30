package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
public abstract class qp8 extends ra9 implements hq7, zx7 {
    public final ArrayList f3;
    public final e76 g3;
    public boolean h3;
    public boolean i3;
    public final int j3;
    public boolean k3;
    public boolean l3;
    public final wk7 m3;
    public final v43 n3;
    public final ArrayList o3;
    public final xo7 p3;
    public View q3;
    public boolean r3;
    public int s3;
    public int t3;
    public boolean u3;
    public boolean v3;

    public qp8(Context context, int i) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.f3 = arrayList;
        this.h3 = true;
        this.i3 = true;
        co8 co8Var = (co8) this;
        this.m3 = new wk7(co8Var, (byte) 9);
        this.n3 = new v43(0.0f, 0.5f, 0.5f, 1.0f);
        this.o3 = new ArrayList();
        this.p3 = new xo7((byte) 8);
        this.t3 = -1;
        this.j3 = i;
        e76 e76Var = new e76();
        this.g3 = e76Var;
        setLayoutManager(e76Var);
        setAdapter(new np8(co8Var));
        setClipChildren(false);
        setOnScrollListener(new jc8(co8Var, (byte) 4));
        setOnItemClickListener(new di4(co8Var, (byte) 23));
        qu6.d0(i).q1();
        arrayList.clear();
        arrayList.addAll(qu6.d0(i).C0);
        getAdapter().f();
        invalidate();
    }

    public final void C1(View view, boolean z) {
        boolean z2;
        if (view != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.k3 = z2;
        for (int i = 0; i < getChildCount(); i++) {
            pp8 pp8Var = (pp8) getChildAt(i);
            if (pp8Var == view) {
                pp8Var.a(true, true, z);
            } else {
                pp8Var.a(!this.k3, false, z);
            }
        }
    }

    public final void D1() {
        if (!this.v3) {
            return;
        }
        wk7 wk7Var = this.m3;
        hl.r(wk7Var);
        hl.e3(wk7Var, 2700L);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.o5) {
            ArrayList arrayList = this.f3;
            arrayList.clear();
            arrayList.addAll(qu6.d0(this.j3).C0);
            getAdapter().f();
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.u3) {
            ArrayList arrayList = this.o3;
            arrayList.clear();
            for (int i = 0; i < getChildCount(); i++) {
                pp8 pp8Var = (pp8) getChildAt(i);
                float measuredHeight = ((pp8Var.getMeasuredHeight() + pp8Var.getTop()) + (pp8Var.getMeasuredHeight() >> 1)) / (pp8Var.getMeasuredHeight() + (getMeasuredHeight() >> 1));
                if (measuredHeight > 1.0f) {
                    measuredHeight = 2.0f - measuredHeight;
                }
                float i2 = Utilities.i(measuredHeight, 1.0f, 0.0f);
                pp8Var.a = i2;
                pp8Var.b.setTranslationX((1.0f - this.n3.getInterpolation(i2)) * (-getMeasuredWidth()) * 2.0f);
                arrayList.add(pp8Var);
            }
            Collections.sort(arrayList, this.p3);
            if ((this.i3 || this.r3) && arrayList.size() > 0 && !this.f3.isEmpty()) {
                View view = (View) b00.g(1, arrayList);
                this.q3 = view;
                C1(view, !this.i3);
                this.i3 = false;
                this.r3 = false;
            } else if (this.q3 != b00.g(1, arrayList)) {
                this.q3 = (View) b00.g(1, arrayList);
                if (this.l3) {
                    try {
                        performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                canvas.save();
                canvas.translate(((pp8) arrayList.get(i3)).getX(), ((pp8) arrayList.get(i3)).getY());
                ((pp8) arrayList.get(i3)).draw(canvas);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.j3).b(this, lq7.o5);
        D1();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.j3).n(this, lq7.o5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.h3 && !this.f3.isEmpty() && getChildCount() > 0) {
            this.h3 = false;
            hl.d3(new hk8(this, (byte) 4));
        }
        int i5 = this.t3;
        if (i5 > 0) {
            ub9 L = L(i5);
            if (L != null) {
                C1(L.a, false);
            }
            this.t3 = -1;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getSize(i2) > View.MeasureSpec.getSize(i)) {
            this.s3 = View.MeasureSpec.getSize(i);
        } else {
            this.s3 = View.MeasureSpec.getSize(i2);
        }
        super.onMeasure(i, i2);
    }

    public void setAutoPlayEnabled(boolean z) {
        if (this.v3 != z) {
            this.v3 = z;
            if (z) {
                D1();
                this.r3 = true;
                invalidate();
                return;
            }
            hl.r(this.m3);
            C1(null, true);
        }
    }

    public void setOffset(float f) {
        boolean z;
        if (Math.abs(f / getMeasuredWidth()) < 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (this.u3 != z) {
            this.u3 = z;
            invalidate();
        }
    }
}
