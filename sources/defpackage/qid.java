package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qid extends c4 {
    public static final Parcelable.Creator<qid> CREATOR = new ind((byte) 13);
    public final String a;

    public qid(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.s(parcel, r);
    }
}
