package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;
public final class bz extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public bz(gz gzVar, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(gzVar);
        this.b = i;
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        gz gzVar = (gz) this.a.get();
        if (gzVar != null && !gzVar.N) {
            if (this.b == gzVar.c0 && gzVar.b0 >= 0) {
                if (i == 0) {
                    gzVar.u();
                } else if ((i == 3 || i == 1) && !gzVar.d0) {
                    xy xyVar = gzVar.e0;
                    am.r(xyVar);
                    am.g3(xyVar, 2500L);
                }
            }
        }
    }
}
