package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class ehd {
    public static final ph6 a = new ph6("CastDynamiteModule", null);

    public static xhd a(Context context, zd1 zd1Var, and andVar, HashMap hashMap) {
        xhd n9dVar;
        zhd b = b(context);
        iv7 iv7Var = new iv7(context.getApplicationContext());
        Parcel R = b.R();
        sqd.d(R, iv7Var);
        sqd.c(R, zd1Var);
        sqd.d(R, andVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = thd.b;
        if (readStrongBinder == null) {
            n9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof xhd) {
                n9dVar = (xhd) queryLocalInterface;
            } else {
                n9dVar = new n9d(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return n9dVar;
    }

    public static zhd b(Context context) {
        try {
            IBinder b = eu3.c(context, eu3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof zhd) {
                return (zhd) queryLocalInterface;
            }
            return new n9d(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (bu3 e) {
            throw new Exception(e);
        }
    }
}
