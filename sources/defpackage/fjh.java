package defpackage;

import android.os.Parcel;
public final class fjh extends ebf {
    public final cx5 Z(v68 v68Var, String str, int i) {
        Parcel R = R();
        ksf.b(R, v68Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        cx5 T = v68.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final cx5 a0(v68 v68Var, String str, int i) {
        Parcel R = R();
        ksf.b(R, v68Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        cx5 T = v68.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final cx5 b0(v68 v68Var, String str, boolean z, long j) {
        Parcel R = R();
        ksf.b(R, v68Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        cx5 T = v68.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final cx5 c0(v68 v68Var, String str, int i, v68 v68Var2) {
        Parcel R = R();
        ksf.b(R, v68Var);
        R.writeString(str);
        R.writeInt(i);
        ksf.b(R, v68Var2);
        Parcel P = P(R, 8);
        cx5 T = v68.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
