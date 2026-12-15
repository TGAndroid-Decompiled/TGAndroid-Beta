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
    public xmc d;

    public se0(Activity activity, yxb yxbVar) {
        super(activity);
        int v0;
        re0 re0Var = new re0(this, activity);
        this.a = re0Var;
        re0Var.setHapticFeedbackEnabled(true);
        re0Var.setImageResource(2131232766);
        ezb.s(re0Var, cyb.Df, yxbVar, PorterDuff.Mode.MULTIPLY);
        re0Var.setScaleType(ImageView.ScaleType.CENTER);
        re0Var.setContentDescription(hi6.M0(2131754916, null));
        re0Var.setFocusable(true);
        re0Var.setOnClickListener(new f20((byte) 1));
        addView(re0Var, h3f.e(36, 36, 17));
        int v02 = cyb.v0(null, cyb.c6, false);
        int M = bm.M(36.0f);
        int i = cyb.X5;
        if (yxbVar != null) {
            v0 = yxbVar.i(i);
        } else {
            v0 = cyb.v0(null, i, false);
        }
        wv9 f0 = cyb.f0(M, v0, v02);
        azb M2 = ezb.M(i);
        re0Var.setBackground(f0);
        ezb.j(re0Var, f0, M2, null, yxbVar);
        re0Var.setOutlineProvider(new aw9(18));
        re0Var.setElevation(bm.M(1.0f));
        re0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), 1073741824));
    }

    public void setOnBackspace(xmc xmcVar) {
        this.d = xmcVar;
    }
}
