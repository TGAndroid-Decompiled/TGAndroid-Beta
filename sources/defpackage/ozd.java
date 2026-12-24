package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class ozd {
    public static final sr6 a = new sr6("CastDynamiteModule", null);

    public static h0e a(Context context, qg1 qg1Var, h5e h5eVar, HashMap hashMap) {
        h0e yrdVar;
        j0e b = b(context);
        a78 a78Var = new a78(context.getApplicationContext());
        Parcel R = b.R();
        a9e.d(R, a78Var);
        a9e.c(R, qg1Var);
        a9e.d(R, h5eVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = d0e.b;
        if (readStrongBinder == null) {
            yrdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof h0e) {
                yrdVar = (h0e) queryLocalInterface;
            } else {
                yrdVar = new yrd(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return yrdVar;
    }

    public static j0e b(Context context) {
        try {
            IBinder b = rz3.c(context, rz3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof j0e) {
                return (j0e) queryLocalInterface;
            }
            return new yrd(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (oz3 e) {
            throw new Exception(e);
        }
    }
}
