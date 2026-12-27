package defpackage;

import android.net.Uri;
import org.telegram.ui.o;
public final class nv implements ihe {
    public final o a;
    public final String b;
    public final boolean[] c;
    public final sv d;

    public nv(o oVar, String str, boolean[] zArr, sv svVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = svVar;
    }

    @Override
    public final Object run() {
        String str = this.b;
        if (!g31.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        sv svVar = this.d;
        if (svVar != null) {
            svVar.c = new aj2(oVar, svVar, (byte) 27);
        } else {
            qy qyVar = oVar.O;
            if (qyVar != null) {
                qyVar.a(true);
            }
        }
        g31.t(oVar.P, Uri.parse(str), true, true, false, svVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
