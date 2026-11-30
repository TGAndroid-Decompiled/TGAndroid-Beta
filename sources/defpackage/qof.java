package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qof extends k8d {
    public final yof Z(eu7 eu7Var, kof kofVar) {
        yof createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = cqd.a;
        obtain.writeStrongBinder(eu7Var);
        obtain.writeInt(1);
        kofVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<yof> creator = yof.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        yof yofVar = createFromParcel;
        T.recycle();
        return yofVar;
    }
}
