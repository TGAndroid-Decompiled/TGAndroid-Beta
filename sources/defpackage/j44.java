package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class j44 extends FrameLayout implements tie {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final t54 d;

    public j44(t54 t54Var, Context context) {
        super(context);
        this.d = t54Var;
        bke bkeVar = cke.a;
        vo voVar = new vo(getContext(), false, false, false);
        voVar.b(0.3f, 250L, h63.h);
        voVar.setTextSize(nm.M(14.0f));
        voVar.setTypeface(nm.o());
        int i = aje.Bi;
        wie wieVar = t54Var.d2;
        cke.U(voVar, i, wieVar);
        voVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(sie.e(t54Var.x(aje.xi), 8.0f));
        frameLayout.addView(voVar, nqh.e(-1, -2, 17));
        addView(frameLayout, nqh.c(-1.0f, -1));
        ct8 ct8Var = new ct8(wieVar, getContext(), false);
        ct8Var.setIcon(2131624327);
        addView(ct8Var, nqh.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(nm.M(6.0f), nm.M(11.0f), nm.M(6.0f), nm.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + nm.M(44.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int x = this.d.x(aje.xi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (x != this.a || this.b != aje.I.o())) {
                this.b = aje.I.o();
                this.a = x;
                aje.G1(frameLayout.getBackground(), x, false);
                aje.G1(frameLayout.getBackground(), sie.b(x), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
