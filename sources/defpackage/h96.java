package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class h96 extends zv3 {
    public boolean I;
    public final i96 J;

    public h96(i96 i96Var, Context context, String str, wue wueVar) {
        super(context, str, false, false, -1, wueVar);
        this.J = i96Var;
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
            i96 i96Var = this.J;
            TextView textView = i96Var.s;
            if (i96Var.getConnectionsManager().isTestBackend()) {
                i = 2131745681;
            } else {
                i = 2131745684;
            }
            wj0 h = wj0.h();
            i2 = ((e) this.J).currentAccount;
            textView.setText(rf6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * gg7.w1(i2).r4.K3.i), "USD")));
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
