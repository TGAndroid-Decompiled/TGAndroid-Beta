package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class r76 extends iv3 {
    public boolean F;
    public final t76 G;

    public r76(t76 t76Var, Context context, String str, wqb wqbVar) {
        super(context, str, false, false, -1, wqbVar);
        this.G = t76Var;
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
            if (parseLong > this.G.getMessagesController().m4.H2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().m4.H2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            t76 t76Var = this.G;
            TextView textView = t76Var.s;
            if (t76Var.getConnectionsManager().isTestBackend()) {
                i = 2131745847;
            } else {
                i = 2131745850;
            }
            dj0 h = dj0.h();
            i2 = ((e) this.G).currentAccount;
            textView.setText(nd6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * ye7.t1(i2).m4.A3.i), "USD")));
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
