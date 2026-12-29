package defpackage;

import android.os.Parcel;
public final class ffi extends i5g {
    public final pr5 Z(u08 u08Var, String str, int i, u08 u08Var2) {
        Parcel R = R();
        mmg.b(R, u08Var);
        R.writeString(str);
        R.writeInt(i);
        mmg.b(R, u08Var2);
        Parcel P = P(R, 2);
        pr5 T = u08.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final pr5 a0(u08 u08Var, String str, int i, u08 u08Var2) {
        Parcel R = R();
        mmg.b(R, u08Var);
        R.writeString(str);
        R.writeInt(i);
        mmg.b(R, u08Var2);
        Parcel P = P(R, 3);
        pr5 T = u08.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
