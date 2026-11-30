package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
public final class hed implements dr2, OnSuccessListener, OnFailureListener {
    public final byte a;

    public hed(kd1 kd1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final Object b0(km2 km2Var) {
        switch (this.a) {
            case 0:
                ui7 ui7Var = (ui7) km2Var.a(ui7.class);
                return new cj7((byte) 0);
            default:
                return new nd9(km2Var.G(md9.class));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        m8f.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public hed(byte b) {
        this.a = b;
    }
}
