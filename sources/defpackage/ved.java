package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class ved {
    public static final hg6 a = new hg6("CastDynamiteModule", null);

    public static ofd a(Context context, me1 me1Var, qkd qkdVar, HashMap hashMap) {
        ofd e7dVar;
        qfd b = b(context);
        gt7 gt7Var = new gt7(context.getApplicationContext());
        Parcel R = b.R();
        jod.d(R, gt7Var);
        jod.c(R, me1Var);
        jod.d(R, qkdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = kfd.b;
        if (readStrongBinder == null) {
            e7dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof ofd) {
                e7dVar = (ofd) queryLocalInterface;
            } else {
                e7dVar = new e7d(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return e7dVar;
    }

    public static qfd b(Context context) {
        try {
            IBinder b = eu3.c(context, eu3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof qfd) {
                return (qfd) queryLocalInterface;
            }
            return new e7d(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (bu3 e) {
            throw new Exception(e);
        }
    }
}
