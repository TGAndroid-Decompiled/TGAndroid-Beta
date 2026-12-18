package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class rh6 extends nz3 {
    public boolean I;
    public final th6 J;

    public rh6(th6 th6Var, Context context, String str, f6c f6cVar) {
        super(context, str, false, false, -1, f6cVar);
        this.J = th6Var;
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
            if (parseLong > this.J.getMessagesController().q4.J2.f()) {
                this.I = true;
                parseLong = this.J.getMessagesController().q4.J2.f();
                setText(Long.toString(parseLong));
                this.I = false;
            }
            th6 th6Var = this.J;
            TextView textView = th6Var.s;
            if (th6Var.getConnectionsManager().isTestBackend()) {
                i = 2131745756;
            } else {
                i = 2131745759;
            }
            yj0 h = yj0.h();
            i2 = ((e) this.J).currentAccount;
            textView.setText(on6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * ep7.s1(i2).q4.C3.i), "USD")));
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
