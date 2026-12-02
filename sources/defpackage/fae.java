package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class fae extends c4 {
    public static final Parcelable.Creator<fae> CREATOR = new z9e((byte) 12);
    public final yle a;
    public final yle b;

    public fae(yle yleVar, yle yleVar2) {
        this.a = yleVar;
        this.b = yleVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fae) {
            fae faeVar = (fae) obj;
            if (q1f.a(this.a, faeVar.a) && q1f.a(this.b, faeVar.b)) {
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
        int r = w4f.r(parcel, 20293);
        byte[] bArr = null;
        yle yleVar = this.a;
        if (yleVar == null) {
            p = null;
        } else {
            p = yleVar.p();
        }
        w4f.c(parcel, 1, p);
        yle yleVar2 = this.b;
        if (yleVar2 != null) {
            bArr = yleVar2.p();
        }
        w4f.c(parcel, 2, bArr);
        w4f.s(parcel, r);
    }
}
