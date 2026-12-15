package defpackage;

import android.os.Parcel;
public final class epf extends yed {
    public final mr5 Z(kz7 kz7Var, String str, int i, kz7 kz7Var2) {
        Parcel R = R();
        hwd.b(R, kz7Var);
        R.writeString(str);
        R.writeInt(i);
        hwd.b(R, kz7Var2);
        Parcel P = P(R, 2);
        mr5 T = kz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final mr5 a0(kz7 kz7Var, String str, int i, kz7 kz7Var2) {
        Parcel R = R();
        hwd.b(R, kz7Var);
        R.writeString(str);
        R.writeInt(i);
        hwd.b(R, kz7Var2);
        Parcel P = P(R, 3);
        mr5 T = kz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
