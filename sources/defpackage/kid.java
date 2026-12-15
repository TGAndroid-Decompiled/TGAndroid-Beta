package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class kid extends c4 implements dn9 {
    public static final Parcelable.Creator<kid> CREATOR = new rgd((byte) 10);
    public final ArrayList a;
    public final String b;

    public kid(String str, ArrayList arrayList) {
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
        int r = m9f.r(parcel, 20293);
        m9f.n(parcel, 1, this.a);
        m9f.l(parcel, 2, this.b);
        m9f.s(parcel, r);
    }
}
