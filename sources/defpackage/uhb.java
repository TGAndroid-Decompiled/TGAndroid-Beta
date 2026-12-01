package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uhb implements Comparable, Parcelable {
    public static final Parcelable.Creator<uhb> CREATOR = new q07((byte) 20);
    public static final String d;
    public static final String e;
    public static final String f;
    public final int a;
    public final int b;
    public final int c;

    static {
        String str = jhc.a;
        d = "0";
        e = "1";
        f = "2";
    }

    public uhb(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
    }

    @Override
    public final int compareTo(Object obj) {
        uhb uhbVar = (uhb) obj;
        int i = this.a - uhbVar.a;
        if (i == 0 && (i = this.b - uhbVar.b) == 0) {
            return this.c - uhbVar.c;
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
        if (obj != null && uhb.class == obj.getClass()) {
            uhb uhbVar = (uhb) obj;
            if (this.a == uhbVar.a && this.b == uhbVar.b && this.c == uhbVar.c) {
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

    public uhb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
