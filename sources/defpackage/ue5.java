package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;
public final class ue5 extends d40 {
    public final byte H;
    public final Context I;
    public final KeyEvent.Callback J;

    public ue5(KeyEvent.Callback callback, Context context, Context context2, byte b) {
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
                rh4.w(textView, aje.Qg, null, 1, 20.0f);
                textView.setGravity(51);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setOnClickListener(new uh3(this, textView, (byte) 26));
                return textView;
            default:
                bs6 bs6Var = new bs6(context);
                cke.X(bs6Var, aje.Bj, ((a7a) this.J).R);
                bs6Var.setTextSize(1, 12.0f);
                bs6Var.setEllipsize(TextUtils.TruncateAt.END);
                bs6Var.setSingleLine(true);
                bs6Var.setPadding(nm.M(0.0f), 0, nm.M(0.0f), nm.M(0.0f));
                return bs6Var;
        }
    }
}
