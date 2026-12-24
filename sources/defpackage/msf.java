package defpackage;

import android.os.Parcel;
public final class msf extends iid {
    public final xr5 Z(o08 o08Var, String str, int i, o08 o08Var2) {
        Parcel R = R();
        rzd.b(R, o08Var);
        R.writeString(str);
        R.writeInt(i);
        rzd.b(R, o08Var2);
        Parcel P = P(R, 2);
        xr5 T = o08.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final xr5 a0(o08 o08Var, String str, int i, o08 o08Var2) {
        Parcel R = R();
        rzd.b(R, o08Var);
        R.writeString(str);
        R.writeInt(i);
        rzd.b(R, o08Var2);
        Parcel P = P(R, 3);
        xr5 T = o08.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
