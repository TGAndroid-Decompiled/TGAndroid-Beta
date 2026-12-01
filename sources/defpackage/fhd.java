package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class fhd {
    public static final oh6 a = new oh6("CastDynamiteModule", null);

    public static yhd a(Context context, zd1 zd1Var, bnd bndVar, HashMap hashMap) {
        yhd o9dVar;
        aid b = b(context);
        jv7 jv7Var = new jv7(context.getApplicationContext());
        Parcel R = b.R();
        tqd.d(R, jv7Var);
        tqd.c(R, zd1Var);
        tqd.d(R, bndVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = uhd.b;
        if (readStrongBinder == null) {
            o9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof yhd) {
                o9dVar = (yhd) queryLocalInterface;
            } else {
                o9dVar = new o9d(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return o9dVar;
    }

    public static aid b(Context context) {
        try {
            IBinder b = du3.c(context, du3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof aid) {
                return (aid) queryLocalInterface;
            }
            return new o9d(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (au3 e) {
            throw new Exception(e);
        }
    }
}
