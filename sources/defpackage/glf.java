package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class glf extends e4 {
    public static final Parcelable.Creator<glf> CREATOR = new a17((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public glf(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof glf)) {
            return false;
        }
        glf glfVar = (glf) obj;
        if (this.a == glfVar.a && lv5.a(this.b, glfVar.b) && this.c == glfVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return os2.k(this.a * 31, 31, this.b) + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.l(parcel, 2, this.b);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        o8i.s(parcel, r);
    }
}
