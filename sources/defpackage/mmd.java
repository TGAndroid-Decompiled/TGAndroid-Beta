package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class mmd {
    public static final bl6 a = new bl6("CastDynamiteModule", null);

    public static fnd a(Context context, ze1 ze1Var, isd isdVar, HashMap hashMap) {
        fnd uedVar;
        hnd b = b(context);
        hz7 hz7Var = new hz7(context.getApplicationContext());
        Parcel R = b.R();
        awd.d(R, hz7Var);
        awd.c(R, ze1Var);
        awd.d(R, isdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = bnd.b;
        if (readStrongBinder == null) {
            uedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof fnd) {
                uedVar = (fnd) queryLocalInterface;
            } else {
                uedVar = new ued(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return uedVar;
    }

    public static hnd b(Context context) {
        try {
            IBinder b = vv3.c(context, vv3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof hnd) {
                return (hnd) queryLocalInterface;
            }
            return new ued(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (sv3 e) {
            throw new Exception(e);
        }
    }
}
