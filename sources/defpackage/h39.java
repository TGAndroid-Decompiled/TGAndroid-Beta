package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class h39 extends c4 {
    public static final Parcelable.Creator<h39> CREATOR;
    public final l39 a;
    public final xle b;
    public final ArrayList c;

    static {
        vtd.y(2, ivd.a, ivd.b);
        CREATOR = new dgd((byte) 27);
    }

    public h39(String str, byte[] bArr, ArrayList arrayList) {
        xle xleVar = xle.c;
        xle o = xle.o(bArr.length, bArr);
        u2f.h(str);
        try {
            this.a = l39.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (k39 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h39) {
            h39 h39Var = (h39) obj;
            ArrayList arrayList = h39Var.c;
            if (this.a.equals(h39Var.a) && p1f.a(this.b, h39Var.b)) {
                ArrayList arrayList2 = this.c;
                if (arrayList2 == null) {
                    if (arrayList == null) {
                        return true;
                    }
                    return false;
                } else if (arrayList != null && arrayList2.containsAll(arrayList) && arrayList.containsAll(arrayList2)) {
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String b = kzd.b(this.b.p());
        return a10.k(zzb.l("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        this.a.getClass();
        v4f.l(parcel, 2, "public-key");
        v4f.c(parcel, 3, this.b.p());
        v4f.p(parcel, 4, this.c);
        v4f.s(parcel, r);
    }
}
