package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class g34 extends FrameLayout implements otb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final r44 d;

    public g34(r44 r44Var, Context context) {
        super(context);
        this.d = r44Var;
        tub tubVar = uub.a;
        un unVar = new un(getContext(), false, false, false);
        unVar.b(0.3f, 250L, j63.h);
        unVar.setTextSize(ol.M(14.0f));
        unVar.setTypeface(ol.o());
        int i = wtb.Ji;
        rtb rtbVar = r44Var.a2;
        uub.U(unVar, i, rtbVar);
        unVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(ntb.e(r44Var.x(wtb.Fi), 8.0f));
        frameLayout.addView(unVar, sye.e(-1, -2, 17));
        addView(frameLayout, sye.c(-1.0f, -1));
        tp8 tp8Var = new tp8(rtbVar, getContext(), false);
        tp8Var.setIcon(2131624312);
        addView(tp8Var, sye.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(ol.M(6.0f), ol.M(11.0f), ol.M(6.0f), ol.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + ol.M(44.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int x = this.d.x(wtb.Fi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (x != this.a || this.b != wtb.I.o())) {
                this.b = wtb.I.o();
                this.a = x;
                wtb.F1(frameLayout.getBackground(), x, false);
                wtb.F1(frameLayout.getBackground(), ntb.b(x), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
