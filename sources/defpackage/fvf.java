package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fvf extends yed {
    public final nvf Z(kz7 kz7Var, zuf zufVar) {
        nvf createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = rwd.a;
        obtain.writeStrongBinder(kz7Var);
        obtain.writeInt(1);
        zufVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<nvf> creator = nvf.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        nvf nvfVar = createFromParcel;
        T.recycle();
        return nvfVar;
    }
}
