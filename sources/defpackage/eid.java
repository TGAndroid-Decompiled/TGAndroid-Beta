package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
public final class eid implements os2, OnSuccessListener, OnFailureListener {
    public final byte a;

    public eid(oe1 oe1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final Object d0(vn2 vn2Var) {
        switch (this.a) {
            case 0:
                gl7 gl7Var = (gl7) vn2Var.b(gl7.class);
                return new ol7((byte) 0);
            default:
                return new yg9(vn2Var.G(xg9.class));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        rcf.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public eid(byte b) {
        this.a = b;
    }
}
