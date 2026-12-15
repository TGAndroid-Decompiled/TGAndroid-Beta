package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class j60 extends m60 {
    public static final Parcelable.Creator<j60> CREATOR = new xwe((byte) 12);
    public final wpe a;
    public final wpe b;
    public final wpe c;
    public final wpe d;
    public final wpe e;

    public j60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        wpe o;
        z6f.h(bArr);
        wpe o2 = wpe.o(bArr.length, bArr);
        z6f.h(bArr2);
        wpe o3 = wpe.o(bArr2.length, bArr2);
        z6f.h(bArr3);
        wpe o4 = wpe.o(bArr3.length, bArr3);
        z6f.h(bArr4);
        wpe o5 = wpe.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = wpe.o(bArr5.length, bArr5);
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
            jSONObject.put("clientDataJSON", i3e.b(this.b.p()));
            jSONObject.put("authenticatorData", i3e.b(this.c.p()));
            jSONObject.put("signature", i3e.b(this.d.p()));
            wpe wpeVar = this.e;
            if (wpeVar != null) {
                if (wpeVar == null) {
                    p = null;
                } else {
                    p = wpeVar.p();
                }
                jSONObject.put("userHandle", i3e.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            gfc.h("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j60) {
            j60 j60Var = (j60) obj;
            if (x5f.a(this.a, j60Var.a) && x5f.a(this.b, j60Var.b) && x5f.a(this.c, j60Var.c) && x5f.a(this.d, j60Var.d) && x5f.a(this.e, j60Var.e)) {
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
        ym9 ym9Var = new ym9(getClass().getSimpleName(), (byte) 28);
        bme bmeVar = sme.d;
        byte[] p2 = this.a.p();
        ym9Var.B(bmeVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        ym9Var.B(bmeVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        ym9Var.B(bmeVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        ym9Var.B(bmeVar.c(p5.length, p5), "signature");
        wpe wpeVar = this.e;
        if (wpeVar == null) {
            p = null;
        } else {
            p = wpeVar.p();
        }
        if (p != null) {
            ym9Var.B(bmeVar.c(p.length, p), "userHandle");
        }
        return ym9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = c9f.r(parcel, 20293);
        c9f.c(parcel, 2, this.a.p());
        c9f.c(parcel, 3, this.b.p());
        c9f.c(parcel, 4, this.c.p());
        c9f.c(parcel, 5, this.d.p());
        wpe wpeVar = this.e;
        if (wpeVar == null) {
            p = null;
        } else {
            p = wpeVar.p();
        }
        c9f.c(parcel, 6, p);
        c9f.s(parcel, r);
    }
}
