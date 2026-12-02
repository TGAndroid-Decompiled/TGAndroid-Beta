package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class c66 extends c4 {
    public static final Parcelable.Creator<c66> CREATOR = new vkd((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final e53 d;

    public c66() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c66.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c66)) {
            return false;
        }
        c66 c66Var = (c66) obj;
        if (this.a == c66Var.a && qe1.d(this.b, c66Var.b) && this.c == c66Var.c && qe1.d(this.d, c66Var.d)) {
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
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        w4f.l(parcel, 3, this.b);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        w4f.k(parcel, 5, this.d, i);
        w4f.s(parcel, r);
    }

    public c66(boolean z, String str, boolean z2, e53 e53Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = e53Var;
    }
}
