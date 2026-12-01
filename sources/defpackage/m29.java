package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class m29 extends c4 {
    public static final Parcelable.Creator<m29> CREATOR;
    public final q29 a;
    public final vke b;
    public final ArrayList c;

    static {
        tsd.y(2, gud.a, gud.b);
        CREATOR = new bfd((byte) 27);
    }

    public m29(String str, byte[] bArr, ArrayList arrayList) {
        vke vkeVar = vke.c;
        vke o = vke.o(bArr.length, bArr);
        t1f.h(str);
        try {
            this.a = q29.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (p29 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m29) {
            m29 m29Var = (m29) obj;
            ArrayList arrayList = m29Var.c;
            if (this.a.equals(m29Var.a) && o0f.a(this.b, m29Var.b)) {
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
        String b = hyd.b(this.b.p());
        return m00.k(ksb.m("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        this.a.getClass();
        u3f.l(parcel, 2, "public-key");
        u3f.c(parcel, 3, this.b.p());
        u3f.p(parcel, 4, this.c);
        u3f.s(parcel, r);
    }
}
