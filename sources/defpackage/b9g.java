package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class b9g extends c4 {
    public static final Parcelable.Creator<b9g> CREATOR = new f7g((byte) 18);
    public final String a;

    public b9g(String str) {
        dvh.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b9g)) {
            return false;
        }
        return this.a.equals(((b9g) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 1, this.a);
        wwh.s(parcel, r);
    }
}
