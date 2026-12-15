package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.HashMap;
import java.util.Set;
public final class jkd implements et2, OnSuccessListener, OnFailureListener {
    public final byte a;

    public jkd(we1 we1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 0:
                wm7 wm7Var = (wm7) mo2Var.a(wm7.class);
                return new en7((byte) 0);
            default:
                Set<ti9> H = mo2Var.H(ti9.class);
                ?? obj = new Object();
                obj.a = new HashMap();
                for (ti9 ti9Var : H) {
                    ti9Var.getClass();
                    ((HashMap) obj.a).put(i83.class, ti9Var.a);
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
        xef.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public jkd(byte b) {
        this.a = b;
    }
}
