package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class uc6 extends qx3 {
    public boolean I;
    public final wc6 J;

    public uc6(wc6 wc6Var, Context context, String str, ule uleVar) {
        super(context, str, false, false, -1, uleVar);
        this.J = wc6Var;
    }

    @Override
    public final void b(Editable editable) {
        int i;
        int i2;
        if (this.I) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            this.J.s.setText("");
            return;
        }
        try {
            long parseLong = Long.parseLong(editable.toString());
            if (parseLong > this.J.getMessagesController().r4.R2.f()) {
                this.I = true;
                parseLong = this.J.getMessagesController().r4.R2.f();
                setText(Long.toString(parseLong));
                this.I = false;
            }
            wc6 wc6Var = this.J;
            TextView textView = wc6Var.s;
            if (wc6Var.getConnectionsManager().isTestBackend()) {
                i = 2131745681;
            } else {
                i = 2131745684;
            }
            ck0 h = ck0.h();
            i2 = ((e) this.J).currentAccount;
            textView.setText(fj6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * mk7.w1(i2).r4.K3.i), "USD")));
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
