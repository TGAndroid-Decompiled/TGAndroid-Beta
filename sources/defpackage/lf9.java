package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class lf9 extends c4 {
    public static final Parcelable.Creator<lf9> CREATOR;
    public final pf9 a;
    public final kmg b;
    public final ArrayList c;

    static {
        luf.y(2, kwf.a, kwf.b);
        CREATOR = new zgf((byte) 27);
    }

    public lf9(String str, byte[] bArr, ArrayList arrayList) {
        kmg kmgVar = kmg.c;
        kmg o = kmg.o(bArr.length, bArr);
        g4h.h(str);
        try {
            this.a = pf9.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (of9 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lf9) {
            lf9 lf9Var = (lf9) obj;
            ArrayList arrayList = lf9Var.c;
            if (this.a.equals(lf9Var.a) && a3h.a(this.b, lf9Var.b)) {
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
        String b = o0g.b(this.b.p());
        return w50.k(ayb.m("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        this.a.getClass();
        g6h.l(parcel, 2, "public-key");
        g6h.c(parcel, 3, this.b.p());
        g6h.p(parcel, 4, this.c);
        g6h.s(parcel, r);
    }
}
