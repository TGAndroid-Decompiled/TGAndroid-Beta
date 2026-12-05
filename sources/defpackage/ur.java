package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class ur extends p21 {
    public ur(LaunchActivity launchActivity, n66 n66Var) {
        super(launchActivity, null);
        zr zrVar = new zr(getContext());
        TextView textView = new TextView(getContext());
        addView(zrVar, j0f.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        jwb.X(textView, lvb.yj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, j0f.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        zrVar.setImageDrawable(launchActivity.getDrawable(n66Var.b));
        zrVar.setOuterPadding(pl.M(8.0f));
        zrVar.setBackgroundOuterPadding(pl.M(24.0f));
        zrVar.setForeground(n66Var.c);
        io9.q(null, null, 2131754223, new Object[]{ag6.M0(n66Var.d, null)}, textView);
    }
}
