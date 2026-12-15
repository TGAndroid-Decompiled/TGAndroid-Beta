package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class hs extends z21 {
    public hs(LaunchActivity launchActivity, w86 w86Var) {
        super(launchActivity, null);
        ms msVar = new ms(getContext());
        TextView textView = new TextView(getContext());
        addView(msVar, j3f.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        gzb.X(textView, eyb.qj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, j3f.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        msVar.setImageDrawable(launchActivity.getDrawable(w86Var.b));
        msVar.setOuterPadding(bm.M(8.0f));
        msVar.setBackgroundOuterPadding(bm.M(24.0f));
        msVar.setForeground(w86Var.c);
        qs9.q(null, null, 2131754223, new Object[]{ii6.M0(w86Var.d, null)}, textView);
    }
}
