package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class nee extends c4 {
    public static final Parcelable.Creator<nee> CREATOR = new hee((byte) 12);
    public final gqe a;
    public final gqe b;

    public nee(gqe gqeVar, gqe gqeVar2) {
        this.a = gqeVar;
        this.b = gqeVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nee) {
            nee neeVar = (nee) obj;
            if (h6f.a(this.a, neeVar.a) && h6f.a(this.b, neeVar.b)) {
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
        int r = m9f.r(parcel, 20293);
        byte[] bArr = null;
        gqe gqeVar = this.a;
        if (gqeVar == null) {
            p = null;
        } else {
            p = gqeVar.p();
        }
        m9f.c(parcel, 1, p);
        gqe gqeVar2 = this.b;
        if (gqeVar2 != null) {
            bArr = gqeVar2.p();
        }
        m9f.c(parcel, 2, bArr);
        m9f.s(parcel, r);
    }
}
