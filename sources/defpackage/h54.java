package defpackage;

import android.view.View;
import java.util.regex.Pattern;
public final class h54 extends csc {
    public final i54 e;

    public h54(i54 i54Var, String str) {
        super(str, (v5c) null);
        this.e = i54Var;
    }

    @Override
    public final void onClick(View view) {
        i54 i54Var = this.e;
        m54 m54Var = i54Var.y;
        Pattern pattern = m54.O1;
        cq7 w1 = cq7.w1(m54Var.a);
        String url = getURL();
        m54 m54Var2 = i54Var.y;
        w1.N3(url, m54Var2.l1, 1, null);
        m54Var2.C0();
        m54Var2.dismiss();
    }
}
