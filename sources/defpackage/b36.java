package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class b36 extends FrameLayout implements bwb {
    public final kua a;
    public final rd0 b;
    public boolean c;
    public int d;
    public final c36 e;

    public b36(c36 c36Var, Context context) {
        super(context);
        this.e = c36Var;
        int i = jwb.i6;
        this.d = jwb.x0(null, i, false);
        kua kuaVar = new kua(context);
        this.a = kuaVar;
        kuaVar.setTextSize(16);
        kuaVar.setEllipsizeByGradient(true);
        kuaVar.setRightPadding(am.M(68.0f));
        hxb.W(kuaVar, jwb.j5, null);
        addView(kuaVar, b1f.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        rd0 rd0Var = new rd0(context, false);
        this.b = rd0Var;
        rd0Var.a.a = true;
        rd0Var.setStyle(11);
        rd0Var.setAvatarsTextSize(am.M(22.0f));
        addView(rd0Var, b1f.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(jwb.Y(jwb.x0(null, i, false), 0, 4));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        this.c = true;
        kua kuaVar = this.a;
        kuaVar.setVisibility(8);
        super.onMeasure(i, i2);
        kuaVar.setVisibility(0);
        kuaVar.getLayoutParams().width = getMeasuredWidth();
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
            int x0 = jwb.x0(null, jwb.i6, false);
            if (x0 != this.d) {
                this.d = x0;
                jwb.H1(getBackground(), x0, true);
                invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
