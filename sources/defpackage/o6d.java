package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class o6d implements sjb, kc9 {
    public final Object a;

    public o6d(Object obj) {
        this.a = obj;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        k8d k8dVar = (k8d) obj;
        k8dVar.getClass();
        x8d x8dVar = new x8d((TaskCompletionSource) obj2);
        ip ipVar = new ip(new ir2(-1, -1, 0, true), false);
        ipVar.c = false;
        r8d r8dVar = (r8d) ((v8d) k8dVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = s7d.a;
        obtain.writeStrongBinder(x8dVar);
        obtain.writeInt(1);
        ((o8d) this.a).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        ipVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            r8dVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override
    public final Object k() {
        nba nbaVar = (nba) this.a;
        for (tb0 tb0Var : (Iterable) ((wu9) nbaVar.b).c(new ou9((byte) 9))) {
            ((wn3) nbaVar.c).E(tb0Var, 1, false);
        }
        return null;
    }
}
