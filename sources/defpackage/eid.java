package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class eid {
    public static final ji6 a = new ji6("CastDynamiteModule", null);

    public static xid a(Context context, le1 le1Var, bod bodVar, HashMap hashMap) {
        xid nadVar;
        zid b = b(context);
        zv7 zv7Var = new zv7(context.getApplicationContext());
        Parcel R = b.R();
        trd.d(R, zv7Var);
        trd.c(R, le1Var);
        trd.d(R, bodVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = tid.b;
        if (readStrongBinder == null) {
            nadVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof xid) {
                nadVar = (xid) queryLocalInterface;
            } else {
                nadVar = new nad(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return nadVar;
    }

    public static zid b(Context context) {
        try {
            IBinder b = xu3.c(context, xu3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof zid) {
                return (zid) queryLocalInterface;
            }
            return new nad(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (uu3 e) {
            throw new Exception(e);
        }
    }
}
