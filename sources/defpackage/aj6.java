package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class aj6 extends v04 {
    public boolean I;
    public final cj6 J;

    public aj6(cj6 cj6Var, Context context, String str, h8c h8cVar) {
        super(context, str, false, false, -1, h8cVar);
        this.J = cj6Var;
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
            if (parseLong > this.J.getMessagesController().r4.O2.f()) {
                this.I = true;
                parseLong = this.J.getMessagesController().r4.O2.f();
                setText(Long.toString(parseLong));
                this.I = false;
            }
            cj6 cj6Var = this.J;
            TextView textView = cj6Var.s;
            if (cj6Var.getConnectionsManager().isTestBackend()) {
                i = 2131745711;
            } else {
                i = 2131745714;
            }
            yk0 h = yk0.h();
            i2 = ((e) this.J).currentAccount;
            textView.setText(xo6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * pq7.v1(i2).r4.H3.i), "USD")));
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
