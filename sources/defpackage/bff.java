package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class bff extends c4 implements aj9 {
    public static final Parcelable.Creator<bff> CREATOR = new haf((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.k(parcel, 1, this.a, i);
        u3f.p(parcel, 2, this.b);
        u3f.m(parcel, 3, this.c);
        u3f.s(parcel, r);
    }
}
