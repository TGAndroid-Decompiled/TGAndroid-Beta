package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
public abstract class tw8 extends bi9 implements tw7, z48 {
    public final ArrayList f3;
    public final cc6 g3;
    public boolean h3;
    public boolean i3;
    public final int j3;
    public boolean k3;
    public boolean l3;
    public final ke7 m3;
    public final a73 n3;
    public final ArrayList o3;
    public final wt7 p3;
    public View q3;
    public boolean r3;
    public int s3;
    public int t3;
    public boolean u3;
    public boolean v3;

    public tw8(Context context, int i) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.f3 = arrayList;
        this.h3 = true;
        this.i3 = true;
        fv8 fv8Var = (fv8) this;
        this.m3 = new ke7(fv8Var, (byte) 10);
        this.n3 = new a73(0.0f, 0.5f, 0.5f, 1.0f);
        this.o3 = new ArrayList();
        this.p3 = new wt7((byte) 9);
        this.t3 = -1;
        this.j3 = i;
        cc6 cc6Var = new cc6();
        this.g3 = cc6Var;
        setLayoutManager(cc6Var);
        setAdapter(new qw8(fv8Var));
        setClipChildren(false);
        setOnScrollListener(new eq7(fv8Var, (byte) 7));
        setOnItemClickListener(new wk4(fv8Var, (byte) 24));
        uz6.e0(i).r1();
        arrayList.clear();
        arrayList.addAll(uz6.e0(i).C0);
        getAdapter().f();
        invalidate();
    }

    public final void H1(View view, boolean z) {
        boolean z2;
        if (view != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.k3 = z2;
        for (int i = 0; i < getChildCount(); i++) {
            sw8 sw8Var = (sw8) getChildAt(i);
            if (sw8Var == view) {
                sw8Var.a(true, true, z);
            } else {
                sw8Var.a(!this.k3, false, z);
            }
        }
    }

    public final void I1() {
        if (!this.v3) {
            return;
        }
        ke7 ke7Var = this.m3;
        bm.r(ke7Var);
        bm.h3(ke7Var, 2700L);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.t5) {
            ArrayList arrayList = this.f3;
            arrayList.clear();
            arrayList.addAll(uz6.e0(this.j3).C0);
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
                sw8 sw8Var = (sw8) getChildAt(i);
                float measuredHeight = ((sw8Var.getMeasuredHeight() + sw8Var.getTop()) + (sw8Var.getMeasuredHeight() >> 1)) / (sw8Var.getMeasuredHeight() + (getMeasuredHeight() >> 1));
                if (measuredHeight > 1.0f) {
                    measuredHeight = 2.0f - measuredHeight;
                }
                float i2 = Utilities.i(measuredHeight, 1.0f, 0.0f);
                sw8Var.a = i2;
                sw8Var.b.setTranslationX((1.0f - this.n3.getInterpolation(i2)) * (-getMeasuredWidth()) * 2.0f);
                arrayList.add(sw8Var);
            }
            Collections.sort(arrayList, this.p3);
            if ((this.i3 || this.r3) && arrayList.size() > 0 && !this.f3.isEmpty()) {
                View view = (View) o40.h(1, arrayList);
                this.q3 = view;
                H1(view, !this.i3);
                this.i3 = false;
                this.r3 = false;
            } else if (this.q3 != o40.h(1, arrayList)) {
                this.q3 = (View) o40.h(1, arrayList);
                if (this.l3) {
                    try {
                        performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                canvas.save();
                canvas.translate(((sw8) arrayList.get(i3)).getX(), ((sw8) arrayList.get(i3)).getY());
                ((sw8) arrayList.get(i3)).draw(canvas);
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
        xw7.f(this.j3).b(this, xw7.t5);
        I1();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.j3).n(this, xw7.t5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.h3 && !this.f3.isEmpty() && getChildCount() > 0) {
            this.h3 = false;
            bm.g3(new zm8(this, (byte) 15));
        }
        int i5 = this.t3;
        if (i5 > 0) {
            cj9 N = N(i5);
            if (N != null) {
                H1(N.a, false);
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
                I1();
                this.r3 = true;
                invalidate();
                return;
            }
            bm.r(this.m3);
            H1(null, true);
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
