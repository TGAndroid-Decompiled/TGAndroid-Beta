package defpackage;

import android.os.Parcel;
public final class pkf extends hcd {
    public final jp5 Z(px7 px7Var, String str, int i) {
        Parcel R = R();
        qtd.b(R, px7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        jp5 T = px7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final jp5 a0(px7 px7Var, String str, int i) {
        Parcel R = R();
        qtd.b(R, px7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        jp5 T = px7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final jp5 b0(px7 px7Var, String str, boolean z, long j) {
        Parcel R = R();
        qtd.b(R, px7Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        jp5 T = px7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final jp5 c0(px7 px7Var, String str, int i, px7 px7Var2) {
        Parcel R = R();
        qtd.b(R, px7Var);
        R.writeString(str);
        R.writeInt(i);
        qtd.b(R, px7Var2);
        Parcel P = P(R, 8);
        jp5 T = px7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
