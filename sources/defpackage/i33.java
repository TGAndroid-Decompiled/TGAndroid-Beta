package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class i33 extends c4 {
    public static final Parcelable.Creator<i33> CREATOR = new p41((byte) 12);
    public final String a;
    public final Bundle b;

    public i33(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 1, this.a);
        i7f.b(parcel, 2, this.b);
        i7f.s(parcel, r);
    }
}
