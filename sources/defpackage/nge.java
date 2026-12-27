package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
public final class nge implements jhe {
    public final Activity a;
    public final String b;
    public final krd c;
    public final boolean d;
    public final int e;

    public nge(Activity activity, String str, krd krdVar, boolean z, int i) {
        this.a = activity;
        this.b = str;
        this.c = krdVar;
        this.d = z;
        this.e = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (tL_collectibleInfo != null) {
            Activity activity = this.a;
            String str2 = this.b;
            krd krdVar = this.c;
            wz4 b = b05.b(activity, str2, tL_collectibleInfo, krdVar);
            if (this.d) {
                tge.g(activity, this.e, b, str2, tL_collectibleInfo, krdVar);
                return;
            }
            return;
        }
        x51 Y = x51.Y();
        if (tL_error == null) {
            str = null;
        } else {
            str = tL_error.text;
        }
        tge.j(Y, str);
    }
}
