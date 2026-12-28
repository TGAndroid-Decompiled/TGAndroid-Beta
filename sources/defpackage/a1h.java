package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class a1h extends c4 {
    public static final Parcelable.Creator<a1h> CREATOR = new u0h((byte) 12);
    public final rch a;
    public final rch b;

    public a1h(rch rchVar, rch rchVar2) {
        this.a = rchVar;
        this.b = rchVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a1h) {
            a1h a1hVar = (a1h) obj;
            if (tth.a(this.a, a1hVar.a) && tth.a(this.b, a1hVar.b)) {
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
        int r = wwh.r(parcel, 20293);
        byte[] bArr = null;
        rch rchVar = this.a;
        if (rchVar == null) {
            p = null;
        } else {
            p = rchVar.p();
        }
        wwh.c(parcel, 1, p);
        rch rchVar2 = this.b;
        if (rchVar2 != null) {
            bArr = rchVar2.p();
        }
        wwh.c(parcel, 2, bArr);
        wwh.s(parcel, r);
    }
}
