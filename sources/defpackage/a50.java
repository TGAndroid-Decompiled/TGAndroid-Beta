package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class a50 extends d50 {
    public static final Parcelable.Creator<a50> CREATOR = new xqe((byte) 12);
    public final wje a;
    public final wje b;
    public final wje c;
    public final wje d;
    public final wje e;

    public a50(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        wje o;
        r0f.h(bArr);
        wje o2 = wje.o(bArr.length, bArr);
        r0f.h(bArr2);
        wje o3 = wje.o(bArr2.length, bArr2);
        r0f.h(bArr3);
        wje o4 = wje.o(bArr3.length, bArr3);
        r0f.h(bArr4);
        wje o5 = wje.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = wje.o(bArr5.length, bArr5);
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
            jSONObject.put("clientDataJSON", hxd.b(this.b.p()));
            jSONObject.put("authenticatorData", hxd.b(this.c.p()));
            jSONObject.put("signature", hxd.b(this.d.p()));
            wje wjeVar = this.e;
            if (wjeVar != null) {
                if (wjeVar == null) {
                    p = null;
                } else {
                    p = wjeVar.p();
                }
                jSONObject.put("userHandle", hxd.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            fhc.g("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a50) {
            a50 a50Var = (a50) obj;
            if (nze.a(this.a, a50Var.a) && nze.a(this.b, a50Var.b) && nze.a(this.c, a50Var.c) && nze.a(this.d, a50Var.d) && nze.a(this.e, a50Var.e)) {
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
        er9 er9Var = new er9(getClass().getSimpleName(), (byte) 26);
        age ageVar = sge.d;
        byte[] p2 = this.a.p();
        er9Var.B(ageVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        er9Var.B(ageVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        er9Var.B(ageVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        er9Var.B(ageVar.c(p5.length, p5), "signature");
        wje wjeVar = this.e;
        if (wjeVar == null) {
            p = null;
        } else {
            p = wjeVar.p();
        }
        if (p != null) {
            er9Var.B(ageVar.c(p.length, p), "userHandle");
        }
        return er9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = u2f.r(parcel, 20293);
        u2f.c(parcel, 2, this.a.p());
        u2f.c(parcel, 3, this.b.p());
        u2f.c(parcel, 4, this.c.p());
        u2f.c(parcel, 5, this.d.p());
        wje wjeVar = this.e;
        if (wjeVar == null) {
            p = null;
        } else {
            p = wjeVar.p();
        }
        u2f.c(parcel, 6, p);
        u2f.s(parcel, r);
    }
}
