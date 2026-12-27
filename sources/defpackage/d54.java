package defpackage;

import android.view.View;
import java.util.regex.Pattern;
public final class d54 extends pce {
    public final e54 e;

    public d54(e54 e54Var, String str) {
        super(str, (gqd) null);
        this.e = e54Var;
    }

    @Override
    public final void onClick(View view) {
        e54 e54Var = this.e;
        i54 i54Var = e54Var.y;
        Pattern pattern = i54.O1;
        kq7 w1 = kq7.w1(i54Var.a);
        String url = getURL();
        i54 i54Var2 = e54Var.y;
        w1.O3(url, i54Var2.l1, 1, null);
        i54Var2.C0();
        i54Var2.dismiss();
    }
}
