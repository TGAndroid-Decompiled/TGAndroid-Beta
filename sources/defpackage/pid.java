package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
public final class pid implements ss2, OnSuccessListener, OnFailureListener {
    public final byte a;

    public pid(se1 se1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final Object d0(ao2 ao2Var) {
        switch (this.a) {
            case 0:
                zl7 zl7Var = (zl7) ao2Var.a(zl7.class);
                return new hm7((byte) 0);
            default:
                return new sh9(ao2Var.G(rh9.class));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ddf.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public pid(byte b) {
        this.a = b;
    }
}
