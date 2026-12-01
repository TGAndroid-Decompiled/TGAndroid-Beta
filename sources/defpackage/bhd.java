package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class bhd {
    public static final oh6 a = new oh6("CastDynamiteModule", null);

    public static uhd a(Context context, zd1 zd1Var, xmd xmdVar, HashMap hashMap) {
        uhd k9dVar;
        whd b = b(context);
        fv7 fv7Var = new fv7(context.getApplicationContext());
        Parcel R = b.R();
        pqd.d(R, fv7Var);
        pqd.c(R, zd1Var);
        pqd.d(R, xmdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = qhd.b;
        if (readStrongBinder == null) {
            k9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof uhd) {
                k9dVar = (uhd) queryLocalInterface;
            } else {
                k9dVar = new k9d(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return k9dVar;
    }

    public static whd b(Context context) {
        try {
            IBinder b = du3.c(context, du3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof whd) {
                return (whd) queryLocalInterface;
            }
            return new k9d(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (au3 e) {
            throw new Exception(e);
        }
    }
}
