package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dvf extends wed {
    public final lvf Z(iz7 iz7Var, xuf xufVar) {
        lvf createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = pwd.a;
        obtain.writeStrongBinder(iz7Var);
        obtain.writeInt(1);
        xufVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<lvf> creator = lvf.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        lvf lvfVar = createFromParcel;
        T.recycle();
        return lvfVar;
    }
}
