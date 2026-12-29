package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class e96 extends c4 {
    public static final Parcelable.Creator<e96> CREATOR = new mfg((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final d53 d;

    public e96() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e96.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e96)) {
            return false;
        }
        e96 e96Var = (e96) obj;
        if (this.a == e96Var.a && hf1.d(this.b, e96Var.b) && this.c == e96Var.c && hf1.d(this.d, e96Var.d)) {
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
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        n0i.l(parcel, 3, this.b);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        n0i.k(parcel, 5, this.d, i);
        n0i.s(parcel, r);
    }

    public e96(boolean z, String str, boolean z2, d53 d53Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = d53Var;
    }
}
