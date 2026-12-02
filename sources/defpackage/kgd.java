package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
public final class kgd implements js2, OnSuccessListener, OnFailureListener {
    public final byte a;

    public kgd(ie1 ie1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 0:
                pk7 pk7Var = (pk7) rn2Var.b(pk7.class);
                return new xk7((byte) 0);
            default:
                return new if9(rn2Var.H(hf9.class));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        taf.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public kgd(byte b) {
        this.a = b;
    }
}
