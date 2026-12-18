package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
public abstract class u19 extends bn9 implements r18, y98 {
    public final ArrayList j3;
    public final ug6 k3;
    public boolean l3;
    public boolean m3;
    public final int n3;
    public boolean o3;
    public boolean p3;
    public final zi7 q3;
    public final i83 r3;
    public final ArrayList s3;
    public final ku7 t3;
    public View u3;
    public boolean v3;
    public int w3;
    public int x3;
    public boolean y3;
    public boolean z3;

    public u19(Context context, int i) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.j3 = arrayList;
        this.l3 = true;
        this.m3 = true;
        g09 g09Var = (g09) this;
        this.q3 = new zi7(g09Var, (byte) 10);
        this.r3 = new i83(0.0f, 0.5f, 0.5f, 1.0f);
        this.s3 = new ArrayList();
        this.t3 = new ku7((byte) 10);
        this.x3 = -1;
        this.n3 = i;
        ug6 ug6Var = new ug6();
        this.k3 = ug6Var;
        setLayoutManager(ug6Var);
        setAdapter(new r19(g09Var));
        setClipChildren(false);
        setOnScrollListener(new xu7(g09Var, (byte) 7));
        setOnItemClickListener(new qo4(g09Var, (byte) 24));
        l47.d0(i).q1();
        arrayList.clear();
        arrayList.addAll(l47.d0(i).F0);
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
        this.o3 = z2;
        for (int i = 0; i < getChildCount(); i++) {
            t19 t19Var = (t19) getChildAt(i);
            if (t19Var == view) {
                t19Var.a(true, true, z);
            } else {
                t19Var.a(!this.o3, false, z);
            }
        }
    }

    public final void H1() {
        if (!this.z3) {
            return;
        }
        zi7 zi7Var = this.q3;
        cm.r(zi7Var);
        cm.g3(zi7Var, 2700L);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.q5) {
            ArrayList arrayList = this.j3;
            arrayList.clear();
            arrayList.addAll(l47.d0(this.n3).F0);
            getAdapter().f();
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.y3) {
            ArrayList arrayList = this.s3;
            arrayList.clear();
            for (int i = 0; i < getChildCount(); i++) {
                t19 t19Var = (t19) getChildAt(i);
                float measuredHeight = ((t19Var.getMeasuredHeight() + t19Var.getTop()) + (t19Var.getMeasuredHeight() >> 1)) / (t19Var.getMeasuredHeight() + (getMeasuredHeight() >> 1));
                if (measuredHeight > 1.0f) {
                    measuredHeight = 2.0f - measuredHeight;
                }
                float i2 = Utilities.i(measuredHeight, 1.0f, 0.0f);
                t19Var.a = i2;
                t19Var.b.setTranslationX((1.0f - this.r3.getInterpolation(i2)) * (-getMeasuredWidth()) * 2.0f);
                arrayList.add(t19Var);
            }
            Collections.sort(arrayList, this.t3);
            if ((this.m3 || this.v3) && arrayList.size() > 0 && !this.j3.isEmpty()) {
                View view = (View) y40.g(1, arrayList);
                this.u3 = view;
                G1(view, !this.m3);
                this.m3 = false;
                this.v3 = false;
            } else if (this.u3 != y40.g(1, arrayList)) {
                this.u3 = (View) y40.g(1, arrayList);
                if (this.p3) {
                    try {
                        performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                canvas.save();
                canvas.translate(((t19) arrayList.get(i3)).getX(), ((t19) arrayList.get(i3)).getY());
                ((t19) arrayList.get(i3)).draw(canvas);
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
        v18.f(this.n3).b(this, v18.q5);
        H1();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.n3).n(this, v18.q5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.l3 && !this.j3.isEmpty() && getChildCount() > 0) {
            this.l3 = false;
            cm.f3(new pr8(this, (byte) 17));
        }
        int i5 = this.x3;
        if (i5 > 0) {
            co9 N = N(i5);
            if (N != null) {
                G1(N.a, false);
            }
            this.x3 = -1;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getSize(i2) > View.MeasureSpec.getSize(i)) {
            this.w3 = View.MeasureSpec.getSize(i);
        } else {
            this.w3 = View.MeasureSpec.getSize(i2);
        }
        super.onMeasure(i, i2);
    }

    public void setAutoPlayEnabled(boolean z) {
        if (this.z3 != z) {
            this.z3 = z;
            if (z) {
                H1();
                this.v3 = true;
                invalidate();
                return;
            }
            cm.r(this.q3);
            G1(null, true);
        }
    }

    public void setOffset(float f) {
        boolean z;
        if (Math.abs(f / getMeasuredWidth()) < 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (this.y3 != z) {
            this.y3 = z;
            invalidate();
        }
    }
}
