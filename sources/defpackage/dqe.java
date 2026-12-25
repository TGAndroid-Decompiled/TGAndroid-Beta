package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class dqe extends c4 {
    public static final Parcelable.Creator<dqe> CREATOR = new xpe((byte) 12);
    public final v1f a;
    public final v1f b;

    public dqe(v1f v1fVar, v1f v1fVar2) {
        this.a = v1fVar;
        this.b = v1fVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dqe) {
            dqe dqeVar = (dqe) obj;
            if (lif.a(this.a, dqeVar.a) && lif.a(this.b, dqeVar.b)) {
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
        int r = nlf.r(parcel, 20293);
        byte[] bArr = null;
        v1f v1fVar = this.a;
        if (v1fVar == null) {
            p = null;
        } else {
            p = v1fVar.p();
        }
        nlf.c(parcel, 1, p);
        v1f v1fVar2 = this.b;
        if (v1fVar2 != null) {
            bArr = v1fVar2.p();
        }
        nlf.c(parcel, 2, bArr);
        nlf.s(parcel, r);
    }
}
