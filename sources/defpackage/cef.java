package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class cef extends c4 implements zh9 {
    public static final Parcelable.Creator<cef> CREATOR = new i9f((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 1, this.a, i);
        u2f.p(parcel, 2, this.b);
        u2f.m(parcel, 3, this.c);
        u2f.s(parcel, r);
    }
}
