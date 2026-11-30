package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class m14 extends FrameLayout implements hqb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final x24 d;

    public m14(x24 x24Var, Context context) {
        super(context);
        this.d = x24Var;
        mrb mrbVar = nrb.a;
        hn hnVar = new hn(getContext(), false, false, false);
        hnVar.b(0.3f, 250L, t43.h);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setTypeface(gl.o());
        int i = pqb.Ji;
        kqb kqbVar = x24Var.a2;
        nrb.U(hnVar, i, kqbVar);
        hnVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(gqb.e(x24Var.y(pqb.Fi), 8.0f));
        frameLayout.addView(hnVar, que.e(-1, -2, 17));
        addView(frameLayout, que.c(-1.0f, -1));
        rm8 rm8Var = new rm8(kqbVar, getContext(), false);
        rm8Var.setIcon(2131624312);
        addView(rm8Var, que.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(gl.M(6.0f), gl.M(11.0f), gl.M(6.0f), gl.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + gl.M(44.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int y = this.d.y(pqb.Fi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (y != this.a || this.b != pqb.I.o())) {
                this.b = pqb.I.o();
                this.a = y;
                pqb.F1(frameLayout.getBackground(), y, false);
                pqb.F1(frameLayout.getBackground(), gqb.b(y), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
