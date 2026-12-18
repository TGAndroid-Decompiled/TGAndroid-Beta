package defpackage;

import android.net.Uri;
import org.telegram.ui.o;
public final class pu implements qvc {
    public final o a;
    public final String b;
    public final boolean[] c;
    public final uu d;

    public pu(o oVar, String str, boolean[] zArr, uu uuVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = uuVar;
    }

    @Override
    public final Object run() {
        String str = this.b;
        if (!l21.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        uu uuVar = this.d;
        if (uuVar != null) {
            uuVar.c = new fi2(oVar, uuVar, (byte) 26);
        } else {
            rx rxVar = oVar.O;
            if (rxVar != null) {
                rxVar.a(true);
            }
        }
        l21.t(oVar.P, Uri.parse(str), true, true, false, uuVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
