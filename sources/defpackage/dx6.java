package defpackage;

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
public final class dx6 {
    public static final dx6 g = new qw6().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final yw6 b;
    public final xw6 c;
    public final lx6 d;
    public final tw6 e;
    public final zw6 f;

    public dx6(String str, tw6 tw6Var, yw6 yw6Var, xw6 xw6Var, lx6 lx6Var, zw6 zw6Var) {
        this.a = str;
        this.b = yw6Var;
        this.c = xw6Var;
        this.d = lx6Var;
        this.e = tw6Var;
        this.f = zw6Var;
    }

    public static dx6 a(int i2, Bundle bundle) {
        xw6 xw6Var;
        lx6 b;
        boolean z;
        boolean z2;
        boolean z3;
        tw6 tw6Var;
        zw6 zw6Var;
        Map b2;
        byte[] bArr;
        vw6 vw6Var;
        pw6 pw6Var;
        te9 f;
        te9 b3;
        yw6 yw6Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            xw6Var = xw6.f;
        } else {
            ww6 ww6Var = new ww6();
            String str = xw6.g;
            xw6 xw6Var2 = xw6.f;
            ww6Var.a = bundle2.getLong(str, xw6Var2.a);
            ww6Var.b = bundle2.getLong(xw6.h, xw6Var2.b);
            ww6Var.c = bundle2.getLong(xw6.i, xw6Var2.c);
            ww6Var.d = bundle2.getFloat(xw6.j, xw6Var2.d);
            ww6Var.e = bundle2.getFloat(xw6.k, xw6Var2.e);
            xw6Var = new xw6(ww6Var);
        }
        xw6 xw6Var3 = xw6Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = lx6.M;
        } else {
            b = lx6.b(i2, bundle3);
        }
        lx6 lx6Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            tw6Var = tw6.r;
        } else {
            rw6 rw6Var = new rw6();
            String str2 = sw6.j;
            sw6 sw6Var = sw6.i;
            long j2 = sw6Var.a;
            long j3 = sw6Var.d;
            long j4 = sw6Var.b;
            long T = hic.T(bundle4.getLong(str2, j2));
            boolean z4 = true;
            if (T >= 0) {
                z = true;
            } else {
                z = false;
            }
            v2f.f(z);
            rw6Var.a = T;
            long T2 = hic.T(bundle4.getLong(sw6.k, sw6Var.c));
            if (T2 != Long.MIN_VALUE && T2 < 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            v2f.f(z2);
            rw6Var.b = T2;
            rw6Var.c = bundle4.getBoolean(sw6.l, sw6Var.e);
            rw6Var.d = bundle4.getBoolean(sw6.m, sw6Var.f);
            rw6Var.e = bundle4.getBoolean(sw6.n, sw6Var.g);
            rw6Var.f = bundle4.getBoolean(sw6.q, sw6Var.h);
            long j5 = bundle4.getLong(sw6.o, j4);
            if (j5 != j4) {
                if (j5 >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                v2f.f(z3);
                rw6Var.a = j5;
            }
            long j6 = bundle4.getLong(sw6.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z4 = false;
                }
                v2f.f(z4);
                rw6Var.b = j6;
            }
            tw6Var = new sw6(rw6Var);
        }
        tw6 tw6Var2 = tw6Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            zw6Var = zw6.d;
        } else {
            oo3 oo3Var = new oo3((byte) 17, false);
            oo3Var.b = (Uri) bundle5.getParcelable(zw6.e);
            oo3Var.c = bundle5.getString(zw6.f);
            oo3Var.d = hic.o(bundle5.getBundle(zw6.g));
            zw6Var = new zw6(oo3Var);
        }
        zw6 zw6Var2 = zw6Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            yw6Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(yw6.k);
            if (bundle7 == null) {
                vw6Var = null;
            } else {
                String string2 = bundle7.getString(vw6.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(vw6.j);
                String str3 = vw6.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = ye9.h;
                } else {
                    HashMap hashMap = new HashMap();
                    if (bundle9 != bundle8) {
                        for (String str4 : bundle9.keySet()) {
                            String string3 = bundle9.getString(str4);
                            if (string3 != null) {
                                hashMap.put(str4, string3);
                            }
                        }
                    }
                    b2 = os5.b(hashMap);
                }
                boolean z5 = bundle7.getBoolean(vw6.l, false);
                boolean z6 = bundle7.getBoolean(vw6.m, false);
                boolean z7 = bundle7.getBoolean(vw6.n, false);
                String str5 = vw6.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                ks5 q = ks5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(vw6.p);
                uw6 uw6Var = new uw6();
                uw6Var.a = fromString;
                uw6Var.b = uri;
                uw6Var.c = os5.b(b2);
                uw6Var.d = z5;
                uw6Var.f = z7;
                uw6Var.e = z6;
                uw6Var.g = ks5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                uw6Var.h = bArr;
                vw6Var = new vw6(uw6Var);
            }
            Bundle bundle10 = bundle6.getBundle(yw6.l);
            if (bundle10 == null) {
                pw6Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(pw6.b);
                uri2.getClass();
                gj4 gj4Var = new gj4((byte) 16, false);
                gj4Var.b = uri2;
                pw6Var = new pw6(gj4Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(yw6.m);
            if (parcelableArrayList == null) {
                is5 is5Var = ks5.b;
                f = te9.e;
            } else {
                hs5 p = ks5.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new oib(bundle11.getInt(oib.d, 0), bundle11.getInt(oib.e, 0), bundle11.getInt(oib.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                f = p.f();
            }
            te9 te9Var = f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(yw6.o);
            if (parcelableArrayList2 == null) {
                is5 is5Var2 = ks5.b;
                b3 = te9.e;
            } else {
                b3 = d41.b(new o41((byte) 11), parcelableArrayList2);
            }
            te9 te9Var2 = b3;
            long j7 = bundle6.getLong(yw6.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(yw6.i);
            uri3.getClass();
            yw6Var = new yw6(uri3, bundle6.getString(yw6.j), vw6Var, pw6Var, te9Var, bundle6.getString(yw6.n), te9Var2, j7);
        }
        return new dx6(string, tw6Var2, yw6Var, xw6Var3, lx6Var, zw6Var2);
    }

    public final Bundle b(int i2, boolean z) {
        yw6 yw6Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        xw6 xw6Var = xw6.f;
        xw6 xw6Var2 = this.c;
        if (!xw6Var2.equals(xw6Var)) {
            bundle.putBundle(i, xw6Var2.b());
        }
        lx6 lx6Var = lx6.M;
        lx6 lx6Var2 = this.d;
        if (!lx6Var2.equals(lx6Var)) {
            bundle.putBundle(j, lx6Var2.c(i2));
        }
        sw6 sw6Var = sw6.i;
        tw6 tw6Var = this.e;
        if (!tw6Var.equals(sw6Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = tw6Var.a;
            if (j2 != sw6Var.a) {
                bundle2.putLong(sw6.j, j2);
            }
            long j3 = tw6Var.c;
            if (j3 != sw6Var.c) {
                bundle2.putLong(sw6.k, j3);
            }
            long j4 = tw6Var.b;
            if (j4 != sw6Var.b) {
                bundle2.putLong(sw6.o, j4);
            }
            long j5 = tw6Var.d;
            if (j5 != sw6Var.d) {
                bundle2.putLong(sw6.p, j5);
            }
            boolean z2 = tw6Var.e;
            if (z2 != sw6Var.e) {
                bundle2.putBoolean(sw6.l, z2);
            }
            boolean z3 = tw6Var.f;
            if (z3 != sw6Var.f) {
                bundle2.putBoolean(sw6.m, z3);
            }
            boolean z4 = tw6Var.g;
            if (z4 != sw6Var.g) {
                bundle2.putBoolean(sw6.n, z4);
            }
            boolean z5 = tw6Var.h;
            if (z5 != sw6Var.h) {
                bundle2.putBoolean(sw6.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        zw6 zw6Var = zw6.d;
        zw6 zw6Var2 = this.f;
        if (!zw6Var2.equals(zw6Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = zw6Var2.a;
            if (uri != null) {
                bundle3.putParcelable(zw6.e, uri);
            }
            String str2 = zw6Var2.b;
            if (str2 != null) {
                bundle3.putString(zw6.f, str2);
            }
            Bundle bundle4 = zw6Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(zw6.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (yw6Var = this.b) != null) {
            ks5 ks5Var = yw6Var.g;
            List list = yw6Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(yw6.i, yw6Var.a);
            String str3 = yw6Var.b;
            if (str3 != null) {
                bundle5.putString(yw6.j, str3);
            }
            vw6 vw6Var = yw6Var.c;
            if (vw6Var != null) {
                String str4 = yw6.k;
                ks5 ks5Var2 = vw6Var.g;
                os5 os5Var = vw6Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(vw6.i, vw6Var.a.toString());
                Uri uri2 = vw6Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(vw6.j, uri2);
                }
                if (!os5Var.isEmpty()) {
                    String str5 = vw6.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : os5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = vw6Var.d;
                if (z6) {
                    bundle6.putBoolean(vw6.l, z6);
                }
                boolean z7 = vw6Var.e;
                if (z7) {
                    bundle6.putBoolean(vw6.m, z7);
                }
                boolean z8 = vw6Var.f;
                if (z8) {
                    bundle6.putBoolean(vw6.n, z8);
                }
                if (!ks5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(vw6.o, new ArrayList<>(ks5Var2));
                }
                byte[] bArr = vw6Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(vw6.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            pw6 pw6Var = yw6Var.d;
            if (pw6Var != null) {
                String str6 = yw6.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(pw6.b, pw6Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(yw6.m, d41.c(list, new o41((byte) 9)));
            }
            String str7 = yw6Var.f;
            if (str7 != null) {
                bundle5.putString(yw6.n, str7);
            }
            if (!ks5Var.isEmpty()) {
                bundle5.putParcelableArrayList(yw6.o, d41.c(ks5Var, new o41((byte) 10)));
            }
            long j6 = yw6Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(yw6.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof dx6) {
                dx6 dx6Var = (dx6) obj;
                if (Objects.equals(this.a, dx6Var.a) && this.e.equals(dx6Var.e) && Objects.equals(this.b, dx6Var.b) && this.c.equals(dx6Var.c) && Objects.equals(this.d, dx6Var.d) && Objects.equals(this.f, dx6Var.f)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i2;
        int hashCode = this.a.hashCode() * 31;
        yw6 yw6Var = this.b;
        if (yw6Var != null) {
            i2 = yw6Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
