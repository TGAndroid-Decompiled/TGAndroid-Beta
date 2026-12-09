package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class rkd {
    public static final ek6 a = new ek6("CastDynamiteModule", null);

    public static kld a(Context context, we1 we1Var, nqd nqdVar, HashMap hashMap) {
        kld addVar;
        mld b = b(context);
        uy7 uy7Var = new uy7(context.getApplicationContext());
        Parcel R = b.R();
        fud.d(R, uy7Var);
        fud.c(R, we1Var);
        fud.d(R, nqdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = gld.b;
        if (readStrongBinder == null) {
            addVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof kld) {
                addVar = (kld) queryLocalInterface;
            } else {
                addVar = new add(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return addVar;
    }

    public static mld b(Context context) {
        try {
            IBinder b = hv3.c(context, hv3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof mld) {
                return (mld) queryLocalInterface;
            }
            return new add(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (ev3 e) {
            throw new Exception(e);
        }
    }
}
