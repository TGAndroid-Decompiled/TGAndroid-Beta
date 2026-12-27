package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class s70 extends v70 {
    public static final Parcelable.Creator<s70> CREATOR = new ltg((byte) 12);
    public final kmg a;
    public final kmg b;
    public final kmg c;
    public final kmg d;
    public final kmg e;

    public s70(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        kmg o;
        g4h.h(bArr);
        kmg o2 = kmg.o(bArr.length, bArr);
        g4h.h(bArr2);
        kmg o3 = kmg.o(bArr2.length, bArr2);
        g4h.h(bArr3);
        kmg o4 = kmg.o(bArr3.length, bArr3);
        g4h.h(bArr4);
        kmg o5 = kmg.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = kmg.o(bArr5.length, bArr5);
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
            jSONObject.put("clientDataJSON", o0g.b(this.b.p()));
            jSONObject.put("authenticatorData", o0g.b(this.c.p()));
            jSONObject.put("signature", o0g.b(this.d.p()));
            kmg kmgVar = this.e;
            if (kmgVar != null) {
                if (kmgVar == null) {
                    p = null;
                } else {
                    p = kmgVar.p();
                }
                jSONObject.put("userHandle", o0g.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            zwd.h("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s70) {
            s70 s70Var = (s70) obj;
            if (a3h.a(this.a, s70Var.a) && a3h.a(this.b, s70Var.b) && a3h.a(this.c, s70Var.c) && a3h.a(this.d, s70Var.d) && a3h.a(this.e, s70Var.e)) {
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
        nof nofVar = new nof(getClass().getSimpleName(), (byte) 2);
        pig pigVar = gjg.d;
        byte[] p2 = this.a.p();
        nofVar.b(pigVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        nofVar.b(pigVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        nofVar.b(pigVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        nofVar.b(pigVar.c(p5.length, p5), "signature");
        kmg kmgVar = this.e;
        if (kmgVar == null) {
            p = null;
        } else {
            p = kmgVar.p();
        }
        if (p != null) {
            nofVar.b(pigVar.c(p.length, p), "userHandle");
        }
        return nofVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = g6h.r(parcel, 20293);
        g6h.c(parcel, 2, this.a.p());
        g6h.c(parcel, 3, this.b.p());
        g6h.c(parcel, 4, this.c.p());
        g6h.c(parcel, 5, this.d.p());
        kmg kmgVar = this.e;
        if (kmgVar == null) {
            p = null;
        } else {
            p = kmgVar.p();
        }
        g6h.c(parcel, 6, p);
        g6h.s(parcel, r);
    }
}
