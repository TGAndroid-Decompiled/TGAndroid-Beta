package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
public final class bdd implements zr2, OnSuccessListener, OnFailureListener {
    public final byte a;

    public bdd(je1 je1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final Object b0(hn2 hn2Var) {
        switch (this.a) {
            case 0:
                ni7 ni7Var = (ni7) hn2Var.a(ni7.class);
                return new vi7((byte) 0);
            default:
                return new qc9(hn2Var.G(pc9.class));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        f7f.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public bdd(byte b) {
        this.a = b;
    }
}
