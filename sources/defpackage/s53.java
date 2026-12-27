package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
public final class s53 extends c4 {
    public static final Parcelable.Creator<s53> CREATOR = new a61((byte) 11);
    public final String a;
    public final Bundle b;
    public final Bundle c;
    public final String d;
    public final String e;
    public final ResultReceiver f;

    public s53(String str, Bundle bundle, Bundle bundle2, String str2, String str3, ResultReceiver resultReceiver) {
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
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.b(parcel, 2, this.b);
        g6h.b(parcel, 3, this.c);
        g6h.l(parcel, 4, this.d);
        g6h.l(parcel, 5, this.e);
        g6h.k(parcel, 6, this.f, i);
        g6h.s(parcel, r);
    }
}
