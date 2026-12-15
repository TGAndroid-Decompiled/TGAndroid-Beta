package defpackage;

import android.view.View;
import java.util.regex.Pattern;
public final class h14 extends oic {
    public final i14 e;

    public h14(i14 i14Var, String str) {
        super(str, (zwb) null);
        this.e = i14Var;
    }

    @Override
    public final void onClick(View view) {
        i14 i14Var = this.e;
        m14 m14Var = i14Var.y;
        Pattern pattern = m14.L1;
        oj7 s1 = oj7.s1(m14Var.a);
        String url = getURL();
        m14 m14Var2 = i14Var.y;
        s1.I3(url, m14Var2.i1, 1, null);
        m14Var2.B0();
        m14Var2.dismiss();
    }
}
