package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class jt extends p41 {
    public jt(LaunchActivity launchActivity, if6 if6Var) {
        super(launchActivity, null);
        ot otVar = new ot(getContext());
        TextView textView = new TextView(getContext());
        addView(otVar, eff.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        f8c.X(textView, d7c.qj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, eff.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        otVar.setImageDrawable(launchActivity.getDrawable(if6Var.b));
        otVar.setOuterPadding(cn.M(8.0f));
        otVar.setBackgroundOuterPadding(cn.M(24.0f));
        otVar.setForeground(if6Var.c);
        hd9.q(null, null, 2131754191, new Object[]{uo6.M0(if6Var.d, null)}, textView);
    }
}
