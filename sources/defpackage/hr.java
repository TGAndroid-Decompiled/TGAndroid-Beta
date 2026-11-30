package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class hr extends r11 {
    public hr(LaunchActivity launchActivity, i36 i36Var) {
        super(launchActivity, null);
        mr mrVar = new mr(getContext());
        TextView textView = new TextView(getContext());
        addView(mrVar, que.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        nrb.X(textView, pqb.yj, null);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, que.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        mrVar.setImageDrawable(launchActivity.getDrawable(i36Var.b));
        mrVar.setOuterPadding(gl.M(8.0f));
        mrVar.setBackgroundOuterPadding(gl.M(24.0f));
        mrVar.setForeground(i36Var.c);
        ck9.r(null, null, 2131754223, new Object[]{sc6.M0(i36Var.d, null)}, textView);
    }
}
