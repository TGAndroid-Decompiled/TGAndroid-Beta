package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bvf extends ued {
    public final jvf Z(hz7 hz7Var, vuf vufVar) {
        jvf createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = nwd.a;
        obtain.writeStrongBinder(hz7Var);
        obtain.writeInt(1);
        vufVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<jvf> creator = jvf.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        jvf jvfVar = createFromParcel;
        T.recycle();
        return jvfVar;
    }
}
