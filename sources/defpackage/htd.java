package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class htd extends c4 {
    public static final Parcelable.Creator<htd> CREATOR = new psd((byte) 6);
    public final ssd a;
    public final ssd b;

    public htd(ssd ssdVar, ssd ssdVar2) {
        this.a = ssdVar;
        this.b = ssdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof htd)) {
            return false;
        }
        htd htdVar = (htd) obj;
        if (af1.d(this.a, htdVar.a) && af1.d(this.b, htdVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.k(parcel, 2, this.a, i);
        vcf.k(parcel, 3, this.b, i);
        vcf.s(parcel, r);
    }
}
