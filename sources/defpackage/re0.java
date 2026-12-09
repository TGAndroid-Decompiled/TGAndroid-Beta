package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class re0 extends FrameLayout {
    public final qe0 a;
    public boolean b;
    public boolean c;
    public glc d;

    public re0(Activity activity, iwb iwbVar) {
        super(activity);
        int x0;
        qe0 qe0Var = new qe0(this, activity);
        this.a = qe0Var;
        qe0Var.setHapticFeedbackEnabled(true);
        qe0Var.setImageResource(2131232766);
        lxb.s(qe0Var, nwb.Jf, iwbVar, PorterDuff.Mode.MULTIPLY);
        qe0Var.setScaleType(ImageView.ScaleType.CENTER);
        qe0Var.setContentDescription(kh6.M0(2131754916, null));
        qe0Var.setFocusable(true);
        qe0Var.setOnClickListener(new g20((byte) 1));
        addView(qe0Var, k1f.e(36, 36, 17));
        int x02 = nwb.x0(null, nwb.i6, false);
        int M = bm.M(36.0f);
        int i = nwb.d6;
        if (iwbVar != null) {
            x0 = iwbVar.j(i);
        } else {
            x0 = nwb.x0(null, i, false);
        }
        pg0 h0 = nwb.h0(M, x0, x02);
        hxb M2 = lxb.M(i);
        qe0Var.setBackground(h0);
        lxb.j(qe0Var, h0, M2, null, iwbVar);
        qe0Var.setOutlineProvider(new zu9(18));
        qe0Var.setElevation(bm.M(1.0f));
        qe0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), 1073741824));
    }

    public void setOnBackspace(glc glcVar) {
        this.d = glcVar;
    }
}
