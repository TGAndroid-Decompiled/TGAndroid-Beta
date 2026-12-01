package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class o06 extends FrameLayout implements xsb {
    public final era a;
    public final tc0 b;
    public boolean c;
    public int d;
    public final p06 e;

    public o06(p06 p06Var, Context context) {
        super(context);
        this.e = p06Var;
        int i = etb.i6;
        this.d = etb.w0(null, i, false);
        era eraVar = new era(context);
        this.a = eraVar;
        eraVar.setTextSize(16);
        eraVar.setEllipsizeByGradient(true);
        eraVar.setRightPadding(gl.M(68.0f));
        cub.W(eraVar, etb.j5, null);
        addView(eraVar, vxe.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        tc0 tc0Var = new tc0(context, false);
        this.b = tc0Var;
        tc0Var.a.a = true;
        tc0Var.setStyle(11);
        tc0Var.setAvatarsTextSize(gl.M(22.0f));
        addView(tc0Var, vxe.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(etb.Y(etb.w0(null, i, false), 0, 4));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        this.c = true;
        era eraVar = this.a;
        eraVar.setVisibility(8);
        super.onMeasure(i, i2);
        eraVar.setVisibility(0);
        eraVar.getLayoutParams().width = getMeasuredWidth();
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
            int w0 = etb.w0(null, etb.i6, false);
            if (w0 != this.d) {
                this.d = w0;
                etb.F1(getBackground(), w0, true);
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
