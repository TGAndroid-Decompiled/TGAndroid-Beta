package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class n34 extends FrameLayout implements bwb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final y44 d;

    public n34(y44 y44Var, Context context) {
        super(context);
        this.d = y44Var;
        gxb gxbVar = hxb.a;
        io ioVar = new io(getContext(), false, false, false);
        ioVar.b(0.3f, 250L, r63.h);
        ioVar.setTextSize(am.M(14.0f));
        ioVar.setTypeface(am.o());
        int i = jwb.Hi;
        ewb ewbVar = y44Var.a2;
        hxb.U(ioVar, i, ewbVar);
        ioVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(awb.e(y44Var.y(jwb.Di), 8.0f));
        frameLayout.addView(ioVar, b1f.e(-1, -2, 17));
        addView(frameLayout, b1f.c(-1.0f, -1));
        fs8 fs8Var = new fs8(ewbVar, getContext(), false);
        fs8Var.setIcon(2131624313);
        addView(fs8Var, b1f.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(am.M(6.0f), am.M(11.0f), am.M(6.0f), am.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + am.M(44.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int y = this.d.y(jwb.Di);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (y != this.a || this.b != jwb.I.o())) {
                this.b = jwb.I.o();
                this.a = y;
                jwb.H1(frameLayout.getBackground(), y, false);
                jwb.H1(frameLayout.getBackground(), awb.b(y), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
