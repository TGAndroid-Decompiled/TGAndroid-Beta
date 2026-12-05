package defpackage;

import android.net.Uri;
import org.telegram.ui.o;
public final class cu implements xjc {
    public final o a;
    public final String b;
    public final boolean[] c;
    public final iu d;

    public cu(o oVar, String str, boolean[] zArr, iu iuVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = iuVar;
    }

    @Override
    public final Object run() {
        String str = this.b;
        if (!l11.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        iu iuVar = this.d;
        if (iuVar != null) {
            iuVar.c = new lg2(oVar, iuVar, (byte) 25);
        } else {
            fx fxVar = oVar.L;
            if (fxVar != null) {
                fxVar.a(true);
            }
        }
        l11.t(oVar.M, Uri.parse(str), true, true, false, iuVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
