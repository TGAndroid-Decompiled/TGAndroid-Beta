package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tqf extends nad {
    public final brf Z(zv7 zv7Var, nqf nqfVar) {
        brf createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = gsd.a;
        obtain.writeStrongBinder(zv7Var);
        obtain.writeInt(1);
        nqfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<brf> creator = brf.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        brf brfVar = createFromParcel;
        T.recycle();
        return brfVar;
    }
}
