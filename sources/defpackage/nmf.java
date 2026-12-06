package defpackage;

import android.os.Parcel;
public final class nmf extends hcd {
    public final jp5 Z(px7 px7Var, String str, int i, px7 px7Var2) {
        Parcel R = R();
        qtd.b(R, px7Var);
        R.writeString(str);
        R.writeInt(i);
        qtd.b(R, px7Var2);
        Parcel P = P(R, 2);
        jp5 T = px7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final jp5 a0(px7 px7Var, String str, int i, px7 px7Var2) {
        Parcel R = R();
        qtd.b(R, px7Var);
        R.writeString(str);
        R.writeInt(i);
        qtd.b(R, px7Var2);
        Parcel P = P(R, 3);
        jp5 T = px7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
