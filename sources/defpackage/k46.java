package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class k46 extends FrameLayout implements rle {
    public final bwa a;
    public final ie0 b;
    public boolean c;
    public int d;
    public final l46 e;

    public k46(l46 l46Var, Context context) {
        super(context);
        this.e = l46Var;
        int i = yle.c6;
        this.d = yle.v0(null, i, false);
        bwa bwaVar = new bwa(context);
        this.a = bwaVar;
        bwaVar.setTextSize(16);
        bwaVar.setEllipsizeByGradient(true);
        bwaVar.setRightPadding(nm.M(68.0f));
        ane.W(bwaVar, yle.d5, null);
        addView(bwaVar, euh.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        ie0 ie0Var = new ie0(context, false);
        this.b = ie0Var;
        ie0Var.a.a = true;
        ie0Var.setStyle(11);
        ie0Var.setAvatarsTextSize(nm.M(22.0f));
        addView(ie0Var, euh.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(yle.W(yle.v0(null, i, false), 0, 4));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        this.c = true;
        bwa bwaVar = this.a;
        bwaVar.setVisibility(8);
        super.onMeasure(i, i2);
        bwaVar.setVisibility(0);
        bwaVar.getLayoutParams().width = getMeasuredWidth();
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
            int v0 = yle.v0(null, yle.c6, false);
            if (v0 != this.d) {
                this.d = v0;
                yle.G1(getBackground(), v0, true);
                invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
