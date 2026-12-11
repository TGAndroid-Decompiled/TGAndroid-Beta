package defpackage;

import android.view.View;
import java.util.regex.Pattern;
public final class r04 extends kgc {
    public final s04 e;

    public r04(s04 s04Var, String str) {
        super(str, (bvb) null);
        this.e = s04Var;
    }

    @Override
    public final void onClick(View view) {
        s04 s04Var = this.e;
        w04 w04Var = s04Var.y;
        Pattern pattern = w04.L1;
        li7 s1 = li7.s1(w04Var.a);
        String url = getURL();
        w04 w04Var2 = s04Var.y;
        s1.I3(url, w04Var2.i1, 1, null);
        w04Var2.B0();
        w04Var2.dismiss();
    }
}
