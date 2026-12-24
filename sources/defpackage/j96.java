package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class j96 extends c4 {
    public static final Parcelable.Creator<j96> CREATOR = new psd((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final v53 d;

    public j96() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j96.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j96)) {
            return false;
        }
        j96 j96Var = (j96) obj;
        if (this.a == j96Var.a && af1.d(this.b, j96Var.b) && this.c == j96Var.c && af1.d(this.d, j96Var.d)) {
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
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        ucf.l(parcel, 3, this.b);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        ucf.k(parcel, 5, this.d, i);
        ucf.s(parcel, r);
    }

    public j96(boolean z, String str, boolean z2, v53 v53Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = v53Var;
    }
}
