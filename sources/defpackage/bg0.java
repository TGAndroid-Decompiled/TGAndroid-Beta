package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class bg0 extends FrameLayout {
    public final ag0 a;
    public boolean b;
    public boolean c;
    public qhe d;

    public bg0(Activity activity, krd krdVar) {
        super(activity);
        int v0;
        ag0 ag0Var = new ag0(this, activity);
        this.a = ag0Var;
        ag0Var.setHapticFeedbackEnabled(true);
        ag0Var.setImageResource(2131232771);
        qsd.s(ag0Var, ord.Df, krdVar, PorterDuff.Mode.MULTIPLY);
        ag0Var.setScaleType(ImageView.ScaleType.CENTER);
        ag0Var.setContentDescription(qo6.M0(2131754916, null));
        ag0Var.setFocusable(true);
        ag0Var.setOnClickListener(new o30((byte) 1));
        addView(ag0Var, tzg.e(36, 36, 17));
        int v02 = ord.v0(null, ord.c6, false);
        int M = an.M(36.0f);
        int i = ord.X5;
        if (krdVar != null) {
            v0 = krdVar.h(i);
        } else {
            v0 = ord.v0(null, i, false);
        }
        e4a g0 = ord.g0(M, v0, v02);
        msd M2 = qsd.M(i);
        ag0Var.setBackground(g0);
        qsd.j(ag0Var, g0, M2, null, krdVar);
        ag0Var.setOutlineProvider(new i4a(18));
        ag0Var.setElevation(an.M(1.0f));
        ag0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(42.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(42.0f), 1073741824));
    }

    public void setOnBackspace(qhe qheVar) {
        this.d = qheVar;
    }
}
