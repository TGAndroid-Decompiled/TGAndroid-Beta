package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class p29 extends c4 {
    public static final Parcelable.Creator<p29> CREATOR;
    public final t29 a;
    public final yke b;
    public final ArrayList c;

    static {
        wsd.y(2, jud.a, jud.b);
        CREATOR = new efd((byte) 27);
    }

    public p29(String str, byte[] bArr, ArrayList arrayList) {
        yke ykeVar = yke.c;
        yke o = yke.o(bArr.length, bArr);
        w1f.h(str);
        try {
            this.a = t29.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (s29 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p29) {
            p29 p29Var = (p29) obj;
            ArrayList arrayList = p29Var.c;
            if (this.a.equals(p29Var.a) && r0f.a(this.b, p29Var.b)) {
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
        String b = kyd.b(this.b.p());
        return m00.k(nsb.m("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        this.a.getClass();
        x3f.l(parcel, 2, "public-key");
        x3f.c(parcel, 3, this.b.p());
        x3f.p(parcel, 4, this.c);
        x3f.s(parcel, r);
    }
}
