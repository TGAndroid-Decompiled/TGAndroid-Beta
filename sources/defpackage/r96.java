package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class r96 extends bw3 {
    public boolean F;
    public final t96 G;

    public r96(t96 t96Var, Context context, String str, stb stbVar) {
        super(context, str, false, false, -1, stbVar);
        this.G = t96Var;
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
            t96 t96Var = this.G;
            TextView textView = t96Var.s;
            if (t96Var.getConnectionsManager().isTestBackend()) {
                i = 2131745866;
            } else {
                i = 2131745869;
            }
            aj0 h = aj0.h();
            i2 = ((e) this.G).currentAccount;
            textView.setText(pf6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * zg7.s1(i2).l4.B3.i), "USD")));
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
