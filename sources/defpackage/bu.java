package defpackage;

import android.net.Uri;
import org.telegram.ui.o;
public final class bu implements iic {
    public final o a;
    public final String b;
    public final boolean[] c;
    public final hu d;

    public bu(o oVar, String str, boolean[] zArr, hu huVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = huVar;
    }

    @Override
    public final Object run() {
        String str = this.b;
        if (!k11.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        hu huVar = this.d;
        if (huVar != null) {
            huVar.c = new lg2(oVar, huVar, (byte) 25);
        } else {
            ex exVar = oVar.L;
            if (exVar != null) {
                exVar.a(true);
            }
        }
        k11.t(oVar.M, Uri.parse(str), true, true, false, huVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
