package defpackage;

import android.view.View;
import java.util.regex.Pattern;
public final class pz3 extends jdc {
    public final qz3 e;

    public pz3(qz3 qz3Var, String str) {
        super(str, (urb) null);
        this.e = qz3Var;
    }

    @Override
    public final void onClick(View view) {
        qz3 qz3Var = this.e;
        uz3 uz3Var = qz3Var.y;
        Pattern pattern = uz3.L1;
        fg7 s1 = fg7.s1(uz3Var.a);
        String url = getURL();
        uz3 uz3Var2 = qz3Var.y;
        s1.H3(url, uz3Var2.i1, 1, null);
        uz3Var2.B0();
        uz3Var2.dismiss();
    }
}
