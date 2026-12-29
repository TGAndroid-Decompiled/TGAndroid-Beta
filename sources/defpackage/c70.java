package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class c70 extends f70 {
    public static final Parcelable.Creator<c70> CREATOR = new mnh((byte) 12);
    public final lgh a;
    public final lgh b;
    public final lgh c;
    public final lgh d;
    public final lgh e;

    public c70(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        lgh o;
        ryh.h(bArr);
        lgh o2 = lgh.o(bArr.length, bArr);
        ryh.h(bArr2);
        lgh o3 = lgh.o(bArr2.length, bArr2);
        ryh.h(bArr3);
        lgh o4 = lgh.o(bArr3.length, bArr3);
        ryh.h(bArr4);
        lgh o5 = lgh.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = lgh.o(bArr5.length, bArr5);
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
            jSONObject.put("clientDataJSON", xug.b(this.b.p()));
            jSONObject.put("authenticatorData", xug.b(this.c.p()));
            jSONObject.put("signature", xug.b(this.d.p()));
            lgh lghVar = this.e;
            if (lghVar != null) {
                if (lghVar == null) {
                    p = null;
                } else {
                    p = lghVar.p();
                }
                jSONObject.put("userHandle", xug.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            cze.g("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c70) {
            c70 c70Var = (c70) obj;
            if (kxh.a(this.a, c70Var.a) && kxh.a(this.b, c70Var.b) && kxh.a(this.c, c70Var.c) && kxh.a(this.d, c70Var.d) && kxh.a(this.e, c70Var.e)) {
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
        sbg sbgVar = new sbg(getClass().getSimpleName(), (byte) 7);
        rch rchVar = idh.d;
        byte[] p2 = this.a.p();
        sbgVar.c(rchVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        sbgVar.c(rchVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        sbgVar.c(rchVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        sbgVar.c(rchVar.c(p5.length, p5), "signature");
        lgh lghVar = this.e;
        if (lghVar == null) {
            p = null;
        } else {
            p = lghVar.p();
        }
        if (p != null) {
            sbgVar.c(rchVar.c(p.length, p), "userHandle");
        }
        return sbgVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = n0i.r(parcel, 20293);
        n0i.c(parcel, 2, this.a.p());
        n0i.c(parcel, 3, this.b.p());
        n0i.c(parcel, 4, this.c.p());
        n0i.c(parcel, 5, this.d.p());
        lgh lghVar = this.e;
        if (lghVar == null) {
            p = null;
        } else {
            p = lghVar.p();
        }
        n0i.c(parcel, 6, p);
        n0i.s(parcel, r);
    }
}
