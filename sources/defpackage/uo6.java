package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class uo6 {
    public static boolean a = false;
    public static int b = 1;
    public static final jqf c = new jqf((byte) 16);

    public static synchronized int a(Context context) {
        String str;
        synchronized (uo6.class) {
            u2f.i(context, "Context is null");
            Log.d("uo6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                q4e a2 = icf.a(context);
                try {
                    smd Z = a2.Z();
                    u2f.h(Z);
                    u1e.a = Z;
                    wse b0 = a2.b0();
                    if (wzd.a == null) {
                        u2f.i(b0, "delegate must not be null");
                        wzd.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        zv7 zv7Var = new zv7(context);
                        Parcel R = a2.R();
                        bsd.c(R, zv7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("uo6", "Failed to retrieve renderer type or log initialization.", e);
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
                    Log.d("uo6", "loadedRenderer: ".concat(str));
                    return 0;
                } catch (RemoteException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (m45 e3) {
                return e3.a;
            }
        }
    }
}
