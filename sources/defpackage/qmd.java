package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class qmd {
    public static final el6 a = new el6("CastDynamiteModule", null);

    public static jnd a(Context context, ze1 ze1Var, msd msdVar, HashMap hashMap) {
        jnd yedVar;
        lnd b = b(context);
        kz7 kz7Var = new kz7(context.getApplicationContext());
        Parcel R = b.R();
        ewd.d(R, kz7Var);
        ewd.c(R, ze1Var);
        ewd.d(R, msdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = fnd.b;
        if (readStrongBinder == null) {
            yedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof jnd) {
                yedVar = (jnd) queryLocalInterface;
            } else {
                yedVar = new yed(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return yedVar;
    }

    public static lnd b(Context context) {
        try {
            IBinder b = wv3.c(context, wv3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof lnd) {
                return (lnd) queryLocalInterface;
            }
            return new yed(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (tv3 e) {
            throw new Exception(e);
        }
    }
}
