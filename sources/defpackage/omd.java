package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class omd {
    public static final cl6 a = new cl6("CastDynamiteModule", null);

    public static hnd a(Context context, ze1 ze1Var, ksd ksdVar, HashMap hashMap) {
        hnd wedVar;
        jnd b = b(context);
        iz7 iz7Var = new iz7(context.getApplicationContext());
        Parcel R = b.R();
        cwd.d(R, iz7Var);
        cwd.c(R, ze1Var);
        cwd.d(R, ksdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = dnd.b;
        if (readStrongBinder == null) {
            wedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof hnd) {
                wedVar = (hnd) queryLocalInterface;
            } else {
                wedVar = new wed(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return wedVar;
    }

    public static jnd b(Context context) {
        try {
            IBinder b = wv3.c(context, wv3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof jnd) {
                return (jnd) queryLocalInterface;
            }
            return new wed(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (tv3 e) {
            throw new Exception(e);
        }
    }
}
