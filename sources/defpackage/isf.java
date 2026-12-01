package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class isf extends c4 {
    public static final Parcelable.Creator<isf> CREATOR = new efd((byte) 6);
    public final int a;
    public final boolean b;
    public final boolean c;

    public isf(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof isf)) {
            return false;
        }
        isf isfVar = (isf) obj;
        if (this.a == isfVar.a && this.b == isfVar.b && this.c == isfVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        x3f.s(parcel, r);
    }
}
