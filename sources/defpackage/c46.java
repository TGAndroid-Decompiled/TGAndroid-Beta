package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class c46 extends FrameLayout implements zxb {
    public final yva a;
    public final sd0 b;
    public boolean c;
    public int d;
    public final d46 e;

    public c46(d46 d46Var, Context context) {
        super(context);
        this.e = d46Var;
        int i = gyb.c6;
        this.d = gyb.v0(null, i, false);
        yva yvaVar = new yva(context);
        this.a = yvaVar;
        yvaVar.setTextSize(16);
        yvaVar.setEllipsizeByGradient(true);
        yvaVar.setRightPadding(bm.M(68.0f));
        izb.W(yvaVar, gyb.d5, null);
        addView(yvaVar, l3f.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        sd0 sd0Var = new sd0(context, false);
        this.b = sd0Var;
        sd0Var.a.a = true;
        sd0Var.setStyle(11);
        sd0Var.setAvatarsTextSize(bm.M(22.0f));
        addView(sd0Var, l3f.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(gyb.V(gyb.v0(null, i, false), 0, 4));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        this.c = true;
        yva yvaVar = this.a;
        yvaVar.setVisibility(8);
        super.onMeasure(i, i2);
        yvaVar.setVisibility(0);
        yvaVar.getLayoutParams().width = getMeasuredWidth();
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
            int v0 = gyb.v0(null, gyb.c6, false);
            if (v0 != this.d) {
                this.d = v0;
                gyb.F1(getBackground(), v0, true);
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
