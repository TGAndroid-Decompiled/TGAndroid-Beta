package defpackage;

import android.net.Uri;
import org.telegram.ui.o;
public final class hu implements ekc {
    public final o a;
    public final String b;
    public final boolean[] c;
    public final nu d;

    public hu(o oVar, String str, boolean[] zArr, nu nuVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = nuVar;
    }

    @Override
    public final Object run() {
        String str = this.b;
        if (!q11.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        nu nuVar = this.d;
        if (nuVar != null) {
            nuVar.c = new qg2(oVar, nuVar, (byte) 25);
        } else {
            kx kxVar = oVar.L;
            if (kxVar != null) {
                kxVar.a(true);
            }
        }
        q11.t(oVar.M, Uri.parse(str), true, true, false, nuVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
