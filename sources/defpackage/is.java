package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class is extends r31 {
    public is(LaunchActivity launchActivity, ce6 ce6Var) {
        super(launchActivity, null);
        ns nsVar = new ns(getContext());
        TextView textView = new TextView(getContext());
        addView(nsVar, zdf.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        m7c.X(textView, j6c.qj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, zdf.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        nsVar.setImageDrawable(launchActivity.getDrawable(ce6Var.b));
        nsVar.setOuterPadding(cm.M(8.0f));
        nsVar.setBackgroundOuterPadding(cm.M(24.0f));
        nsVar.setForeground(ce6Var.c);
        le9.r(null, null, 2131754223, new Object[]{on6.M0(ce6Var.d, null)}, textView);
    }
}
