package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class o06 extends FrameLayout implements ssb {
    public final ara a;
    public final tc0 b;
    public boolean c;
    public int d;
    public final p06 e;

    public o06(p06 p06Var, Context context) {
        super(context);
        this.e = p06Var;
        int i = zsb.i6;
        this.d = zsb.w0(null, i, false);
        ara araVar = new ara(context);
        this.a = araVar;
        araVar.setTextSize(16);
        araVar.setEllipsizeByGradient(true);
        araVar.setRightPadding(gl.M(68.0f));
        xtb.W(araVar, zsb.j5, null);
        addView(araVar, rxe.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        tc0 tc0Var = new tc0(context, false);
        this.b = tc0Var;
        tc0Var.a.a = true;
        tc0Var.setStyle(11);
        tc0Var.setAvatarsTextSize(gl.M(22.0f));
        addView(tc0Var, rxe.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(zsb.Y(zsb.w0(null, i, false), 0, 4));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        this.c = true;
        ara araVar = this.a;
        araVar.setVisibility(8);
        super.onMeasure(i, i2);
        araVar.setVisibility(0);
        araVar.getLayoutParams().width = getMeasuredWidth();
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
            int w0 = zsb.w0(null, zsb.i6, false);
            if (w0 != this.d) {
                this.d = w0;
                zsb.F1(getBackground(), w0, true);
                invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
