package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class ic6 extends xw3 {
    public boolean F;
    public final kc6 G;

    public ic6(kc6 kc6Var, Context context, String str, rxb rxbVar) {
        super(context, str, false, false, -1, rxbVar);
        this.G = kc6Var;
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
            if (parseLong > this.G.getMessagesController().n4.I2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().n4.I2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            kc6 kc6Var = this.G;
            TextView textView = kc6Var.s;
            if (kc6Var.getConnectionsManager().isTestBackend()) {
                i = 2131745792;
            } else {
                i = 2131745795;
            }
            mj0 h = mj0.h();
            i2 = ((e) this.G).currentAccount;
            textView.setText(fi6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * ij7.s1(i2).n4.B3.i), "USD")));
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
