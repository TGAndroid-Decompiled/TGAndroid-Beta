package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class v70 extends x70 {
    public static final Parcelable.Creator<v70> CREATOR = new w8f((byte) 18);
    public final v1f a;
    public final v1f b;
    public final v1f c;
    public final String[] d;

    public v70(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        rjf.h(bArr);
        v1f o = v1f.o(bArr.length, bArr);
        rjf.h(bArr2);
        v1f o2 = v1f.o(bArr2.length, bArr2);
        rjf.h(bArr3);
        v1f o3 = v1f.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        rjf.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v70.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v70) {
            v70 v70Var = (v70) obj;
            if (lif.a(this.a, v70Var.a) && lif.a(this.b, v70Var.b) && lif.a(this.c, v70Var.c)) {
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
        x3e x3eVar = new x3e(getClass().getSimpleName(), (byte) 2);
        aye ayeVar = rye.d;
        byte[] p = this.a.p();
        x3eVar.b(ayeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        x3eVar.b(ayeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        x3eVar.b(ayeVar.c(p3.length, p3), "attestationObject");
        x3eVar.b(Arrays.toString(this.d), "transports");
        return x3eVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.c(parcel, 2, this.a.p());
        nlf.c(parcel, 3, this.b.p());
        nlf.c(parcel, 4, this.c.p());
        nlf.m(parcel, 5, this.d);
        nlf.s(parcel, r);
    }
}
