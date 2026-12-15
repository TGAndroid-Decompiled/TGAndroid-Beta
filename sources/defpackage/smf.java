package defpackage;

import android.os.Parcel;
public final class smf extends led {
    public final hr5 Z(ez7 ez7Var, String str, int i) {
        Parcel R = R();
        tvd.b(R, ez7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        hr5 T = ez7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final hr5 a0(ez7 ez7Var, String str, int i) {
        Parcel R = R();
        tvd.b(R, ez7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        hr5 T = ez7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final hr5 b0(ez7 ez7Var, String str, boolean z, long j) {
        Parcel R = R();
        tvd.b(R, ez7Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        hr5 T = ez7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final hr5 c0(ez7 ez7Var, String str, int i, ez7 ez7Var2) {
        Parcel R = R();
        tvd.b(R, ez7Var);
        R.writeString(str);
        R.writeInt(i);
        tvd.b(R, ez7Var2);
        Parcel P = P(R, 8);
        hr5 T = ez7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
