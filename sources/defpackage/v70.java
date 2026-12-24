package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class v70 extends x70 {
    public static final Parcelable.Creator<v70> CREATOR = new faf((byte) 18);
    public final e3f a;
    public final e3f b;
    public final e3f c;
    public final String[] d;

    public v70(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        zkf.h(bArr);
        e3f o = e3f.o(bArr.length, bArr);
        zkf.h(bArr2);
        e3f o2 = e3f.o(bArr2.length, bArr2);
        zkf.h(bArr3);
        e3f o3 = e3f.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        zkf.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v70.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v70) {
            v70 v70Var = (v70) obj;
            if (tjf.a(this.a, v70Var.a) && tjf.a(this.b, v70Var.b) && tjf.a(this.c, v70Var.c)) {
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
        g5e g5eVar = new g5e(getClass().getSimpleName(), (byte) 2);
        jze jzeVar = a0f.d;
        byte[] p = this.a.p();
        g5eVar.b(jzeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        g5eVar.b(jzeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        g5eVar.b(jzeVar.c(p3.length, p3), "attestationObject");
        g5eVar.b(Arrays.toString(this.d), "transports");
        return g5eVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.c(parcel, 2, this.a.p());
        umf.c(parcel, 3, this.b.p());
        umf.c(parcel, 4, this.c.p());
        umf.m(parcel, 5, this.d);
        umf.s(parcel, r);
    }
}
