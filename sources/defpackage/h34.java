package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class h34 extends FrameLayout implements ptb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final s44 d;

    public h34(s44 s44Var, Context context) {
        super(context);
        this.d = s44Var;
        tub tubVar = uub.a;
        vn vnVar = new vn(getContext(), false, false, false);
        vnVar.b(0.3f, 250L, k63.h);
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setTypeface(pl.o());
        int i = wtb.Ji;
        stb stbVar = s44Var.a2;
        uub.U(vnVar, i, stbVar);
        vnVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(otb.e(s44Var.x(wtb.Fi), 8.0f));
        frameLayout.addView(vnVar, sye.e(-1, -2, 17));
        addView(frameLayout, sye.c(-1.0f, -1));
        up8 up8Var = new up8(stbVar, getContext(), false);
        up8Var.setIcon(2131624312);
        addView(up8Var, sye.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(pl.M(6.0f), pl.M(11.0f), pl.M(6.0f), pl.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + pl.M(44.0f), 1073741824));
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
                wtb.F1(frameLayout.getBackground(), otb.b(x), true);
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
