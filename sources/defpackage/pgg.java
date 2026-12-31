package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class pgg extends e4 implements qi9 {
    public static final Parcelable.Creator<pgg> CREATOR = new veg((byte) 10);
    public final ArrayList a;
    public final String b;

    public pgg(String str, ArrayList arrayList) {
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
        int r = o8i.r(parcel, 20293);
        o8i.n(parcel, 1, this.a);
        o8i.l(parcel, 2, this.b);
        o8i.s(parcel, r);
    }
}
