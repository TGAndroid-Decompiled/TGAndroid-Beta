package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class m19 extends c4 {
    public static final Parcelable.Creator<m19> CREATOR;
    public final q19 a;
    public final wje b;
    public final ArrayList c;

    static {
        srd.y(2, ftd.a, ftd.b);
        CREATOR = new bed((byte) 27);
    }

    public m19(String str, byte[] bArr, ArrayList arrayList) {
        wje wjeVar = wje.c;
        wje o = wje.o(bArr.length, bArr);
        r0f.h(str);
        try {
            this.a = q19.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (p19 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m19) {
            m19 m19Var = (m19) obj;
            ArrayList arrayList = m19Var.c;
            if (this.a.equals(m19Var.a) && nze.a(this.b, m19Var.b)) {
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
        String b = hxd.b(this.b.p());
        return b00.k(irb.m("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        this.a.getClass();
        u2f.l(parcel, 2, "public-key");
        u2f.c(parcel, 3, this.b.p());
        u2f.p(parcel, 4, this.c);
        u2f.s(parcel, r);
    }
}
