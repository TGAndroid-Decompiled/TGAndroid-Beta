package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class c84 extends FrameLayout implements w6c {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final n94 d;

    public c84(n94 n94Var, Context context) {
        super(context);
        this.d = n94Var;
        e8c e8cVar = f8c.a;
        kp kpVar = new kp(getContext(), false, false, false);
        kpVar.b(0.3f, 250L, k93.h);
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setTypeface(cn.o());
        int i = d7c.Bi;
        z6c z6cVar = n94Var.d2;
        f8c.U(kpVar, i, z6cVar);
        kpVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(v6c.e(n94Var.y(d7c.xi), 8.0f));
        frameLayout.addView(kpVar, eff.e(-1, -2, 17));
        addView(frameLayout, eff.c(-1.0f, -1));
        r09 r09Var = new r09(z6cVar, getContext(), false);
        r09Var.setIcon(2131624327);
        addView(r09Var, eff.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(cn.M(6.0f), cn.M(11.0f), cn.M(6.0f), cn.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + cn.M(44.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int y = this.d.y(d7c.xi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (y != this.a || this.b != d7c.I.o())) {
                this.b = d7c.I.o();
                this.a = y;
                d7c.G1(frameLayout.getBackground(), y, false);
                d7c.G1(frameLayout.getBackground(), v6c.b(y), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
