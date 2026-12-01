package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dfd extends c4 {
    public static final Parcelable.Creator<dfd> CREATOR = new ujd((byte) 13);
    public final String a;

    public dfd(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.s(parcel, r);
    }
}
