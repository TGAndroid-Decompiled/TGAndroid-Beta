package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class a7f implements w7f {
    public final Activity a;
    public final String b;
    public final wie c;
    public final boolean d;
    public final int e;

    public a7f(Activity activity, String str, wie wieVar, boolean z, int i) {
        this.a = activity;
        this.b = str;
        this.c = wieVar;
        this.d = z;
        this.e = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        j8d j8dVar = (j8d) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (j8dVar != null) {
            Activity activity = this.a;
            String str2 = this.b;
            wie wieVar = this.c;
            wv4 b = bw4.b(activity, str2, j8dVar, wieVar);
            if (this.d) {
                f7f.g(activity, this.e, b, str2, j8dVar, wieVar);
                return;
            }
            return;
        }
        u41 Y = u41.Y();
        if (tL_error == null) {
            str = null;
        } else {
            str = tL_error.text;
        }
        f7f.j(Y, str);
    }
}
