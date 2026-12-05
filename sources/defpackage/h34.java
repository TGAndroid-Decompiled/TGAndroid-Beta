package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class h34 extends FrameLayout implements evb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final s44 d;

    public h34(s44 s44Var, Context context) {
        super(context);
        this.d = s44Var;
        iwb iwbVar = jwb.a;
        vn vnVar = new vn(getContext(), false, false, false);
        vnVar.b(0.3f, 250L, j63.h);
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setTypeface(pl.o());
        int i = lvb.Ji;
        hvb hvbVar = s44Var.a2;
        jwb.U(vnVar, i, hvbVar);
        vnVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(dvb.e(s44Var.x(lvb.Fi), 8.0f));
        frameLayout.addView(vnVar, j0f.e(-1, -2, 17));
        addView(frameLayout, j0f.c(-1.0f, -1));
        dr8 dr8Var = new dr8(hvbVar, getContext(), false);
        dr8Var.setIcon(2131624312);
        addView(dr8Var, j0f.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(pl.M(6.0f), pl.M(11.0f), pl.M(6.0f), pl.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + pl.M(44.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int x = this.d.x(lvb.Fi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (x != this.a || this.b != lvb.I.o())) {
                this.b = lvb.I.o();
                this.a = x;
                lvb.F1(frameLayout.getBackground(), x, false);
                lvb.F1(frameLayout.getBackground(), dvb.b(x), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
