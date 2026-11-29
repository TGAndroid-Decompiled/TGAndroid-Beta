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
public final class dv6 {
    public static final dv6 g = new qu6().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final yu6 b;
    public final xu6 c;
    public final lv6 d;
    public final tu6 e;
    public final zu6 f;

    public dv6(String str, tu6 tu6Var, yu6 yu6Var, xu6 xu6Var, lv6 lv6Var, zu6 zu6Var) {
        this.a = str;
        this.b = yu6Var;
        this.c = xu6Var;
        this.d = lv6Var;
        this.e = tu6Var;
        this.f = zu6Var;
    }

    public static dv6 a(int i2, Bundle bundle) {
        xu6 xu6Var;
        lv6 b;
        boolean z;
        boolean z2;
        boolean z3;
        tu6 tu6Var;
        zu6 zu6Var;
        Map b2;
        byte[] bArr;
        vu6 vu6Var;
        pu6 pu6Var;
        bc9 f;
        bc9 b3;
        yu6 yu6Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            xu6Var = xu6.f;
        } else {
            wu6 wu6Var = new wu6();
            String str = xu6.g;
            xu6 xu6Var2 = xu6.f;
            wu6Var.a = bundle2.getLong(str, xu6Var2.a);
            wu6Var.b = bundle2.getLong(xu6.h, xu6Var2.b);
            wu6Var.c = bundle2.getLong(xu6.i, xu6Var2.c);
            wu6Var.d = bundle2.getFloat(xu6.j, xu6Var2.d);
            wu6Var.e = bundle2.getFloat(xu6.k, xu6Var2.e);
            xu6Var = new xu6(wu6Var);
        }
        xu6 xu6Var3 = xu6Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = lv6.M;
        } else {
            b = lv6.b(i2, bundle3);
        }
        lv6 lv6Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            tu6Var = tu6.r;
        } else {
            ru6 ru6Var = new ru6();
            String str2 = su6.j;
            su6 su6Var = su6.i;
            long j2 = su6Var.a;
            long j3 = su6Var.d;
            long j4 = su6Var.b;
            long T = ifc.T(bundle4.getLong(str2, j2));
            boolean z4 = true;
            if (T >= 0) {
                z = true;
            } else {
                z = false;
            }
            kze.f(z);
            ru6Var.a = T;
            long T2 = ifc.T(bundle4.getLong(su6.k, su6Var.c));
            if (T2 != Long.MIN_VALUE && T2 < 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            kze.f(z2);
            ru6Var.b = T2;
            ru6Var.c = bundle4.getBoolean(su6.l, su6Var.e);
            ru6Var.d = bundle4.getBoolean(su6.m, su6Var.f);
            ru6Var.e = bundle4.getBoolean(su6.n, su6Var.g);
            ru6Var.f = bundle4.getBoolean(su6.q, su6Var.h);
            long j5 = bundle4.getLong(su6.o, j4);
            if (j5 != j4) {
                if (j5 >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                kze.f(z3);
                ru6Var.a = j5;
            }
            long j6 = bundle4.getLong(su6.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z4 = false;
                }
                kze.f(z4);
                ru6Var.b = j6;
            }
            tu6Var = new su6(ru6Var);
        }
        tu6 tu6Var2 = tu6Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            zu6Var = zu6.d;
        } else {
            wn3 wn3Var = new wn3((byte) 17, false);
            wn3Var.b = (Uri) bundle5.getParcelable(zu6.e);
            wn3Var.c = bundle5.getString(zu6.f);
            wn3Var.d = ifc.o(bundle5.getBundle(zu6.g));
            zu6Var = new zu6(wn3Var);
        }
        zu6 zu6Var2 = zu6Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            yu6Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(yu6.k);
            if (bundle7 == null) {
                vu6Var = null;
            } else {
                String string2 = bundle7.getString(vu6.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(vu6.j);
                String str3 = vu6.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = gc9.h;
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
                    b2 = oq5.b(hashMap);
                }
                boolean z5 = bundle7.getBoolean(vu6.l, false);
                boolean z6 = bundle7.getBoolean(vu6.m, false);
                boolean z7 = bundle7.getBoolean(vu6.n, false);
                String str5 = vu6.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                kq5 q = kq5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(vu6.p);
                uu6 uu6Var = new uu6();
                uu6Var.a = fromString;
                uu6Var.b = uri;
                uu6Var.c = oq5.b(b2);
                uu6Var.d = z5;
                uu6Var.f = z7;
                uu6Var.e = z6;
                uu6Var.g = kq5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                uu6Var.h = bArr;
                vu6Var = new vu6(uu6Var);
            }
            Bundle bundle10 = bundle6.getBundle(yu6.l);
            if (bundle10 == null) {
                pu6Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(pu6.b);
                uri2.getClass();
                tk3 tk3Var = new tk3((byte) 19, false);
                tk3Var.b = uri2;
                pu6Var = new pu6(tk3Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(yu6.m);
            if (parcelableArrayList == null) {
                iq5 iq5Var = kq5.b;
                f = bc9.e;
            } else {
                hq5 p = kq5.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new sfb(bundle11.getInt(sfb.d, 0), bundle11.getInt(sfb.e, 0), bundle11.getInt(sfb.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                f = p.f();
            }
            bc9 bc9Var = f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(yu6.o);
            if (parcelableArrayList2 == null) {
                iq5 iq5Var2 = kq5.b;
                b3 = bc9.e;
            } else {
                b3 = e41.b(new p41((byte) 11), parcelableArrayList2);
            }
            bc9 bc9Var2 = b3;
            long j7 = bundle6.getLong(yu6.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(yu6.i);
            uri3.getClass();
            yu6Var = new yu6(uri3, bundle6.getString(yu6.j), vu6Var, pu6Var, bc9Var, bundle6.getString(yu6.n), bc9Var2, j7);
        }
        return new dv6(string, tu6Var2, yu6Var, xu6Var3, lv6Var, zu6Var2);
    }

    public final Bundle b(int i2, boolean z) {
        yu6 yu6Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        xu6 xu6Var = xu6.f;
        xu6 xu6Var2 = this.c;
        if (!xu6Var2.equals(xu6Var)) {
            bundle.putBundle(i, xu6Var2.b());
        }
        lv6 lv6Var = lv6.M;
        lv6 lv6Var2 = this.d;
        if (!lv6Var2.equals(lv6Var)) {
            bundle.putBundle(j, lv6Var2.c(i2));
        }
        su6 su6Var = su6.i;
        tu6 tu6Var = this.e;
        if (!tu6Var.equals(su6Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = tu6Var.a;
            if (j2 != su6Var.a) {
                bundle2.putLong(su6.j, j2);
            }
            long j3 = tu6Var.c;
            if (j3 != su6Var.c) {
                bundle2.putLong(su6.k, j3);
            }
            long j4 = tu6Var.b;
            if (j4 != su6Var.b) {
                bundle2.putLong(su6.o, j4);
            }
            long j5 = tu6Var.d;
            if (j5 != su6Var.d) {
                bundle2.putLong(su6.p, j5);
            }
            boolean z2 = tu6Var.e;
            if (z2 != su6Var.e) {
                bundle2.putBoolean(su6.l, z2);
            }
            boolean z3 = tu6Var.f;
            if (z3 != su6Var.f) {
                bundle2.putBoolean(su6.m, z3);
            }
            boolean z4 = tu6Var.g;
            if (z4 != su6Var.g) {
                bundle2.putBoolean(su6.n, z4);
            }
            boolean z5 = tu6Var.h;
            if (z5 != su6Var.h) {
                bundle2.putBoolean(su6.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        zu6 zu6Var = zu6.d;
        zu6 zu6Var2 = this.f;
        if (!zu6Var2.equals(zu6Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = zu6Var2.a;
            if (uri != null) {
                bundle3.putParcelable(zu6.e, uri);
            }
            String str2 = zu6Var2.b;
            if (str2 != null) {
                bundle3.putString(zu6.f, str2);
            }
            Bundle bundle4 = zu6Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(zu6.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (yu6Var = this.b) != null) {
            kq5 kq5Var = yu6Var.g;
            List list = yu6Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(yu6.i, yu6Var.a);
            String str3 = yu6Var.b;
            if (str3 != null) {
                bundle5.putString(yu6.j, str3);
            }
            vu6 vu6Var = yu6Var.c;
            if (vu6Var != null) {
                String str4 = yu6.k;
                kq5 kq5Var2 = vu6Var.g;
                oq5 oq5Var = vu6Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(vu6.i, vu6Var.a.toString());
                Uri uri2 = vu6Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(vu6.j, uri2);
                }
                if (!oq5Var.isEmpty()) {
                    String str5 = vu6.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : oq5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = vu6Var.d;
                if (z6) {
                    bundle6.putBoolean(vu6.l, z6);
                }
                boolean z7 = vu6Var.e;
                if (z7) {
                    bundle6.putBoolean(vu6.m, z7);
                }
                boolean z8 = vu6Var.f;
                if (z8) {
                    bundle6.putBoolean(vu6.n, z8);
                }
                if (!kq5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(vu6.o, new ArrayList<>(kq5Var2));
                }
                byte[] bArr = vu6Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(vu6.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            pu6 pu6Var = yu6Var.d;
            if (pu6Var != null) {
                String str6 = yu6.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(pu6.b, pu6Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(yu6.m, e41.c(list, new p41((byte) 9)));
            }
            String str7 = yu6Var.f;
            if (str7 != null) {
                bundle5.putString(yu6.n, str7);
            }
            if (!kq5Var.isEmpty()) {
                bundle5.putParcelableArrayList(yu6.o, e41.c(kq5Var, new p41((byte) 10)));
            }
            long j6 = yu6Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(yu6.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof dv6) {
                dv6 dv6Var = (dv6) obj;
                if (Objects.equals(this.a, dv6Var.a) && this.e.equals(dv6Var.e) && Objects.equals(this.b, dv6Var.b) && this.c.equals(dv6Var.c) && Objects.equals(this.d, dv6Var.d) && Objects.equals(this.f, dv6Var.f)) {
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
        yu6 yu6Var = this.b;
        if (yu6Var != null) {
            i2 = yu6Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
