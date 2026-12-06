package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class ha6 extends hw3 {
    public boolean F;
    public final ja6 G;

    public ha6(ja6 ja6Var, Context context, String str, nvb nvbVar) {
        super(context, str, false, false, -1, nvbVar);
        this.G = ja6Var;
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
            ja6 ja6Var = this.G;
            TextView textView = ja6Var.s;
            if (ja6Var.getConnectionsManager().isTestBackend()) {
                i = 2131745825;
            } else {
                i = 2131745828;
            }
            gj0 h = gj0.h();
            i2 = ((e) this.G).currentAccount;
            textView.setText(fg6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * qh7.s1(i2).n4.D3.i), "USD")));
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
