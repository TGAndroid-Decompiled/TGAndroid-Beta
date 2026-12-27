package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class vif {
    public static final lr6 a = new lr6("CastDynamiteModule", null);

    public static ojf a(Context context, kg1 kg1Var, oof oofVar, HashMap hashMap) {
        ojf ebfVar;
        qjf b = b(context);
        v68 v68Var = new v68(context.getApplicationContext());
        Parcel R = b.R();
        hsf.d(R, v68Var);
        hsf.c(R, kg1Var);
        hsf.d(R, oofVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = kjf.b;
        if (readStrongBinder == null) {
            ebfVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof ojf) {
                ebfVar = (ojf) queryLocalInterface;
            } else {
                ebfVar = new ebf(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return ebfVar;
    }

    public static qjf b(Context context) {
        try {
            IBinder b = lz3.c(context, lz3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof qjf) {
                return (qjf) queryLocalInterface;
            }
            return new ebf(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (iz3 e) {
            throw new Exception(e);
        }
    }
}
