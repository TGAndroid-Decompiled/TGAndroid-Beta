package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pr7 extends c4 {
    public static final Parcelable.Creator<pr7> CREATOR = new erf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public pr7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        v4f.l(parcel, 4, this.c);
        v4f.s(parcel, r);
    }
}
