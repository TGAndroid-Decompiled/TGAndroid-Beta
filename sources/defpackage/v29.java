package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class v29 extends e4 {
    public static final Parcelable.Creator<v29> CREATOR;
    public final z29 a;
    public final znh b;
    public final ArrayList c;

    static {
        bwg.y(2, eyg.a, eyg.b);
        CREATOR = new pig((byte) 27);
    }

    public v29(String str, byte[] bArr, ArrayList arrayList) {
        znh znhVar = znh.c;
        znh o = znh.o(bArr.length, bArr);
        z6i.h(str);
        try {
            this.a = z29.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (y29 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v29) {
            v29 v29Var = (v29) obj;
            ArrayList arrayList = v29Var.c;
            if (this.a.equals(v29Var.a) && t5i.a(this.b, v29Var.b)) {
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
        String b = u2h.b(this.b.p());
        return c50.k(loa.o("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        this.a.getClass();
        o8i.l(parcel, 2, "public-key");
        o8i.c(parcel, 3, this.b.p());
        o8i.p(parcel, 4, this.c);
        o8i.s(parcel, r);
    }
}
