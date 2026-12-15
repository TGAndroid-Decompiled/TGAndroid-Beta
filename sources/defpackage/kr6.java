package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class kr6 {
    public static boolean a = false;
    public static int b = 1;
    public static final iuf c = new iuf((byte) 16);

    public static synchronized int a(Context context) {
        String str;
        synchronized (kr6.class) {
            z6f.i(context, "Context is null");
            Log.d("kr6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                p8e a2 = ngf.a(context);
                try {
                    rqd Z = a2.Z();
                    z6f.h(Z);
                    t5e.a = Z;
                    vwe b0 = a2.b0();
                    if (v3e.a == null) {
                        z6f.i(b0, "delegate must not be null");
                        v3e.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        ez7 ez7Var = new ez7(context);
                        Parcel R = a2.R();
                        zvd.c(R, ez7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("kr6", "Failed to retrieve renderer type or log initialization.", e);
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
                    Log.d("kr6", "loadedRenderer: ".concat(str));
                    return 0;
                } catch (RemoteException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (u65 e3) {
                return e3.a;
            }
        }
    }
}
