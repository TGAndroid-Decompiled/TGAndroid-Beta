package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class hd5 extends j30 {
    public final LaunchActivity E;
    public final uf5 F;

    public hd5(uf5 uf5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.F = uf5Var;
        this.E = launchActivity2;
    }

    @Override
    public final TextView a() {
        TextView textView = new TextView(this.E);
        zu2.s(textView, cyb.Qg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new eh3(this, textView, (byte) 26));
        return textView;
    }
}
