package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class knf extends e7d {
    public final snf Z(gt7 gt7Var, enf enfVar) {
        snf createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = wod.a;
        obtain.writeStrongBinder(gt7Var);
        obtain.writeInt(1);
        enfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<snf> creator = snf.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        snf snfVar = createFromParcel;
        T.recycle();
        return snfVar;
    }
}
