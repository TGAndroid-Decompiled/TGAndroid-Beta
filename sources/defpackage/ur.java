package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class ur extends p21 {
    public ur(LaunchActivity launchActivity, e66 e66Var) {
        super(launchActivity, null);
        zr zrVar = new zr(getContext());
        TextView textView = new TextView(getContext());
        addView(zrVar, sye.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        uub.X(textView, wtb.yj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, sye.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        zrVar.setImageDrawable(launchActivity.getDrawable(e66Var.b));
        zrVar.setOuterPadding(pl.M(8.0f));
        zrVar.setBackgroundOuterPadding(pl.M(24.0f));
        zrVar.setForeground(e66Var.c);
        ep9.q(null, null, 2131754223, new Object[]{qf6.M0(e66Var.d, null)}, textView);
    }
}
