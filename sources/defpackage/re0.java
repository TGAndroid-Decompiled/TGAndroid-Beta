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
    public xkc d;

    public re0(Activity activity, ewb ewbVar) {
        super(activity);
        int x0;
        qe0 qe0Var = new qe0(this, activity);
        this.a = qe0Var;
        qe0Var.setHapticFeedbackEnabled(true);
        qe0Var.setImageResource(2131232766);
        hxb.s(qe0Var, jwb.Jf, ewbVar, PorterDuff.Mode.MULTIPLY);
        qe0Var.setScaleType(ImageView.ScaleType.CENTER);
        qe0Var.setContentDescription(jh6.M0(2131754916, null));
        qe0Var.setFocusable(true);
        qe0Var.setOnClickListener(new f20((byte) 1));
        addView(qe0Var, b1f.e(36, 36, 17));
        int x02 = jwb.x0(null, jwb.i6, false);
        int M = am.M(36.0f);
        int i = jwb.d6;
        if (ewbVar != null) {
            x0 = ewbVar.j(i);
        } else {
            x0 = jwb.x0(null, i, false);
        }
        pg0 h0 = jwb.h0(M, x0, x02);
        dxb M2 = hxb.M(i);
        qe0Var.setBackground(h0);
        hxb.j(qe0Var, h0, M2, null, ewbVar);
        qe0Var.setOutlineProvider(new qu9(18));
        qe0Var.setElevation(am.M(1.0f));
        qe0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(am.M(42.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(42.0f), 1073741824));
    }

    public void setOnBackspace(xkc xkcVar) {
        this.d = xkcVar;
    }
}
