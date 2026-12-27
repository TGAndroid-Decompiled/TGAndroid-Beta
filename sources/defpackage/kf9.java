package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class kf9 extends c4 {
    public static final Parcelable.Creator<kf9> CREATOR = new zgf((byte) 23);
    public final nf9 a;
    public final qf9 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final w70 h;
    public final Integer n;
    public final dyd r;
    public final s00 s;
    public final p70 w;
    public final String x;
    public final ResultReceiver y;

    public kf9(nf9 nf9Var, qf9 qf9Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, w70 w70Var, Integer num, dyd dydVar, String str, p70 p70Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                kf9 b = b(new JSONObject(str2));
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
        g4h.h(nf9Var);
        this.a = nf9Var;
        g4h.h(qf9Var);
        this.b = qf9Var;
        g4h.h(bArr);
        this.c = bArr;
        g4h.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = w70Var;
        this.n = num;
        this.r = dydVar;
        if (str != null) {
            try {
                this.s = s00.a(str);
            } catch (r00 e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = p70Var;
        this.x = null;
    }

    public static defpackage.kf9 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf9.b(org.json.JSONObject):kf9");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kf9) {
            kf9 kf9Var = (kf9) obj;
            ArrayList arrayList = kf9Var.f;
            ArrayList arrayList2 = kf9Var.d;
            if (a3h.a(this.a, kf9Var.a) && a3h.a(this.b, kf9Var.b) && Arrays.equals(this.c, kf9Var.c) && a3h.a(this.e, kf9Var.e)) {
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
                    if (a3h.a(this.h, kf9Var.h) && a3h.a(this.n, kf9Var.n) && a3h.a(this.r, kf9Var.r) && a3h.a(this.s, kf9Var.s) && a3h.a(this.w, kf9Var.w) && a3h.a(this.x, kf9Var.x)) {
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
        String b = o0g.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder m = ayb.m("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        qz6.w(m, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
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
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 2, this.a, i);
        g6h.k(parcel, 3, this.b, i);
        g6h.c(parcel, 4, this.c);
        g6h.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            g6h.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        g6h.p(parcel, 7, this.f);
        g6h.k(parcel, 8, this.h, i);
        g6h.i(parcel, 9, this.n);
        g6h.k(parcel, 10, this.r, i);
        s00 s00Var = this.s;
        if (s00Var == null) {
            str = null;
        } else {
            str = s00Var.a;
        }
        g6h.l(parcel, 11, str);
        g6h.k(parcel, 12, this.w, i);
        g6h.l(parcel, 13, this.x);
        g6h.k(parcel, 14, this.y, i);
        g6h.s(parcel, r);
    }

    public kf9(String str) {
        try {
            kf9 b = b(new JSONObject(str));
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
