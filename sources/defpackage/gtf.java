package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gtf extends add {
    public final otf Z(uy7 uy7Var, atf atfVar) {
        otf createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = sud.a;
        obtain.writeStrongBinder(uy7Var);
        obtain.writeInt(1);
        atfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<otf> creator = otf.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        otf otfVar = createFromParcel;
        T.recycle();
        return otfVar;
    }
}
