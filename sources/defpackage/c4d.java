package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class c4d extends c4 {
    public static final Parcelable.Creator<c4d> CREATOR = new wff((byte) 9);
    public String a;
    public String b;
    public a2c c;
    public alc d;
    public alc e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.l(parcel, 3, this.b);
        q9f.k(parcel, 4, this.c, i);
        q9f.k(parcel, 5, this.d, i);
        q9f.k(parcel, 6, this.e, i);
        q9f.s(parcel, r);
    }
}
