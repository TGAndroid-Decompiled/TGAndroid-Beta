package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nyf extends iid {
    public final vyf Z(o08 o08Var, hyf hyfVar) {
        vyf createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = c0e.a;
        obtain.writeStrongBinder(o08Var);
        obtain.writeInt(1);
        hyfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<vyf> creator = vyf.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        vyf vyfVar = createFromParcel;
        T.recycle();
        return vyfVar;
    }
}
