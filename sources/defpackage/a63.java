package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
public final class a63 extends c4 {
    public static final Parcelable.Creator<a63> CREATOR = new g61((byte) 11);
    public final String a;
    public final Bundle b;
    public final Bundle c;
    public final String d;
    public final String e;
    public final ResultReceiver f;

    public a63(String str, Bundle bundle, Bundle bundle2, String str2, String str3, ResultReceiver resultReceiver) {
        str.getClass();
        bundle.getClass();
        bundle2.getClass();
        this.a = str;
        this.b = bundle;
        this.c = bundle2;
        this.d = str2;
        this.e = str3;
        this.f = resultReceiver;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 1, this.a);
        umf.b(parcel, 2, this.b);
        umf.b(parcel, 3, this.c);
        umf.l(parcel, 4, this.d);
        umf.l(parcel, 5, this.e);
        umf.k(parcel, 6, this.f, i);
        umf.s(parcel, r);
    }
}
