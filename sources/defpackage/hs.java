package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class hs extends z21 {
    public hs(LaunchActivity launchActivity, y86 y86Var) {
        super(launchActivity, null);
        ms msVar = new ms(getContext());
        TextView textView = new TextView(getContext());
        addView(msVar, l3f.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        izb.X(textView, gyb.qj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, l3f.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        msVar.setImageDrawable(launchActivity.getDrawable(y86Var.b));
        msVar.setOuterPadding(bm.M(8.0f));
        msVar.setBackgroundOuterPadding(bm.M(24.0f));
        msVar.setForeground(y86Var.c);
        ss9.q(null, null, 2131754223, new Object[]{ki6.M0(y86Var.d, null)}, textView);
    }
}
