package defpackage;

import android.os.Parcel;
public final class skf extends mad {
    public final uo5 Z(yv7 yv7Var, String str, int i, yv7 yv7Var2) {
        Parcel R = R();
        vrd.b(R, yv7Var);
        R.writeString(str);
        R.writeInt(i);
        vrd.b(R, yv7Var2);
        Parcel P = P(R, 2);
        uo5 T = yv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final uo5 a0(yv7 yv7Var, String str, int i, yv7 yv7Var2) {
        Parcel R = R();
        vrd.b(R, yv7Var);
        R.writeString(str);
        R.writeInt(i);
        vrd.b(R, yv7Var2);
        Parcel P = P(R, 3);
        uo5 T = yv7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
