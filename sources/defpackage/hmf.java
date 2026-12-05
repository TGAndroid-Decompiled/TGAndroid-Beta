package defpackage;

import android.os.Parcel;
public final class hmf extends bcd {
    public final dp5 Z(ix7 ix7Var, String str, int i, ix7 ix7Var2) {
        Parcel R = R();
        ltd.b(R, ix7Var);
        R.writeString(str);
        R.writeInt(i);
        ltd.b(R, ix7Var2);
        Parcel P = P(R, 2);
        dp5 T = ix7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final dp5 a0(ix7 ix7Var, String str, int i, ix7 ix7Var2) {
        Parcel R = R();
        ltd.b(R, ix7Var);
        R.writeString(str);
        R.writeInt(i);
        ltd.b(R, ix7Var2);
        Parcel P = P(R, 3);
        dp5 T = ix7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
