package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lhi extends o1g {
    public final thi Z(oz7 oz7Var, fhi fhiVar) {
        thi createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = cjg.a;
        obtain.writeStrongBinder(oz7Var);
        obtain.writeInt(1);
        fhiVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<thi> creator = thi.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        thi thiVar = createFromParcel;
        T.recycle();
        return thiVar;
    }
}
