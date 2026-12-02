package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class to6 {
    public static boolean a = false;
    public static int b = 1;
    public static final kqf c = new kqf((byte) 16);

    public static synchronized int a(Context context) {
        String str;
        synchronized (to6.class) {
            v2f.i(context, "Context is null");
            Log.d("to6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                r4e a2 = jcf.a(context);
                try {
                    tmd Z = a2.Z();
                    v2f.h(Z);
                    v1e.a = Z;
                    xse b0 = a2.b0();
                    if (xzd.a == null) {
                        v2f.i(b0, "delegate must not be null");
                        xzd.a = b0;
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
                        csd.c(R, zv7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("to6", "Failed to retrieve renderer type or log initialization.", e);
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
                    Log.d("to6", "loadedRenderer: ".concat(str));
                    return 0;
                } catch (RemoteException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (l45 e3) {
                return e3.a;
            }
        }
    }
}
