package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class e84 extends FrameLayout implements e8c {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final p94 d;

    public e84(p94 p94Var, Context context) {
        super(context);
        this.d = p94Var;
        m9c m9cVar = n9c.a;
        kp kpVar = new kp(getContext(), false, false, false);
        kpVar.b(0.3f, 250L, m93.h);
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setTypeface(cn.o());
        int i = l8c.Bi;
        h8c h8cVar = p94Var.d2;
        n9c.U(kpVar, i, h8cVar);
        kpVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(d8c.e(p94Var.y(l8c.xi), 8.0f));
        frameLayout.addView(kpVar, mgf.e(-1, -2, 17));
        addView(frameLayout, mgf.c(-1.0f, -1));
        q19 q19Var = new q19(h8cVar, getContext(), false);
        q19Var.setIcon(2131624327);
        addView(q19Var, mgf.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(cn.M(6.0f), cn.M(11.0f), cn.M(6.0f), cn.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + cn.M(44.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int y = this.d.y(l8c.xi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (y != this.a || this.b != l8c.I.o())) {
                this.b = l8c.I.o();
                this.a = y;
                l8c.G1(frameLayout.getBackground(), y, false);
                l8c.G1(frameLayout.getBackground(), d8c.b(y), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
