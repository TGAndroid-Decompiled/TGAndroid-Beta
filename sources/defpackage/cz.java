package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;
public final class cz extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public cz(hz hzVar, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(hzVar);
        this.b = i;
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        hz hzVar = (hz) this.a.get();
        if (hzVar != null && !hzVar.N) {
            if (this.b == hzVar.c0 && hzVar.b0 >= 0) {
                if (i == 0) {
                    hzVar.t();
                } else if ((i == 3 || i == 1) && !hzVar.d0) {
                    yy yyVar = hzVar.e0;
                    bm.r(yyVar);
                    bm.g3(yyVar, 2500L);
                }
            }
        }
    }
}
