package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ppf extends k9d {
    public final xpf Z(fv7 fv7Var, jpf jpfVar) {
        xpf createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = crd.a;
        obtain.writeStrongBinder(fv7Var);
        obtain.writeInt(1);
        jpfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<xpf> creator = xpf.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        xpf xpfVar = createFromParcel;
        T.recycle();
        return xpfVar;
    }
}
