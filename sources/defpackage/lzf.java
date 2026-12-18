package defpackage;

import android.os.Parcel;
public final class lzf extends kpd {
    public final ew5 Z(l58 l58Var, String str, int i, l58 l58Var2) {
        Parcel R = R();
        o6e.b(R, l58Var);
        R.writeString(str);
        R.writeInt(i);
        o6e.b(R, l58Var2);
        Parcel P = P(R, 2);
        ew5 T = l58.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final ew5 a0(l58 l58Var, String str, int i, l58 l58Var2) {
        Parcel R = R();
        o6e.b(R, l58Var);
        R.writeString(str);
        R.writeInt(i);
        o6e.b(R, l58Var2);
        Parcel P = P(R, 3);
        ew5 T = l58.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
