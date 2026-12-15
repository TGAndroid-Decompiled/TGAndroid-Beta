package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class v33 extends c4 {
    public static final Parcelable.Creator<v33> CREATOR = new p41((byte) 12);
    public final String a;
    public final Bundle b;

    public v33(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 1, this.a);
        q9f.b(parcel, 2, this.b);
        q9f.s(parcel, r);
    }
}
