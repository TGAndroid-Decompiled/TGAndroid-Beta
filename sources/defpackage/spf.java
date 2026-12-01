package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class spf extends n9d {
    public final aqf Z(iv7 iv7Var, mpf mpfVar) {
        aqf createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = frd.a;
        obtain.writeStrongBinder(iv7Var);
        obtain.writeInt(1);
        mpfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<aqf> creator = aqf.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        aqf aqfVar = createFromParcel;
        T.recycle();
        return aqfVar;
    }
}
