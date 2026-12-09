package defpackage;

import android.os.Parcel;
public final class ilf extends add {
    public final nq5 Z(uy7 uy7Var, String str, int i) {
        Parcel R = R();
        iud.b(R, uy7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        nq5 T = uy7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final nq5 a0(uy7 uy7Var, String str, int i) {
        Parcel R = R();
        iud.b(R, uy7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        nq5 T = uy7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final nq5 b0(uy7 uy7Var, String str, boolean z, long j) {
        Parcel R = R();
        iud.b(R, uy7Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        nq5 T = uy7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final nq5 c0(uy7 uy7Var, String str, int i, uy7 uy7Var2) {
        Parcel R = R();
        iud.b(R, uy7Var);
        R.writeString(str);
        R.writeInt(i);
        iud.b(R, uy7Var2);
        Parcel P = P(R, 8);
        nq5 T = uy7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
