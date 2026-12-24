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
    public cqc d;

    public se0(Activity activity, k0c k0cVar) {
        super(activity);
        int v0;
        re0 re0Var = new re0(this, activity);
        this.a = re0Var;
        re0Var.setHapticFeedbackEnabled(true);
        re0Var.setImageResource(2131232770);
        r1c.s(re0Var, p0c.Df, k0cVar, PorterDuff.Mode.MULTIPLY);
        re0Var.setScaleType(ImageView.ScaleType.CENTER);
        re0Var.setContentDescription(wi6.M0(2131754916, null));
        re0Var.setFocusable(true);
        re0Var.setOnClickListener(new f20((byte) 1));
        addView(re0Var, o6f.e(36, 36, 17));
        int v02 = p0c.v0(null, p0c.c6, false);
        int M = bm.M(36.0f);
        int i = p0c.X5;
        if (k0cVar != null) {
            v0 = k0cVar.h(i);
        } else {
            v0 = p0c.v0(null, i, false);
        }
        tx9 g0 = p0c.g0(M, v0, v02);
        n1c M2 = r1c.M(i);
        re0Var.setBackground(g0);
        r1c.j(re0Var, g0, M2, null, k0cVar);
        re0Var.setOutlineProvider(new xx9(18));
        re0Var.setElevation(bm.M(1.0f));
        re0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), 1073741824));
    }

    public void setOnBackspace(cqc cqcVar) {
        this.d = cqcVar;
    }
}
