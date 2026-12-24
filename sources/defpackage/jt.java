package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class jt extends r41 {
    public jt(LaunchActivity launchActivity, lf6 lf6Var) {
        super(launchActivity, null);
        ot otVar = new ot(getContext());
        TextView textView = new TextView(getContext());
        addView(otVar, mgf.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        n9c.X(textView, l8c.qj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, mgf.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        otVar.setImageDrawable(launchActivity.getDrawable(lf6Var.b));
        otVar.setOuterPadding(cn.M(8.0f));
        otVar.setBackgroundOuterPadding(cn.M(24.0f));
        otVar.setForeground(lf6Var.c);
        dg9.r(null, null, 2131754191, new Object[]{xo6.M0(lf6Var.d, null)}, textView);
    }
}
