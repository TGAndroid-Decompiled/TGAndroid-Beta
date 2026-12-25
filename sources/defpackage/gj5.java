package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class gj5 extends u40 {
    public final LaunchActivity H;
    public final ul5 I;

    public gj5(ul5 ul5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.I = ul5Var;
        this.H = launchActivity2;
    }

    @Override
    public final TextView a() {
        TextView textView = new TextView(this.H);
        pl4.w(textView, d7c.Qg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new wk3(this, textView, (byte) 26));
        return textView;
    }
}
