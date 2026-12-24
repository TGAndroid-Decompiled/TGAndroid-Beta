package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class kf6 extends c4 {
    public static final Parcelable.Creator<kf6> CREATOR = new d2e((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final h83 d;

    public kf6() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf6.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kf6)) {
            return false;
        }
        kf6 kf6Var = (kf6) obj;
        if (this.a == kf6Var.a && vg1.d(this.b, kf6Var.b) && this.c == kf6Var.c && vg1.d(this.d, kf6Var.d)) {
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
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        umf.l(parcel, 3, this.b);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        umf.k(parcel, 5, this.d, i);
        umf.s(parcel, r);
    }

    public kf6(boolean z, String str, boolean z2, h83 h83Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = h83Var;
    }
}
