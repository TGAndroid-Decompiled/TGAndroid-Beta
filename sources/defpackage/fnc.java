package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class fnc extends c4 {
    public static final Parcelable.Creator<fnc> CREATOR = new dpd((byte) 23);
    public final int a;
    public final short b;
    public final short c;

    public fnc(int i, short s, short s2) {
        this.a = i;
        this.b = s;
        this.c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fnc)) {
            return false;
        }
        fnc fncVar = (fnc) obj;
        if (this.a != fncVar.a || this.b != fncVar.b || this.c != fncVar.c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Short.valueOf(this.b), Short.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        m9f.s(parcel, r);
    }
}
