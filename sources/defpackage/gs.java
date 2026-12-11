package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class gs extends z21 {
    public gs(LaunchActivity launchActivity, x76 x76Var) {
        super(launchActivity, null);
        ls lsVar = new ls(getContext());
        TextView textView = new TextView(getContext());
        addView(lsVar, b1f.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        hxb.X(textView, jwb.wj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, b1f.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        lsVar.setImageDrawable(launchActivity.getDrawable(x76Var.b));
        lsVar.setOuterPadding(am.M(8.0f));
        lsVar.setBackgroundOuterPadding(am.M(24.0f));
        lsVar.setForeground(x76Var.c);
        gp9.r(null, null, 2131754223, new Object[]{jh6.M0(x76Var.d, null)}, textView);
    }
}
