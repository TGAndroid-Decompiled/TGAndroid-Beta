package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ntd extends c4 {
    public static final Parcelable.Creator<ntd> CREATOR = new psd((byte) 7);
    public final String a;

    public ntd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ntd)) {
            return false;
        }
        return p9f.a(this.a, ((ntd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 1, this.a);
        vcf.s(parcel, r);
    }
}
