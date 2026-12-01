package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class g23 extends c4 {
    public static final Parcelable.Creator<g23> CREATOR = new s31((byte) 12);
    public final String a;
    public final Bundle b;

    public g23(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 1, this.a);
        u3f.b(parcel, 2, this.b);
        u3f.s(parcel, r);
    }
}
