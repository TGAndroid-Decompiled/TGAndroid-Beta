package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class tr extends o21 {
    public tr(LaunchActivity launchActivity, c66 c66Var) {
        super(launchActivity, null);
        yr yrVar = new yr(getContext());
        TextView textView = new TextView(getContext());
        addView(yrVar, sye.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        uub.X(textView, wtb.yj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, sye.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        yrVar.setImageDrawable(launchActivity.getDrawable(c66Var.b));
        yrVar.setOuterPadding(ol.M(8.0f));
        yrVar.setBackgroundOuterPadding(ol.M(24.0f));
        yrVar.setForeground(c66Var.c);
        cn9.r(null, null, 2131754223, new Object[]{of6.M0(c66Var.d, null)}, textView);
    }
}
