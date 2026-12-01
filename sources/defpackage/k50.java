package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class k50 extends n50 {
    public static final Parcelable.Creator<k50> CREATOR = new ase((byte) 12);
    public final zke a;
    public final zke b;
    public final zke c;
    public final zke d;
    public final zke e;

    public k50(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        zke o;
        x1f.h(bArr);
        zke o2 = zke.o(bArr.length, bArr);
        x1f.h(bArr2);
        zke o3 = zke.o(bArr2.length, bArr2);
        x1f.h(bArr3);
        zke o4 = zke.o(bArr3.length, bArr3);
        x1f.h(bArr4);
        zke o5 = zke.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = zke.o(bArr5.length, bArr5);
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
            jSONObject.put("clientDataJSON", lyd.b(this.b.p()));
            jSONObject.put("authenticatorData", lyd.b(this.c.p()));
            jSONObject.put("signature", lyd.b(this.d.p()));
            zke zkeVar = this.e;
            if (zkeVar != null) {
                if (zkeVar == null) {
                    p = null;
                } else {
                    p = zkeVar.p();
                }
                jSONObject.put("userHandle", lyd.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            nic.g("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k50) {
            k50 k50Var = (k50) obj;
            if (s0f.a(this.a, k50Var.a) && s0f.a(this.b, k50Var.b) && s0f.a(this.c, k50Var.c) && s0f.a(this.d, k50Var.d) && s0f.a(this.e, k50Var.e)) {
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
        is9 is9Var = new is9(getClass().getSimpleName(), (byte) 26);
        ehe eheVar = vhe.d;
        byte[] p2 = this.a.p();
        is9Var.B(eheVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        is9Var.B(eheVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        is9Var.B(eheVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        is9Var.B(eheVar.c(p5.length, p5), "signature");
        zke zkeVar = this.e;
        if (zkeVar == null) {
            p = null;
        } else {
            p = zkeVar.p();
        }
        if (p != null) {
            is9Var.B(eheVar.c(p.length, p), "userHandle");
        }
        return is9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = y3f.r(parcel, 20293);
        y3f.c(parcel, 2, this.a.p());
        y3f.c(parcel, 3, this.b.p());
        y3f.c(parcel, 4, this.c.p());
        y3f.c(parcel, 5, this.d.p());
        zke zkeVar = this.e;
        if (zkeVar == null) {
            p = null;
        } else {
            p = zkeVar.p();
        }
        y3f.c(parcel, 6, p);
        y3f.s(parcel, r);
    }
}
