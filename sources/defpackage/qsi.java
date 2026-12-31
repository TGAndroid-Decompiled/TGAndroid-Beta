package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qsi extends ycg {
    public final ysi Z(nw7 nw7Var, ksi ksiVar) {
        ysi createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = lug.a;
        obtain.writeStrongBinder(nw7Var);
        obtain.writeInt(1);
        ksiVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<ysi> creator = ysi.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        ysi ysiVar = createFromParcel;
        T.recycle();
        return ysiVar;
    }
}
