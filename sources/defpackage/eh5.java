package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class eh5 implements TextWatcher {
    public final fh5 a;

    public eh5(fh5 fh5Var) {
        this.a = fh5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        fh5 fh5Var = this.a;
        ih5 ih5Var = fh5Var.h;
        if (fh5Var.c != 0) {
            ih5Var.getConnectionsManager().cancelRequest(fh5Var.c, true);
            fh5Var.c = 0;
        }
        ji4 ji4Var = fh5Var.d;
        if (ji4Var != null) {
            pl.r(ji4Var);
        }
        fh5Var.e = null;
        if (trim.isEmpty()) {
            ih5Var.i0(null);
            return;
        }
        ji4 ji4Var2 = new ji4(this, trim, (byte) 27);
        fh5Var.d = ji4Var2;
        pl.f3(ji4Var2, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
