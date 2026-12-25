package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class o6g extends pqd {
    public final w6g Z(m68 m68Var, i6g i6gVar) {
        w6g createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = e8e.a;
        obtain.writeStrongBinder(m68Var);
        obtain.writeInt(1);
        i6gVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<w6g> creator = w6g.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        w6g w6gVar = createFromParcel;
        T.recycle();
        return w6gVar;
    }
}
