package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class ep6 {
    public static boolean a = false;
    public static int b = 1;
    public static final yrf c = new yrf((byte) 16);

    public static synchronized int a(Context context) {
        String str;
        synchronized (ep6.class) {
            n4f.i(context, "Context is null");
            Log.d("ep6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                g6e a2 = bef.a(context);
                try {
                    iod Z = a2.Z();
                    n4f.h(Z);
                    k3e.a = Z;
                    mue b0 = a2.b0();
                    if (m1e.a == null) {
                        n4f.i(b0, "delegate must not be null");
                        m1e.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        ix7 ix7Var = new ix7(context);
                        Parcel R = a2.R();
                        rtd.c(R, ix7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("ep6", "Failed to retrieve renderer type or log initialization.", e);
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
                    Log.d("ep6", "loadedRenderer: ".concat(str));
                    return 0;
                } catch (RemoteException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (u45 e3) {
                return e3.a;
            }
        }
    }
}
