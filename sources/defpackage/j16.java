package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class j16 extends FrameLayout implements ptb {
    public final ura a;
    public final gd0 b;
    public boolean c;
    public int d;
    public final k16 e;

    public j16(k16 k16Var, Context context) {
        super(context);
        this.e = k16Var;
        int i = xtb.i6;
        this.d = xtb.w0(null, i, false);
        ura uraVar = new ura(context);
        this.a = uraVar;
        uraVar.setTextSize(16);
        uraVar.setEllipsizeByGradient(true);
        uraVar.setRightPadding(ol.M(68.0f));
        vub.W(uraVar, xtb.j5, null);
        addView(uraVar, tye.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        gd0 gd0Var = new gd0(context, false);
        this.b = gd0Var;
        gd0Var.a.a = true;
        gd0Var.setStyle(11);
        gd0Var.setAvatarsTextSize(ol.M(22.0f));
        addView(gd0Var, tye.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(xtb.Y(xtb.w0(null, i, false), 0, 4));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        this.c = true;
        ura uraVar = this.a;
        uraVar.setVisibility(8);
        super.onMeasure(i, i2);
        uraVar.setVisibility(0);
        uraVar.getLayoutParams().width = getMeasuredWidth();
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
            int w0 = xtb.w0(null, xtb.i6, false);
            if (w0 != this.d) {
                this.d = w0;
                xtb.F1(getBackground(), w0, true);
                invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
