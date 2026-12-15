package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class opd extends c4 {
    public static final Parcelable.Creator<opd> CREATOR = new fpd((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.b(parcel, 3, this.b);
        o9f.s(parcel, r);
    }
}
