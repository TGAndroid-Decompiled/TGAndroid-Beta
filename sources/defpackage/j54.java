package defpackage;

import android.view.View;
import java.util.regex.Pattern;
public final class j54 extends ltc {
    public final k54 e;

    public j54(k54 k54Var, String str) {
        super(str, (c7c) null);
        this.e = k54Var;
    }

    @Override
    public final void onClick(View view) {
        k54 k54Var = this.e;
        o54 o54Var = k54Var.y;
        Pattern pattern = o54.O1;
        pq7 v1 = pq7.v1(o54Var.a);
        String url = getURL();
        o54 o54Var2 = k54Var.y;
        v1.M3(url, o54Var2.l1, 1, null);
        o54Var2.C0();
        o54Var2.dismiss();
    }
}
