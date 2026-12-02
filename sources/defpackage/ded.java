package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class ded extends c4 implements tj9 {
    public static final Parcelable.Creator<ded> CREATOR = new kcd((byte) 10);
    public final ArrayList a;
    public final String b;

    public ded(String str, ArrayList arrayList) {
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
        int r = w4f.r(parcel, 20293);
        w4f.n(parcel, 1, this.a);
        w4f.l(parcel, 2, this.b);
        w4f.s(parcel, r);
    }
}
