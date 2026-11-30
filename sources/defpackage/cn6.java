package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class cn6 {
    public static boolean a = false;
    public static int b = 1;
    public static final hof c = new hof((byte) 16);

    public static synchronized int a(Context context) {
        String str;
        synchronized (cn6.class) {
            r0f.i(context, "Context is null");
            Log.d("cn6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                o2e a2 = eaf.a(context);
                try {
                    pkd Z = a2.Z();
                    r0f.h(Z);
                    rzd.a = Z;
                    vqe b0 = a2.b0();
                    if (txd.a == null) {
                        r0f.i(b0, "delegate must not be null");
                        txd.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        eu7 eu7Var = new eu7(context);
                        Parcel R = a2.R();
                        ypd.c(R, eu7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("cn6", "Failed to retrieve renderer type or log initialization.", e);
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
                    Log.d("cn6", "loadedRenderer: ".concat(str));
                    return 0;
                } catch (RemoteException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (t25 e3) {
                return e3.a;
            }
        }
    }
}
