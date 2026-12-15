package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class nr6 {
    public static boolean a = false;
    public static int b = 1;
    public static final uuf c = new uuf((byte) 16);

    public static synchronized int a(Context context) {
        String str;
        synchronized (nr6.class) {
            l7f.i(context, "Context is null");
            Log.d("nr6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                b9e a2 = zgf.a(context);
                try {
                    drd Z = a2.Z();
                    l7f.h(Z);
                    f6e.a = Z;
                    hxe b0 = a2.b0();
                    if (h4e.a == null) {
                        l7f.i(b0, "delegate must not be null");
                        h4e.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        iz7 iz7Var = new iz7(context);
                        Parcel R = a2.R();
                        lwd.c(R, iz7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("nr6", "Failed to retrieve renderer type or log initialization.", e);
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
                    Log.d("nr6", "loadedRenderer: ".concat(str));
                    return 0;
                } catch (RemoteException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (x65 e3) {
                return e3.a;
            }
        }
    }
}
