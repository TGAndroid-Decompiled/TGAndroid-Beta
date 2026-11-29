package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class aqf extends c4 {
    public static final Parcelable.Creator<aqf> CREATOR = new vcd((byte) 6);
    public final int a;
    public final boolean b;
    public final boolean c;

    public aqf(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aqf)) {
            return false;
        }
        aqf aqfVar = (aqf) obj;
        if (this.a == aqfVar.a && this.b == aqfVar.b && this.c == aqfVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        m1f.s(parcel, r);
    }
}
