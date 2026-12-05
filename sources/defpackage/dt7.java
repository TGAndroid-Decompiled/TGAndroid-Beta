package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dt7 extends c4 {
    public static final Parcelable.Creator<dt7> CREATOR = new tsf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public dt7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        q6f.l(parcel, 4, this.c);
        q6f.s(parcel, r);
    }
}
