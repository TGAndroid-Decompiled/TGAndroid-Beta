package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class q96 extends bw3 {
    public boolean F;
    public final s96 G;

    public q96(s96 s96Var, Context context, String str, rtb rtbVar) {
        super(context, str, false, false, -1, rtbVar);
        this.G = s96Var;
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
            if (parseLong > this.G.getMessagesController().l4.J2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().l4.J2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            s96 s96Var = this.G;
            TextView textView = s96Var.s;
            if (s96Var.getConnectionsManager().isTestBackend()) {
                i = 2131745866;
            } else {
                i = 2131745869;
            }
            aj0 h = aj0.h();
            i2 = ((e) this.G).currentAccount;
            textView.setText(of6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * yg7.s1(i2).l4.C3.i), "USD")));
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
