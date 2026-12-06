package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class d60 extends g60 {
    public static final Parcelable.Creator<d60> CREATOR = new tue((byte) 12);
    public final sne a;
    public final sne b;
    public final sne c;
    public final sne d;
    public final sne e;

    public d60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        sne o;
        r4f.h(bArr);
        sne o2 = sne.o(bArr.length, bArr);
        r4f.h(bArr2);
        sne o3 = sne.o(bArr2.length, bArr2);
        r4f.h(bArr3);
        sne o4 = sne.o(bArr3.length, bArr3);
        r4f.h(bArr4);
        sne o5 = sne.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = sne.o(bArr5.length, bArr5);
        }
        this.a = o2;
        this.b = o3;
        this.c = o4;
        this.d = o5;
        this.e = o;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", e1e.b(this.b.p()));
            jSONObject.put("authenticatorData", e1e.b(this.c.p()));
            jSONObject.put("signature", e1e.b(this.d.p()));
            sne sneVar = this.e;
            if (sneVar != null) {
                if (sneVar == null) {
                    p = null;
                } else {
                    p = sneVar.p();
                }
                jSONObject.put("userHandle", e1e.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            lec.g("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d60) {
            d60 d60Var = (d60) obj;
            if (o3f.a(this.a, d60Var.a) && o3f.a(this.b, d60Var.b) && o3f.a(this.c, d60Var.c) && o3f.a(this.d, d60Var.d) && o3f.a(this.e, d60Var.e)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        byte[] p;
        ou9 ou9Var = new ou9(getClass().getSimpleName(), (byte) 26);
        xje xjeVar = oke.d;
        byte[] p2 = this.a.p();
        ou9Var.B(xjeVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        ou9Var.B(xjeVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        ou9Var.B(xjeVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        ou9Var.B(xjeVar.c(p5.length, p5), "signature");
        sne sneVar = this.e;
        if (sneVar == null) {
            p = null;
        } else {
            p = sneVar.p();
        }
        if (p != null) {
            ou9Var.B(xjeVar.c(p.length, p), "userHandle");
        }
        return ou9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = u6f.r(parcel, 20293);
        u6f.c(parcel, 2, this.a.p());
        u6f.c(parcel, 3, this.b.p());
        u6f.c(parcel, 4, this.c.p());
        u6f.c(parcel, 5, this.d.p());
        sne sneVar = this.e;
        if (sneVar == null) {
            p = null;
        } else {
            p = sneVar.p();
        }
        u6f.c(parcel, 6, p);
        u6f.s(parcel, r);
    }
}
