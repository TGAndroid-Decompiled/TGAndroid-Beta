package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class rq6 {
    public static boolean a = false;
    public static int b = 1;
    public static final xsf c = new xsf((byte) 16);

    public static synchronized int a(Context context) {
        String str;
        synchronized (rq6.class) {
            o5f.i(context, "Context is null");
            Log.d("rq6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                e7e a2 = cff.a(context);
                try {
                    gpd Z = a2.Z();
                    o5f.h(Z);
                    i4e.a = Z;
                    kve b0 = a2.b0();
                    if (k2e.a == null) {
                        o5f.i(b0, "delegate must not be null");
                        k2e.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        uy7 uy7Var = new uy7(context);
                        Parcel R = a2.R();
                        oud.c(R, uy7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("rq6", "Failed to retrieve renderer type or log initialization.", e);
                    }
                    int i = b;
                    if (i != 1) {
                        if (i != 2) {
                            str = "null";
                        } else {
                            str = "LATEST";
                        }
                    } else {
                        str = "LEGACY";
                    }
                    Log.d("rq6", "loadedRenderer: ".concat(str));
                    return 0;
                } catch (RemoteException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (e65 e3) {
                return e3.a;
            }
        }
    }
}
