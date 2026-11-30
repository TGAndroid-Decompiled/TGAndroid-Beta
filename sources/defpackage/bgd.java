package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class bgd {
    public static final rg6 a = new rg6("CastDynamiteModule", null);

    public static ugd a(Context context, nd1 nd1Var, wld wldVar, HashMap hashMap) {
        ugd k8dVar;
        wgd b = b(context);
        eu7 eu7Var = new eu7(context.getApplicationContext());
        Parcel R = b.R();
        ppd.d(R, eu7Var);
        ppd.c(R, nd1Var);
        ppd.d(R, wldVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = qgd.b;
        if (readStrongBinder == null) {
            k8dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof ugd) {
                k8dVar = (ugd) queryLocalInterface;
            } else {
                k8dVar = new k8d(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return k8dVar;
    }

    public static wgd b(Context context) {
        try {
            IBinder b = jt3.c(context, jt3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof wgd) {
                return (wgd) queryLocalInterface;
            }
            return new k8d(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (gt3 e) {
            throw new Exception(e);
        }
    }
}
