package defpackage;

import android.os.Parcel;
public final class o0g extends pqd {
    public final hx5 Z(m68 m68Var, String str, int i, m68 m68Var2) {
        Parcel R = R();
        u7e.b(R, m68Var);
        R.writeString(str);
        R.writeInt(i);
        u7e.b(R, m68Var2);
        Parcel P = P(R, 2);
        hx5 T = m68.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final hx5 a0(m68 m68Var, String str, int i, m68 m68Var2) {
        Parcel R = R();
        u7e.b(R, m68Var);
        R.writeString(str);
        R.writeInt(i);
        u7e.b(R, m68Var2);
        Parcel P = P(R, 3);
        hx5 T = m68.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
