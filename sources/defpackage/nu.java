package defpackage;

import android.net.Uri;
import org.telegram.ui.o;
public final class nu implements pmc {
    public final o a;
    public final String b;
    public final boolean[] c;
    public final su d;

    public nu(o oVar, String str, boolean[] zArr, su suVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = suVar;
    }

    @Override
    public final Object run() {
        String str = this.b;
        if (!v11.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        su suVar = this.d;
        if (suVar != null) {
            suVar.c = new ch2(oVar, suVar, (byte) 26);
        } else {
            px pxVar = oVar.L;
            if (pxVar != null) {
                pxVar.a(true);
            }
        }
        v11.t(oVar.M, Uri.parse(str), true, true, false, suVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
