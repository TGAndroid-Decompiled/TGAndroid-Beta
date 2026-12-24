package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
public abstract class h39 extends uo9 implements f38, nb8 {
    public final ArrayList i3;
    public final di6 j3;
    public boolean k3;
    public boolean l3;
    public final int m3;
    public boolean n3;
    public boolean o3;
    public final kk7 p3;
    public final m93 q3;
    public final ArrayList r3;
    public final wv7 s3;
    public View t3;
    public boolean u3;
    public int v3;
    public int w3;
    public boolean x3;
    public boolean y3;

    public h39(Context context, int i) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.i3 = arrayList;
        this.k3 = true;
        this.l3 = true;
        t19 t19Var = (t19) this;
        this.p3 = new kk7(t19Var, (byte) 10);
        this.q3 = new m93(0.0f, 0.5f, 0.5f, 1.0f);
        this.r3 = new ArrayList();
        this.s3 = new wv7((byte) 10);
        this.w3 = -1;
        this.m3 = i;
        di6 di6Var = new di6();
        this.j3 = di6Var;
        setLayoutManager(di6Var);
        setAdapter(new e39(t19Var));
        setClipChildren(false);
        setOnScrollListener(new lk7(t19Var, (byte) 8));
        setOnItemClickListener(new ep4(t19Var, (byte) 25));
        x57.e0(i).r1();
        arrayList.clear();
        arrayList.addAll(x57.e0(i).F0);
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
        this.n3 = z2;
        for (int i = 0; i < getChildCount(); i++) {
            g39 g39Var = (g39) getChildAt(i);
            if (g39Var == view) {
                g39Var.a(true, true, z);
            } else {
                g39Var.a(!this.n3, false, z);
            }
        }
    }

    public final void I1() {
        if (!this.y3) {
            return;
        }
        kk7 kk7Var = this.p3;
        cn.r(kk7Var);
        cn.h3(kk7Var, 2700L);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.u5) {
            ArrayList arrayList = this.i3;
            arrayList.clear();
            arrayList.addAll(x57.e0(this.m3).F0);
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
                g39 g39Var = (g39) getChildAt(i);
                float measuredHeight = ((g39Var.getMeasuredHeight() + g39Var.getTop()) + (g39Var.getMeasuredHeight() >> 1)) / (g39Var.getMeasuredHeight() + (getMeasuredHeight() >> 1));
                if (measuredHeight > 1.0f) {
                    measuredHeight = 2.0f - measuredHeight;
                }
                float i2 = Utilities.i(measuredHeight, 1.0f, 0.0f);
                g39Var.a = i2;
                g39Var.b.setTranslationX((1.0f - this.q3.getInterpolation(i2)) * (-getMeasuredWidth()) * 2.0f);
                arrayList.add(g39Var);
            }
            Collections.sort(arrayList, this.s3);
            if ((this.l3 || this.u3) && arrayList.size() > 0 && !this.i3.isEmpty()) {
                View view = (View) y50.g(1, arrayList);
                this.t3 = view;
                H1(view, !this.l3);
                this.l3 = false;
                this.u3 = false;
            } else if (this.t3 != y50.g(1, arrayList)) {
                this.t3 = (View) y50.g(1, arrayList);
                if (this.o3) {
                    try {
                        performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                canvas.save();
                canvas.translate(((g39) arrayList.get(i3)).getX(), ((g39) arrayList.get(i3)).getY());
                ((g39) arrayList.get(i3)).draw(canvas);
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
        j38.f(this.m3).b(this, j38.u5);
        I1();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.m3).n(this, j38.u5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.k3 && !this.i3.isEmpty() && getChildCount() > 0) {
            this.k3 = false;
            cn.g3(new aq8(this, (byte) 23));
        }
        int i5 = this.w3;
        if (i5 > 0) {
            vp9 N = N(i5);
            if (N != null) {
                H1(N.a, false);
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
                I1();
                this.u3 = true;
                invalidate();
                return;
            }
            cn.r(this.p3);
            H1(null, true);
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
        if (this.x3 != z) {
            this.x3 = z;
            invalidate();
        }
    }
}
