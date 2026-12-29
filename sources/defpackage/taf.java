package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class taf implements nbf {
    public final Activity a;
    public final String b;
    public final ule c;
    public final boolean d;
    public final int e;

    public taf(Activity activity, String str, ule uleVar, boolean z, int i) {
        this.a = activity;
        this.b = str;
        this.c = uleVar;
        this.d = z;
        this.e = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        dbd dbdVar = (dbd) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (dbdVar != null) {
            Activity activity = this.a;
            String str2 = this.b;
            ule uleVar = this.c;
            xv4 b = cw4.b(activity, str2, dbdVar, uleVar);
            if (this.d) {
                yaf.g(activity, this.e, b, str2, dbdVar, uleVar);
                return;
            }
            return;
        }
        v41 Y = v41.Y();
        if (tL_error == null) {
            str = null;
        } else {
            str = tL_error.text;
        }
        yaf.j(Y, str);
    }
}
