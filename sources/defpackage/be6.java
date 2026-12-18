package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class be6 extends c4 {
    public static final Parcelable.Creator<be6> CREATOR = new pzd((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final d73 d;

    public be6() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be6.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof be6)) {
            return false;
        }
        be6 be6Var = (be6) obj;
        if (this.a == be6Var.a && vf1.d(this.b, be6Var.b) && this.c == be6Var.c && vf1.d(this.d, be6Var.d)) {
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
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        hkf.l(parcel, 3, this.b);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        hkf.k(parcel, 5, this.d, i);
        hkf.s(parcel, r);
    }

    public be6(boolean z, String str, boolean z2, d73 d73Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = d73Var;
    }
}
