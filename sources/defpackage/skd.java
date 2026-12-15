package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.HashMap;
import java.util.Set;
public final class skd implements et2, OnSuccessListener, OnFailureListener {
    public final byte a;

    public skd(we1 we1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 0:
                zm7 zm7Var = (zm7) mo2Var.a(zm7.class);
                return new hn7((byte) 0);
            default:
                Set<wi9> H = mo2Var.H(wi9.class);
                ?? obj = new Object();
                obj.a = new HashMap();
                for (wi9 wi9Var : H) {
                    wi9Var.getClass();
                    ((HashMap) obj.a).put(i83.class, wi9Var.a);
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
        hff.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public skd(byte b) {
        this.a = b;
    }
}
