package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class g69 extends c4 {
    public static final Parcelable.Creator<g69> CREATOR = new rid((byte) 23);
    public final j69 a;
    public final m69 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final m60 h;
    public final Integer n;
    public final p2c r;
    public final oz s;
    public final f60 w;
    public final String x;
    public final ResultReceiver y;

    public g69(j69 j69Var, m69 m69Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, m60 m60Var, Integer num, p2c p2cVar, String str, f60 f60Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                g69 b = b(new JSONObject(str2));
                this.a = b.a;
                this.b = b.b;
                this.c = b.c;
                this.d = b.d;
                this.e = b.e;
                this.f = b.f;
                this.h = b.h;
                this.n = b.n;
                this.r = b.r;
                this.s = b.s;
                this.w = b.w;
                this.x = str2;
                return;
            } catch (JSONException e) {
                throw new IllegalArgumentException(e);
            }
        }
        o5f.h(j69Var);
        this.a = j69Var;
        o5f.h(m69Var);
        this.b = m69Var;
        o5f.h(bArr);
        this.c = bArr;
        o5f.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = m60Var;
        this.n = num;
        this.r = p2cVar;
        if (str != null) {
            try {
                this.s = oz.a(str);
            } catch (nz e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = f60Var;
        this.x = null;
    }

    public static defpackage.g69 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g69.b(org.json.JSONObject):g69");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g69) {
            g69 g69Var = (g69) obj;
            ArrayList arrayList = g69Var.f;
            ArrayList arrayList2 = g69Var.d;
            if (m4f.a(this.a, g69Var.a) && m4f.a(this.b, g69Var.b) && Arrays.equals(this.c, g69Var.c) && m4f.a(this.e, g69Var.e)) {
                ArrayList arrayList3 = this.d;
                if (arrayList3.containsAll(arrayList2) && arrayList2.containsAll(arrayList3)) {
                    ArrayList arrayList4 = this.f;
                    if (arrayList4 == null) {
                        if (arrayList != null) {
                            return false;
                        }
                    } else if (arrayList == null || !arrayList4.containsAll(arrayList) || !arrayList.containsAll(arrayList4)) {
                        return false;
                    }
                    if (m4f.a(this.h, g69Var.h) && m4f.a(this.n, g69Var.n) && m4f.a(this.r, g69Var.r) && m4f.a(this.s, g69Var.s) && m4f.a(this.w, g69Var.w) && m4f.a(this.x, g69Var.x)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(Arrays.hashCode(this.c)), this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String b = x1e.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder l = kwb.l("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        j07.u(l, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        l.append(this.e);
        l.append(", \n excludeList=");
        l.append(valueOf4);
        l.append(", \n authenticatorSelection=");
        l.append(valueOf5);
        l.append(", \n requestId=");
        l.append(this.n);
        l.append(", \n tokenBinding=");
        l.append(valueOf6);
        l.append(", \n attestationConveyancePreference=");
        l.append(valueOf7);
        l.append(", \n authenticationExtensions=");
        l.append(valueOf8);
        l.append("}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 2, this.a, i);
        r7f.k(parcel, 3, this.b, i);
        r7f.c(parcel, 4, this.c);
        r7f.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            r7f.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        r7f.p(parcel, 7, this.f);
        r7f.k(parcel, 8, this.h, i);
        r7f.i(parcel, 9, this.n);
        r7f.k(parcel, 10, this.r, i);
        oz ozVar = this.s;
        if (ozVar == null) {
            str = null;
        } else {
            str = ozVar.a;
        }
        r7f.l(parcel, 11, str);
        r7f.k(parcel, 12, this.w, i);
        r7f.l(parcel, 13, this.x);
        r7f.k(parcel, 14, this.y, i);
        r7f.s(parcel, r);
    }

    public g69(String str) {
        try {
            g69 b = b(new JSONObject(str));
            this.a = b.a;
            this.b = b.b;
            this.c = b.c;
            this.d = b.d;
            this.e = b.e;
            this.f = b.f;
            this.h = b.h;
            this.n = b.n;
            this.r = b.r;
            this.s = b.s;
            this.w = b.w;
            this.x = str;
        } catch (JSONException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
