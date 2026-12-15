package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class b44 extends FrameLayout implements oxb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final m54 d;

    public b44(m54 m54Var, Context context) {
        super(context);
        this.d = m54Var;
        wyb wybVar = xyb.a;
        jo joVar = new jo(getContext(), false, false, false);
        joVar.b(0.3f, 250L, f73.h);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setTypeface(bm.o());
        int i = vxb.Bi;
        rxb rxbVar = m54Var.a2;
        xyb.U(joVar, i, rxbVar);
        joVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(nxb.e(m54Var.y(vxb.xi), 8.0f));
        frameLayout.addView(joVar, x2f.e(-1, -2, 17));
        addView(frameLayout, x2f.c(-1.0f, -1));
        ft8 ft8Var = new ft8(rxbVar, getContext(), false);
        ft8Var.setIcon(2131624313);
        addView(ft8Var, x2f.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(bm.M(6.0f), bm.M(11.0f), bm.M(6.0f), bm.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + bm.M(44.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int y = this.d.y(vxb.xi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (y != this.a || this.b != vxb.I.o())) {
                this.b = vxb.I.o();
                this.a = y;
                vxb.F1(frameLayout.getBackground(), y, false);
                vxb.F1(frameLayout.getBackground(), nxb.b(y), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
