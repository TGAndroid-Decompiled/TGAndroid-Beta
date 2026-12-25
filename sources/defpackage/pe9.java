package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class pe9 extends c4 {
    public static final Parcelable.Creator<pe9> CREATOR;
    public final te9 a;
    public final v1f b;
    public final ArrayList c;

    static {
        v9e.y(2, ube.a, ube.b);
        CREATOR = new jwd((byte) 27);
    }

    public pe9(String str, byte[] bArr, ArrayList arrayList) {
        v1f v1fVar = v1f.c;
        v1f o = v1f.o(bArr.length, bArr);
        rjf.h(str);
        try {
            this.a = te9.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (se9 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pe9) {
            pe9 pe9Var = (pe9) obj;
            ArrayList arrayList = pe9Var.c;
            if (this.a.equals(pe9Var.a) && lif.a(this.b, pe9Var.b)) {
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
        String b = zfe.b(this.b.p());
        return y50.k(bxb.m("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        this.a.getClass();
        nlf.l(parcel, 2, "public-key");
        nlf.c(parcel, 3, this.b.p());
        nlf.p(parcel, 4, this.c);
        nlf.s(parcel, r);
    }
}
