package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ich extends e4 {
    public static final Parcelable.Creator<ich> CREATOR = new cch((byte) 12);
    public final znh a;
    public final znh b;

    public ich(znh znhVar, znh znhVar2) {
        this.a = znhVar;
        this.b = znhVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ich) {
            ich ichVar = (ich) obj;
            if (t5i.a(this.a, ichVar.a) && t5i.a(this.b, ichVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = o8i.r(parcel, 20293);
        byte[] bArr = null;
        znh znhVar = this.a;
        if (znhVar == null) {
            p = null;
        } else {
            p = znhVar.p();
        }
        o8i.c(parcel, 1, p);
        znh znhVar2 = this.b;
        if (znhVar2 != null) {
            bArr = znhVar2.p();
        }
        o8i.c(parcel, 2, bArr);
        o8i.s(parcel, r);
    }
}
