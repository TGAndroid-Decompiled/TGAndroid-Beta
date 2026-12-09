package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class j60 extends l60 {
    public static final Parcelable.Creator<j60> CREATOR = new mve((byte) 18);
    public final loe a;
    public final loe b;
    public final loe c;
    public final String[] d;

    public j60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        o5f.h(bArr);
        loe o = loe.o(bArr.length, bArr);
        o5f.h(bArr2);
        loe o2 = loe.o(bArr2.length, bArr2);
        o5f.h(bArr3);
        loe o3 = loe.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        o5f.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j60.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j60) {
            j60 j60Var = (j60) obj;
            if (m4f.a(this.a, j60Var.a) && m4f.a(this.b, j60Var.b) && m4f.a(this.c, j60Var.c)) {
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
        kv9 kv9Var = new kv9(getClass().getSimpleName(), (byte) 26);
        qke qkeVar = hle.d;
        byte[] p = this.a.p();
        kv9Var.B(qkeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        kv9Var.B(qkeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        kv9Var.B(qkeVar.c(p3.length, p3), "attestationObject");
        kv9Var.B(Arrays.toString(this.d), "transports");
        return kv9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.c(parcel, 2, this.a.p());
        r7f.c(parcel, 3, this.b.p());
        r7f.c(parcel, 4, this.c.p());
        r7f.m(parcel, 5, this.d);
        r7f.s(parcel, r);
    }
}
