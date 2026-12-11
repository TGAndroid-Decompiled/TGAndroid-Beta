package defpackage;

import android.os.Parcel;
public final class alf extends tcd {
    public final mq5 Z(hy7 hy7Var, String str, int i) {
        Parcel R = R();
        cud.b(R, hy7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        mq5 T = hy7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final mq5 a0(hy7 hy7Var, String str, int i) {
        Parcel R = R();
        cud.b(R, hy7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        mq5 T = hy7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final mq5 b0(hy7 hy7Var, String str, boolean z, long j) {
        Parcel R = R();
        cud.b(R, hy7Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        mq5 T = hy7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final mq5 c0(hy7 hy7Var, String str, int i, hy7 hy7Var2) {
        Parcel R = R();
        cud.b(R, hy7Var);
        R.writeString(str);
        R.writeInt(i);
        cud.b(R, hy7Var2);
        Parcel P = P(R, 8);
        mq5 T = hy7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
