package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;
public final class sz extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public sz(xz xzVar, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(xzVar);
        this.b = i;
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        xz xzVar = (xz) this.a.get();
        if (xzVar != null && !xzVar.Q) {
            if (this.b == xzVar.f0 && xzVar.e0 >= 0) {
                if (i == 0) {
                    xzVar.t();
                } else if ((i == 3 || i == 1) && !xzVar.g0) {
                    nz nzVar = xzVar.h0;
                    nm.r(nzVar);
                    nm.i3(nzVar, 2500L);
                }
            }
        }
    }
}
