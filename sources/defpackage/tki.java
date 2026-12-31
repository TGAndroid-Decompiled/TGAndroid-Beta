package defpackage;

import android.os.Parcel;
public final class tki extends ycg {
    public final jo5 Z(nw7 nw7Var, String str, int i) {
        Parcel R = R();
        bug.b(R, nw7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        jo5 T = nw7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final jo5 a0(nw7 nw7Var, String str, int i) {
        Parcel R = R();
        bug.b(R, nw7Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        jo5 T = nw7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final jo5 b0(nw7 nw7Var, String str, boolean z, long j) {
        Parcel R = R();
        bug.b(R, nw7Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        jo5 T = nw7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final jo5 c0(nw7 nw7Var, String str, int i, nw7 nw7Var2) {
        Parcel R = R();
        bug.b(R, nw7Var);
        R.writeString(str);
        R.writeInt(i);
        bug.b(R, nw7Var2);
        Parcel P = P(R, 8);
        jo5 T = nw7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
