package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class hs extends w21 {
    public hs(LaunchActivity launchActivity, k96 k96Var) {
        super(launchActivity, null);
        ms msVar = new ms(getContext());
        TextView textView = new TextView(getContext());
        addView(msVar, o6f.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        r1c.X(textView, p0c.qj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, o6f.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        msVar.setImageDrawable(launchActivity.getDrawable(k96Var.b));
        msVar.setOuterPadding(bm.M(8.0f));
        msVar.setBackgroundOuterPadding(bm.M(24.0f));
        msVar.setForeground(k96Var.c);
        nu9.r(null, null, 2131754223, new Object[]{wi6.M0(k96Var.d, null)}, textView);
    }
}
