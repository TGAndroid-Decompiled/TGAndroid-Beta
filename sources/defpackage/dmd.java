package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class dmd {
    public static final zk6 a = new zk6("CastDynamiteModule", null);

    public static wmd a(Context context, ze1 ze1Var, yrd yrdVar, HashMap hashMap) {
        wmd ledVar;
        ymd b = b(context);
        ez7 ez7Var = new ez7(context.getApplicationContext());
        Parcel R = b.R();
        qvd.d(R, ez7Var);
        qvd.c(R, ze1Var);
        qvd.d(R, yrdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = smd.b;
        if (readStrongBinder == null) {
            ledVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof wmd) {
                ledVar = (wmd) queryLocalInterface;
            } else {
                ledVar = new led(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return ledVar;
    }

    public static ymd b(Context context) {
        try {
            IBinder b = tv3.c(context, tv3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof ymd) {
                return (ymd) queryLocalInterface;
            }
            return new led(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (qv3 e) {
            throw new Exception(e);
        }
    }
}
