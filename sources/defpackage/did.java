package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class did {
    public static final ki6 a = new ki6("CastDynamiteModule", null);

    public static wid a(Context context, me1 me1Var, aod aodVar, HashMap hashMap) {
        wid madVar;
        yid b = b(context);
        zv7 zv7Var = new zv7(context.getApplicationContext());
        Parcel R = b.R();
        srd.d(R, zv7Var);
        srd.c(R, me1Var);
        srd.d(R, aodVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = sid.b;
        if (readStrongBinder == null) {
            madVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof wid) {
                madVar = (wid) queryLocalInterface;
            } else {
                madVar = new mad(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return madVar;
    }

    public static yid b(Context context) {
        try {
            IBinder b = yu3.c(context, yu3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof yid) {
                return (yid) queryLocalInterface;
            }
            return new mad(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (vu3 e) {
            throw new Exception(e);
        }
    }
}
