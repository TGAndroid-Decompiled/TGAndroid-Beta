package defpackage;

import android.view.View;
import java.util.regex.Pattern;
public final class g14 extends kic {
    public final h14 e;

    public g14(h14 h14Var, String str) {
        super(str, (vwb) null);
        this.e = h14Var;
    }

    @Override
    public final void onClick(View view) {
        h14 h14Var = this.e;
        l14 l14Var = h14Var.y;
        Pattern pattern = l14.L1;
        lj7 s1 = lj7.s1(l14Var.a);
        String url = getURL();
        l14 l14Var2 = h14Var.y;
        s1.I3(url, l14Var2.i1, 1, null);
        l14Var2.B0();
        l14Var2.dismiss();
    }
}
