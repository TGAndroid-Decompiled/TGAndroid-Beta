package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class bc5 extends y30 {
    public final byte H;
    public final Context I;
    public final KeyEvent.Callback J;

    public bc5(KeyEvent.Callback callback, Context context, Context context2, byte b) {
        super(context);
        this.H = b;
        this.J = callback;
        this.I = context2;
    }

    @Override
    public final TextView a() {
        byte b = this.H;
        Context context = this.I;
        switch (b) {
            case 0:
                TextView textView = new TextView((LaunchActivity) context);
                of4.x(textView, ave.Qg, null, 1, 20.0f);
                textView.setGravity(51);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setOnClickListener(new ug3(this, textView, (byte) 25));
                return textView;
            default:
                np6 np6Var = new np6(context);
                bwe.X(np6Var, ave.Bj, ((v2a) this.J).R);
                np6Var.setTextSize(1, 12.0f);
                np6Var.setEllipsize(TextUtils.TruncateAt.END);
                np6Var.setSingleLine(true);
                np6Var.setPadding(pm.M(0.0f), 0, pm.M(0.0f), pm.M(0.0f));
                return np6Var;
        }
    }
}
