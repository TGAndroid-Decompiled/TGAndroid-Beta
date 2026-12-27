package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
public class boe implements aoe, ev2, OnSuccessListener, OnFailureListener {
    public static boe b;
    public final byte a;

    public boe(hg1 hg1Var) {
        this.a = (byte) 4;
    }

    public xne a(Class cls) {
        return izg.a(cls);
    }

    @Override
    public xne o(Class cls, x63 x63Var) {
        x63Var.getClass();
        return a(cls);
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        nch.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    @Override
    public final xne s(sm2 sm2Var, x63 x63Var) {
        x63Var.getClass();
        Class a = sm2Var.a();
        a.getClass();
        return o(a, x63Var);
    }

    @Override
    public final Object x(jq2 jq2Var) {
        switch (this.a) {
            case 1:
                bu7 bu7Var = (bu7) jq2Var.a(bu7.class);
                return new Object();
            default:
                return new ir9(jq2Var.G(hr9.class));
        }
    }

    public boe(byte b2) {
        this.a = b2;
    }
}
