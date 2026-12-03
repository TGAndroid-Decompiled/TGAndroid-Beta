package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
public final class jgd implements js2, OnSuccessListener, OnFailureListener {
    public final byte a;

    public jgd(ie1 ie1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 0:
                ok7 ok7Var = (ok7) rn2Var.b(ok7.class);
                return new wk7((byte) 0);
            default:
                return new hf9(rn2Var.H(gf9.class));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        saf.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public jgd(byte b) {
        this.a = b;
    }
}
