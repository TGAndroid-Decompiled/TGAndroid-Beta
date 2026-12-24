package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class kj5 extends u40 {
    public final LaunchActivity H;
    public final yl5 I;

    public kj5(yl5 yl5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.I = yl5Var;
        this.H = launchActivity2;
    }

    @Override
    public final TextView a() {
        TextView textView = new TextView(this.H);
        rl4.w(textView, l8c.Qg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new yk3(this, textView, (byte) 26));
        return textView;
    }
}
