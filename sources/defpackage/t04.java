package defpackage;

import android.view.View;
import java.util.regex.Pattern;
public final class t04 extends wgc {
    public final u04 e;

    public t04(u04 u04Var, String str) {
        super(str, (fvb) null);
        this.e = u04Var;
    }

    @Override
    public final void onClick(View view) {
        u04 u04Var = this.e;
        y04 y04Var = u04Var.y;
        Pattern pattern = y04.L1;
        xi7 s1 = xi7.s1(y04Var.a);
        String url = getURL();
        y04 y04Var2 = u04Var.y;
        s1.I3(url, y04Var2.i1, 1, null);
        y04Var2.B0();
        y04Var2.dismiss();
    }
}
