package defpackage;

import android.os.Parcel;
public final class gdi extends i5g {
    public final pr5 Z(u08 u08Var, String str, int i) {
        Parcel R = R();
        mmg.b(R, u08Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        pr5 T = u08.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final pr5 a0(u08 u08Var, String str, int i) {
        Parcel R = R();
        mmg.b(R, u08Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        pr5 T = u08.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final pr5 b0(u08 u08Var, String str, boolean z, long j) {
        Parcel R = R();
        mmg.b(R, u08Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        pr5 T = u08.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final pr5 c0(u08 u08Var, String str, int i, u08 u08Var2) {
        Parcel R = R();
        mmg.b(R, u08Var);
        R.writeString(str);
        R.writeInt(i);
        mmg.b(R, u08Var2);
        Parcel P = P(R, 8);
        pr5 T = u08.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
