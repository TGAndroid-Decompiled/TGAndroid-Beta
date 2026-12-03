package defpackage;

import android.view.View;
import java.util.regex.Pattern;
public final class j04 extends fec {
    public final k04 e;

    public j04(k04 k04Var, String str) {
        super(str, (osb) null);
        this.e = k04Var;
    }

    @Override
    public final void onClick(View view) {
        k04 k04Var = this.e;
        o04 o04Var = k04Var.y;
        Pattern pattern = o04.L1;
        yg7 s1 = yg7.s1(o04Var.a);
        String url = getURL();
        o04 o04Var2 = k04Var.y;
        s1.G3(url, o04Var2.i1, 1, null);
        o04Var2.B0();
        o04Var2.dismiss();
    }
}
