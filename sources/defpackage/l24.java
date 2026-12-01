package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class l24 extends FrameLayout implements ssb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final w34 d;

    public l24(w34 w34Var, Context context) {
        super(context);
        this.d = w34Var;
        wtb wtbVar = xtb.a;
        hn hnVar = new hn(getContext(), false, false, false);
        hnVar.b(0.3f, 250L, q53.h);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setTypeface(gl.o());
        int i = zsb.Ji;
        vsb vsbVar = w34Var.a2;
        xtb.U(hnVar, i, vsbVar);
        hnVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(rsb.e(w34Var.y(zsb.Fi), 8.0f));
        frameLayout.addView(hnVar, rxe.e(-1, -2, 17));
        addView(frameLayout, rxe.c(-1.0f, -1));
        bp8 bp8Var = new bp8(vsbVar, getContext(), false);
        bp8Var.setIcon(2131624312);
        addView(bp8Var, rxe.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(gl.M(6.0f), gl.M(11.0f), gl.M(6.0f), gl.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + gl.M(44.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int y = this.d.y(zsb.Fi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (y != this.a || this.b != zsb.I.o())) {
                this.b = zsb.I.o();
                this.a = y;
                zsb.F1(frameLayout.getBackground(), y, false);
                zsb.F1(frameLayout.getBackground(), rsb.b(y), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
