package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class umb implements Comparable, Parcelable {
    public static final Parcelable.Creator<umb> CREATOR = new q37((byte) 20);
    public static final String d;
    public static final String e;
    public static final String f;
    public final int a;
    public final int b;
    public final int c;

    static {
        String str = nmc.a;
        d = "0";
        e = "1";
        f = "2";
    }

    public umb(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
    }

    @Override
    public final int compareTo(Object obj) {
        umb umbVar = (umb) obj;
        int i = this.a - umbVar.a;
        if (i == 0 && (i = this.b - umbVar.b) == 0) {
            return this.c - umbVar.c;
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
        if (obj != null && umb.class == obj.getClass()) {
            umb umbVar = (umb) obj;
            if (this.a == umbVar.a && this.b == umbVar.b && this.c == umbVar.c) {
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

    public umb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
