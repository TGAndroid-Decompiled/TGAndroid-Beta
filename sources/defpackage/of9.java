package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class of9 extends c4 {
    public static final Parcelable.Creator<of9> CREATOR;
    public final sf9 a;
    public final e3f b;
    public final ArrayList c;

    static {
        dbe.y(2, wce.a, wce.b);
        CREATOR = new sxd((byte) 27);
    }

    public of9(String str, byte[] bArr, ArrayList arrayList) {
        e3f e3fVar = e3f.c;
        e3f o = e3f.o(bArr.length, bArr);
        zkf.h(str);
        try {
            this.a = sf9.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (rf9 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof of9) {
            of9 of9Var = (of9) obj;
            ArrayList arrayList = of9Var.c;
            if (this.a.equals(of9Var.a) && tjf.a(this.b, of9Var.b)) {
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
        String b = ehe.b(this.b.p());
        return y50.k(xyb.l("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        this.a.getClass();
        umf.l(parcel, 2, "public-key");
        umf.c(parcel, 3, this.b.p());
        umf.p(parcel, 4, this.c);
        umf.s(parcel, r);
    }
}
