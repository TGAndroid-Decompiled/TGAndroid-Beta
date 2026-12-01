package defpackage;

import android.os.Parcel;
public final class rhf extends k9d {
    public final ao5 Z(fv7 fv7Var, String str, int i) {
        Parcel R = R();
        sqd.b(R, fv7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        ao5 T = fv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final ao5 a0(fv7 fv7Var, String str, int i) {
        Parcel R = R();
        sqd.b(R, fv7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        ao5 T = fv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final ao5 b0(fv7 fv7Var, String str, boolean z, long j) {
        Parcel R = R();
        sqd.b(R, fv7Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        ao5 T = fv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final ao5 c0(fv7 fv7Var, String str, int i, fv7 fv7Var2) {
        Parcel R = R();
        sqd.b(R, fv7Var);
        R.writeString(str);
        R.writeInt(i);
        sqd.b(R, fv7Var2);
        Parcel P = P(R, 8);
        ao5 T = fv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
