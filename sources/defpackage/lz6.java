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
public final class lz6 {
    public static final lz6 g = new yy6().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final gz6 b;
    public final fz6 c;
    public final tz6 d;
    public final bz6 e;
    public final hz6 f;

    public lz6(String str, bz6 bz6Var, gz6 gz6Var, fz6 fz6Var, tz6 tz6Var, hz6 hz6Var) {
        this.a = str;
        this.b = gz6Var;
        this.c = fz6Var;
        this.d = tz6Var;
        this.e = bz6Var;
        this.f = hz6Var;
    }

    public static lz6 a(int i2, Bundle bundle) {
        fz6 fz6Var;
        tz6 b;
        boolean z;
        boolean z2;
        boolean z3;
        bz6 bz6Var;
        hz6 hz6Var;
        Map b2;
        byte[] bArr;
        dz6 dz6Var;
        xy6 xy6Var;
        ji9 f;
        ji9 b3;
        gz6 gz6Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            fz6Var = fz6.f;
        } else {
            ez6 ez6Var = new ez6();
            String str = fz6.g;
            fz6 fz6Var2 = fz6.f;
            ez6Var.a = bundle2.getLong(str, fz6Var2.a);
            ez6Var.b = bundle2.getLong(fz6.h, fz6Var2.b);
            ez6Var.c = bundle2.getLong(fz6.i, fz6Var2.c);
            ez6Var.d = bundle2.getFloat(fz6.j, fz6Var2.d);
            ez6Var.e = bundle2.getFloat(fz6.k, fz6Var2.e);
            fz6Var = new fz6(ez6Var);
        }
        fz6 fz6Var3 = fz6Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = tz6.M;
        } else {
            b = tz6.b(i2, bundle3);
        }
        tz6 tz6Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            bz6Var = bz6.r;
        } else {
            zy6 zy6Var = new zy6();
            String str2 = az6.j;
            az6 az6Var = az6.i;
            long j2 = az6Var.a;
            long j3 = az6Var.d;
            long j4 = az6Var.b;
            long T = pmc.T(bundle4.getLong(str2, j2));
            boolean z4 = true;
            if (T >= 0) {
                z = true;
            } else {
                z = false;
            }
            m7f.f(z);
            zy6Var.a = T;
            long T2 = pmc.T(bundle4.getLong(az6.k, az6Var.c));
            if (T2 != Long.MIN_VALUE && T2 < 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            m7f.f(z2);
            zy6Var.b = T2;
            zy6Var.c = bundle4.getBoolean(az6.l, az6Var.e);
            zy6Var.d = bundle4.getBoolean(az6.m, az6Var.f);
            zy6Var.e = bundle4.getBoolean(az6.n, az6Var.g);
            zy6Var.f = bundle4.getBoolean(az6.q, az6Var.h);
            long j5 = bundle4.getLong(az6.o, j4);
            if (j5 != j4) {
                if (j5 >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                m7f.f(z3);
                zy6Var.a = j5;
            }
            long j6 = bundle4.getLong(az6.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z4 = false;
                }
                m7f.f(z4);
                zy6Var.b = j6;
            }
            bz6Var = new az6(zy6Var);
        }
        bz6 bz6Var2 = bz6Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            hz6Var = hz6.d;
        } else {
            lp3 lp3Var = new lp3((byte) 17, false);
            lp3Var.b = (Uri) bundle5.getParcelable(hz6.e);
            lp3Var.c = bundle5.getString(hz6.f);
            lp3Var.d = pmc.o(bundle5.getBundle(hz6.g));
            hz6Var = new hz6(lp3Var);
        }
        hz6 hz6Var2 = hz6Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            gz6Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(gz6.k);
            if (bundle7 == null) {
                dz6Var = null;
            } else {
                String string2 = bundle7.getString(dz6.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(dz6.j);
                String str3 = dz6.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = oi9.h;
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
                    b2 = dv5.b(hashMap);
                }
                boolean z5 = bundle7.getBoolean(dz6.l, false);
                boolean z6 = bundle7.getBoolean(dz6.m, false);
                boolean z7 = bundle7.getBoolean(dz6.n, false);
                String str5 = dz6.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                zu5 q = zu5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(dz6.p);
                cz6 cz6Var = new cz6();
                cz6Var.a = fromString;
                cz6Var.b = uri;
                cz6Var.c = dv5.b(b2);
                cz6Var.d = z5;
                cz6Var.f = z7;
                cz6Var.e = z6;
                cz6Var.g = zu5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                cz6Var.h = bArr;
                dz6Var = new dz6(cz6Var);
            }
            Bundle bundle10 = bundle6.getBundle(gz6.l);
            if (bundle10 == null) {
                xy6Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(xy6.b);
                uri2.getClass();
                yl4 yl4Var = new yl4((byte) 17, false);
                yl4Var.b = uri2;
                xy6Var = new xy6(yl4Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(gz6.m);
            if (parcelableArrayList == null) {
                xu5 xu5Var = zu5.b;
                f = ji9.e;
            } else {
                wu5 p = zu5.p();
                for (int i3 = 0; i3 < parcelableArrayList.size(); i3++) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new xmb(bundle11.getInt(xmb.d, 0), bundle11.getInt(xmb.e, 0), bundle11.getInt(xmb.f, 0)));
                }
                f = p.f();
            }
            ji9 ji9Var = f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(gz6.o);
            if (parcelableArrayList2 == null) {
                xu5 xu5Var2 = zu5.b;
                b3 = ji9.e;
            } else {
                b3 = n41.b(new y41((byte) 11), parcelableArrayList2);
            }
            ji9 ji9Var2 = b3;
            long j7 = bundle6.getLong(gz6.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(gz6.i);
            uri3.getClass();
            gz6Var = new gz6(uri3, bundle6.getString(gz6.j), dz6Var, xy6Var, ji9Var, bundle6.getString(gz6.n), ji9Var2, j7);
        }
        return new lz6(string, bz6Var2, gz6Var, fz6Var3, tz6Var, hz6Var2);
    }

    public final Bundle b(int i2, boolean z) {
        gz6 gz6Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        fz6 fz6Var = fz6.f;
        fz6 fz6Var2 = this.c;
        if (!fz6Var2.equals(fz6Var)) {
            bundle.putBundle(i, fz6Var2.b());
        }
        tz6 tz6Var = tz6.M;
        tz6 tz6Var2 = this.d;
        if (!tz6Var2.equals(tz6Var)) {
            bundle.putBundle(j, tz6Var2.c(i2));
        }
        az6 az6Var = az6.i;
        bz6 bz6Var = this.e;
        if (!bz6Var.equals(az6Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = bz6Var.a;
            if (j2 != az6Var.a) {
                bundle2.putLong(az6.j, j2);
            }
            long j3 = bz6Var.c;
            if (j3 != az6Var.c) {
                bundle2.putLong(az6.k, j3);
            }
            long j4 = bz6Var.b;
            if (j4 != az6Var.b) {
                bundle2.putLong(az6.o, j4);
            }
            long j5 = bz6Var.d;
            if (j5 != az6Var.d) {
                bundle2.putLong(az6.p, j5);
            }
            boolean z2 = bz6Var.e;
            if (z2 != az6Var.e) {
                bundle2.putBoolean(az6.l, z2);
            }
            boolean z3 = bz6Var.f;
            if (z3 != az6Var.f) {
                bundle2.putBoolean(az6.m, z3);
            }
            boolean z4 = bz6Var.g;
            if (z4 != az6Var.g) {
                bundle2.putBoolean(az6.n, z4);
            }
            boolean z5 = bz6Var.h;
            if (z5 != az6Var.h) {
                bundle2.putBoolean(az6.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        hz6 hz6Var = hz6.d;
        hz6 hz6Var2 = this.f;
        if (!hz6Var2.equals(hz6Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = hz6Var2.a;
            if (uri != null) {
                bundle3.putParcelable(hz6.e, uri);
            }
            String str2 = hz6Var2.b;
            if (str2 != null) {
                bundle3.putString(hz6.f, str2);
            }
            Bundle bundle4 = hz6Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(hz6.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (gz6Var = this.b) != null) {
            zu5 zu5Var = gz6Var.g;
            List list = gz6Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(gz6.i, gz6Var.a);
            String str3 = gz6Var.b;
            if (str3 != null) {
                bundle5.putString(gz6.j, str3);
            }
            dz6 dz6Var = gz6Var.c;
            if (dz6Var != null) {
                String str4 = gz6.k;
                zu5 zu5Var2 = dz6Var.g;
                dv5 dv5Var = dz6Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(dz6.i, dz6Var.a.toString());
                Uri uri2 = dz6Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(dz6.j, uri2);
                }
                if (!dv5Var.isEmpty()) {
                    String str5 = dz6.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : dv5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = dz6Var.d;
                if (z6) {
                    bundle6.putBoolean(dz6.l, z6);
                }
                boolean z7 = dz6Var.e;
                if (z7) {
                    bundle6.putBoolean(dz6.m, z7);
                }
                boolean z8 = dz6Var.f;
                if (z8) {
                    bundle6.putBoolean(dz6.n, z8);
                }
                if (!zu5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(dz6.o, new ArrayList<>(zu5Var2));
                }
                byte[] bArr = dz6Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(dz6.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            xy6 xy6Var = gz6Var.d;
            if (xy6Var != null) {
                String str6 = gz6.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(xy6.b, xy6Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(gz6.m, n41.c(list, new y41((byte) 9)));
            }
            String str7 = gz6Var.f;
            if (str7 != null) {
                bundle5.putString(gz6.n, str7);
            }
            if (!zu5Var.isEmpty()) {
                bundle5.putParcelableArrayList(gz6.o, n41.c(zu5Var, new y41((byte) 10)));
            }
            long j6 = gz6Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(gz6.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof lz6) {
                lz6 lz6Var = (lz6) obj;
                if (Objects.equals(this.a, lz6Var.a) && this.e.equals(lz6Var.e) && Objects.equals(this.b, lz6Var.b) && this.c.equals(lz6Var.c) && Objects.equals(this.d, lz6Var.d) && Objects.equals(this.f, lz6Var.f)) {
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
        gz6 gz6Var = this.b;
        if (gz6Var != null) {
            i2 = gz6Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
