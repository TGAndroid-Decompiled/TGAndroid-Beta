package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class h56 extends c4 {
    public static final Parcelable.Creator<h56> CREATOR = new vjd((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final l43 d;

    public h56() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h56.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h56)) {
            return false;
        }
        h56 h56Var = (h56) obj;
        if (this.a == h56Var.a && ee1.d(this.b, h56Var.b) && this.c == h56Var.c && ee1.d(this.d, h56Var.d)) {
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
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        y3f.l(parcel, 3, this.b);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        y3f.k(parcel, 5, this.d, i);
        y3f.s(parcel, r);
    }

    public h56(boolean z, String str, boolean z2, l43 l43Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = l43Var;
    }
}
