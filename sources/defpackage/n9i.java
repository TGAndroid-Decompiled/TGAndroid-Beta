package defpackage;

import android.os.Parcel;
public final class n9i extends o1g {
    public final nr5 Z(oz7 oz7Var, String str, int i) {
        Parcel R = R();
        sig.b(R, oz7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        nr5 T = oz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final nr5 a0(oz7 oz7Var, String str, int i) {
        Parcel R = R();
        sig.b(R, oz7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        nr5 T = oz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final nr5 b0(oz7 oz7Var, String str, boolean z, long j) {
        Parcel R = R();
        sig.b(R, oz7Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        nr5 T = oz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final nr5 c0(oz7 oz7Var, String str, int i, oz7 oz7Var2) {
        Parcel R = R();
        sig.b(R, oz7Var);
        R.writeString(str);
        R.writeInt(i);
        sig.b(R, oz7Var2);
        Parcel P = P(R, 8);
        nr5 T = oz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
