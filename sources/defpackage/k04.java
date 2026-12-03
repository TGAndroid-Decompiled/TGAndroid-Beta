package defpackage;

import android.view.View;
import java.util.regex.Pattern;
public final class k04 extends gec {
    public final l04 e;

    public k04(l04 l04Var, String str) {
        super(str, (psb) null);
        this.e = l04Var;
    }

    @Override
    public final void onClick(View view) {
        l04 l04Var = this.e;
        p04 p04Var = l04Var.y;
        Pattern pattern = p04.L1;
        ah7 s1 = ah7.s1(p04Var.a);
        String url = getURL();
        p04 p04Var2 = l04Var.y;
        s1.I3(url, p04Var2.i1, 1, null);
        p04Var2.B0();
        p04Var2.dismiss();
    }
}
