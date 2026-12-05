package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class m66 extends c4 {
    public static final Parcelable.Creator<m66> CREATOR = new kmd((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final e53 d;

    public m66() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m66.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m66)) {
            return false;
        }
        m66 m66Var = (m66) obj;
        if (this.a == m66Var.a && re1.d(this.b, m66Var.b) && this.c == m66Var.c && re1.d(this.d, m66Var.d)) {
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
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        q6f.l(parcel, 3, this.b);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        q6f.k(parcel, 5, this.d, i);
        q6f.s(parcel, r);
    }

    public m66(boolean z, String str, boolean z2, e53 e53Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = e53Var;
    }
}
