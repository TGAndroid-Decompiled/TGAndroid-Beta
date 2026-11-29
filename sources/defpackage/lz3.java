package defpackage;

import android.view.View;
import java.util.regex.Pattern;
public final class lz3 extends ibc {
    public final mz3 e;

    public lz3(mz3 mz3Var, String str) {
        super(str, (spb) null);
        this.e = mz3Var;
    }

    @Override
    public final void onClick(View view) {
        mz3 mz3Var = this.e;
        qz3 qz3Var = mz3Var.y;
        Pattern pattern = qz3.P1;
        ye7 t1 = ye7.t1(qz3Var.a);
        String url = getURL();
        qz3 qz3Var2 = mz3Var.y;
        t1.I3(url, qz3Var2.m1, 1, null);
        qz3Var2.H0();
        qz3Var2.dismiss();
    }
}
