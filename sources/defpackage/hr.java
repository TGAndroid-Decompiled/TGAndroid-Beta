package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class hr extends r11 {
    public hr(LaunchActivity launchActivity, l46 l46Var) {
        super(launchActivity, null);
        mr mrVar = new mr(getContext());
        TextView textView = new TextView(getContext());
        addView(mrVar, rwe.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
        vsb.X(textView, xrb.yj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, rwe.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        mrVar.setImageDrawable(launchActivity.getDrawable(l46Var.b));
        mrVar.setOuterPadding(hl.M(8.0f));
        mrVar.setBackgroundOuterPadding(hl.M(24.0f));
        mrVar.setForeground(l46Var.c);
        jl9.q(null, null, 2131754223, new Object[]{xd6.M0(l46Var.d, null)}, textView);
    }
}
