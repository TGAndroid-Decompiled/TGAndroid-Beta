package defpackage;

import android.view.View;
import java.util.regex.Pattern;
public final class a24 extends z6f {
    public final b24 e;

    public a24(b24 b24Var, String str) {
        super(str, (oke) null);
        this.e = b24Var;
    }

    @Override
    public final void onClick(View view) {
        b24 b24Var = this.e;
        f24 f24Var = b24Var.y;
        Pattern pattern = f24.O1;
        mk7 w1 = mk7.w1(f24Var.a);
        String url = getURL();
        f24 f24Var2 = b24Var.y;
        w1.M3(url, f24Var2.l1, 1, null);
        f24Var2.C0();
        f24Var2.dismiss();
    }
}
