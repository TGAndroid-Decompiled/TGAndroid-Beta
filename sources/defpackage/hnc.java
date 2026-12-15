package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class hnc extends c4 {
    public static final Parcelable.Creator<hnc> CREATOR = new fpd((byte) 23);
    public final int a;
    public final short b;
    public final short c;

    public hnc(int i, short s, short s2) {
        this.a = i;
        this.b = s;
        this.c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hnc)) {
            return false;
        }
        hnc hncVar = (hnc) obj;
        if (this.a != hncVar.a || this.b != hncVar.b || this.c != hncVar.c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Short.valueOf(this.b), Short.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        o9f.s(parcel, r);
    }
}
