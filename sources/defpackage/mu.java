package defpackage;

import android.net.Uri;
import org.telegram.ui.o;
public final class mu implements pkc {
    public final o a;
    public final String b;
    public final boolean[] c;
    public final ru d;

    public mu(o oVar, String str, boolean[] zArr, ru ruVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = ruVar;
    }

    @Override
    public final Object run() {
        String str = this.b;
        if (!v11.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        ru ruVar = this.d;
        if (ruVar != null) {
            ruVar.c = new tg2(oVar, ruVar, (byte) 26);
        } else {
            ox oxVar = oVar.L;
            if (oxVar != null) {
                oxVar.a(true);
            }
        }
        v11.t(oVar.M, Uri.parse(str), true, true, false, ruVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
