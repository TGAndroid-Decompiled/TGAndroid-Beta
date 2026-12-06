package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nsf extends hcd {
    public final vsf Z(px7 px7Var, hsf hsfVar) {
        vsf createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = aud.a;
        obtain.writeStrongBinder(px7Var);
        obtain.writeInt(1);
        hsfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<vsf> creator = vsf.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        vsf vsfVar = createFromParcel;
        T.recycle();
        return vsfVar;
    }
}
