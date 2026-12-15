package defpackage;

import android.os.Parcel;
public final class gnf extends yed {
    public final mr5 Z(kz7 kz7Var, String str, int i) {
        Parcel R = R();
        hwd.b(R, kz7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        mr5 T = kz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final mr5 a0(kz7 kz7Var, String str, int i) {
        Parcel R = R();
        hwd.b(R, kz7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        mr5 T = kz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final mr5 b0(kz7 kz7Var, String str, boolean z, long j) {
        Parcel R = R();
        hwd.b(R, kz7Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        mr5 T = kz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final mr5 c0(kz7 kz7Var, String str, int i, kz7 kz7Var2) {
        Parcel R = R();
        hwd.b(R, kz7Var);
        R.writeString(str);
        R.writeInt(i);
        hwd.b(R, kz7Var2);
        Parcel P = P(R, 8);
        mr5 T = kz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
