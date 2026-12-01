package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;
public final class ey extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public ey(jy jyVar, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(jyVar);
        this.b = i;
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        jy jyVar = (jy) this.a.get();
        if (jyVar != null && !jyVar.N) {
            if (this.b == jyVar.c0 && jyVar.b0 >= 0) {
                if (i == 0) {
                    jyVar.t();
                } else if ((i == 3 || i == 1) && !jyVar.d0) {
                    zx zxVar = jyVar.e0;
                    gl.r(zxVar);
                    gl.e3(zxVar, 2500L);
                }
            }
        }
    }
}
