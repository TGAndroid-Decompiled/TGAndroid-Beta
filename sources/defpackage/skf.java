package defpackage;

import android.os.Parcel;
public final class skf extends mad {
    public final wo5 Z(zv7 zv7Var, String str, int i, zv7 zv7Var2) {
        Parcel R = R();
        vrd.b(R, zv7Var);
        R.writeString(str);
        R.writeInt(i);
        vrd.b(R, zv7Var2);
        Parcel P = P(R, 2);
        wo5 T = zv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final wo5 a0(zv7 zv7Var, String str, int i, zv7 zv7Var2) {
        Parcel R = R();
        vrd.b(R, zv7Var);
        R.writeString(str);
        R.writeInt(i);
        vrd.b(R, zv7Var2);
        Parcel P = P(R, 3);
        wo5 T = zv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
