package defpackage;

import android.os.Parcel;
public final class vhf extends o9d {
    public final ao5 Z(jv7 jv7Var, String str, int i) {
        Parcel R = R();
        wqd.b(R, jv7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        ao5 T = jv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final ao5 a0(jv7 jv7Var, String str, int i) {
        Parcel R = R();
        wqd.b(R, jv7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        ao5 T = jv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final ao5 b0(jv7 jv7Var, String str, boolean z, long j) {
        Parcel R = R();
        wqd.b(R, jv7Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        ao5 T = jv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final ao5 c0(jv7 jv7Var, String str, int i, jv7 jv7Var2) {
        Parcel R = R();
        wqd.b(R, jv7Var);
        R.writeString(str);
        R.writeInt(i);
        wqd.b(R, jv7Var2);
        Parcel P = P(R, 8);
        ao5 T = jv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
