package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vhb implements Comparable, Parcelable {
    public static final Parcelable.Creator<vhb> CREATOR = new p07((byte) 20);
    public static final String d;
    public static final String e;
    public static final String f;
    public final int a;
    public final int b;
    public final int c;

    static {
        String str = mhc.a;
        d = "0";
        e = "1";
        f = "2";
    }

    public vhb(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
    }

    @Override
    public final int compareTo(Object obj) {
        vhb vhbVar = (vhb) obj;
        int i = this.a - vhbVar.a;
        if (i == 0 && (i = this.b - vhbVar.b) == 0) {
            return this.c - vhbVar.c;
        }
        return i;
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vhb.class == obj.getClass()) {
            vhb vhbVar = (vhb) obj;
            if (this.a == vhbVar.a && this.b == vhbVar.b && this.c == vhbVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c;
    }

    public final String toString() {
        return this.a + "." + this.b + "." + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
    }

    public vhb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
