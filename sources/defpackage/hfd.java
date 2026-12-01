package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
public final class hfd implements wr2, OnSuccessListener, OnFailureListener {
    public final byte a;

    public hfd(wd1 wd1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final Object X(dn2 dn2Var) {
        switch (this.a) {
            case 0:
                uj7 uj7Var = (uj7) dn2Var.a(uj7.class);
                return new ck7((byte) 0);
            default:
                return new oe9(dn2Var.H(ne9.class));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        p9f.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public hfd(byte b) {
        this.a = b;
    }
}
