package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class ap6 {
    public static boolean a = false;
    public static int b = 1;
    public static final rfi c = new Object();

    public static synchronized int a(Context context) {
        String str;
        synchronized (ap6.class) {
            z6i.i(context, "Context is null");
            Log.d("ap6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                v6h a2 = shi.a(context);
                try {
                    zog Z = a2.Z();
                    z6i.h(Z);
                    u5h.a = Z;
                    yuh b0 = a2.b0();
                    if (n3h.a == null) {
                        z6i.i(b0, "delegate must not be null");
                        n3h.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        nw7 nw7Var = new nw7(context);
                        Parcel R = a2.R();
                        hug.c(R, nw7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("ap6", "Failed to retrieve renderer type or log initialization.", e);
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
                    Log.d("ap6", "loadedRenderer: ".concat(str));
                    return 0;
                } catch (RemoteException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (t55 e3) {
                return e3.a;
            }
        }
    }
}
