package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class jz5 extends FrameLayout implements tqb {
    public final yoa a;
    public final jd0 b;
    public boolean c;
    public int d;
    public final kz5 e;

    public jz5(kz5 kz5Var, Context context) {
        super(context);
        this.e = kz5Var;
        int i = brb.i6;
        this.d = brb.w0(null, i, false);
        yoa yoaVar = new yoa(context);
        this.a = yoaVar;
        yoaVar.setTextSize(16);
        yoaVar.setEllipsizeByGradient(true);
        yoaVar.setRightPadding(hm.L(68.0f));
        asb.W(yoaVar, brb.j5, null);
        addView(yoaVar, dve.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        jd0 jd0Var = new jd0(context, false);
        this.b = jd0Var;
        jd0Var.a.a = true;
        jd0Var.setStyle(11);
        jd0Var.setAvatarsTextSize(hm.L(22.0f));
        addView(jd0Var, dve.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(brb.Y(brb.w0(null, i, false), 0, 4));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        this.c = true;
        yoa yoaVar = this.a;
        yoaVar.setVisibility(8);
        super.onMeasure(i, i2);
        yoaVar.setVisibility(0);
        yoaVar.getLayoutParams().width = getMeasuredWidth();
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
            int w0 = brb.w0(null, brb.i6, false);
            if (w0 != this.d) {
                this.d = w0;
                brb.F1(getBackground(), w0, true);
                invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
