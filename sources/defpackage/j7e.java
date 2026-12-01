package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class j7e extends c4 {
    public static final Parcelable.Creator<j7e> CREATOR = new zzd((byte) 28);
    public final int a;
    public final String b;

    public j7e(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.l(parcel, 3, this.b);
        x3f.s(parcel, r);
    }
}
