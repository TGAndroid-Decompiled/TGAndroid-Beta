package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class d89 extends c4 {
    public static final Parcelable.Creator<d89> CREATOR = new zag((byte) 23);
    public final g89 a;
    public final j89 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final g70 h;
    public final Integer n;
    public final fse r;
    public final d00 s;
    public final z60 w;
    public final String x;
    public final ResultReceiver y;

    public d89(g89 g89Var, j89 j89Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, g70 g70Var, Integer num, fse fseVar, String str, z60 z60Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                d89 b = b(new JSONObject(str2));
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
        ryh.h(g89Var);
        this.a = g89Var;
        ryh.h(j89Var);
        this.b = j89Var;
        ryh.h(bArr);
        this.c = bArr;
        ryh.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = g70Var;
        this.n = num;
        this.r = fseVar;
        if (str != null) {
            try {
                this.s = d00.a(str);
            } catch (c00 e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = z60Var;
        this.x = null;
    }

    public static defpackage.d89 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d89.b(org.json.JSONObject):d89");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d89) {
            d89 d89Var = (d89) obj;
            ArrayList arrayList = d89Var.f;
            ArrayList arrayList2 = d89Var.d;
            if (kxh.a(this.a, d89Var.a) && kxh.a(this.b, d89Var.b) && Arrays.equals(this.c, d89Var.c) && kxh.a(this.e, d89Var.e)) {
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
                    if (kxh.a(this.h, d89Var.h) && kxh.a(this.n, d89Var.n) && kxh.a(this.r, d89Var.r) && kxh.a(this.s, d89Var.s) && kxh.a(this.w, d89Var.w) && kxh.a(this.x, d89Var.x)) {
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
        String b = xug.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder n = mob.n("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        zt6.x(n, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        n.append(this.e);
        n.append(", \n excludeList=");
        n.append(valueOf4);
        n.append(", \n authenticatorSelection=");
        n.append(valueOf5);
        n.append(", \n requestId=");
        n.append(this.n);
        n.append(", \n tokenBinding=");
        n.append(valueOf6);
        n.append(", \n attestationConveyancePreference=");
        n.append(valueOf7);
        n.append(", \n authenticationExtensions=");
        n.append(valueOf8);
        n.append("}");
        return n.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 2, this.a, i);
        n0i.k(parcel, 3, this.b, i);
        n0i.c(parcel, 4, this.c);
        n0i.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            n0i.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        n0i.p(parcel, 7, this.f);
        n0i.k(parcel, 8, this.h, i);
        n0i.i(parcel, 9, this.n);
        n0i.k(parcel, 10, this.r, i);
        d00 d00Var = this.s;
        if (d00Var == null) {
            str = null;
        } else {
            str = d00Var.a;
        }
        n0i.l(parcel, 11, str);
        n0i.k(parcel, 12, this.w, i);
        n0i.l(parcel, 13, this.x);
        n0i.k(parcel, 14, this.y, i);
        n0i.s(parcel, r);
    }

    public d89(String str) {
        try {
            d89 b = b(new JSONObject(str));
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
