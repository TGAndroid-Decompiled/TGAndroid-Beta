package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class b66 extends c4 {
    public static final Parcelable.Creator<b66> CREATOR = new ukd((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final e53 d;

    public b66() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b66.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b66)) {
            return false;
        }
        b66 b66Var = (b66) obj;
        if (this.a == b66Var.a && qe1.d(this.b, b66Var.b) && this.c == b66Var.c && qe1.d(this.d, b66Var.d)) {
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
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        v4f.l(parcel, 3, this.b);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        v4f.k(parcel, 5, this.d, i);
        v4f.s(parcel, r);
    }

    public b66(boolean z, String str, boolean z2, e53 e53Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = e53Var;
    }
}
