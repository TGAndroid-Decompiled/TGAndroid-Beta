package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class e44 extends FrameLayout implements zxb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final p54 d;

    public e44(p54 p54Var, Context context) {
        super(context);
        this.d = p54Var;
        hzb hzbVar = izb.a;
        jo joVar = new jo(getContext(), false, false, false);
        joVar.b(0.3f, 250L, f73.h);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setTypeface(bm.o());
        int i = gyb.Bi;
        cyb cybVar = p54Var.a2;
        izb.U(joVar, i, cybVar);
        joVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(yxb.e(p54Var.y(gyb.xi), 8.0f));
        frameLayout.addView(joVar, l3f.e(-1, -2, 17));
        addView(frameLayout, l3f.c(-1.0f, -1));
        lt8 lt8Var = new lt8(cybVar, getContext(), false);
        lt8Var.setIcon(2131624313);
        addView(lt8Var, l3f.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(bm.M(6.0f), bm.M(11.0f), bm.M(6.0f), bm.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + bm.M(44.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int y = this.d.y(gyb.xi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (y != this.a || this.b != gyb.I.o())) {
                this.b = gyb.I.o();
                this.a = y;
                gyb.F1(frameLayout.getBackground(), y, false);
                gyb.F1(frameLayout.getBackground(), yxb.b(y), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
