package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class k44 extends FrameLayout implements rle {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final u54 d;

    public k44(u54 u54Var, Context context) {
        super(context);
        this.d = u54Var;
        zme zmeVar = ane.a;
        vo voVar = new vo(getContext(), false, false, false);
        voVar.b(0.3f, 250L, i63.h);
        voVar.setTextSize(nm.M(14.0f));
        voVar.setTypeface(nm.o());
        int i = yle.Bi;
        ule uleVar = u54Var.d2;
        ane.U(voVar, i, uleVar);
        voVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(qle.e(u54Var.x(yle.xi), 8.0f));
        frameLayout.addView(voVar, euh.e(-1, -2, 17));
        addView(frameLayout, euh.c(-1.0f, -1));
        uu8 uu8Var = new uu8(uleVar, getContext(), false);
        uu8Var.setIcon(2131624327);
        addView(uu8Var, euh.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(nm.M(6.0f), nm.M(11.0f), nm.M(6.0f), nm.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + nm.M(44.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int x = this.d.x(yle.xi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (x != this.a || this.b != yle.I.o())) {
                this.b = yle.I.o();
                this.a = x;
                yle.G1(frameLayout.getBackground(), x, false);
                yle.G1(frameLayout.getBackground(), qle.b(x), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
