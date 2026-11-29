package defpackage;

import android.os.Parcel;
public final class khf extends e7d {
    public final um5 Z(gt7 gt7Var, String str, int i, gt7 gt7Var2) {
        Parcel R = R();
        mod.b(R, gt7Var);
        R.writeString(str);
        R.writeInt(i);
        mod.b(R, gt7Var2);
        Parcel P = P(R, 2);
        um5 T = gt7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final um5 a0(gt7 gt7Var, String str, int i, gt7 gt7Var2) {
        Parcel R = R();
        mod.b(R, gt7Var);
        R.writeString(str);
        R.writeInt(i);
        mod.b(R, gt7Var2);
        Parcel P = P(R, 3);
        um5 T = gt7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
