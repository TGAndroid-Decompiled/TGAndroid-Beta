package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class ga6 extends FrameLayout implements hrd {
    public final i5b a;
    public final bf0 b;
    public boolean c;
    public int d;
    public final ha6 e;

    public ga6(ha6 ha6Var, Context context) {
        super(context);
        this.e = ha6Var;
        int i = ord.c6;
        this.d = ord.v0(null, i, false);
        i5b i5bVar = new i5b(context);
        this.a = i5bVar;
        i5bVar.setTextSize(16);
        i5bVar.setEllipsizeByGradient(true);
        i5bVar.setRightPadding(an.M(68.0f));
        qsd.W(i5bVar, ord.d5, null);
        addView(i5bVar, tzg.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        bf0 bf0Var = new bf0(context, false);
        this.b = bf0Var;
        bf0Var.a.a = true;
        bf0Var.setStyle(11);
        bf0Var.setAvatarsTextSize(an.M(22.0f));
        addView(bf0Var, tzg.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(ord.W(ord.v0(null, i, false), 0, 4));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        this.c = true;
        i5b i5bVar = this.a;
        i5bVar.setVisibility(8);
        super.onMeasure(i, i2);
        i5bVar.setVisibility(0);
        i5bVar.getLayoutParams().width = getMeasuredWidth();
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
            int v0 = ord.v0(null, ord.c6, false);
            if (v0 != this.d) {
                this.d = v0;
                ord.G1(getBackground(), v0, true);
                invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
