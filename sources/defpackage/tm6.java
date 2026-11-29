package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class tm6 {
    public static boolean a = false;
    public static int b = 1;
    public static final bnf c = new bnf((byte) 16);

    public static synchronized int a(Context context) {
        String str;
        synchronized (tm6.class) {
            hze.i(context, "Context is null");
            Log.d("tm6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                i1e a2 = x8f.a(context);
                try {
                    jjd Z = a2.Z();
                    hze.h(Z);
                    iyd.a = Z;
                    ppe b0 = a2.b0();
                    if (gwd.a == null) {
                        hze.i(b0, "delegate must not be null");
                        gwd.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        gt7 gt7Var = new gt7(context);
                        Parcel R = a2.R();
                        sod.c(R, gt7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("tm6", "Failed to retrieve renderer type or log initialization.", e);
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
                    Log.d("tm6", "loadedRenderer: ".concat(str));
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
