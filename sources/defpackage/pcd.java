package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
public final class pcd implements cr2, OnSuccessListener, OnFailureListener {
    public final byte a;

    public pcd(kd1 kd1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final Object b0(jm2 jm2Var) {
        switch (this.a) {
            case 0:
                rh7 rh7Var = (rh7) jm2Var.a(rh7.class);
                return new zh7((byte) 0);
            default:
                return new gc9(jm2Var.G(fc9.class));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        t6f.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public pcd(byte b) {
        this.a = b;
    }
}
