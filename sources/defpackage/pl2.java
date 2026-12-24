package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pl2 extends c4 {
    public static final Parcelable.Creator<pl2> CREATOR = new w47((byte) 28);
    public final int a;
    public final String b;

    public pl2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pl2)) {
            return false;
        }
        pl2 pl2Var = (pl2) obj;
        if (pl2Var.a == this.a && o9f.a(pl2Var.b, this.b)) {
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
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        ucf.l(parcel, 2, this.b);
        ucf.s(parcel, r);
    }
}
