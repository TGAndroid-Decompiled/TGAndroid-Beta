package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class a63 extends c4 {
    public static final Parcelable.Creator<a63> CREATOR = new e61((byte) 12);
    public final String a;
    public final Bundle b;

    public a63(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 1, this.a);
        nlf.b(parcel, 2, this.b);
        nlf.s(parcel, r);
    }
}
