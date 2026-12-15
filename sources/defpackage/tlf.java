package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tlf extends c4 {
    public static final Parcelable.Creator<tlf> CREATOR = new sff((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public tlf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 1, this.a);
        m9f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        m9f.l(parcel, 3, this.c);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        m9f.s(parcel, r);
    }
}
