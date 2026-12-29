package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class ts extends k31 {
    public ts(LaunchActivity launchActivity, f96 f96Var) {
        super(launchActivity, null);
        ys ysVar = new ys(getContext());
        TextView textView = new TextView(getContext());
        addView(ysVar, euh.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        ane.X(textView, yle.qj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, euh.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        ysVar.setImageDrawable(launchActivity.getDrawable(f96Var.b));
        ysVar.setOuterPadding(nm.M(8.0f));
        ysVar.setBackgroundOuterPadding(nm.M(24.0f));
        ysVar.setForeground(f96Var.c);
        y69.q(null, null, 2131754191, new Object[]{fj6.M0(f96Var.d, null)}, textView);
    }
}
