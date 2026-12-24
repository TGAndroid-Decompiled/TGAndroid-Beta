package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
public class v4d implements u4d, mv2, OnSuccessListener, OnFailureListener {
    public static v4d b;
    public final byte a;

    public v4d(ng1 ng1Var) {
        this.a = (byte) 4;
    }

    public r4d a(Class cls) {
        return zff.a(cls);
    }

    @Override
    public r4d h(Class cls, f73 f73Var) {
        f73Var.getClass();
        return a(cls);
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        btf.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    @Override
    public final r4d t(an2 an2Var, f73 f73Var) {
        f73Var.getClass();
        Class a = an2Var.a();
        a.getClass();
        return h(a, f73Var);
    }

    @Override
    public final Object w(rq2 rq2Var) {
        switch (this.a) {
            case 1:
                fu7 fu7Var = (fu7) rq2Var.a(fu7.class);
                return new Object();
            default:
                return new or9(rq2Var.H(nr9.class));
        }
    }

    public v4d(byte b2) {
        this.a = b2;
    }
}
