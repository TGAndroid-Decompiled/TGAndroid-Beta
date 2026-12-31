package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
public abstract class kr8 extends rb9 implements ss7, z08 {
    public final ArrayList i3;
    public final l86 j3;
    public boolean k3;
    public boolean l3;
    public final int m3;
    public boolean n3;
    public boolean o3;
    public final js6 p3;
    public final t43 q3;
    public final ArrayList r3;
    public final eh7 s3;
    public View t3;
    public boolean u3;
    public int v3;
    public int w3;
    public boolean x3;
    public boolean y3;

    public kr8(Context context, int i) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.i3 = arrayList;
        this.k3 = true;
        this.l3 = true;
        aq8 aq8Var = (aq8) this;
        this.p3 = new js6(aq8Var, (byte) 14);
        this.q3 = new t43(0.0f, 0.5f, 0.5f, 1.0f);
        this.r3 = new ArrayList();
        this.s3 = new eh7((byte) 14);
        this.w3 = -1;
        this.m3 = i;
        l86 l86Var = new l86();
        this.j3 = l86Var;
        setLayoutManager(l86Var);
        setAdapter(new hr8(aq8Var));
        setClipChildren(false);
        setOnScrollListener(new q87(aq8Var, (byte) 10));
        setOnItemClickListener(new si4(aq8Var, (byte) 25));
        cw6.e0(i).r1();
        arrayList.clear();
        arrayList.addAll(cw6.e0(i).F0);
        getAdapter().f();
        invalidate();
    }

    public final void I1(View view, boolean z) {
        boolean z2;
        if (view != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.n3 = z2;
        for (int i = 0; i < getChildCount(); i++) {
            jr8 jr8Var = (jr8) getChildAt(i);
            if (jr8Var == view) {
                jr8Var.a(true, true, z);
            } else {
                jr8Var.a(!this.n3, false, z);
            }
        }
    }

    public final void J1() {
        if (!this.y3) {
            return;
        }
        js6 js6Var = this.p3;
        pm.r(js6Var);
        pm.i3(js6Var, 2700L);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.u5) {
            ArrayList arrayList = this.i3;
            arrayList.clear();
            arrayList.addAll(cw6.e0(this.m3).F0);
            getAdapter().f();
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.x3) {
            ArrayList arrayList = this.r3;
            arrayList.clear();
            for (int i = 0; i < getChildCount(); i++) {
                jr8 jr8Var = (jr8) getChildAt(i);
                float measuredHeight = ((jr8Var.getMeasuredHeight() + jr8Var.getTop()) + (jr8Var.getMeasuredHeight() >> 1)) / (jr8Var.getMeasuredHeight() + (getMeasuredHeight() >> 1));
                if (measuredHeight > 1.0f) {
                    measuredHeight = 2.0f - measuredHeight;
                }
                float i2 = Utilities.i(measuredHeight, 1.0f, 0.0f);
                jr8Var.a = i2;
                jr8Var.b.setTranslationX((1.0f - this.q3.getInterpolation(i2)) * (-getMeasuredWidth()) * 2.0f);
                arrayList.add(jr8Var);
            }
            Collections.sort(arrayList, this.s3);
            if ((this.l3 || this.u3) && arrayList.size() > 0 && !this.i3.isEmpty()) {
                View view = (View) c50.g(1, arrayList);
                this.t3 = view;
                I1(view, !this.l3);
                this.l3 = false;
                this.u3 = false;
            } else if (this.t3 != c50.g(1, arrayList)) {
                this.t3 = (View) c50.g(1, arrayList);
                if (this.o3) {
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
        ws7.f(this.m3).b(this, ws7.u5);
        J1();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.m3).n(this, ws7.u5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.k3 && !this.i3.isEmpty() && getChildCount() > 0) {
            this.k3 = false;
            pm.h3(new ke8(this, (byte) 24));
        }
        int i5 = this.w3;
        if (i5 > 0) {
            rc9 N = N(i5);
            if (N != null) {
                I1(N.a, false);
            }
            this.w3 = -1;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getSize(i2) > View.MeasureSpec.getSize(i)) {
            this.v3 = View.MeasureSpec.getSize(i);
        } else {
            this.v3 = View.MeasureSpec.getSize(i2);
        }
        super.onMeasure(i, i2);
    }

    public void setAutoPlayEnabled(boolean z) {
        if (this.y3 != z) {
            this.y3 = z;
            if (z) {
                J1();
                this.u3 = true;
                invalidate();
                return;
            }
            pm.r(this.p3);
            I1(null, true);
        }
    }

    public void setOffset(float f) {
        boolean z;
        if (Math.abs(f / getMeasuredWidth()) < 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (this.x3 != z) {
            this.x3 = z;
            invalidate();
        }
    }
}
