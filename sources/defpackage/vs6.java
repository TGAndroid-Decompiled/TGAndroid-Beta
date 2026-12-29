package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class vs6 {
    public static boolean a = false;
    public static int b = 1;
    public static final d8i c = new d8i((byte) 17);

    public static synchronized int a(Context context) {
        String str;
        synchronized (vs6.class) {
            ryh.i(context, "Context is null");
            Log.d("vs6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                hzg a2 = y7i.a(context);
                try {
                    khg Z = a2.Z();
                    ryh.h(Z);
                    oxg.a = Z;
                    knh b0 = a2.b0();
                    if (tvg.a == null) {
                        ryh.i(b0, "delegate must not be null");
                        tvg.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        u08 u08Var = new u08(context);
                        Parcel R = a2.R();
                        smg.c(R, u08Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("vs6", "Failed to retrieve renderer type or log initialization.", e);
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
                    Log.d("vs6", "loadedRenderer: ".concat(str));
                    return 0;
                } catch (RemoteException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (o85 e3) {
                return e3.a;
            }
        }
    }
}
