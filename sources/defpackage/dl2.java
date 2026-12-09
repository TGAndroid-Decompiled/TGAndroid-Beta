package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dl2 extends c4 {
    public static final Parcelable.Creator<dl2> CREATOR = new e37((byte) 28);
    public final int a;
    public final String b;

    public dl2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dl2)) {
            return false;
        }
        dl2 dl2Var = (dl2) obj;
        if (dl2Var.a == this.a && m4f.a(dl2Var.b, this.b)) {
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
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.l(parcel, 2, this.b);
        r7f.s(parcel, r);
    }
}
