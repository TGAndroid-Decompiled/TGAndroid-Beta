package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;
public final class oz extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public oz(tz tzVar, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(tzVar);
        this.b = i;
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        tz tzVar = (tz) this.a.get();
        if (tzVar != null && !tzVar.Q) {
            if (this.b == tzVar.f0 && tzVar.e0 >= 0) {
                if (i == 0) {
                    tzVar.t();
                } else if ((i == 3 || i == 1) && !tzVar.g0) {
                    jz jzVar = tzVar.h0;
                    pm.r(jzVar);
                    pm.i3(jzVar, 2500L);
                }
            }
        }
    }
}
