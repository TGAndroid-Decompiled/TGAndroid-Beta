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
public final class kz6 {
    public static final kz6 g = new xy6().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final fz6 b;
    public final ez6 c;
    public final sz6 d;
    public final az6 e;
    public final gz6 f;

    public kz6(String str, az6 az6Var, fz6 fz6Var, ez6 ez6Var, sz6 sz6Var, gz6 gz6Var) {
        this.a = str;
        this.b = fz6Var;
        this.c = ez6Var;
        this.d = sz6Var;
        this.e = az6Var;
        this.f = gz6Var;
    }

    public static kz6 a(int i2, Bundle bundle) {
        ez6 ez6Var;
        sz6 b;
        boolean z;
        boolean z2;
        boolean z3;
        az6 az6Var;
        gz6 gz6Var;
        Map b2;
        byte[] bArr;
        cz6 cz6Var;
        wy6 wy6Var;
        ii9 f;
        ii9 b3;
        fz6 fz6Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            ez6Var = ez6.f;
        } else {
            dz6 dz6Var = new dz6();
            String str = ez6.g;
            ez6 ez6Var2 = ez6.f;
            dz6Var.a = bundle2.getLong(str, ez6Var2.a);
            dz6Var.b = bundle2.getLong(ez6.h, ez6Var2.b);
            dz6Var.c = bundle2.getLong(ez6.i, ez6Var2.c);
            dz6Var.d = bundle2.getFloat(ez6.j, ez6Var2.d);
            dz6Var.e = bundle2.getFloat(ez6.k, ez6Var2.e);
            ez6Var = new ez6(dz6Var);
        }
        ez6 ez6Var3 = ez6Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = sz6.M;
        } else {
            b = sz6.b(i2, bundle3);
        }
        sz6 sz6Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            az6Var = az6.r;
        } else {
            yy6 yy6Var = new yy6();
            String str2 = zy6.j;
            zy6 zy6Var = zy6.i;
            long j2 = zy6Var.a;
            long j3 = zy6Var.d;
            long j4 = zy6Var.b;
            long T = nmc.T(bundle4.getLong(str2, j2));
            boolean z4 = true;
            if (T >= 0) {
                z = true;
            } else {
                z = false;
            }
            k7f.f(z);
            yy6Var.a = T;
            long T2 = nmc.T(bundle4.getLong(zy6.k, zy6Var.c));
            if (T2 != Long.MIN_VALUE && T2 < 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            k7f.f(z2);
            yy6Var.b = T2;
            yy6Var.c = bundle4.getBoolean(zy6.l, zy6Var.e);
            yy6Var.d = bundle4.getBoolean(zy6.m, zy6Var.f);
            yy6Var.e = bundle4.getBoolean(zy6.n, zy6Var.g);
            yy6Var.f = bundle4.getBoolean(zy6.q, zy6Var.h);
            long j5 = bundle4.getLong(zy6.o, j4);
            if (j5 != j4) {
                if (j5 >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                k7f.f(z3);
                yy6Var.a = j5;
            }
            long j6 = bundle4.getLong(zy6.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z4 = false;
                }
                k7f.f(z4);
                yy6Var.b = j6;
            }
            az6Var = new zy6(yy6Var);
        }
        az6 az6Var2 = az6Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            gz6Var = gz6.d;
        } else {
            lp3 lp3Var = new lp3((byte) 17, false);
            lp3Var.b = (Uri) bundle5.getParcelable(gz6.e);
            lp3Var.c = bundle5.getString(gz6.f);
            lp3Var.d = nmc.o(bundle5.getBundle(gz6.g));
            gz6Var = new gz6(lp3Var);
        }
        gz6 gz6Var2 = gz6Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            fz6Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(fz6.k);
            if (bundle7 == null) {
                cz6Var = null;
            } else {
                String string2 = bundle7.getString(cz6.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(cz6.j);
                String str3 = cz6.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = ni9.h;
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
                    b2 = cv5.b(hashMap);
                }
                boolean z5 = bundle7.getBoolean(cz6.l, false);
                boolean z6 = bundle7.getBoolean(cz6.m, false);
                boolean z7 = bundle7.getBoolean(cz6.n, false);
                String str5 = cz6.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                yu5 q = yu5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(cz6.p);
                bz6 bz6Var = new bz6();
                bz6Var.a = fromString;
                bz6Var.b = uri;
                bz6Var.c = cv5.b(b2);
                bz6Var.d = z5;
                bz6Var.f = z7;
                bz6Var.e = z6;
                bz6Var.g = yu5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                bz6Var.h = bArr;
                cz6Var = new cz6(bz6Var);
            }
            Bundle bundle10 = bundle6.getBundle(fz6.l);
            if (bundle10 == null) {
                wy6Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(wy6.b);
                uri2.getClass();
                xl4 xl4Var = new xl4((byte) 17, false);
                xl4Var.b = uri2;
                wy6Var = new wy6(xl4Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(fz6.m);
            if (parcelableArrayList == null) {
                wu5 wu5Var = yu5.b;
                f = ii9.e;
            } else {
                vu5 p = yu5.p();
                for (int i3 = 0; i3 < parcelableArrayList.size(); i3++) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new umb(bundle11.getInt(umb.d, 0), bundle11.getInt(umb.e, 0), bundle11.getInt(umb.f, 0)));
                }
                f = p.f();
            }
            ii9 ii9Var = f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(fz6.o);
            if (parcelableArrayList2 == null) {
                wu5 wu5Var2 = yu5.b;
                b3 = ii9.e;
            } else {
                b3 = n41.b(new y41((byte) 11), parcelableArrayList2);
            }
            ii9 ii9Var2 = b3;
            long j7 = bundle6.getLong(fz6.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(fz6.i);
            uri3.getClass();
            fz6Var = new fz6(uri3, bundle6.getString(fz6.j), cz6Var, wy6Var, ii9Var, bundle6.getString(fz6.n), ii9Var2, j7);
        }
        return new kz6(string, az6Var2, fz6Var, ez6Var3, sz6Var, gz6Var2);
    }

    public final Bundle b(int i2, boolean z) {
        fz6 fz6Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        ez6 ez6Var = ez6.f;
        ez6 ez6Var2 = this.c;
        if (!ez6Var2.equals(ez6Var)) {
            bundle.putBundle(i, ez6Var2.b());
        }
        sz6 sz6Var = sz6.M;
        sz6 sz6Var2 = this.d;
        if (!sz6Var2.equals(sz6Var)) {
            bundle.putBundle(j, sz6Var2.c(i2));
        }
        zy6 zy6Var = zy6.i;
        az6 az6Var = this.e;
        if (!az6Var.equals(zy6Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = az6Var.a;
            if (j2 != zy6Var.a) {
                bundle2.putLong(zy6.j, j2);
            }
            long j3 = az6Var.c;
            if (j3 != zy6Var.c) {
                bundle2.putLong(zy6.k, j3);
            }
            long j4 = az6Var.b;
            if (j4 != zy6Var.b) {
                bundle2.putLong(zy6.o, j4);
            }
            long j5 = az6Var.d;
            if (j5 != zy6Var.d) {
                bundle2.putLong(zy6.p, j5);
            }
            boolean z2 = az6Var.e;
            if (z2 != zy6Var.e) {
                bundle2.putBoolean(zy6.l, z2);
            }
            boolean z3 = az6Var.f;
            if (z3 != zy6Var.f) {
                bundle2.putBoolean(zy6.m, z3);
            }
            boolean z4 = az6Var.g;
            if (z4 != zy6Var.g) {
                bundle2.putBoolean(zy6.n, z4);
            }
            boolean z5 = az6Var.h;
            if (z5 != zy6Var.h) {
                bundle2.putBoolean(zy6.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        gz6 gz6Var = gz6.d;
        gz6 gz6Var2 = this.f;
        if (!gz6Var2.equals(gz6Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = gz6Var2.a;
            if (uri != null) {
                bundle3.putParcelable(gz6.e, uri);
            }
            String str2 = gz6Var2.b;
            if (str2 != null) {
                bundle3.putString(gz6.f, str2);
            }
            Bundle bundle4 = gz6Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(gz6.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (fz6Var = this.b) != null) {
            yu5 yu5Var = fz6Var.g;
            List list = fz6Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(fz6.i, fz6Var.a);
            String str3 = fz6Var.b;
            if (str3 != null) {
                bundle5.putString(fz6.j, str3);
            }
            cz6 cz6Var = fz6Var.c;
            if (cz6Var != null) {
                String str4 = fz6.k;
                yu5 yu5Var2 = cz6Var.g;
                cv5 cv5Var = cz6Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(cz6.i, cz6Var.a.toString());
                Uri uri2 = cz6Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(cz6.j, uri2);
                }
                if (!cv5Var.isEmpty()) {
                    String str5 = cz6.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : cv5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = cz6Var.d;
                if (z6) {
                    bundle6.putBoolean(cz6.l, z6);
                }
                boolean z7 = cz6Var.e;
                if (z7) {
                    bundle6.putBoolean(cz6.m, z7);
                }
                boolean z8 = cz6Var.f;
                if (z8) {
                    bundle6.putBoolean(cz6.n, z8);
                }
                if (!yu5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(cz6.o, new ArrayList<>(yu5Var2));
                }
                byte[] bArr = cz6Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(cz6.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            wy6 wy6Var = fz6Var.d;
            if (wy6Var != null) {
                String str6 = fz6.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(wy6.b, wy6Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(fz6.m, n41.c(list, new y41((byte) 9)));
            }
            String str7 = fz6Var.f;
            if (str7 != null) {
                bundle5.putString(fz6.n, str7);
            }
            if (!yu5Var.isEmpty()) {
                bundle5.putParcelableArrayList(fz6.o, n41.c(yu5Var, new y41((byte) 10)));
            }
            long j6 = fz6Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(fz6.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof kz6) {
                kz6 kz6Var = (kz6) obj;
                if (Objects.equals(this.a, kz6Var.a) && this.e.equals(kz6Var.e) && Objects.equals(this.b, kz6Var.b) && this.c.equals(kz6Var.c) && Objects.equals(this.d, kz6Var.d) && Objects.equals(this.f, kz6Var.f)) {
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
        fz6 fz6Var = this.b;
        if (fz6Var != null) {
            i2 = fz6Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
