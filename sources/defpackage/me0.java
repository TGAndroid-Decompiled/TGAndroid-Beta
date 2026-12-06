package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class me0 extends FrameLayout {
    public final le0 a;
    public boolean b;
    public boolean c;
    public mkc d;

    public me0(Activity activity, nvb nvbVar) {
        super(activity);
        int x0;
        le0 le0Var = new le0(this, activity);
        this.a = le0Var;
        le0Var.setHapticFeedbackEnabled(true);
        le0Var.setImageResource(2131232763);
        qwb.s(le0Var, svb.Jf, nvbVar, PorterDuff.Mode.MULTIPLY);
        le0Var.setScaleType(ImageView.ScaleType.CENTER);
        le0Var.setContentDescription(fg6.M0(2131754916, null));
        le0Var.setFocusable(true);
        le0Var.setOnClickListener(new b20((byte) 1));
        addView(le0Var, n0f.e(36, 36, 17));
        int x02 = svb.x0(null, svb.i6, false);
        int M = ul.M(36.0f);
        int i = svb.d6;
        if (nvbVar != null) {
            x0 = nvbVar.j(i);
        } else {
            x0 = svb.x0(null, i, false);
        }
        kg0 h0 = svb.h0(M, x0, x02);
        mwb M2 = qwb.M(i);
        le0Var.setBackground(h0);
        qwb.j(le0Var, h0, M2, null, nvbVar);
        le0Var.setOutlineProvider(new du9(18));
        le0Var.setElevation(ul.M(1.0f));
        le0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(42.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(42.0f), 1073741824));
    }

    public void setOnBackspace(mkc mkcVar) {
        this.d = mkcVar;
    }
}
