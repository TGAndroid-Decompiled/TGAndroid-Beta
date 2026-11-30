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
public final class lv6 {
    public static final lv6 g = new yu6().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final gv6 b;
    public final fv6 c;
    public final tv6 d;
    public final bv6 e;
    public final hv6 f;

    public lv6(String str, bv6 bv6Var, gv6 gv6Var, fv6 fv6Var, tv6 tv6Var, hv6 hv6Var) {
        this.a = str;
        this.b = gv6Var;
        this.c = fv6Var;
        this.d = tv6Var;
        this.e = bv6Var;
        this.f = hv6Var;
    }

    public static lv6 a(int i2, Bundle bundle) {
        fv6 fv6Var;
        tv6 b;
        boolean z;
        boolean z2;
        boolean z3;
        bv6 bv6Var;
        hv6 hv6Var;
        Map b2;
        byte[] bArr;
        dv6 dv6Var;
        xu6 xu6Var;
        yc9 f;
        yc9 b3;
        gv6 gv6Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            fv6Var = fv6.f;
        } else {
            ev6 ev6Var = new ev6();
            String str = fv6.g;
            fv6 fv6Var2 = fv6.f;
            ev6Var.a = bundle2.getLong(str, fv6Var2.a);
            ev6Var.b = bundle2.getLong(fv6.h, fv6Var2.b);
            ev6Var.c = bundle2.getLong(fv6.i, fv6Var2.c);
            ev6Var.d = bundle2.getFloat(fv6.j, fv6Var2.d);
            ev6Var.e = bundle2.getFloat(fv6.k, fv6Var2.e);
            fv6Var = new fv6(ev6Var);
        }
        fv6 fv6Var3 = fv6Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = tv6.M;
        } else {
            b = tv6.b(i2, bundle3);
        }
        tv6 tv6Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            bv6Var = bv6.r;
        } else {
            zu6 zu6Var = new zu6();
            String str2 = av6.j;
            av6 av6Var = av6.i;
            long j2 = av6Var.a;
            long j3 = av6Var.d;
            long j4 = av6Var.b;
            long T = egc.T(bundle4.getLong(str2, j2));
            boolean z4 = true;
            if (T >= 0) {
                z = true;
            } else {
                z = false;
            }
            u0f.f(z);
            zu6Var.a = T;
            long T2 = egc.T(bundle4.getLong(av6.k, av6Var.c));
            if (T2 != Long.MIN_VALUE && T2 < 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            u0f.f(z2);
            zu6Var.b = T2;
            zu6Var.c = bundle4.getBoolean(av6.l, av6Var.e);
            zu6Var.d = bundle4.getBoolean(av6.m, av6Var.f);
            zu6Var.e = bundle4.getBoolean(av6.n, av6Var.g);
            zu6Var.f = bundle4.getBoolean(av6.q, av6Var.h);
            long j5 = bundle4.getLong(av6.o, j4);
            if (j5 != j4) {
                if (j5 >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                u0f.f(z3);
                zu6Var.a = j5;
            }
            long j6 = bundle4.getLong(av6.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z4 = false;
                }
                u0f.f(z4);
                zu6Var.b = j6;
            }
            bv6Var = new av6(zu6Var);
        }
        bv6 bv6Var2 = bv6Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            hv6Var = hv6.d;
        } else {
            cn3 cn3Var = new cn3((byte) 17, false);
            cn3Var.b = (Uri) bundle5.getParcelable(hv6.e);
            cn3Var.c = bundle5.getString(hv6.f);
            cn3Var.d = egc.o(bundle5.getBundle(hv6.g));
            hv6Var = new hv6(cn3Var);
        }
        hv6 hv6Var2 = hv6Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            gv6Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(gv6.k);
            if (bundle7 == null) {
                dv6Var = null;
            } else {
                String string2 = bundle7.getString(dv6.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(dv6.j);
                String str3 = dv6.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = dd9.h;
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
                    b2 = wq5.b(hashMap);
                }
                boolean z5 = bundle7.getBoolean(dv6.l, false);
                boolean z6 = bundle7.getBoolean(dv6.m, false);
                boolean z7 = bundle7.getBoolean(dv6.n, false);
                String str5 = dv6.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                sq5 q = sq5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(dv6.p);
                cv6 cv6Var = new cv6();
                cv6Var.a = fromString;
                cv6Var.b = uri;
                cv6Var.c = wq5.b(b2);
                cv6Var.d = z5;
                cv6Var.f = z7;
                cv6Var.e = z6;
                cv6Var.g = sq5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                cv6Var.h = bArr;
                dv6Var = new dv6(cv6Var);
            }
            Bundle bundle10 = bundle6.getBundle(gv6.l);
            if (bundle10 == null) {
                xu6Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(xu6.b);
                uri2.getClass();
                yj3 yj3Var = new yj3((byte) 19, false);
                yj3Var.b = uri2;
                xu6Var = new xu6(yj3Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(gv6.m);
            if (parcelableArrayList == null) {
                qq5 qq5Var = sq5.b;
                f = yc9.e;
            } else {
                pq5 p = sq5.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new qgb(bundle11.getInt(qgb.d, 0), bundle11.getInt(qgb.e, 0), bundle11.getInt(qgb.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                f = p.f();
            }
            yc9 yc9Var = f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(gv6.o);
            if (parcelableArrayList2 == null) {
                qq5 qq5Var2 = sq5.b;
                b3 = yc9.e;
            } else {
                b3 = f31.b(new q31((byte) 11), parcelableArrayList2);
            }
            yc9 yc9Var2 = b3;
            long j7 = bundle6.getLong(gv6.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(gv6.i);
            uri3.getClass();
            gv6Var = new gv6(uri3, bundle6.getString(gv6.j), dv6Var, xu6Var, yc9Var, bundle6.getString(gv6.n), yc9Var2, j7);
        }
        return new lv6(string, bv6Var2, gv6Var, fv6Var3, tv6Var, hv6Var2);
    }

    public final Bundle b(int i2, boolean z) {
        gv6 gv6Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        fv6 fv6Var = fv6.f;
        fv6 fv6Var2 = this.c;
        if (!fv6Var2.equals(fv6Var)) {
            bundle.putBundle(i, fv6Var2.b());
        }
        tv6 tv6Var = tv6.M;
        tv6 tv6Var2 = this.d;
        if (!tv6Var2.equals(tv6Var)) {
            bundle.putBundle(j, tv6Var2.c(i2));
        }
        av6 av6Var = av6.i;
        bv6 bv6Var = this.e;
        if (!bv6Var.equals(av6Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = bv6Var.a;
            if (j2 != av6Var.a) {
                bundle2.putLong(av6.j, j2);
            }
            long j3 = bv6Var.c;
            if (j3 != av6Var.c) {
                bundle2.putLong(av6.k, j3);
            }
            long j4 = bv6Var.b;
            if (j4 != av6Var.b) {
                bundle2.putLong(av6.o, j4);
            }
            long j5 = bv6Var.d;
            if (j5 != av6Var.d) {
                bundle2.putLong(av6.p, j5);
            }
            boolean z2 = bv6Var.e;
            if (z2 != av6Var.e) {
                bundle2.putBoolean(av6.l, z2);
            }
            boolean z3 = bv6Var.f;
            if (z3 != av6Var.f) {
                bundle2.putBoolean(av6.m, z3);
            }
            boolean z4 = bv6Var.g;
            if (z4 != av6Var.g) {
                bundle2.putBoolean(av6.n, z4);
            }
            boolean z5 = bv6Var.h;
            if (z5 != av6Var.h) {
                bundle2.putBoolean(av6.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        hv6 hv6Var = hv6.d;
        hv6 hv6Var2 = this.f;
        if (!hv6Var2.equals(hv6Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = hv6Var2.a;
            if (uri != null) {
                bundle3.putParcelable(hv6.e, uri);
            }
            String str2 = hv6Var2.b;
            if (str2 != null) {
                bundle3.putString(hv6.f, str2);
            }
            Bundle bundle4 = hv6Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(hv6.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (gv6Var = this.b) != null) {
            sq5 sq5Var = gv6Var.g;
            List list = gv6Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(gv6.i, gv6Var.a);
            String str3 = gv6Var.b;
            if (str3 != null) {
                bundle5.putString(gv6.j, str3);
            }
            dv6 dv6Var = gv6Var.c;
            if (dv6Var != null) {
                String str4 = gv6.k;
                sq5 sq5Var2 = dv6Var.g;
                wq5 wq5Var = dv6Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(dv6.i, dv6Var.a.toString());
                Uri uri2 = dv6Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(dv6.j, uri2);
                }
                if (!wq5Var.isEmpty()) {
                    String str5 = dv6.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : wq5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = dv6Var.d;
                if (z6) {
                    bundle6.putBoolean(dv6.l, z6);
                }
                boolean z7 = dv6Var.e;
                if (z7) {
                    bundle6.putBoolean(dv6.m, z7);
                }
                boolean z8 = dv6Var.f;
                if (z8) {
                    bundle6.putBoolean(dv6.n, z8);
                }
                if (!sq5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(dv6.o, new ArrayList<>(sq5Var2));
                }
                byte[] bArr = dv6Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(dv6.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            xu6 xu6Var = gv6Var.d;
            if (xu6Var != null) {
                String str6 = gv6.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(xu6.b, xu6Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(gv6.m, f31.c(list, new q31((byte) 9)));
            }
            String str7 = gv6Var.f;
            if (str7 != null) {
                bundle5.putString(gv6.n, str7);
            }
            if (!sq5Var.isEmpty()) {
                bundle5.putParcelableArrayList(gv6.o, f31.c(sq5Var, new q31((byte) 10)));
            }
            long j6 = gv6Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(gv6.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof lv6) {
                lv6 lv6Var = (lv6) obj;
                if (Objects.equals(this.a, lv6Var.a) && this.e.equals(lv6Var.e) && Objects.equals(this.b, lv6Var.b) && this.c.equals(lv6Var.c) && Objects.equals(this.d, lv6Var.d) && Objects.equals(this.f, lv6Var.f)) {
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
        gv6 gv6Var = this.b;
        if (gv6Var != null) {
            i2 = gv6Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
