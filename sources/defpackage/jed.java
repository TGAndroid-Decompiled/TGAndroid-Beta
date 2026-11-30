package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class jed {
    public static final mf6 a = new mf6("CastDynamiteModule", null);

    public static cfd a(Context context, nd1 nd1Var, ekd ekdVar, HashMap hashMap) {
        cfd s6dVar;
        efd b = b(context);
        ws7 ws7Var = new ws7(context.getApplicationContext());
        Parcel R = b.R();
        xnd.d(R, ws7Var);
        xnd.c(R, nd1Var);
        xnd.d(R, ekdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = yed.b;
        if (readStrongBinder == null) {
            s6dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof cfd) {
                s6dVar = (cfd) queryLocalInterface;
            } else {
                s6dVar = new s6d(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return s6dVar;
    }

    public static efd b(Context context) {
        try {
            IBinder b = ft3.c(context, ft3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof efd) {
                return (efd) queryLocalInterface;
            }
            return new s6d(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (ct3 e) {
            throw new Exception(e);
        }
    }
}
