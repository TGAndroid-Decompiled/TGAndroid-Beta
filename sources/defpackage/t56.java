package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class t56 extends e4 {
    public static final Parcelable.Creator<t56> CREATOR = new bng((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final o33 d;

    public t56() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t56.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t56)) {
            return false;
        }
        t56 t56Var = (t56) obj;
        if (this.a == t56Var.a && se1.d(this.b, t56Var.b) && this.c == t56Var.c && se1.d(this.d, t56Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b, Boolean.valueOf(this.c), this.d});
    }

    public final String toString() {
        return "LaunchOptions(relaunchIfRunning=" + this.a + ", language=" + this.b + ", androidReceiverCompatible: " + this.c + ")";
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        o8i.l(parcel, 3, this.b);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        o8i.k(parcel, 5, this.d, i);
        o8i.s(parcel, r);
    }

    public t56(boolean z, String str, boolean z2, o33 o33Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = o33Var;
    }
}
