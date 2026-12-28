package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class c9g {
    public static final el6 a = new el6("CastDynamiteModule", null);

    public static v9g a(Context context, bf1 bf1Var, ueg uegVar, HashMap hashMap) {
        v9g o1gVar;
        x9g b = b(context);
        oz7 oz7Var = new oz7(context.getApplicationContext());
        Parcel R = b.R();
        pig.d(R, oz7Var);
        pig.c(R, bf1Var);
        pig.d(R, uegVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = r9g.b;
        if (readStrongBinder == null) {
            o1gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof v9g) {
                o1gVar = (v9g) queryLocalInterface;
            } else {
                o1gVar = new o1g(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return o1gVar;
    }

    public static x9g b(Context context) {
        try {
            IBinder b = kw3.c(context, kw3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof x9g) {
                return (x9g) queryLocalInterface;
            }
            return new o1g(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (hw3 e) {
            throw new Exception(e);
        }
    }
}
