package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class k33 extends c4 {
    public static final Parcelable.Creator<k33> CREATOR = new p41((byte) 12);
    public final String a;
    public final Bundle b;

    public k33(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 1, this.a);
        r7f.b(parcel, 2, this.b);
        r7f.s(parcel, r);
    }
}
