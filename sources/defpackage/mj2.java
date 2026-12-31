package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mj2 extends e4 {
    public static final Parcelable.Creator<mj2> CREATOR = new a17((byte) 28);
    public final int a;
    public final String b;

    public mj2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mj2)) {
            return false;
        }
        mj2 mj2Var = (mj2) obj;
        if (mj2Var.a == this.a && t5i.a(mj2Var.b, this.b)) {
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
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.l(parcel, 2, this.b);
        o8i.s(parcel, r);
    }
}
