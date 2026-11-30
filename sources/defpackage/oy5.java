package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class oy5 extends FrameLayout implements hqb {
    public final qoa a;
    public final jc0 b;
    public boolean c;
    public int d;
    public final py5 e;

    public oy5(py5 py5Var, Context context) {
        super(context);
        this.e = py5Var;
        int i = pqb.i6;
        this.d = pqb.w0(null, i, false);
        qoa qoaVar = new qoa(context);
        this.a = qoaVar;
        qoaVar.setTextSize(16);
        qoaVar.setEllipsizeByGradient(true);
        qoaVar.setRightPadding(gl.M(68.0f));
        nrb.W(qoaVar, pqb.j5, null);
        addView(qoaVar, que.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        jc0 jc0Var = new jc0(context, false);
        this.b = jc0Var;
        jc0Var.a.a = true;
        jc0Var.setStyle(11);
        jc0Var.setAvatarsTextSize(gl.M(22.0f));
        addView(jc0Var, que.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(pqb.Y(pqb.w0(null, i, false), 0, 4));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        this.c = true;
        qoa qoaVar = this.a;
        qoaVar.setVisibility(8);
        super.onMeasure(i, i2);
        qoaVar.setVisibility(0);
        qoaVar.getLayoutParams().width = getMeasuredWidth();
        this.c = false;
        this.e.g();
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = pqb.w0(null, pqb.i6, false);
            if (w0 != this.d) {
                this.d = w0;
                pqb.F1(getBackground(), w0, true);
                invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
