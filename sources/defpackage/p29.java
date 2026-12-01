package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class p29 extends c4 {
    public static final Parcelable.Creator<p29> CREATOR = new ffd((byte) 23);
    public final s29 a;
    public final v29 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final o50 h;
    public final Integer n;
    public final gzb r;
    public final py s;
    public final h50 w;
    public final String x;
    public final ResultReceiver y;

    public p29(s29 s29Var, v29 v29Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, o50 o50Var, Integer num, gzb gzbVar, String str, h50 h50Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                p29 b = b(new JSONObject(str2));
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
        x1f.h(s29Var);
        this.a = s29Var;
        x1f.h(v29Var);
        this.b = v29Var;
        x1f.h(bArr);
        this.c = bArr;
        x1f.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = o50Var;
        this.n = num;
        this.r = gzbVar;
        if (str != null) {
            try {
                this.s = py.a(str);
            } catch (oy e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = h50Var;
        this.x = null;
    }

    public static defpackage.p29 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p29.b(org.json.JSONObject):p29");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p29) {
            p29 p29Var = (p29) obj;
            ArrayList arrayList = p29Var.f;
            ArrayList arrayList2 = p29Var.d;
            if (s0f.a(this.a, p29Var.a) && s0f.a(this.b, p29Var.b) && Arrays.equals(this.c, p29Var.c) && s0f.a(this.e, p29Var.e)) {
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
                    if (s0f.a(this.h, p29Var.h) && s0f.a(this.n, p29Var.n) && s0f.a(this.r, p29Var.r) && s0f.a(this.s, p29Var.s) && s0f.a(this.w, p29Var.w) && s0f.a(this.x, p29Var.x)) {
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
        String b = lyd.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder m = psb.m("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        rw6.v(m, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        m.append(this.e);
        m.append(", \n excludeList=");
        m.append(valueOf4);
        m.append(", \n authenticatorSelection=");
        m.append(valueOf5);
        m.append(", \n requestId=");
        m.append(this.n);
        m.append(", \n tokenBinding=");
        m.append(valueOf6);
        m.append(", \n attestationConveyancePreference=");
        m.append(valueOf7);
        m.append(", \n authenticationExtensions=");
        m.append(valueOf8);
        m.append("}");
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 2, this.a, i);
        y3f.k(parcel, 3, this.b, i);
        y3f.c(parcel, 4, this.c);
        y3f.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            y3f.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        y3f.p(parcel, 7, this.f);
        y3f.k(parcel, 8, this.h, i);
        y3f.i(parcel, 9, this.n);
        y3f.k(parcel, 10, this.r, i);
        py pyVar = this.s;
        if (pyVar == null) {
            str = null;
        } else {
            str = pyVar.a;
        }
        y3f.l(parcel, 11, str);
        y3f.k(parcel, 12, this.w, i);
        y3f.l(parcel, 13, this.x);
        y3f.k(parcel, 14, this.y, i);
        y3f.s(parcel, r);
    }

    public p29(String str) {
        try {
            p29 b = b(new JSONObject(str));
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
