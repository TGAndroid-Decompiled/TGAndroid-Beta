package defpackage;

import android.os.Parcel;
public final class qof extends led {
    public final hr5 Z(ez7 ez7Var, String str, int i, ez7 ez7Var2) {
        Parcel R = R();
        tvd.b(R, ez7Var);
        R.writeString(str);
        R.writeInt(i);
        tvd.b(R, ez7Var2);
        Parcel P = P(R, 2);
        hr5 T = ez7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final hr5 a0(ez7 ez7Var, String str, int i, ez7 ez7Var2) {
        Parcel R = R();
        tvd.b(R, ez7Var);
        R.writeString(str);
        R.writeInt(i);
        tvd.b(R, ez7Var2);
        Parcel P = P(R, 3);
        hr5 T = ez7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
