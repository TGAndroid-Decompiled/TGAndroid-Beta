package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.HashMap;
import java.util.Set;
public final class ukd implements et2, OnSuccessListener, OnFailureListener {
    public final byte a;

    public ukd(we1 we1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 0:
                an7 an7Var = (an7) mo2Var.a(an7.class);
                return new in7((byte) 0);
            default:
                Set<xi9> H = mo2Var.H(xi9.class);
                ?? obj = new Object();
                obj.a = new HashMap();
                for (xi9 xi9Var : H) {
                    xi9Var.getClass();
                    ((HashMap) obj.a).put(i83.class, xi9Var.a);
                }
                return obj;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        jff.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public ukd(byte b) {
        this.a = b;
    }
}
