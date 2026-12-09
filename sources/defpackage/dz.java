package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;
public final class dz extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public dz(iz izVar, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(izVar);
        this.b = i;
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        iz izVar = (iz) this.a.get();
        if (izVar != null && !izVar.N) {
            if (this.b == izVar.c0 && izVar.b0 >= 0) {
                if (i == 0) {
                    izVar.u();
                } else if ((i == 3 || i == 1) && !izVar.d0) {
                    yy yyVar = izVar.e0;
                    bm.r(yyVar);
                    bm.g3(yyVar, 2500L);
                }
            }
        }
    }
}
