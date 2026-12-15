package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class doc extends c4 {
    public static final Parcelable.Creator<doc> CREATOR = new q37((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public doc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof doc)) {
            return false;
        }
        doc docVar = (doc) obj;
        if (this.a == docVar.a && dy5.a(this.b, docVar.b) && this.c == docVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return zu2.h(this.a * 31, 31, this.b) + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.l(parcel, 2, this.b);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        m9f.s(parcel, r);
    }
}
