package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fli extends i5g {
    public final nli Z(u08 u08Var, zki zkiVar) {
        nli createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = wmg.a;
        obtain.writeStrongBinder(u08Var);
        obtain.writeInt(1);
        zkiVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<nli> creator = nli.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        nli nliVar = createFromParcel;
        T.recycle();
        return nliVar;
    }
}
