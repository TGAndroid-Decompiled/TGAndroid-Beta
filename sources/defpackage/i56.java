package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class i56 extends c4 {
    public static final Parcelable.Creator<i56> CREATOR = new ujd((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final l43 d;

    public i56() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i56.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i56)) {
            return false;
        }
        i56 i56Var = (i56) obj;
        if (this.a == i56Var.a && ee1.d(this.b, i56Var.b) && this.c == i56Var.c && ee1.d(this.d, i56Var.d)) {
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
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        x3f.l(parcel, 3, this.b);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        x3f.k(parcel, 5, this.d, i);
        x3f.s(parcel, r);
    }

    public i56(boolean z, String str, boolean z2, l43 l43Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = l43Var;
    }
}
