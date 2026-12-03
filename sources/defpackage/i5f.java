package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class i5f {
    public static void a(co5 co5Var) {
        if (co5Var != null) {
            try {
                bo5 bo5Var = (bo5) co5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                bo5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
