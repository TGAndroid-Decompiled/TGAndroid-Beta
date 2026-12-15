package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class se0 extends FrameLayout {
    public final re0 a;
    public boolean b;
    public boolean c;
    public qmc d;

    public se0(Activity activity, rxb rxbVar) {
        super(activity);
        int v0;
        re0 re0Var = new re0(this, activity);
        this.a = re0Var;
        re0Var.setHapticFeedbackEnabled(true);
        re0Var.setImageResource(2131232766);
        xyb.s(re0Var, vxb.Df, rxbVar, PorterDuff.Mode.MULTIPLY);
        re0Var.setScaleType(ImageView.ScaleType.CENTER);
        re0Var.setContentDescription(fi6.M0(2131754916, null));
        re0Var.setFocusable(true);
        re0Var.setOnClickListener(new f20((byte) 1));
        addView(re0Var, x2f.e(36, 36, 17));
        int v02 = vxb.v0(null, vxb.c6, false);
        int M = bm.M(36.0f);
        int i = vxb.X5;
        if (rxbVar != null) {
            v0 = rxbVar.i(i);
        } else {
            v0 = vxb.v0(null, i, false);
        }
        tv9 f0 = vxb.f0(M, v0, v02);
        tyb M2 = xyb.M(i);
        re0Var.setBackground(f0);
        xyb.j(re0Var, f0, M2, null, rxbVar);
        re0Var.setOutlineProvider(new xv9(18));
        re0Var.setElevation(bm.M(1.0f));
        re0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), 1073741824));
    }

    public void setOnBackspace(qmc qmcVar) {
        this.d = qmcVar;
    }
}
