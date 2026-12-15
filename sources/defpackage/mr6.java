package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class mr6 {
    public static boolean a = false;
    public static int b = 1;
    public static final suf c = new suf((byte) 16);

    public static synchronized int a(Context context) {
        String str;
        synchronized (mr6.class) {
            j7f.i(context, "Context is null");
            Log.d("mr6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                z8e a2 = xgf.a(context);
                try {
                    brd Z = a2.Z();
                    j7f.h(Z);
                    d6e.a = Z;
                    fxe b0 = a2.b0();
                    if (f4e.a == null) {
                        j7f.i(b0, "delegate must not be null");
                        f4e.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        hz7 hz7Var = new hz7(context);
                        Parcel R = a2.R();
                        jwd.c(R, hz7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("mr6", "Failed to retrieve renderer type or log initialization.", e);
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
                    Log.d("mr6", "loadedRenderer: ".concat(str));
                    return 0;
                } catch (RemoteException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (w65 e3) {
                return e3.a;
            }
        }
    }
}
