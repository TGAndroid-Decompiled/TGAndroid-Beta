package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class erh extends ebf {
    public final mrh Z(v68 v68Var, yqh yqhVar) {
        mrh createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = usf.a;
        obtain.writeStrongBinder(v68Var);
        obtain.writeInt(1);
        yqhVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<mrh> creator = mrh.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        mrh mrhVar = createFromParcel;
        T.recycle();
        return mrhVar;
    }
}
