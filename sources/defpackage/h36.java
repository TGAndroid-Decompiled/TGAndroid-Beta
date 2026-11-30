package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class h36 extends c4 {
    public static final Parcelable.Creator<h36> CREATOR = new zgd((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final o33 d;

    public h36() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h36.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h36)) {
            return false;
        }
        h36 h36Var = (h36) obj;
        if (this.a == h36Var.a && sd1.d(this.b, h36Var.b) && this.c == h36Var.c && sd1.d(this.d, h36Var.d)) {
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
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        a1f.l(parcel, 3, this.b);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        a1f.k(parcel, 5, this.d, i);
        a1f.s(parcel, r);
    }

    public h36(boolean z, String str, boolean z2, o33 o33Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = o33Var;
    }
}
