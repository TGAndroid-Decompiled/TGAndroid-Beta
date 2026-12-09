package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class glb implements Comparable, Parcelable {
    public static final Parcelable.Creator<glb> CREATOR = new e37((byte) 20);
    public static final String d;
    public static final String e;
    public static final String f;
    public final int a;
    public final int b;
    public final int c;

    static {
        String str = wkc.a;
        d = "0";
        e = "1";
        f = "2";
    }

    public glb(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
    }

    @Override
    public final int compareTo(Object obj) {
        glb glbVar = (glb) obj;
        int i = this.a - glbVar.a;
        if (i == 0 && (i = this.b - glbVar.b) == 0) {
            return this.c - glbVar.c;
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
        if (obj != null && glb.class == obj.getClass()) {
            glb glbVar = (glb) obj;
            if (this.a == glbVar.a && this.b == glbVar.b && this.c == glbVar.c) {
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

    public glb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
