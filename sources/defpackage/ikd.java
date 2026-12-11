package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ikd extends c4 {
    public static final Parcelable.Creator<ikd> CREATOR = new jid((byte) 18);
    public final String a;

    public ikd(String str) {
        f5f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ikd)) {
            return false;
        }
        return this.a.equals(((ikd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 1, this.a);
        i7f.s(parcel, r);
    }
}
