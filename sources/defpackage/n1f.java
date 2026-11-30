package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class n1f {
    public static void a(fl5 fl5Var) {
        if (fl5Var != null) {
            try {
                el5 el5Var = (el5) fl5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                el5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
