package defpackage;

import android.os.Parcel;
public final class lbi extends o1g {
    public final nr5 Z(oz7 oz7Var, String str, int i, oz7 oz7Var2) {
        Parcel R = R();
        sig.b(R, oz7Var);
        R.writeString(str);
        R.writeInt(i);
        sig.b(R, oz7Var2);
        Parcel P = P(R, 2);
        nr5 T = oz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final nr5 a0(oz7 oz7Var, String str, int i, oz7 oz7Var2) {
        Parcel R = R();
        sig.b(R, oz7Var);
        R.writeString(str);
        R.writeInt(i);
        sig.b(R, oz7Var2);
        Parcel P = P(R, 3);
        nr5 T = oz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
