package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class l5g extends kpd {
    public final t5g Z(l58 l58Var, f5g f5gVar) {
        t5g createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = y6e.a;
        obtain.writeStrongBinder(l58Var);
        obtain.writeInt(1);
        f5gVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<t5g> creator = t5g.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        t5g t5gVar = createFromParcel;
        T.recycle();
        return t5gVar;
    }
}
