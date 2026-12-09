package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class olc extends c4 {
    public static final Parcelable.Creator<olc> CREATOR = new ind((byte) 23);
    public final int a;
    public final short b;
    public final short c;

    public olc(int i, short s, short s2) {
        this.a = i;
        this.b = s;
        this.c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof olc)) {
            return false;
        }
        olc olcVar = (olc) obj;
        if (this.a != olcVar.a || this.b != olcVar.b || this.c != olcVar.c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Short.valueOf(this.b), Short.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        r7f.s(parcel, r);
    }
}
