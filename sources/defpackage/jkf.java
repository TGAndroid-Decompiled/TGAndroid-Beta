package defpackage;

import android.os.Parcel;
public final class jkf extends bcd {
    public final dp5 Z(ix7 ix7Var, String str, int i) {
        Parcel R = R();
        ltd.b(R, ix7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        dp5 T = ix7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final dp5 a0(ix7 ix7Var, String str, int i) {
        Parcel R = R();
        ltd.b(R, ix7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        dp5 T = ix7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final dp5 b0(ix7 ix7Var, String str, boolean z, long j) {
        Parcel R = R();
        ltd.b(R, ix7Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        dp5 T = ix7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final dp5 c0(ix7 ix7Var, String str, int i, ix7 ix7Var2) {
        Parcel R = R();
        ltd.b(R, ix7Var);
        R.writeString(str);
        R.writeInt(i);
        ltd.b(R, ix7Var2);
        Parcel P = P(R, 8);
        dp5 T = ix7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
