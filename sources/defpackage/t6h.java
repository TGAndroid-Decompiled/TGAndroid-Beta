package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class t6h {
    public static void a(iw5 iw5Var) {
        if (iw5Var != null) {
            try {
                hw5 hw5Var = (hw5) iw5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                hw5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
