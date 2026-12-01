package defpackage;

import android.net.Uri;
import org.telegram.ui.o;
public final class ot implements nhc {
    public final o a;
    public final String b;
    public final boolean[] c;
    public final ut d;

    public ot(o oVar, String str, boolean[] zArr, ut utVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = utVar;
    }

    @Override
    public final Object run() {
        String str = this.b;
        if (!y01.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        ut utVar = this.d;
        if (utVar != null) {
            utVar.c = new yf2(oVar, utVar, (byte) 25);
        } else {
            rw rwVar = oVar.L;
            if (rwVar != null) {
                rwVar.a(true);
            }
        }
        y01.t(oVar.M, Uri.parse(str), true, true, false, utVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
