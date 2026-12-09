package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class p34 extends FrameLayout implements fwb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final a54 d;

    public p34(a54 a54Var, Context context) {
        super(context);
        this.d = a54Var;
        kxb kxbVar = lxb.a;
        io ioVar = new io(getContext(), false, false, false);
        ioVar.b(0.3f, 250L, t63.h);
        ioVar.setTextSize(bm.M(14.0f));
        ioVar.setTypeface(bm.o());
        int i = nwb.Hi;
        iwb iwbVar = a54Var.a2;
        lxb.U(ioVar, i, iwbVar);
        ioVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(ewb.e(a54Var.y(nwb.Di), 8.0f));
        frameLayout.addView(ioVar, k1f.e(-1, -2, 17));
        addView(frameLayout, k1f.c(-1.0f, -1));
        ps8 ps8Var = new ps8(iwbVar, getContext(), false);
        ps8Var.setIcon(2131624313);
        addView(ps8Var, k1f.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(bm.M(6.0f), bm.M(11.0f), bm.M(6.0f), bm.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + bm.M(44.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int y = this.d.y(nwb.Di);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (y != this.a || this.b != nwb.I.o())) {
                this.b = nwb.I.o();
                this.a = y;
                nwb.H1(frameLayout.getBackground(), y, false);
                nwb.H1(frameLayout.getBackground(), ewb.b(y), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
