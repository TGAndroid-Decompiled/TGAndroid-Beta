package defpackage;

import android.os.Parcel;
public final class apf extends ued {
    public final jr5 Z(hz7 hz7Var, String str, int i, hz7 hz7Var2) {
        Parcel R = R();
        dwd.b(R, hz7Var);
        R.writeString(str);
        R.writeInt(i);
        dwd.b(R, hz7Var2);
        Parcel P = P(R, 2);
        jr5 T = hz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final jr5 a0(hz7 hz7Var, String str, int i, hz7 hz7Var2) {
        Parcel R = R();
        dwd.b(R, hz7Var);
        R.writeString(str);
        R.writeInt(i);
        dwd.b(R, hz7Var2);
        Parcel P = P(R, 3);
        jr5 T = hz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
