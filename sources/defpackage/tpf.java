package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tpf extends o9d {
    public final bqf Z(jv7 jv7Var, npf npfVar) {
        bqf createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = grd.a;
        obtain.writeStrongBinder(jv7Var);
        obtain.writeInt(1);
        npfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<bqf> creator = bqf.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        bqf bqfVar = createFromParcel;
        T.recycle();
        return bqfVar;
    }
}
