package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class u86 extends c4 {
    public static final Parcelable.Creator<u86> CREATOR = new dpd((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final a63 d;

    public u86() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u86.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u86)) {
            return false;
        }
        u86 u86Var = (u86) obj;
        if (this.a == u86Var.a && ef1.d(this.b, u86Var.b) && this.c == u86Var.c && ef1.d(this.d, u86Var.d)) {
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
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m9f.l(parcel, 3, this.b);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        m9f.k(parcel, 5, this.d, i);
        m9f.s(parcel, r);
    }

    public u86(boolean z, String str, boolean z2, a63 a63Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = a63Var;
    }
}
