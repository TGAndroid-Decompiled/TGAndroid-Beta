package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ruf extends led {
    public final zuf Z(ez7 ez7Var, luf lufVar) {
        zuf createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = dwd.a;
        obtain.writeStrongBinder(ez7Var);
        obtain.writeInt(1);
        lufVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<zuf> creator = zuf.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        zuf zufVar = createFromParcel;
        T.recycle();
        return zufVar;
    }
}
