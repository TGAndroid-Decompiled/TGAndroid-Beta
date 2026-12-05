package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class ca6 extends dw3 {
    public boolean F;
    public final ea6 G;

    public ca6(ea6 ea6Var, Context context, String str, hvb hvbVar) {
        super(context, str, false, false, -1, hvbVar);
        this.G = ea6Var;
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
            if (parseLong > this.G.getMessagesController().n4.K2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().n4.K2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            ea6 ea6Var = this.G;
            TextView textView = ea6Var.s;
            if (ea6Var.getConnectionsManager().isTestBackend()) {
                i = 2131745824;
            } else {
                i = 2131745827;
            }
            bj0 h = bj0.h();
            i2 = ((e) this.G).currentAccount;
            textView.setText(ag6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * kh7.s1(i2).n4.D3.i), "USD")));
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
