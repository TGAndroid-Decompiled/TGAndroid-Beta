package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class fud extends c4 implements vu9 {
    public static final Parcelable.Creator<fud> CREATOR = new msd((byte) 10);
    public final ArrayList a;
    public final String b;

    public fud(String str, ArrayList arrayList) {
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
        int r = nlf.r(parcel, 20293);
        nlf.n(parcel, 1, this.a);
        nlf.l(parcel, 2, this.b);
        nlf.s(parcel, r);
    }
}
