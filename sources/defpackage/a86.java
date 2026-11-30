package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class a86 extends nu3 {
    public boolean F;
    public final c86 G;

    public a86(c86 c86Var, Context context, String str, trb trbVar) {
        super(context, str, false, false, -1, trbVar);
        this.G = c86Var;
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
            if (parseLong > this.G.getMessagesController().l4.I2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().l4.I2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            c86 c86Var = this.G;
            TextView textView = c86Var.s;
            if (c86Var.getConnectionsManager().isTestBackend()) {
                i = 2131745871;
            } else {
                i = 2131745874;
            }
            di0 h = di0.h();
            i2 = ((e) this.G).currentAccount;
            textView.setText(xd6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * ef7.s1(i2).l4.B3.i), "USD")));
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
