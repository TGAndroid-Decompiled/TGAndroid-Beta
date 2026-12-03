package defpackage;

import android.os.Parcel;
public final class uif extends mad {
    public final wo5 Z(zv7 zv7Var, String str, int i) {
        Parcel R = R();
        vrd.b(R, zv7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        wo5 T = zv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final wo5 a0(zv7 zv7Var, String str, int i) {
        Parcel R = R();
        vrd.b(R, zv7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        wo5 T = zv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final wo5 b0(zv7 zv7Var, String str, boolean z, long j) {
        Parcel R = R();
        vrd.b(R, zv7Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        wo5 T = zv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final wo5 c0(zv7 zv7Var, String str, int i, zv7 zv7Var2) {
        Parcel R = R();
        vrd.b(R, zv7Var);
        R.writeString(str);
        R.writeInt(i);
        vrd.b(R, zv7Var2);
        Parcel P = P(R, 8);
        wo5 T = zv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
