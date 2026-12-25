package defpackage;

import android.os.Parcel;
public final class qyf extends pqd {
    public final hx5 Z(m68 m68Var, String str, int i) {
        Parcel R = R();
        u7e.b(R, m68Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        hx5 T = m68.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final hx5 a0(m68 m68Var, String str, int i) {
        Parcel R = R();
        u7e.b(R, m68Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        hx5 T = m68.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final hx5 b0(m68 m68Var, String str, boolean z, long j) {
        Parcel R = R();
        u7e.b(R, m68Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        hx5 T = m68.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final hx5 c0(m68 m68Var, String str, int i, m68 m68Var2) {
        Parcel R = R();
        u7e.b(R, m68Var);
        R.writeString(str);
        R.writeInt(i);
        u7e.b(R, m68Var2);
        Parcel P = P(R, 8);
        hx5 T = m68.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
