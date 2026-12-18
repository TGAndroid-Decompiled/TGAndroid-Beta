package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class vd9 extends c4 {
    public static final Parcelable.Creator<vd9> CREATOR = new evd((byte) 23);
    public final yd9 a;
    public final be9 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final y60 h;
    public final Integer n;
    public final ucc r;
    public final sz s;
    public final r60 w;
    public final String x;
    public final ResultReceiver y;

    public vd9(yd9 yd9Var, be9 be9Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, y60 y60Var, Integer num, ucc uccVar, String str, r60 r60Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                vd9 b = b(new JSONObject(str2));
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
        mif.h(yd9Var);
        this.a = yd9Var;
        mif.h(be9Var);
        this.b = be9Var;
        mif.h(bArr);
        this.c = bArr;
        mif.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = y60Var;
        this.n = num;
        this.r = uccVar;
        if (str != null) {
            try {
                this.s = sz.a(str);
            } catch (rz e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = r60Var;
        this.x = null;
    }

    public static defpackage.vd9 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd9.b(org.json.JSONObject):vd9");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vd9) {
            vd9 vd9Var = (vd9) obj;
            ArrayList arrayList = vd9Var.f;
            ArrayList arrayList2 = vd9Var.d;
            if (ghf.a(this.a, vd9Var.a) && ghf.a(this.b, vd9Var.b) && Arrays.equals(this.c, vd9Var.c) && ghf.a(this.e, vd9Var.e)) {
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
                    if (ghf.a(this.h, vd9Var.h) && ghf.a(this.n, vd9Var.n) && ghf.a(this.r, vd9Var.r) && ghf.a(this.s, vd9Var.s) && ghf.a(this.w, vd9Var.w) && ghf.a(this.x, vd9Var.x)) {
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
        String b = oee.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder j = cyb.j("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        ny6.v(j, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        j.append(this.e);
        j.append(", \n excludeList=");
        j.append(valueOf4);
        j.append(", \n authenticatorSelection=");
        j.append(valueOf5);
        j.append(", \n requestId=");
        j.append(this.n);
        j.append(", \n tokenBinding=");
        j.append(valueOf6);
        j.append(", \n attestationConveyancePreference=");
        j.append(valueOf7);
        j.append(", \n authenticationExtensions=");
        j.append(valueOf8);
        j.append("}");
        return j.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 2, this.a, i);
        hkf.k(parcel, 3, this.b, i);
        hkf.c(parcel, 4, this.c);
        hkf.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            hkf.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        hkf.p(parcel, 7, this.f);
        hkf.k(parcel, 8, this.h, i);
        hkf.i(parcel, 9, this.n);
        hkf.k(parcel, 10, this.r, i);
        sz szVar = this.s;
        if (szVar == null) {
            str = null;
        } else {
            str = szVar.a;
        }
        hkf.l(parcel, 11, str);
        hkf.k(parcel, 12, this.w, i);
        hkf.l(parcel, 13, this.x);
        hkf.k(parcel, 14, this.y, i);
        hkf.s(parcel, r);
    }

    public vd9(String str) {
        try {
            vd9 b = b(new JSONObject(str));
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
