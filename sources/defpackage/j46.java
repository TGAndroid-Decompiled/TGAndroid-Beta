package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class j46 extends FrameLayout implements tie {
    public final hua a;
    public final ie0 b;
    public boolean c;
    public int d;
    public final k46 e;

    public j46(k46 k46Var, Context context) {
        super(context);
        this.e = k46Var;
        int i = aje.c6;
        this.d = aje.v0(null, i, false);
        hua huaVar = new hua(context);
        this.a = huaVar;
        huaVar.setTextSize(16);
        huaVar.setEllipsizeByGradient(true);
        huaVar.setRightPadding(nm.M(68.0f));
        cke.W(huaVar, aje.d5, null);
        addView(huaVar, nqh.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        ie0 ie0Var = new ie0(context, false);
        this.b = ie0Var;
        ie0Var.a.a = true;
        ie0Var.setStyle(11);
        ie0Var.setAvatarsTextSize(nm.M(22.0f));
        addView(ie0Var, nqh.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(aje.W(aje.v0(null, i, false), 0, 4));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        this.c = true;
        hua huaVar = this.a;
        huaVar.setVisibility(8);
        super.onMeasure(i, i2);
        huaVar.setVisibility(0);
        huaVar.getLayoutParams().width = getMeasuredWidth();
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
            int v0 = aje.v0(null, aje.c6, false);
            if (v0 != this.d) {
                this.d = v0;
                aje.G1(getBackground(), v0, true);
                invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
