package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class a46 extends FrameLayout implements xxb {
    public final wva a;
    public final sd0 b;
    public boolean c;
    public int d;
    public final b46 e;

    public a46(b46 b46Var, Context context) {
        super(context);
        this.e = b46Var;
        int i = eyb.c6;
        this.d = eyb.v0(null, i, false);
        wva wvaVar = new wva(context);
        this.a = wvaVar;
        wvaVar.setTextSize(16);
        wvaVar.setEllipsizeByGradient(true);
        wvaVar.setRightPadding(bm.M(68.0f));
        gzb.W(wvaVar, eyb.d5, null);
        addView(wvaVar, j3f.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        sd0 sd0Var = new sd0(context, false);
        this.b = sd0Var;
        sd0Var.a.a = true;
        sd0Var.setStyle(11);
        sd0Var.setAvatarsTextSize(bm.M(22.0f));
        addView(sd0Var, j3f.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(eyb.V(eyb.v0(null, i, false), 0, 4));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        this.c = true;
        wva wvaVar = this.a;
        wvaVar.setVisibility(8);
        super.onMeasure(i, i2);
        wvaVar.setVisibility(0);
        wvaVar.getLayoutParams().width = getMeasuredWidth();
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
            int v0 = eyb.v0(null, eyb.c6, false);
            if (v0 != this.d) {
                this.d = v0;
                eyb.F1(getBackground(), v0, true);
                invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
