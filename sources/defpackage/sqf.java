package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sqf extends mad {
    public final arf Z(yv7 yv7Var, mqf mqfVar) {
        arf createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = fsd.a;
        obtain.writeStrongBinder(yv7Var);
        obtain.writeInt(1);
        mqfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<arf> creator = arf.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        arf arfVar = createFromParcel;
        T.recycle();
        return arfVar;
    }
}
