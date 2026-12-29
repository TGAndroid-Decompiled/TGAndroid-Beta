package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class e89 extends c4 {
    public static final Parcelable.Creator<e89> CREATOR;
    public final i89 a;
    public final lgh b;
    public final ArrayList c;

    static {
        mog.y(2, lqg.a, lqg.b);
        CREATOR = new zag((byte) 27);
    }

    public e89(String str, byte[] bArr, ArrayList arrayList) {
        lgh lghVar = lgh.c;
        lgh o = lgh.o(bArr.length, bArr);
        ryh.h(str);
        try {
            this.a = i89.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (h89 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e89) {
            e89 e89Var = (e89) obj;
            ArrayList arrayList = e89Var.c;
            if (this.a.equals(e89Var.a) && kxh.a(this.b, e89Var.b)) {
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
        String b = xug.b(this.b.p());
        return h50.k(mob.n("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        this.a.getClass();
        n0i.l(parcel, 2, "public-key");
        n0i.c(parcel, 3, this.b.p());
        n0i.p(parcel, 4, this.c);
        n0i.s(parcel, r);
    }
}
