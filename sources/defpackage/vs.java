package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class vs extends y21 {
    public vs(LaunchActivity launchActivity, u56 u56Var) {
        super(launchActivity, null);
        at atVar = new at(getContext());
        TextView textView = new TextView(getContext());
        addView(atVar, g2i.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        bwe.X(textView, ave.qj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, g2i.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        atVar.setImageDrawable(launchActivity.getDrawable(u56Var.b));
        atVar.setOuterPadding(pm.M(8.0f));
        atVar.setBackgroundOuterPadding(pm.M(24.0f));
        atVar.setForeground(u56Var.c);
        dd8.p(null, null, 2131754191, new Object[]{rf6.M0(u56Var.d, null)}, textView);
    }
}
