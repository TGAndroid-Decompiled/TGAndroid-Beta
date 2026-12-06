package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class r66 extends c4 {
    public static final Parcelable.Creator<r66> CREATOR = new pmd((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final i53 d;

    public r66() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r66.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r66)) {
            return false;
        }
        r66 r66Var = (r66) obj;
        if (this.a == r66Var.a && we1.d(this.b, r66Var.b) && this.c == r66Var.c && we1.d(this.d, r66Var.d)) {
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
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u6f.l(parcel, 3, this.b);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u6f.k(parcel, 5, this.d, i);
        u6f.s(parcel, r);
    }

    public r66(boolean z, String str, boolean z2, i53 i53Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = i53Var;
    }
}
