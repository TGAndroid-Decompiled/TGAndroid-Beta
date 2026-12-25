package defpackage;

import android.net.Uri;
import org.telegram.ui.o;
public final class pv implements uwc {
    public final o a;
    public final String b;
    public final boolean[] c;
    public final uv d;

    public pv(o oVar, String str, boolean[] zArr, uv uvVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = uvVar;
    }

    @Override
    public final Object run() {
        String str = this.b;
        if (!k31.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        uv uvVar = this.d;
        if (uvVar != null) {
            uvVar.c = new hj2(oVar, uvVar, (byte) 27);
        } else {
            sy syVar = oVar.O;
            if (syVar != null) {
                syVar.a(true);
            }
        }
        k31.t(oVar.P, Uri.parse(str), true, true, false, uvVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
