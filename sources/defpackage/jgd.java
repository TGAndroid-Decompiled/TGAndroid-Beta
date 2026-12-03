package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
public final class jgd implements ks2, OnSuccessListener, OnFailureListener {
    public final byte a;

    public jgd(je1 je1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final Object X(sn2 sn2Var) {
        switch (this.a) {
            case 0:
                pk7 pk7Var = (pk7) sn2Var.b(pk7.class);
                return new xk7((byte) 0);
            default:
                return new if9(sn2Var.H(hf9.class));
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
