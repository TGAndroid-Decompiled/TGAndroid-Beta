package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class smb implements Comparable, Parcelable {
    public static final Parcelable.Creator<smb> CREATOR = new y47((byte) 20);
    public static final String d;
    public static final String e;
    public static final String f;
    public final int a;
    public final int b;
    public final int c;

    static {
        String str = lbf.a;
        d = "0";
        e = "1";
        f = "2";
    }

    public smb(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
    }

    @Override
    public final int compareTo(Object obj) {
        smb smbVar = (smb) obj;
        int i = this.a - smbVar.a;
        if (i == 0 && (i = this.b - smbVar.b) == 0) {
            return this.c - smbVar.c;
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
        if (obj != null && smb.class == obj.getClass()) {
            smb smbVar = (smb) obj;
            if (this.a == smbVar.a && this.b == smbVar.b && this.c == smbVar.c) {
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

    public smb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
