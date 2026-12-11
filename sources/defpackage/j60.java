package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class j60 extends l60 {
    public static final Parcelable.Creator<j60> CREATOR = new eve((byte) 18);
    public final doe a;
    public final doe b;
    public final doe c;
    public final String[] d;

    public j60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        f5f.h(bArr);
        doe o = doe.o(bArr.length, bArr);
        f5f.h(bArr2);
        doe o2 = doe.o(bArr2.length, bArr2);
        f5f.h(bArr3);
        doe o3 = doe.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        f5f.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j60.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j60) {
            j60 j60Var = (j60) obj;
            if (d4f.a(this.a, j60Var.a) && d4f.a(this.b, j60Var.b) && d4f.a(this.c, j60Var.c)) {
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
        op9 op9Var = new op9(getClass().getSimpleName(), (byte) 27);
        ike ikeVar = zke.d;
        byte[] p = this.a.p();
        op9Var.B(ikeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        op9Var.B(ikeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        op9Var.B(ikeVar.c(p3.length, p3), "attestationObject");
        op9Var.B(Arrays.toString(this.d), "transports");
        return op9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.c(parcel, 2, this.a.p());
        i7f.c(parcel, 3, this.b.p());
        i7f.c(parcel, 4, this.c.p());
        i7f.m(parcel, 5, this.d);
        i7f.s(parcel, r);
    }
}
