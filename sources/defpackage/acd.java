package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class acd extends c4 implements zh9 {
    public static final Parcelable.Creator<acd> CREATOR = new had((byte) 10);
    public final ArrayList a;
    public final String b;

    public acd(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override
    public final Status a() {
        if (this.b != null) {
            return Status.e;
        }
        return Status.r;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.n(parcel, 1, this.a);
        u2f.l(parcel, 2, this.b);
        u2f.s(parcel, r);
    }
}
