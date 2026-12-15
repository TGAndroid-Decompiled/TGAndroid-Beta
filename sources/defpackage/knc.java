package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class knc extends c4 {
    public static final Parcelable.Creator<knc> CREATOR = new hpd((byte) 23);
    public final int a;
    public final short b;
    public final short c;

    public knc(int i, short s, short s2) {
        this.a = i;
        this.b = s;
        this.c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof knc)) {
            return false;
        }
        knc kncVar = (knc) obj;
        if (this.a != kncVar.a || this.b != kncVar.b || this.c != kncVar.c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Short.valueOf(this.b), Short.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        q9f.s(parcel, r);
    }
}
