package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class qc6 extends px3 {
    public boolean I;
    public final sc6 J;

    public qc6(sc6 sc6Var, Context context, String str, wie wieVar) {
        super(context, str, false, false, -1, wieVar);
        this.J = sc6Var;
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
            if (parseLong > this.J.getMessagesController().r4.P2.f()) {
                this.I = true;
                parseLong = this.J.getMessagesController().r4.P2.f();
                setText(Long.toString(parseLong));
                this.I = false;
            }
            sc6 sc6Var = this.J;
            TextView textView = sc6Var.s;
            if (sc6Var.getConnectionsManager().isTestBackend()) {
                i = 2131745714;
            } else {
                i = 2131745717;
            }
            ck0 h = ck0.h();
            i2 = ((e) this.J).currentAccount;
            textView.setText(ki6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * gj7.w1(i2).r4.I3.i), "USD")));
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
