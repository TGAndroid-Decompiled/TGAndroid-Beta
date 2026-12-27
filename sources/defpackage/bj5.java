package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class bj5 extends s40 {
    public final LaunchActivity H;
    public final pl5 I;

    public bj5(pl5 pl5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.I = pl5Var;
        this.H = launchActivity2;
    }

    @Override
    public final TextView a() {
        TextView textView = new TextView(this.H);
        kl4.w(textView, ord.Qg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new qk3(this, textView, (byte) 26));
        return textView;
    }
}
