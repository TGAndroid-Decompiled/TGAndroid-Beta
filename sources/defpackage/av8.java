package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
public abstract class av8 extends eg9 implements ov7, i38 {
    public final ArrayList g3;
    public final ob6 h3;
    public boolean i3;
    public boolean j3;
    public final int k3;
    public boolean l3;
    public boolean m3;
    public final hd7 n3;
    public final f73 o3;
    public final ArrayList p3;
    public final os7 q3;
    public View r3;
    public boolean s3;
    public int t3;
    public int u3;
    public boolean v3;
    public boolean w3;

    public av8(Context context, int i) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.g3 = arrayList;
        this.i3 = true;
        this.j3 = true;
        mt8 mt8Var = (mt8) this;
        this.n3 = new hd7(mt8Var, (byte) 10);
        this.o3 = new f73(0.0f, 0.5f, 0.5f, 1.0f);
        this.p3 = new ArrayList();
        this.q3 = new os7((byte) 9);
        this.u3 = -1;
        this.k3 = i;
        ob6 ob6Var = new ob6();
        this.h3 = ob6Var;
        setLayoutManager(ob6Var);
        setAdapter(new xu8(mt8Var));
        setClipChildren(false);
        setOnScrollListener(new ap7(mt8Var, (byte) 7));
        setOnItemClickListener(new al4(mt8Var, (byte) 24));
        qy6.d0(i).q1();
        arrayList.clear();
        arrayList.addAll(qy6.d0(i).C0);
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
        this.l3 = z2;
        for (int i = 0; i < getChildCount(); i++) {
            zu8 zu8Var = (zu8) getChildAt(i);
            if (zu8Var == view) {
                zu8Var.a(true, true, z);
            } else {
                zu8Var.a(!this.l3, false, z);
            }
        }
    }

    public final void H1() {
        if (!this.w3) {
            return;
        }
        hd7 hd7Var = this.n3;
        bm.r(hd7Var);
        bm.g3(hd7Var, 2700L);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.q5) {
            ArrayList arrayList = this.g3;
            arrayList.clear();
            arrayList.addAll(qy6.d0(this.k3).C0);
            getAdapter().f();
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.v3) {
            ArrayList arrayList = this.p3;
            arrayList.clear();
            for (int i = 0; i < getChildCount(); i++) {
                zu8 zu8Var = (zu8) getChildAt(i);
                float measuredHeight = ((zu8Var.getMeasuredHeight() + zu8Var.getTop()) + (zu8Var.getMeasuredHeight() >> 1)) / (zu8Var.getMeasuredHeight() + (getMeasuredHeight() >> 1));
                if (measuredHeight > 1.0f) {
                    measuredHeight = 2.0f - measuredHeight;
                }
                float i2 = Utilities.i(measuredHeight, 1.0f, 0.0f);
                zu8Var.a = i2;
                zu8Var.b.setTranslationX((1.0f - this.o3.getInterpolation(i2)) * (-getMeasuredWidth()) * 2.0f);
                arrayList.add(zu8Var);
            }
            Collections.sort(arrayList, this.q3);
            if ((this.j3 || this.s3) && arrayList.size() > 0 && !this.g3.isEmpty()) {
                View view = (View) o40.h(1, arrayList);
                this.r3 = view;
                G1(view, !this.j3);
                this.j3 = false;
                this.s3 = false;
            } else if (this.r3 != o40.h(1, arrayList)) {
                this.r3 = (View) o40.h(1, arrayList);
                if (this.m3) {
                    try {
                        performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                canvas.save();
                canvas.translate(((zu8) arrayList.get(i3)).getX(), ((zu8) arrayList.get(i3)).getY());
                ((zu8) arrayList.get(i3)).draw(canvas);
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
        sv7.f(this.k3).b(this, sv7.q5);
        H1();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.k3).n(this, sv7.q5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i3 && !this.g3.isEmpty() && getChildCount() > 0) {
            this.i3 = false;
            bm.f3(new hl8(this, (byte) 16));
        }
        int i5 = this.u3;
        if (i5 > 0) {
            fh9 M = M(i5);
            if (M != null) {
                G1(M.a, false);
            }
            this.u3 = -1;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getSize(i2) > View.MeasureSpec.getSize(i)) {
            this.t3 = View.MeasureSpec.getSize(i);
        } else {
            this.t3 = View.MeasureSpec.getSize(i2);
        }
        super.onMeasure(i, i2);
    }

    public void setAutoPlayEnabled(boolean z) {
        if (this.w3 != z) {
            this.w3 = z;
            if (z) {
                H1();
                this.s3 = true;
                invalidate();
                return;
            }
            bm.r(this.n3);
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
        if (this.v3 != z) {
            this.v3 = z;
            invalidate();
        }
    }
}
