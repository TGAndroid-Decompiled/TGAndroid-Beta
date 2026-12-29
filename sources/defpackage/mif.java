package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
public class mif implements lif, qs2, OnSuccessListener, OnFailureListener {
    public static mif b;
    public final byte a;

    public mif(ze1 ze1Var) {
        this.a = (byte) 4;
    }

    @Override
    public hif M0(Class cls, a43 a43Var) {
        a43Var.getClass();
        return a(cls);
    }

    public hif a(Class cls) {
        return tth.a(cls);
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        b7i.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    @Override
    public final Object q0(vn2 vn2Var) {
        switch (this.a) {
            case 1:
                do7 do7Var = (do7) vn2Var.b(do7.class);
                return new Object();
            default:
                return new vj9(vn2Var.K(uj9.class));
        }
    }

    @Override
    public final hif r1(fk2 fk2Var, a43 a43Var) {
        a43Var.getClass();
        Class a = fk2Var.a();
        a.getClass();
        return M0(a, a43Var);
    }

    public mif(byte b2) {
        this.a = b2;
    }
}
