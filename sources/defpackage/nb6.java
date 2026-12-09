package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class nb6 extends lw3 {
    public boolean F;
    public final pb6 G;

    public nb6(pb6 pb6Var, Context context, String str, iwb iwbVar) {
        super(context, str, false, false, -1, iwbVar);
        this.G = pb6Var;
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
            pb6 pb6Var = this.G;
            TextView textView = pb6Var.s;
            if (pb6Var.getConnectionsManager().isTestBackend()) {
                i = 2131745816;
            } else {
                i = 2131745819;
            }
            lj0 h = lj0.h();
            i2 = ((e) this.G).currentAccount;
            textView.setText(kh6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * xi7.s1(i2).n4.D3.i), "USD")));
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
