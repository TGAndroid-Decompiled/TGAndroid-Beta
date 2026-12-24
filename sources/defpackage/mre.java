package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class mre extends c4 {
    public static final Parcelable.Creator<mre> CREATOR = new gre((byte) 12);
    public final e3f a;
    public final e3f b;

    public mre(e3f e3fVar, e3f e3fVar2) {
        this.a = e3fVar;
        this.b = e3fVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mre) {
            mre mreVar = (mre) obj;
            if (tjf.a(this.a, mreVar.a) && tjf.a(this.b, mreVar.b)) {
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
        int r = umf.r(parcel, 20293);
        byte[] bArr = null;
        e3f e3fVar = this.a;
        if (e3fVar == null) {
            p = null;
        } else {
            p = e3fVar.p();
        }
        umf.c(parcel, 1, p);
        e3f e3fVar2 = this.b;
        if (e3fVar2 != null) {
            bArr = e3fVar2.p();
        }
        umf.c(parcel, 2, bArr);
        umf.s(parcel, r);
    }
}
