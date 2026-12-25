package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uvb implements Comparable, Parcelable {
    public static final Parcelable.Creator<uvb> CREATOR = new ha7((byte) 20);
    public static final String d;
    public static final String e;
    public static final String f;
    public final int a;
    public final int b;
    public final int c;

    static {
        String str = swc.a;
        d = "0";
        e = "1";
        f = "2";
    }

    public uvb(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
    }

    @Override
    public final int compareTo(Object obj) {
        uvb uvbVar = (uvb) obj;
        int i = this.a - uvbVar.a;
        if (i == 0 && (i = this.b - uvbVar.b) == 0) {
            return this.c - uvbVar.c;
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
        if (obj != null && uvb.class == obj.getClass()) {
            uvb uvbVar = (uvb) obj;
            if (this.a == uvbVar.a && this.b == uvbVar.b && this.c == uvbVar.c) {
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

    public uvb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
