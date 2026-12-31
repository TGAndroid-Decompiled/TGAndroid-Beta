package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class lkg {
    public static final ii6 a = new ii6("CastDynamiteModule", null);

    public static elg a(Context context, ne1 ne1Var, eqg eqgVar, HashMap hashMap) {
        elg ycgVar;
        glg b = b(context);
        nw7 nw7Var = new nw7(context.getApplicationContext());
        Parcel R = b.R();
        ytg.d(R, nw7Var);
        ytg.c(R, ne1Var);
        ytg.d(R, eqgVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = alg.b;
        if (readStrongBinder == null) {
            ycgVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof elg) {
                ycgVar = (elg) queryLocalInterface;
            } else {
                ycgVar = new ycg(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return ycgVar;
    }

    public static glg b(Context context) {
        try {
            IBinder b = vu3.c(context, vu3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof glg) {
                return (glg) queryLocalInterface;
            }
            return new ycg(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (su3 e) {
            throw new Exception(e);
        }
    }
}
