package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class okf extends c4 implements en9 {
    public static final Parcelable.Creator<okf> CREATOR = new uff((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 1, this.a, i);
        o9f.p(parcel, 2, this.b);
        o9f.m(parcel, 3, this.c);
        o9f.s(parcel, r);
    }
}
