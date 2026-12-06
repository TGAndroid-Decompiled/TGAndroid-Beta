package defpackage;

import android.view.View;
import java.util.regex.Pattern;
public final class o04 extends cgc {
    public final p04 e;

    public o04(p04 p04Var, String str) {
        super(str, (jub) null);
        this.e = p04Var;
    }

    @Override
    public final void onClick(View view) {
        p04 p04Var = this.e;
        t04 t04Var = p04Var.y;
        Pattern pattern = t04.L1;
        qh7 s1 = qh7.s1(t04Var.a);
        String url = getURL();
        t04 t04Var2 = p04Var.y;
        s1.I3(url, t04Var2.i1, 1, null);
        t04Var2.B0();
        t04Var2.dismiss();
    }
}
