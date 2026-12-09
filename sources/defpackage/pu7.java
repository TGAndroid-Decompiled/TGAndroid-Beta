package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pu7 extends c4 {
    public static final Parcelable.Creator<pu7> CREATOR = new stf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public pu7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        r7f.l(parcel, 4, this.c);
        r7f.s(parcel, r);
    }
}
