package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class g34 extends FrameLayout implements ptb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final r44 d;

    public g34(r44 r44Var, Context context) {
        super(context);
        this.d = r44Var;
        uub uubVar = vub.a;
        un unVar = new un(getContext(), false, false, false);
        unVar.b(0.3f, 250L, j63.h);
        unVar.setTextSize(ol.M(14.0f));
        unVar.setTypeface(ol.o());
        int i = xtb.Ji;
        stb stbVar = r44Var.a2;
        vub.U(unVar, i, stbVar);
        unVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(otb.e(r44Var.x(xtb.Fi), 8.0f));
        frameLayout.addView(unVar, tye.e(-1, -2, 17));
        addView(frameLayout, tye.c(-1.0f, -1));
        up8 up8Var = new up8(stbVar, getContext(), false);
        up8Var.setIcon(2131624312);
        addView(up8Var, tye.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(ol.M(6.0f), ol.M(11.0f), ol.M(6.0f), ol.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + ol.M(44.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int x = this.d.x(xtb.Fi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (x != this.a || this.b != xtb.I.o())) {
                this.b = xtb.I.o();
                this.a = x;
                xtb.F1(frameLayout.getBackground(), x, false);
                xtb.F1(frameLayout.getBackground(), otb.b(x), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
