package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class hf6 extends c4 {
    public static final Parcelable.Creator<hf6> CREATOR = new u0e((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final f83 d;

    public hf6() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf6.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hf6)) {
            return false;
        }
        hf6 hf6Var = (hf6) obj;
        if (this.a == hf6Var.a && tg1.d(this.b, hf6Var.b) && this.c == hf6Var.c && tg1.d(this.d, hf6Var.d)) {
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
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        nlf.l(parcel, 3, this.b);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        nlf.k(parcel, 5, this.d, i);
        nlf.s(parcel, r);
    }

    public hf6(boolean z, String str, boolean z2, f83 f83Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = f83Var;
    }
}
