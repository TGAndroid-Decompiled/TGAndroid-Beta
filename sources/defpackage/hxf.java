package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class hxf extends c4 {
    public static final Parcelable.Creator<hxf> CREATOR = new dkd((byte) 6);
    public final int a;
    public final boolean b;
    public final boolean c;

    public hxf(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hxf)) {
            return false;
        }
        hxf hxfVar = (hxf) obj;
        if (this.a == hxfVar.a && this.b == hxfVar.b && this.c == hxfVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9f.s(parcel, r);
    }
}
