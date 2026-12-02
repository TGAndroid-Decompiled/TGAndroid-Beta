package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uk2 extends c4 {
    public static final Parcelable.Creator<uk2> CREATOR = new j17((byte) 28);
    public final int a;
    public final String b;

    public uk2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uk2)) {
            return false;
        }
        uk2 uk2Var = (uk2) obj;
        if (uk2Var.a == this.a && q1f.a(uk2Var.b, this.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        int i = this.a;
        int length = String.valueOf(i).length();
        String str = this.b;
        StringBuilder sb = new StringBuilder(length + 1 + String.valueOf(str).length());
        sb.append(i);
        sb.append(":");
        sb.append(str);
        return sb.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.l(parcel, 2, this.b);
        w4f.s(parcel, r);
    }
}
