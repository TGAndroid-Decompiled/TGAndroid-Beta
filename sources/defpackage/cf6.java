package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class cf6 extends c4 {
    public static final Parcelable.Creator<cf6> CREATOR = new klf((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final y73 d;

    public cf6() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf6.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cf6)) {
            return false;
        }
        cf6 cf6Var = (cf6) obj;
        if (this.a == cf6Var.a && pg1.d(this.b, cf6Var.b) && this.c == cf6Var.c && pg1.d(this.d, cf6Var.d)) {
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
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        g6h.l(parcel, 3, this.b);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        g6h.k(parcel, 5, this.d, i);
        g6h.s(parcel, r);
    }

    public cf6(boolean z, String str, boolean z2, y73 y73Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = y73Var;
    }
}
