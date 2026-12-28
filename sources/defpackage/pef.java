package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
public class pef implements oef, ps2, OnSuccessListener, OnFailureListener {
    public static pef b;
    public final byte a;

    public pef(ye1 ye1Var) {
        this.a = (byte) 4;
    }

    @Override
    public kef L0(Class cls, z33 z33Var) {
        z33Var.getClass();
        return a(cls);
    }

    public kef a(Class cls) {
        return zph.a(cls);
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        j3i.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    @Override
    public final kef q1(ek2 ek2Var, z33 z33Var) {
        z33Var.getClass();
        Class a = ek2Var.a();
        a.getClass();
        return L0(a, z33Var);
    }

    @Override
    public final Object r0(un2 un2Var) {
        switch (this.a) {
            case 1:
                ym7 ym7Var = (ym7) un2Var.b(ym7.class);
                return new Object();
            default:
                return new di9(un2Var.K(ci9.class));
        }
    }

    public pef(byte b2) {
        this.a = b2;
    }
}
