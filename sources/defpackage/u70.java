package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class u70 extends x70 {
    public static final Parcelable.Creator<u70> CREATOR = new w8f((byte) 12);
    public final v1f a;
    public final v1f b;
    public final v1f c;
    public final v1f d;
    public final v1f e;

    public u70(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        v1f o;
        rjf.h(bArr);
        v1f o2 = v1f.o(bArr.length, bArr);
        rjf.h(bArr2);
        v1f o3 = v1f.o(bArr2.length, bArr2);
        rjf.h(bArr3);
        v1f o4 = v1f.o(bArr3.length, bArr3);
        rjf.h(bArr4);
        v1f o5 = v1f.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = v1f.o(bArr5.length, bArr5);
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
            jSONObject.put("clientDataJSON", zfe.b(this.b.p()));
            jSONObject.put("authenticatorData", zfe.b(this.c.p()));
            jSONObject.put("signature", zfe.b(this.d.p()));
            v1f v1fVar = this.e;
            if (v1fVar != null) {
                if (v1fVar == null) {
                    p = null;
                } else {
                    p = v1fVar.p();
                }
                jSONObject.put("userHandle", zfe.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            qac.h("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u70) {
            u70 u70Var = (u70) obj;
            if (lif.a(this.a, u70Var.a) && lif.a(this.b, u70Var.b) && lif.a(this.c, u70Var.c) && lif.a(this.d, u70Var.d) && lif.a(this.e, u70Var.e)) {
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
        x3e x3eVar = new x3e(getClass().getSimpleName(), (byte) 2);
        aye ayeVar = rye.d;
        byte[] p2 = this.a.p();
        x3eVar.b(ayeVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        x3eVar.b(ayeVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        x3eVar.b(ayeVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        x3eVar.b(ayeVar.c(p5.length, p5), "signature");
        v1f v1fVar = this.e;
        if (v1fVar == null) {
            p = null;
        } else {
            p = v1fVar.p();
        }
        if (p != null) {
            x3eVar.b(ayeVar.c(p.length, p), "userHandle");
        }
        return x3eVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = nlf.r(parcel, 20293);
        nlf.c(parcel, 2, this.a.p());
        nlf.c(parcel, 3, this.b.p());
        nlf.c(parcel, 4, this.c.p());
        nlf.c(parcel, 5, this.d.p());
        v1f v1fVar = this.e;
        if (v1fVar == null) {
            p = null;
        } else {
            p = v1fVar.p();
        }
        nlf.c(parcel, 6, p);
        nlf.s(parcel, r);
    }
}
