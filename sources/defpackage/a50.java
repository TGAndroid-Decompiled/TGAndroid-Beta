package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class a50 extends d50 {
    public static final Parcelable.Creator<a50> CREATOR = new fpe((byte) 12);
    public final die a;
    public final die b;
    public final die c;
    public final die d;
    public final die e;

    public a50(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        die o;
        vye.h(bArr);
        die o2 = die.o(bArr.length, bArr);
        vye.h(bArr2);
        die o3 = die.o(bArr2.length, bArr2);
        vye.h(bArr3);
        die o4 = die.o(bArr3.length, bArr3);
        vye.h(bArr4);
        die o5 = die.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = die.o(bArr5.length, bArr5);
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
            jSONObject.put("clientDataJSON", ivd.b(this.b.p()));
            jSONObject.put("authenticatorData", ivd.b(this.c.p()));
            jSONObject.put("signature", ivd.b(this.d.p()));
            die dieVar = this.e;
            if (dieVar != null) {
                if (dieVar == null) {
                    p = null;
                } else {
                    p = dieVar.p();
                }
                jSONObject.put("userHandle", ivd.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            wtb.j("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a50) {
            a50 a50Var = (a50) obj;
            if (txe.a(this.a, a50Var.a) && txe.a(this.b, a50Var.b) && txe.a(this.c, a50Var.c) && txe.a(this.d, a50Var.d) && txe.a(this.e, a50Var.e)) {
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
        uq9 uq9Var = new uq9(getClass().getSimpleName(), (byte) 25);
        iee ieeVar = zee.d;
        byte[] p2 = this.a.p();
        uq9Var.B(ieeVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        uq9Var.B(ieeVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        uq9Var.B(ieeVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        uq9Var.B(ieeVar.c(p5.length, p5), "signature");
        die dieVar = this.e;
        if (dieVar == null) {
            p = null;
        } else {
            p = dieVar.p();
        }
        if (p != null) {
            uq9Var.B(ieeVar.c(p.length, p), "userHandle");
        }
        return uq9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = a1f.r(parcel, 20293);
        a1f.c(parcel, 2, this.a.p());
        a1f.c(parcel, 3, this.b.p());
        a1f.c(parcel, 4, this.c.p());
        a1f.c(parcel, 5, this.d.p());
        die dieVar = this.e;
        if (dieVar == null) {
            p = null;
        } else {
            p = dieVar.p();
        }
        a1f.c(parcel, 6, p);
        a1f.s(parcel, r);
    }
}
