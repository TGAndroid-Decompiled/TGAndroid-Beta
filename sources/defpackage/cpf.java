package defpackage;

import android.os.Parcel;
public final class cpf extends wed {
    public final kr5 Z(iz7 iz7Var, String str, int i, iz7 iz7Var2) {
        Parcel R = R();
        fwd.b(R, iz7Var);
        R.writeString(str);
        R.writeInt(i);
        fwd.b(R, iz7Var2);
        Parcel P = P(R, 2);
        kr5 T = iz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final kr5 a0(iz7 iz7Var, String str, int i, iz7 iz7Var2) {
        Parcel R = R();
        fwd.b(R, iz7Var);
        R.writeString(str);
        R.writeInt(i);
        fwd.b(R, iz7Var2);
        Parcel P = P(R, 3);
        kr5 T = iz7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
