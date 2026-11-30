package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qo7 extends c4 {
    public static final Parcelable.Creator<qo7> CREATOR = new knf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public qo7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        a1f.l(parcel, 4, this.c);
        a1f.s(parcel, r);
    }
}
