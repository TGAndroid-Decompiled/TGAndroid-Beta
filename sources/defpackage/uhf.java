package defpackage;

import android.os.Parcel;
public final class uhf extends n9d {
    public final bo5 Z(iv7 iv7Var, String str, int i) {
        Parcel R = R();
        vqd.b(R, iv7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        bo5 T = iv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final bo5 a0(iv7 iv7Var, String str, int i) {
        Parcel R = R();
        vqd.b(R, iv7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        bo5 T = iv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final bo5 b0(iv7 iv7Var, String str, boolean z, long j) {
        Parcel R = R();
        vqd.b(R, iv7Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        bo5 T = iv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final bo5 c0(iv7 iv7Var, String str, int i, iv7 iv7Var2) {
        Parcel R = R();
        vqd.b(R, iv7Var);
        R.writeString(str);
        R.writeInt(i);
        vqd.b(R, iv7Var2);
        Parcel P = P(R, 8);
        bo5 T = iv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
