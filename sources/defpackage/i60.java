package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class i60 extends l60 {
    public static final Parcelable.Creator<i60> CREATOR = new mve((byte) 12);
    public final loe a;
    public final loe b;
    public final loe c;
    public final loe d;
    public final loe e;

    public i60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        loe o;
        o5f.h(bArr);
        loe o2 = loe.o(bArr.length, bArr);
        o5f.h(bArr2);
        loe o3 = loe.o(bArr2.length, bArr2);
        o5f.h(bArr3);
        loe o4 = loe.o(bArr3.length, bArr3);
        o5f.h(bArr4);
        loe o5 = loe.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = loe.o(bArr5.length, bArr5);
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
            jSONObject.put("clientDataJSON", x1e.b(this.b.p()));
            jSONObject.put("authenticatorData", x1e.b(this.c.p()));
            jSONObject.put("signature", x1e.b(this.d.p()));
            loe loeVar = this.e;
            if (loeVar != null) {
                if (loeVar == null) {
                    p = null;
                } else {
                    p = loeVar.p();
                }
                jSONObject.put("userHandle", x1e.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            ffc.g("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i60) {
            i60 i60Var = (i60) obj;
            if (m4f.a(this.a, i60Var.a) && m4f.a(this.b, i60Var.b) && m4f.a(this.c, i60Var.c) && m4f.a(this.d, i60Var.d) && m4f.a(this.e, i60Var.e)) {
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
        kv9 kv9Var = new kv9(getClass().getSimpleName(), (byte) 26);
        qke qkeVar = hle.d;
        byte[] p2 = this.a.p();
        kv9Var.B(qkeVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        kv9Var.B(qkeVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        kv9Var.B(qkeVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        kv9Var.B(qkeVar.c(p5.length, p5), "signature");
        loe loeVar = this.e;
        if (loeVar == null) {
            p = null;
        } else {
            p = loeVar.p();
        }
        if (p != null) {
            kv9Var.B(qkeVar.c(p.length, p), "userHandle");
        }
        return kv9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = r7f.r(parcel, 20293);
        r7f.c(parcel, 2, this.a.p());
        r7f.c(parcel, 3, this.b.p());
        r7f.c(parcel, 4, this.c.p());
        r7f.c(parcel, 5, this.d.p());
        loe loeVar = this.e;
        if (loeVar == null) {
            p = null;
        } else {
            p = loeVar.p();
        }
        r7f.c(parcel, 6, p);
        r7f.s(parcel, r);
    }
}
