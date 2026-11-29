package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class p85 extends c30 {
    public final LaunchActivity E;
    public final db5 F;

    public p85(db5 db5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.F = db5Var;
        this.E = launchActivity2;
    }

    @Override
    public final TextView a() {
        TextView textView = new TextView(this.E);
        te4.w(textView, brb.Yg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new sf3(this, textView, (byte) 23));
        return textView;
    }
}
