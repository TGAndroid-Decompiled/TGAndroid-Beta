package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class p14 extends FrameLayout implements qrb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final a34 d;

    public p14(a34 a34Var, Context context) {
        super(context);
        this.d = a34Var;
        usb usbVar = vsb.a;
        in inVar = new in(getContext(), false, false, false);
        inVar.b(0.3f, 250L, v43.h);
        inVar.setTextSize(hl.M(14.0f));
        inVar.setTypeface(hl.o());
        int i = xrb.Ji;
        trb trbVar = a34Var.a2;
        vsb.U(inVar, i, trbVar);
        inVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(prb.e(a34Var.x(xrb.Fi), 8.0f));
        frameLayout.addView(inVar, rwe.e(-1, -2, 17));
        addView(frameLayout, rwe.c(-1.0f, -1));
        zn8 zn8Var = new zn8(trbVar, getContext(), false);
        zn8Var.setIcon(2131624312);
        addView(zn8Var, rwe.c(-1.0f, -1));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(hl.M(6.0f), hl.M(11.0f), hl.M(6.0f), hl.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + hl.M(44.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int x = this.d.x(xrb.Fi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (x != this.a || this.b != xrb.I.o())) {
                this.b = xrb.I.o();
                this.a = x;
                xrb.F1(frameLayout.getBackground(), x, false);
                xrb.F1(frameLayout.getBackground(), prb.b(x), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
