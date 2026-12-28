package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class ts extends j31 {
    public ts(LaunchActivity launchActivity, b96 b96Var) {
        super(launchActivity, null);
        ys ysVar = new ys(getContext());
        TextView textView = new TextView(getContext());
        addView(ysVar, nqh.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        cke.X(textView, aje.qj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, nqh.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        ysVar.setImageDrawable(launchActivity.getDrawable(b96Var.b));
        ysVar.setOuterPadding(nm.M(8.0f));
        ysVar.setBackgroundOuterPadding(nm.M(24.0f));
        ysVar.setForeground(b96Var.c);
        g59.q(null, null, 2131754191, new Object[]{ki6.M0(b96Var.d, null)}, textView);
    }
}
