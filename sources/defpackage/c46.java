package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class c46 extends c4 {
    public static final Parcelable.Creator<c46> CREATOR = new lhd((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final m43 d;

    public c46() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c46.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c46)) {
            return false;
        }
        c46 c46Var = (c46) obj;
        if (this.a == c46Var.a && re1.d(this.b, c46Var.b) && this.c == c46Var.c && re1.d(this.d, c46Var.d)) {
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
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m1f.l(parcel, 3, this.b);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        m1f.k(parcel, 5, this.d, i);
        m1f.s(parcel, r);
    }

    public c46(boolean z, String str, boolean z2, m43 m43Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = m43Var;
    }
}
