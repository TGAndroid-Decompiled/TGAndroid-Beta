package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class rz5 extends FrameLayout implements qrb {
    public final xpa a;
    public final jc0 b;
    public boolean c;
    public int d;
    public final sz5 e;

    public rz5(sz5 sz5Var, Context context) {
        super(context);
        this.e = sz5Var;
        int i = xrb.i6;
        this.d = xrb.w0(null, i, false);
        xpa xpaVar = new xpa(context);
        this.a = xpaVar;
        xpaVar.setTextSize(16);
        xpaVar.setEllipsizeByGradient(true);
        xpaVar.setRightPadding(hl.M(68.0f));
        vsb.W(xpaVar, xrb.j5, null);
        addView(xpaVar, rwe.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        jc0 jc0Var = new jc0(context, false);
        this.b = jc0Var;
        jc0Var.a.a = true;
        jc0Var.setStyle(11);
        jc0Var.setAvatarsTextSize(hl.M(22.0f));
        addView(jc0Var, rwe.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(xrb.Y(xrb.w0(null, i, false), 0, 4));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        this.c = true;
        xpa xpaVar = this.a;
        xpaVar.setVisibility(8);
        super.onMeasure(i, i2);
        xpaVar.setVisibility(0);
        xpaVar.getLayoutParams().width = getMeasuredWidth();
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
            int w0 = xrb.w0(null, xrb.i6, false);
            if (w0 != this.d) {
                this.d = w0;
                xrb.F1(getBackground(), w0, true);
                invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
