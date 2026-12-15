package defpackage;

import android.view.View;
import java.util.regex.Pattern;
public final class e14 extends dic {
    public final f14 e;

    public e14(f14 f14Var, String str) {
        super(str, (owb) null);
        this.e = f14Var;
    }

    @Override
    public final void onClick(View view) {
        f14 f14Var = this.e;
        j14 j14Var = f14Var.y;
        Pattern pattern = j14.L1;
        ij7 s1 = ij7.s1(j14Var.a);
        String url = getURL();
        j14 j14Var2 = f14Var.y;
        s1.I3(url, j14Var2.i1, 1, null);
        j14Var2.B0();
        j14Var2.dismiss();
    }
}
