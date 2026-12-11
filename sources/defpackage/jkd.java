package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class jkd {
    public static final dk6 a = new dk6("CastDynamiteModule", null);

    public static dld a(Context context, ve1 ve1Var, gqd gqdVar, HashMap hashMap) {
        dld tcdVar;
        fld b = b(context);
        hy7 hy7Var = new hy7(context.getApplicationContext());
        Parcel R = b.R();
        ztd.d(R, hy7Var);
        ztd.c(R, ve1Var);
        ztd.d(R, gqdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = zkd.b;
        if (readStrongBinder == null) {
            tcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof dld) {
                tcdVar = (dld) queryLocalInterface;
            } else {
                tcdVar = new tcd(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return tcdVar;
    }

    public static fld b(Context context) {
        try {
            IBinder b = fv3.c(context, fv3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof fld) {
                return (fld) queryLocalInterface;
            }
            return new tcd(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (cv3 e) {
            throw new Exception(e);
        }
    }
}
