package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class l50 extends n50 {
    public static final Parcelable.Creator<l50> CREATOR = new wre((byte) 18);
    public final vke a;
    public final vke b;
    public final vke c;
    public final String[] d;

    public l50(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        t1f.h(bArr);
        vke o = vke.o(bArr.length, bArr);
        t1f.h(bArr2);
        vke o2 = vke.o(bArr2.length, bArr2);
        t1f.h(bArr3);
        vke o3 = vke.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        t1f.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l50.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l50) {
            l50 l50Var = (l50) obj;
            if (o0f.a(this.a, l50Var.a) && o0f.a(this.b, l50Var.b) && o0f.a(this.c, l50Var.c)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        ds9 ds9Var = new ds9(getClass().getSimpleName(), (byte) 26);
        ahe aheVar = rhe.d;
        byte[] p = this.a.p();
        ds9Var.B(aheVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        ds9Var.B(aheVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        ds9Var.B(aheVar.c(p3.length, p3), "attestationObject");
        ds9Var.B(Arrays.toString(this.d), "transports");
        return ds9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.c(parcel, 2, this.a.p());
        u3f.c(parcel, 3, this.b.p());
        u3f.c(parcel, 4, this.c.p());
        u3f.m(parcel, 5, this.d);
        u3f.s(parcel, r);
    }
}
