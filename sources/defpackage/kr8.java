package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
public abstract class kr8 extends mc9 implements as7, uz7 {
    public final ArrayList f3;
    public final v86 g3;
    public boolean h3;
    public boolean i3;
    public final int j3;
    public boolean k3;
    public boolean l3;
    public final z87 m3;
    public final j63 n3;
    public final ArrayList o3;
    public final pq7 p3;
    public View q3;
    public boolean r3;
    public int s3;
    public int t3;
    public boolean u3;
    public boolean v3;

    public kr8(Context context, int i) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.f3 = arrayList;
        this.h3 = true;
        this.i3 = true;
        xp8 xp8Var = (xp8) this;
        this.m3 = new z87(xp8Var, (byte) 11);
        this.n3 = new j63(0.0f, 0.5f, 0.5f, 1.0f);
        this.o3 = new ArrayList();
        this.p3 = new pq7((byte) 8);
        this.t3 = -1;
        this.j3 = i;
        v86 v86Var = new v86();
        this.g3 = v86Var;
        setLayoutManager(v86Var);
        setAdapter(new hr8(xp8Var));
        setClipChildren(false);
        setOnScrollListener(new mu7(xp8Var, (byte) 5));
        setOnItemClickListener(new vj4(xp8Var, (byte) 23));
        hw6.d0(i).q1();
        arrayList.clear();
        arrayList.addAll(hw6.d0(i).C0);
        getAdapter().f();
        invalidate();
    }

    public final void G1(View view, boolean z) {
        boolean z2;
        if (view != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.k3 = z2;
        for (int i = 0; i < getChildCount(); i++) {
            jr8 jr8Var = (jr8) getChildAt(i);
            if (jr8Var == view) {
                jr8Var.a(true, true, z);
            } else {
                jr8Var.a(!this.k3, false, z);
            }
        }
    }

    public final void H1() {
        if (!this.v3) {
            return;
        }
        z87 z87Var = this.m3;
        ol.r(z87Var);
        ol.e3(z87Var, 2700L);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.o5) {
            ArrayList arrayList = this.f3;
            arrayList.clear();
            arrayList.addAll(hw6.d0(this.j3).C0);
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
                jr8 jr8Var = (jr8) getChildAt(i);
                float measuredHeight = ((jr8Var.getMeasuredHeight() + jr8Var.getTop()) + (jr8Var.getMeasuredHeight() >> 1)) / (jr8Var.getMeasuredHeight() + (getMeasuredHeight() >> 1));
                if (measuredHeight > 1.0f) {
                    measuredHeight = 2.0f - measuredHeight;
                }
                float i2 = Utilities.i(measuredHeight, 1.0f, 0.0f);
                jr8Var.a = i2;
                jr8Var.b.setTranslationX((1.0f - this.n3.getInterpolation(i2)) * (-getMeasuredWidth()) * 2.0f);
                arrayList.add(jr8Var);
            }
            Collections.sort(arrayList, this.p3);
            if ((this.i3 || this.r3) && arrayList.size() > 0 && !this.f3.isEmpty()) {
                View view = (View) z00.g(1, arrayList);
                this.q3 = view;
                G1(view, !this.i3);
                this.i3 = false;
                this.r3 = false;
            } else if (this.q3 != z00.g(1, arrayList)) {
                this.q3 = (View) z00.g(1, arrayList);
                if (this.l3) {
                    try {
                        performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                canvas.save();
                canvas.translate(((jr8) arrayList.get(i3)).getX(), ((jr8) arrayList.get(i3)).getY());
                ((jr8) arrayList.get(i3)).draw(canvas);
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
        es7.f(this.j3).b(this, es7.o5);
        H1();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.j3).n(this, es7.o5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.h3 && !this.f3.isEmpty() && getChildCount() > 0) {
            this.h3 = false;
            ol.d3(new rj8(this, (byte) 7));
        }
        int i5 = this.t3;
        if (i5 > 0) {
            pd9 L = L(i5);
            if (L != null) {
                G1(L.a, false);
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
                H1();
                this.r3 = true;
                invalidate();
                return;
            }
            ol.r(this.m3);
            G1(null, true);
        }
    }

    @Override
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
