package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
public final class eod implements ct2, OnSuccessListener, OnFailureListener {
    public final byte a;

    public eod(se1 se1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final Object K(ko2 ko2Var) {
        switch (this.a) {
            case 0:
                eo7 eo7Var = (eo7) ko2Var.b(eo7.class);
                return new mo7((byte) 0);
            default:
                return new vk9(ko2Var.F(uk9.class));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        rif.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public eod(byte b) {
        this.a = b;
    }
}
