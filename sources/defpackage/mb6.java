package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class mb6 extends jw3 {
    public boolean F;
    public final ob6 G;

    public mb6(ob6 ob6Var, Context context, String str, ewb ewbVar) {
        super(context, str, false, false, -1, ewbVar);
        this.G = ob6Var;
    }

    @Override
    public final void b(Editable editable) {
        int i;
        int i2;
        if (this.F) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            this.G.s.setText("");
            return;
        }
        try {
            long parseLong = Long.parseLong(editable.toString());
            if (parseLong > this.G.getMessagesController().n4.J2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().n4.J2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            ob6 ob6Var = this.G;
            TextView textView = ob6Var.s;
            if (ob6Var.getConnectionsManager().isTestBackend()) {
                i = 2131745808;
            } else {
                i = 2131745811;
            }
            mj0 h = mj0.h();
            i2 = ((e) this.G).currentAccount;
            textView.setText(jh6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * li7.s1(i2).n4.C3.i), "USD")));
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
