package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class k60 extends m60 {
    public static final Parcelable.Creator<k60> CREATOR = new t0f((byte) 18);
    public final ste a;
    public final ste b;
    public final ste c;
    public final String[] d;

    public k60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        raf.h(bArr);
        ste o = ste.o(bArr.length, bArr);
        raf.h(bArr2);
        ste o2 = ste.o(bArr2.length, bArr2);
        raf.h(bArr3);
        ste o3 = ste.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        raf.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k60.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k60) {
            k60 k60Var = (k60) obj;
            if (o9f.a(this.a, k60Var.a) && o9f.a(this.b, k60Var.b) && o9f.a(this.c, k60Var.c)) {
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
        on9 on9Var = new on9(getClass().getSimpleName(), (byte) 29);
        xpe xpeVar = oqe.d;
        byte[] p = this.a.p();
        on9Var.O(xpeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        on9Var.O(xpeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        on9Var.O(xpeVar.c(p3.length, p3), "attestationObject");
        on9Var.O(Arrays.toString(this.d), "transports");
        return on9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.c(parcel, 2, this.a.p());
        ucf.c(parcel, 3, this.b.p());
        ucf.c(parcel, 4, this.c.p());
        ucf.m(parcel, 5, this.d);
        ucf.s(parcel, r);
    }
}
