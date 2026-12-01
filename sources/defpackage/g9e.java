package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class g9e extends c4 {
    public static final Parcelable.Creator<g9e> CREATOR = new a9e((byte) 12);
    public final zke a;
    public final zke b;

    public g9e(zke zkeVar, zke zkeVar2) {
        this.a = zkeVar;
        this.b = zkeVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g9e) {
            g9e g9eVar = (g9e) obj;
            if (s0f.a(this.a, g9eVar.a) && s0f.a(this.b, g9eVar.b)) {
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
        int r = y3f.r(parcel, 20293);
        byte[] bArr = null;
        zke zkeVar = this.a;
        if (zkeVar == null) {
            p = null;
        } else {
            p = zkeVar.p();
        }
        y3f.c(parcel, 1, p);
        zke zkeVar2 = this.b;
        if (zkeVar2 != null) {
            bArr = zkeVar2.p();
        }
        y3f.c(parcel, 2, bArr);
        y3f.s(parcel, r);
    }
}
