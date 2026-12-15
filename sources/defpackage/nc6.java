package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class nc6 extends ax3 {
    public boolean F;
    public final pc6 G;

    public nc6(pc6 pc6Var, Context context, String str, cyb cybVar) {
        super(context, str, false, false, -1, cybVar);
        this.G = pc6Var;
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
            pc6 pc6Var = this.G;
            TextView textView = pc6Var.s;
            if (pc6Var.getConnectionsManager().isTestBackend()) {
                i = 2131745792;
            } else {
                i = 2131745795;
            }
            mj0 h = mj0.h();
            i2 = ((e) this.G).currentAccount;
            textView.setText(ki6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * oj7.s1(i2).n4.B3.i), "USD")));
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
