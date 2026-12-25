package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class ey6 {
    public static boolean a = false;
    public static int b = 1;
    public static final jxe c = new Object();

    public static synchronized int a(Context context) {
        String str;
        synchronized (ey6.class) {
            rjf.i(context, "Context is null");
            Log.d("ey6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                qke a2 = wsf.a(context);
                try {
                    s2e Z = a2.Z();
                    rjf.h(Z);
                    kie.a = Z;
                    u8f b0 = a2.b0();
                    if (kge.a == null) {
                        rjf.i(b0, "delegate must not be null");
                        kge.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        m68 m68Var = new m68(context);
                        Parcel R = a2.R();
                        a8e.c(R, m68Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("ey6", "Failed to retrieve renderer type or log initialization.", e);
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
                    Log.d("ey6", "loadedRenderer: ".concat(str));
                    return 0;
                } catch (RemoteException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (tc5 e3) {
                return e3.a;
            }
        }
    }
}
