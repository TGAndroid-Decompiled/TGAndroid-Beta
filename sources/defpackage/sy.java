package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;
public final class sy extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public sy(xy xyVar, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(xyVar);
        this.b = i;
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        xy xyVar = (xy) this.a.get();
        if (xyVar != null && !xyVar.N) {
            if (this.b == xyVar.c0 && xyVar.b0 >= 0) {
                if (i == 0) {
                    xyVar.t();
                } else if ((i == 3 || i == 1) && !xyVar.d0) {
                    oy oyVar = xyVar.e0;
                    pl.r(oyVar);
                    pl.f3(oyVar, 2500L);
                }
            }
        }
    }
}
