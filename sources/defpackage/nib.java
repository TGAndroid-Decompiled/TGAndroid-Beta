package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nib implements Comparable, Parcelable {
    public static final Parcelable.Creator<nib> CREATOR = new i17((byte) 20);
    public static final String d;
    public static final String e;
    public static final String f;
    public final int a;
    public final int b;
    public final int c;

    static {
        String str = gic.a;
        d = "0";
        e = "1";
        f = "2";
    }

    public nib(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
    }

    @Override
    public final int compareTo(Object obj) {
        nib nibVar = (nib) obj;
        int i = this.a - nibVar.a;
        if (i == 0 && (i = this.b - nibVar.b) == 0) {
            return this.c - nibVar.c;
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
        if (obj != null && nib.class == obj.getClass()) {
            nib nibVar = (nib) obj;
            if (this.a == nibVar.a && this.b == nibVar.b && this.c == nibVar.c) {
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

    public nib(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
