package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class a33 extends c4 {
    public static final Parcelable.Creator<a33> CREATOR = new f41((byte) 12);
    public final String a;
    public final Bundle b;

    public a33(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 1, this.a);
        v4f.b(parcel, 2, this.b);
        v4f.s(parcel, r);
    }
}
