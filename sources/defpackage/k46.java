package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class k46 extends c4 {
    public static final Parcelable.Creator<k46> CREATOR = new rid((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final q33 d;

    public k46() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k46.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k46)) {
            return false;
        }
        k46 k46Var = (k46) obj;
        if (this.a == k46Var.a && sd1.d(this.b, k46Var.b) && this.c == k46Var.c && sd1.d(this.d, k46Var.d)) {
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
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u2f.l(parcel, 3, this.b);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u2f.k(parcel, 5, this.d, i);
        u2f.s(parcel, r);
    }

    public k46(boolean z, String str, boolean z2, q33 q33Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = q33Var;
    }
}
