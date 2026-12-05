package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class sjd {
    public static final ui6 a = new ui6("CastDynamiteModule", null);

    public static mkd a(Context context, me1 me1Var, qpd qpdVar, HashMap hashMap) {
        mkd bcdVar;
        okd b = b(context);
        ix7 ix7Var = new ix7(context.getApplicationContext());
        Parcel R = b.R();
        itd.d(R, ix7Var);
        itd.c(R, me1Var);
        itd.d(R, qpdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ikd.b;
        if (readStrongBinder == null) {
            bcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof mkd) {
                bcdVar = (mkd) queryLocalInterface;
            } else {
                bcdVar = new bcd(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return bcdVar;
    }

    public static okd b(Context context) {
        try {
            IBinder b = zu3.c(context, zu3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof okd) {
                return (okd) queryLocalInterface;
            }
            return new bcd(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (wu3 e) {
            throw new Exception(e);
        }
    }
}
