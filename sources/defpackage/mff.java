package defpackage;

import android.os.Parcel;
public final class mff extends e7d {
    public final um5 Z(gt7 gt7Var, String str, int i) {
        Parcel R = R();
        mod.b(R, gt7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        um5 T = gt7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final um5 a0(gt7 gt7Var, String str, int i) {
        Parcel R = R();
        mod.b(R, gt7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        um5 T = gt7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final um5 b0(gt7 gt7Var, String str, boolean z, long j) {
        Parcel R = R();
        mod.b(R, gt7Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        um5 T = gt7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final um5 c0(gt7 gt7Var, String str, int i, gt7 gt7Var2) {
        Parcel R = R();
        mod.b(R, gt7Var);
        R.writeString(str);
        R.writeInt(i);
        mod.b(R, gt7Var2);
        Parcel P = P(R, 8);
        um5 T = gt7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
