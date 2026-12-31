package defpackage;

import android.net.Uri;
import org.telegram.ui.l;
public final class av implements qjf {
    public final l a;
    public final String b;
    public final boolean[] c;
    public final fv d;

    public av(l lVar, String str, boolean[] zArr, fv fvVar) {
        this.a = lVar;
        this.b = str;
        this.c = zArr;
        this.d = fvVar;
    }

    @Override
    public final Object run() {
        String str = this.b;
        if (!j4h.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        l lVar = this.a;
        fv fvVar = this.d;
        if (fvVar != null) {
            fvVar.c = new cf2(lVar, fvVar, (byte) 27);
        } else {
            wx wxVar = lVar.O;
            if (wxVar != null) {
                wxVar.a(true);
            }
        }
        j4h.t(lVar.P, Uri.parse(str), true, true, false, fvVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
