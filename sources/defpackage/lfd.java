package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
public final class lfd implements wr2, OnSuccessListener, OnFailureListener {
    public final byte a;

    public lfd(wd1 wd1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final Object X(dn2 dn2Var) {
        switch (this.a) {
            case 0:
                vj7 vj7Var = (vj7) dn2Var.a(vj7.class);
                return new dk7((byte) 0);
            default:
                return new se9(dn2Var.H(re9.class));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        t9f.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public lfd(byte b) {
        this.a = b;
    }
}
