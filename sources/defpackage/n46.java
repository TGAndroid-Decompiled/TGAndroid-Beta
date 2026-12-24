package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class n46 extends FrameLayout implements h0c {
    public final xxa a;
    public final sd0 b;
    public boolean c;
    public int d;
    public final o46 e;

    public n46(o46 o46Var, Context context) {
        super(context);
        this.e = o46Var;
        int i = p0c.c6;
        this.d = p0c.v0(null, i, false);
        xxa xxaVar = new xxa(context);
        this.a = xxaVar;
        xxaVar.setTextSize(16);
        xxaVar.setEllipsizeByGradient(true);
        xxaVar.setRightPadding(bm.M(68.0f));
        r1c.W(xxaVar, p0c.d5, null);
        addView(xxaVar, n6f.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        sd0 sd0Var = new sd0(context, false);
        this.b = sd0Var;
        sd0Var.a.a = true;
        sd0Var.setStyle(11);
        sd0Var.setAvatarsTextSize(bm.M(22.0f));
        addView(sd0Var, n6f.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(p0c.W(p0c.v0(null, i, false), 0, 4));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        this.c = true;
        xxa xxaVar = this.a;
        xxaVar.setVisibility(8);
        super.onMeasure(i, i2);
        xxaVar.setVisibility(0);
        xxaVar.getLayoutParams().width = getMeasuredWidth();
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
            int v0 = p0c.v0(null, p0c.c6, false);
            if (v0 != this.d) {
                this.d = v0;
                p0c.F1(getBackground(), v0, true);
                invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
