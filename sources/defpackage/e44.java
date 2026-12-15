package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class e44 extends FrameLayout implements xxb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final p54 d;

    public e44(p54 p54Var, Context context) {
        super(context);
        this.d = p54Var;
        fzb fzbVar = gzb.a;
        jo joVar = new jo(getContext(), false, false, false);
        joVar.b(0.3f, 250L, f73.h);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setTypeface(bm.o());
        int i = eyb.Bi;
        ayb aybVar = p54Var.a2;
        gzb.U(joVar, i, aybVar);
        joVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(wxb.e(p54Var.y(eyb.xi), 8.0f));
        frameLayout.addView(joVar, j3f.e(-1, -2, 17));
        addView(frameLayout, j3f.c(-1.0f, -1));
        jt8 jt8Var = new jt8(aybVar, getContext(), false);
        jt8Var.setIcon(2131624313);
        addView(jt8Var, j3f.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(bm.M(6.0f), bm.M(11.0f), bm.M(6.0f), bm.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + bm.M(44.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int y = this.d.y(eyb.xi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (y != this.a || this.b != eyb.I.o())) {
                this.b = eyb.I.o();
                this.a = y;
                eyb.F1(frameLayout.getBackground(), y, false);
                eyb.F1(frameLayout.getBackground(), wxb.b(y), true);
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
