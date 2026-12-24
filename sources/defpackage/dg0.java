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
    public kyc d;

    public dg0(Activity activity, h8c h8cVar) {
        super(activity);
        int v0;
        cg0 cg0Var = new cg0(this, activity);
        this.a = cg0Var;
        cg0Var.setHapticFeedbackEnabled(true);
        cg0Var.setImageResource(2131232771);
        n9c.s(cg0Var, l8c.Df, h8cVar, PorterDuff.Mode.MULTIPLY);
        cg0Var.setScaleType(ImageView.ScaleType.CENTER);
        cg0Var.setContentDescription(xo6.M0(2131754916, null));
        cg0Var.setFocusable(true);
        cg0Var.setOnClickListener(new q30((byte) 1));
        addView(cg0Var, mgf.e(36, 36, 17));
        int v02 = l8c.v0(null, l8c.c6, false);
        int M = cn.M(36.0f);
        int i = l8c.X5;
        if (h8cVar != null) {
            v0 = h8cVar.h(i);
        } else {
            v0 = l8c.v0(null, i, false);
        }
        l4a g0 = l8c.g0(M, v0, v02);
        j9c M2 = n9c.M(i);
        cg0Var.setBackground(g0);
        n9c.j(cg0Var, g0, M2, null, h8cVar);
        cg0Var.setOutlineProvider(new p4a(18));
        cg0Var.setElevation(cn.M(1.0f));
        cg0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(42.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(42.0f), 1073741824));
    }

    public void setOnBackspace(kyc kycVar) {
        this.d = kycVar;
    }
}
