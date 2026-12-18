package defpackage;

import android.view.View;
import java.util.regex.Pattern;
public final class c44 extends drc {
    public final d44 e;

    public c44(d44 d44Var, String str) {
        super(str, (a5c) null);
        this.e = d44Var;
    }

    @Override
    public final void onClick(View view) {
        d44 d44Var = this.e;
        h44 h44Var = d44Var.y;
        Pattern pattern = h44.O1;
        ep7 s1 = ep7.s1(h44Var.a);
        String url = getURL();
        h44 h44Var2 = d44Var.y;
        s1.I3(url, h44Var2.l1, 1, null);
        h44Var2.B0();
        h44Var2.dismiss();
    }
}
