package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class qcd implements mh9 {
    public final Object a;

    public qcd(Object obj) {
        this.a = obj;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        zdd zddVar = (zdd) obj;
        zddVar.getClass();
        med medVar = new med((TaskCompletionSource) obj2);
        hp hpVar = new hp(new bs2(-1, -1, 0, true), false);
        hpVar.c = false;
        ged gedVar = (ged) ((ked) zddVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = hdd.a;
        obtain.writeStrongBinder(medVar);
        obtain.writeInt(1);
        ((ded) this.a).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        hpVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            gedVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
