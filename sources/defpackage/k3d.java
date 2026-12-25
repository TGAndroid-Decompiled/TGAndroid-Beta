package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
public class k3d implements j3d, kv2, OnSuccessListener, OnFailureListener {
    public static k3d b;
    public final byte a;

    public k3d(lg1 lg1Var) {
        this.a = (byte) 4;
    }

    public g3d a(Class cls) {
        return tef.a(cls);
    }

    @Override
    public g3d h(Class cls, d73 d73Var) {
        d73Var.getClass();
        return a(cls);
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        urf.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    @Override
    public final g3d t(ym2 ym2Var, d73 d73Var) {
        d73Var.getClass();
        Class a = ym2Var.a();
        a.getClass();
        return h(a, d73Var);
    }

    @Override
    public final Object w(pq2 pq2Var) {
        switch (this.a) {
            case 1:
                rt7 rt7Var = (rt7) pq2Var.a(rt7.class);
                return new Object();
            default:
                return new oq9(pq2Var.H(nq9.class));
        }
    }

    public k3d(byte b2) {
        this.a = b2;
    }
}
