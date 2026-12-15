package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dv7 extends c4 {
    public static final Parcelable.Creator<dv7> CREATOR = new nvf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public dv7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m9f.l(parcel, 4, this.c);
        m9f.s(parcel, r);
    }
}
