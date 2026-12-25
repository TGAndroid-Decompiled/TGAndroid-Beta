package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class dg0 extends FrameLayout {
    public final cg0 a;
    public boolean b;
    public boolean c;
    public cxc d;

    public dg0(Activity activity, z6c z6cVar) {
        super(activity);
        int v0;
        cg0 cg0Var = new cg0(this, activity);
        this.a = cg0Var;
        cg0Var.setHapticFeedbackEnabled(true);
        cg0Var.setImageResource(2131232771);
        f8c.s(cg0Var, d7c.Df, z6cVar, PorterDuff.Mode.MULTIPLY);
        cg0Var.setScaleType(ImageView.ScaleType.CENTER);
        cg0Var.setContentDescription(uo6.M0(2131754916, null));
        cg0Var.setFocusable(true);
        cg0Var.setOnClickListener(new q30((byte) 1));
        addView(cg0Var, eff.e(36, 36, 17));
        int v02 = d7c.v0(null, d7c.c6, false);
        int M = cn.M(36.0f);
        int i = d7c.X5;
        if (z6cVar != null) {
            v0 = z6cVar.h(i);
        } else {
            v0 = d7c.v0(null, i, false);
        }
        k3a g0 = d7c.g0(M, v0, v02);
        b8c M2 = f8c.M(i);
        cg0Var.setBackground(g0);
        f8c.j(cg0Var, g0, M2, null, z6cVar);
        cg0Var.setOutlineProvider(new o3a(18));
        cg0Var.setElevation(cn.M(1.0f));
        cg0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(42.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(42.0f), 1073741824));
    }

    public void setOnBackspace(cxc cxcVar) {
        this.d = cxcVar;
    }
}
