package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ap7 extends c4 {
    public static final Parcelable.Creator<ap7> CREATOR = new wnf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public ap7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m1f.l(parcel, 4, this.c);
        m1f.s(parcel, r);
    }
}
