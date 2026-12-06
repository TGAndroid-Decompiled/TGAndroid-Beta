package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class l34 extends FrameLayout implements kvb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final w44 d;

    public l34(w44 w44Var, Context context) {
        super(context);
        this.d = w44Var;
        pwb pwbVar = qwb.a;
        ao aoVar = new ao(getContext(), false, false, false);
        aoVar.b(0.3f, 250L, n63.h);
        aoVar.setTextSize(ul.M(14.0f));
        aoVar.setTypeface(ul.o());
        int i = svb.Hi;
        nvb nvbVar = w44Var.a2;
        qwb.U(aoVar, i, nvbVar);
        aoVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(jvb.e(w44Var.y(svb.Di), 8.0f));
        frameLayout.addView(aoVar, n0f.e(-1, -2, 17));
        addView(frameLayout, n0f.c(-1.0f, -1));
        kr8 kr8Var = new kr8(nvbVar, getContext(), false);
        kr8Var.setIcon(2131624313);
        addView(kr8Var, n0f.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(ul.M(6.0f), ul.M(11.0f), ul.M(6.0f), ul.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + ul.M(44.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int y = this.d.y(svb.Di);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (y != this.a || this.b != svb.I.o())) {
                this.b = svb.I.o();
                this.a = y;
                svb.H1(frameLayout.getBackground(), y, false);
                svb.H1(frameLayout.getBackground(), jvb.b(y), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
