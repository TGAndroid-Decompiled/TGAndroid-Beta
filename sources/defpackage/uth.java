package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class uth extends c4 {
    public static final Parcelable.Creator<uth> CREATOR = new zgf((byte) 6);
    public final int a;
    public final boolean b;
    public final boolean c;

    public uth(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uth)) {
            return false;
        }
        uth uthVar = (uth) obj;
        if (this.a == uthVar.a && this.b == uthVar.b && this.c == uthVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        g6h.s(parcel, r);
    }
}
