package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class lc6 extends ax3 {
    public boolean F;
    public final nc6 G;

    public lc6(nc6 nc6Var, Context context, String str, ayb aybVar) {
        super(context, str, false, false, -1, aybVar);
        this.G = nc6Var;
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
            nc6 nc6Var = this.G;
            TextView textView = nc6Var.s;
            if (nc6Var.getConnectionsManager().isTestBackend()) {
                i = 2131745792;
            } else {
                i = 2131745795;
            }
            mj0 h = mj0.h();
            i2 = ((e) this.G).currentAccount;
            textView.setText(ii6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * mj7.s1(i2).n4.B3.i), "USD")));
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
