package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class d36 extends FrameLayout implements fwb {
    public final qua a;
    public final rd0 b;
    public boolean c;
    public int d;
    public final e36 e;

    public d36(e36 e36Var, Context context) {
        super(context);
        this.e = e36Var;
        int i = nwb.i6;
        this.d = nwb.x0(null, i, false);
        qua quaVar = new qua(context);
        this.a = quaVar;
        quaVar.setTextSize(16);
        quaVar.setEllipsizeByGradient(true);
        quaVar.setRightPadding(bm.M(68.0f));
        lxb.W(quaVar, nwb.j5, null);
        addView(quaVar, k1f.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        rd0 rd0Var = new rd0(context, false);
        this.b = rd0Var;
        rd0Var.a.a = true;
        rd0Var.setStyle(11);
        rd0Var.setAvatarsTextSize(bm.M(22.0f));
        addView(rd0Var, k1f.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(nwb.Y(nwb.x0(null, i, false), 0, 4));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        this.c = true;
        qua quaVar = this.a;
        quaVar.setVisibility(8);
        super.onMeasure(i, i2);
        quaVar.setVisibility(0);
        quaVar.getLayoutParams().width = getMeasuredWidth();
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
            int x0 = nwb.x0(null, nwb.i6, false);
            if (x0 != this.d) {
                this.d = x0;
                nwb.H1(getBackground(), x0, true);
                invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
