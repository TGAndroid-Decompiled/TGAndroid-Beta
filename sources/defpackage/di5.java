package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class di5 extends t30 {
    public final LaunchActivity H;
    public final rk5 I;

    public di5(rk5 rk5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.I = rk5Var;
        this.H = launchActivity2;
    }

    @Override
    public final TextView a() {
        TextView textView = new TextView(this.H);
        nk4.w(textView, j6c.Qg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new tj3(this, textView, (byte) 26));
        return textView;
    }
}
