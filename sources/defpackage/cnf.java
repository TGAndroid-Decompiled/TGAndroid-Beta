package defpackage;

import android.os.Parcel;
public final class cnf extends ued {
    public final jr5 Z(hz7 hz7Var, String str, int i) {
        Parcel R = R();
        dwd.b(R, hz7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        jr5 T = hz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final jr5 a0(hz7 hz7Var, String str, int i) {
        Parcel R = R();
        dwd.b(R, hz7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        jr5 T = hz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final jr5 b0(hz7 hz7Var, String str, boolean z, long j) {
        Parcel R = R();
        dwd.b(R, hz7Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        jr5 T = hz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final jr5 c0(hz7 hz7Var, String str, int i, hz7 hz7Var2) {
        Parcel R = R();
        dwd.b(R, hz7Var);
        R.writeString(str);
        R.writeInt(i);
        dwd.b(R, hz7Var2);
        Parcel P = P(R, 8);
        jr5 T = hz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
