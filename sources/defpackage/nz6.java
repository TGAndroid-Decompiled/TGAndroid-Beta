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
public final class nz6 {
    public static final nz6 g = new az6().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final iz6 b;
    public final hz6 c;
    public final vz6 d;
    public final dz6 e;
    public final jz6 f;

    public nz6(String str, dz6 dz6Var, iz6 iz6Var, hz6 hz6Var, vz6 vz6Var, jz6 jz6Var) {
        this.a = str;
        this.b = iz6Var;
        this.c = hz6Var;
        this.d = vz6Var;
        this.e = dz6Var;
        this.f = jz6Var;
    }

    public static nz6 a(int i2, Bundle bundle) {
        hz6 hz6Var;
        vz6 b;
        boolean z;
        boolean z2;
        boolean z3;
        dz6 dz6Var;
        jz6 jz6Var;
        Map b2;
        byte[] bArr;
        fz6 fz6Var;
        zy6 zy6Var;
        li9 f;
        li9 b3;
        iz6 iz6Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            hz6Var = hz6.f;
        } else {
            gz6 gz6Var = new gz6();
            String str = hz6.g;
            hz6 hz6Var2 = hz6.f;
            gz6Var.a = bundle2.getLong(str, hz6Var2.a);
            gz6Var.b = bundle2.getLong(hz6.h, hz6Var2.b);
            gz6Var.c = bundle2.getLong(hz6.i, hz6Var2.c);
            gz6Var.d = bundle2.getFloat(hz6.j, hz6Var2.d);
            gz6Var.e = bundle2.getFloat(hz6.k, hz6Var2.e);
            hz6Var = new hz6(gz6Var);
        }
        hz6 hz6Var3 = hz6Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = vz6.M;
        } else {
            b = vz6.b(i2, bundle3);
        }
        vz6 vz6Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            dz6Var = dz6.r;
        } else {
            bz6 bz6Var = new bz6();
            String str2 = cz6.j;
            cz6 cz6Var = cz6.i;
            long j2 = cz6Var.a;
            long j3 = cz6Var.d;
            long j4 = cz6Var.b;
            long T = smc.T(bundle4.getLong(str2, j2));
            boolean z4 = true;
            if (T >= 0) {
                z = true;
            } else {
                z = false;
            }
            o7f.f(z);
            bz6Var.a = T;
            long T2 = smc.T(bundle4.getLong(cz6.k, cz6Var.c));
            if (T2 != Long.MIN_VALUE && T2 < 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            o7f.f(z2);
            bz6Var.b = T2;
            bz6Var.c = bundle4.getBoolean(cz6.l, cz6Var.e);
            bz6Var.d = bundle4.getBoolean(cz6.m, cz6Var.f);
            bz6Var.e = bundle4.getBoolean(cz6.n, cz6Var.g);
            bz6Var.f = bundle4.getBoolean(cz6.q, cz6Var.h);
            long j5 = bundle4.getLong(cz6.o, j4);
            if (j5 != j4) {
                if (j5 >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                o7f.f(z3);
                bz6Var.a = j5;
            }
            long j6 = bundle4.getLong(cz6.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z4 = false;
                }
                o7f.f(z4);
                bz6Var.b = j6;
            }
            dz6Var = new cz6(bz6Var);
        }
        dz6 dz6Var2 = dz6Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            jz6Var = jz6.d;
        } else {
            lp3 lp3Var = new lp3((byte) 17, false);
            lp3Var.b = (Uri) bundle5.getParcelable(jz6.e);
            lp3Var.c = bundle5.getString(jz6.f);
            lp3Var.d = smc.o(bundle5.getBundle(jz6.g));
            jz6Var = new jz6(lp3Var);
        }
        jz6 jz6Var2 = jz6Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            iz6Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(iz6.k);
            if (bundle7 == null) {
                fz6Var = null;
            } else {
                String string2 = bundle7.getString(fz6.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(fz6.j);
                String str3 = fz6.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = qi9.h;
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
                    b2 = fv5.b(hashMap);
                }
                boolean z5 = bundle7.getBoolean(fz6.l, false);
                boolean z6 = bundle7.getBoolean(fz6.m, false);
                boolean z7 = bundle7.getBoolean(fz6.n, false);
                String str5 = fz6.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                bv5 q = bv5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(fz6.p);
                ez6 ez6Var = new ez6();
                ez6Var.a = fromString;
                ez6Var.b = uri;
                ez6Var.c = fv5.b(b2);
                ez6Var.d = z5;
                ez6Var.f = z7;
                ez6Var.e = z6;
                ez6Var.g = bv5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                ez6Var.h = bArr;
                fz6Var = new fz6(ez6Var);
            }
            Bundle bundle10 = bundle6.getBundle(iz6.l);
            if (bundle10 == null) {
                zy6Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(zy6.b);
                uri2.getClass();
                yl4 yl4Var = new yl4((byte) 17, false);
                yl4Var.b = uri2;
                zy6Var = new zy6(yl4Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(iz6.m);
            if (parcelableArrayList == null) {
                zu5 zu5Var = bv5.b;
                f = li9.e;
            } else {
                yu5 p = bv5.p();
                for (int i3 = 0; i3 < parcelableArrayList.size(); i3++) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new zmb(bundle11.getInt(zmb.d, 0), bundle11.getInt(zmb.e, 0), bundle11.getInt(zmb.f, 0)));
                }
                f = p.f();
            }
            li9 li9Var = f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(iz6.o);
            if (parcelableArrayList2 == null) {
                zu5 zu5Var2 = bv5.b;
                b3 = li9.e;
            } else {
                b3 = n41.b(new y41((byte) 11), parcelableArrayList2);
            }
            li9 li9Var2 = b3;
            long j7 = bundle6.getLong(iz6.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(iz6.i);
            uri3.getClass();
            iz6Var = new iz6(uri3, bundle6.getString(iz6.j), fz6Var, zy6Var, li9Var, bundle6.getString(iz6.n), li9Var2, j7);
        }
        return new nz6(string, dz6Var2, iz6Var, hz6Var3, vz6Var, jz6Var2);
    }

    public final Bundle b(int i2, boolean z) {
        iz6 iz6Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        hz6 hz6Var = hz6.f;
        hz6 hz6Var2 = this.c;
        if (!hz6Var2.equals(hz6Var)) {
            bundle.putBundle(i, hz6Var2.b());
        }
        vz6 vz6Var = vz6.M;
        vz6 vz6Var2 = this.d;
        if (!vz6Var2.equals(vz6Var)) {
            bundle.putBundle(j, vz6Var2.c(i2));
        }
        cz6 cz6Var = cz6.i;
        dz6 dz6Var = this.e;
        if (!dz6Var.equals(cz6Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = dz6Var.a;
            if (j2 != cz6Var.a) {
                bundle2.putLong(cz6.j, j2);
            }
            long j3 = dz6Var.c;
            if (j3 != cz6Var.c) {
                bundle2.putLong(cz6.k, j3);
            }
            long j4 = dz6Var.b;
            if (j4 != cz6Var.b) {
                bundle2.putLong(cz6.o, j4);
            }
            long j5 = dz6Var.d;
            if (j5 != cz6Var.d) {
                bundle2.putLong(cz6.p, j5);
            }
            boolean z2 = dz6Var.e;
            if (z2 != cz6Var.e) {
                bundle2.putBoolean(cz6.l, z2);
            }
            boolean z3 = dz6Var.f;
            if (z3 != cz6Var.f) {
                bundle2.putBoolean(cz6.m, z3);
            }
            boolean z4 = dz6Var.g;
            if (z4 != cz6Var.g) {
                bundle2.putBoolean(cz6.n, z4);
            }
            boolean z5 = dz6Var.h;
            if (z5 != cz6Var.h) {
                bundle2.putBoolean(cz6.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        jz6 jz6Var = jz6.d;
        jz6 jz6Var2 = this.f;
        if (!jz6Var2.equals(jz6Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = jz6Var2.a;
            if (uri != null) {
                bundle3.putParcelable(jz6.e, uri);
            }
            String str2 = jz6Var2.b;
            if (str2 != null) {
                bundle3.putString(jz6.f, str2);
            }
            Bundle bundle4 = jz6Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(jz6.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (iz6Var = this.b) != null) {
            bv5 bv5Var = iz6Var.g;
            List list = iz6Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(iz6.i, iz6Var.a);
            String str3 = iz6Var.b;
            if (str3 != null) {
                bundle5.putString(iz6.j, str3);
            }
            fz6 fz6Var = iz6Var.c;
            if (fz6Var != null) {
                String str4 = iz6.k;
                bv5 bv5Var2 = fz6Var.g;
                fv5 fv5Var = fz6Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(fz6.i, fz6Var.a.toString());
                Uri uri2 = fz6Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(fz6.j, uri2);
                }
                if (!fv5Var.isEmpty()) {
                    String str5 = fz6.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : fv5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = fz6Var.d;
                if (z6) {
                    bundle6.putBoolean(fz6.l, z6);
                }
                boolean z7 = fz6Var.e;
                if (z7) {
                    bundle6.putBoolean(fz6.m, z7);
                }
                boolean z8 = fz6Var.f;
                if (z8) {
                    bundle6.putBoolean(fz6.n, z8);
                }
                if (!bv5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(fz6.o, new ArrayList<>(bv5Var2));
                }
                byte[] bArr = fz6Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(fz6.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            zy6 zy6Var = iz6Var.d;
            if (zy6Var != null) {
                String str6 = iz6.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(zy6.b, zy6Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(iz6.m, n41.c(list, new y41((byte) 9)));
            }
            String str7 = iz6Var.f;
            if (str7 != null) {
                bundle5.putString(iz6.n, str7);
            }
            if (!bv5Var.isEmpty()) {
                bundle5.putParcelableArrayList(iz6.o, n41.c(bv5Var, new y41((byte) 10)));
            }
            long j6 = iz6Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(iz6.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof nz6) {
                nz6 nz6Var = (nz6) obj;
                if (Objects.equals(this.a, nz6Var.a) && this.e.equals(nz6Var.e) && Objects.equals(this.b, nz6Var.b) && this.c.equals(nz6Var.c) && Objects.equals(this.d, nz6Var.d) && Objects.equals(this.f, nz6Var.f)) {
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
        iz6 iz6Var = this.b;
        if (iz6Var != null) {
            i2 = iz6Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
