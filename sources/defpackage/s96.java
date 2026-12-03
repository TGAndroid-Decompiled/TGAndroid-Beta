package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class s96 extends cw3 {
    public boolean F;
    public final u96 G;

    public s96(u96 u96Var, Context context, String str, stb stbVar) {
        super(context, str, false, false, -1, stbVar);
        this.G = u96Var;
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
            u96 u96Var = this.G;
            TextView textView = u96Var.s;
            if (u96Var.getConnectionsManager().isTestBackend()) {
                i = 2131745864;
            } else {
                i = 2131745867;
            }
            bj0 h = bj0.h();
            i2 = ((e) this.G).currentAccount;
            textView.setText(qf6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * ah7.s1(i2).n4.C3.i), "USD")));
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
