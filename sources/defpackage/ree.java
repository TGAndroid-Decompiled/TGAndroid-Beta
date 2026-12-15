package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ree extends c4 {
    public static final Parcelable.Creator<ree> CREATOR = new lee((byte) 12);
    public final kqe a;
    public final kqe b;

    public ree(kqe kqeVar, kqe kqeVar2) {
        this.a = kqeVar;
        this.b = kqeVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ree) {
            ree reeVar = (ree) obj;
            if (l6f.a(this.a, reeVar.a) && l6f.a(this.b, reeVar.b)) {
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
        int r = q9f.r(parcel, 20293);
        byte[] bArr = null;
        kqe kqeVar = this.a;
        if (kqeVar == null) {
            p = null;
        } else {
            p = kqeVar.p();
        }
        q9f.c(parcel, 1, p);
        kqe kqeVar2 = this.b;
        if (kqeVar2 != null) {
            bArr = kqeVar2.p();
        }
        q9f.c(parcel, 2, bArr);
        q9f.s(parcel, r);
    }
}
