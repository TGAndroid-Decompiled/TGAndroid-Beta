package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kt7 extends c4 {
    public static final Parcelable.Creator<kt7> CREATOR = new zsf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public kt7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u6f.l(parcel, 4, this.c);
        u6f.s(parcel, r);
    }
}
