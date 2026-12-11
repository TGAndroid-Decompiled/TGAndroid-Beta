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
public final class my6 {
    public static final my6 g = new zx6().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final hy6 b;
    public final gy6 c;
    public final uy6 d;
    public final cy6 e;
    public final iy6 f;

    public my6(String str, cy6 cy6Var, hy6 hy6Var, gy6 gy6Var, uy6 uy6Var, iy6 iy6Var) {
        this.a = str;
        this.b = hy6Var;
        this.c = gy6Var;
        this.d = uy6Var;
        this.e = cy6Var;
        this.f = iy6Var;
    }

    public static my6 a(int i2, Bundle bundle) {
        gy6 gy6Var;
        uy6 b;
        boolean z;
        boolean z2;
        boolean z3;
        cy6 cy6Var;
        iy6 iy6Var;
        Map b2;
        byte[] bArr;
        ey6 ey6Var;
        yx6 yx6Var;
        dh9 f;
        dh9 b3;
        hy6 hy6Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            gy6Var = gy6.f;
        } else {
            fy6 fy6Var = new fy6();
            String str = gy6.g;
            gy6 gy6Var2 = gy6.f;
            fy6Var.a = bundle2.getLong(str, gy6Var2.a);
            fy6Var.b = bundle2.getLong(gy6.h, gy6Var2.b);
            fy6Var.c = bundle2.getLong(gy6.i, gy6Var2.c);
            fy6Var.d = bundle2.getFloat(gy6.j, gy6Var2.d);
            fy6Var.e = bundle2.getFloat(gy6.k, gy6Var2.e);
            gy6Var = new gy6(fy6Var);
        }
        gy6 gy6Var3 = gy6Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = uy6.M;
        } else {
            b = uy6.b(i2, bundle3);
        }
        uy6 uy6Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            cy6Var = cy6.r;
        } else {
            ay6 ay6Var = new ay6();
            String str2 = by6.j;
            by6 by6Var = by6.i;
            long j2 = by6Var.a;
            long j3 = by6Var.d;
            long j4 = by6Var.b;
            long T = nkc.T(bundle4.getLong(str2, j2));
            boolean z4 = true;
            if (T >= 0) {
                z = true;
            } else {
                z = false;
            }
            g5f.f(z);
            ay6Var.a = T;
            long T2 = nkc.T(bundle4.getLong(by6.k, by6Var.c));
            if (T2 != Long.MIN_VALUE && T2 < 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            g5f.f(z2);
            ay6Var.b = T2;
            ay6Var.c = bundle4.getBoolean(by6.l, by6Var.e);
            ay6Var.d = bundle4.getBoolean(by6.m, by6Var.f);
            ay6Var.e = bundle4.getBoolean(by6.n, by6Var.g);
            ay6Var.f = bundle4.getBoolean(by6.q, by6Var.h);
            long j5 = bundle4.getLong(by6.o, j4);
            if (j5 != j4) {
                if (j5 >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                g5f.f(z3);
                ay6Var.a = j5;
            }
            long j6 = bundle4.getLong(by6.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z4 = false;
                }
                g5f.f(z4);
                ay6Var.b = j6;
            }
            cy6Var = new by6(ay6Var);
        }
        cy6 cy6Var2 = cy6Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            iy6Var = iy6.d;
        } else {
            wo3 wo3Var = new wo3((byte) 17, false);
            wo3Var.b = (Uri) bundle5.getParcelable(iy6.e);
            wo3Var.c = bundle5.getString(iy6.f);
            wo3Var.d = nkc.o(bundle5.getBundle(iy6.g));
            iy6Var = new iy6(wo3Var);
        }
        iy6 iy6Var2 = iy6Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            hy6Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(hy6.k);
            if (bundle7 == null) {
                ey6Var = null;
            } else {
                String string2 = bundle7.getString(ey6.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(ey6.j);
                String str3 = ey6.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = ih9.h;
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
                    b2 = fu5.b(hashMap);
                }
                boolean z5 = bundle7.getBoolean(ey6.l, false);
                boolean z6 = bundle7.getBoolean(ey6.m, false);
                boolean z7 = bundle7.getBoolean(ey6.n, false);
                String str5 = ey6.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                bu5 q = bu5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(ey6.p);
                dy6 dy6Var = new dy6();
                dy6Var.a = fromString;
                dy6Var.b = uri;
                dy6Var.c = fu5.b(b2);
                dy6Var.d = z5;
                dy6Var.f = z7;
                dy6Var.e = z6;
                dy6Var.g = bu5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                dy6Var.h = bArr;
                ey6Var = new ey6(dy6Var);
            }
            Bundle bundle10 = bundle6.getBundle(hy6.l);
            if (bundle10 == null) {
                yx6Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(yx6.b);
                uri2.getClass();
                fj4 fj4Var = new fj4((byte) 18, false);
                fj4Var.b = uri2;
                yx6Var = new yx6(fj4Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(hy6.m);
            if (parcelableArrayList == null) {
                zt5 zt5Var = bu5.b;
                f = dh9.e;
            } else {
                yt5 p = bu5.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new blb(bundle11.getInt(blb.d, 0), bundle11.getInt(blb.e, 0), bundle11.getInt(blb.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                f = p.f();
            }
            dh9 dh9Var = f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(hy6.o);
            if (parcelableArrayList2 == null) {
                zt5 zt5Var2 = bu5.b;
                b3 = dh9.e;
            } else {
                b3 = n41.b(new y41((byte) 11), parcelableArrayList2);
            }
            dh9 dh9Var2 = b3;
            long j7 = bundle6.getLong(hy6.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(hy6.i);
            uri3.getClass();
            hy6Var = new hy6(uri3, bundle6.getString(hy6.j), ey6Var, yx6Var, dh9Var, bundle6.getString(hy6.n), dh9Var2, j7);
        }
        return new my6(string, cy6Var2, hy6Var, gy6Var3, uy6Var, iy6Var2);
    }

    public final Bundle b(int i2, boolean z) {
        hy6 hy6Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        gy6 gy6Var = gy6.f;
        gy6 gy6Var2 = this.c;
        if (!gy6Var2.equals(gy6Var)) {
            bundle.putBundle(i, gy6Var2.b());
        }
        uy6 uy6Var = uy6.M;
        uy6 uy6Var2 = this.d;
        if (!uy6Var2.equals(uy6Var)) {
            bundle.putBundle(j, uy6Var2.c(i2));
        }
        by6 by6Var = by6.i;
        cy6 cy6Var = this.e;
        if (!cy6Var.equals(by6Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = cy6Var.a;
            if (j2 != by6Var.a) {
                bundle2.putLong(by6.j, j2);
            }
            long j3 = cy6Var.c;
            if (j3 != by6Var.c) {
                bundle2.putLong(by6.k, j3);
            }
            long j4 = cy6Var.b;
            if (j4 != by6Var.b) {
                bundle2.putLong(by6.o, j4);
            }
            long j5 = cy6Var.d;
            if (j5 != by6Var.d) {
                bundle2.putLong(by6.p, j5);
            }
            boolean z2 = cy6Var.e;
            if (z2 != by6Var.e) {
                bundle2.putBoolean(by6.l, z2);
            }
            boolean z3 = cy6Var.f;
            if (z3 != by6Var.f) {
                bundle2.putBoolean(by6.m, z3);
            }
            boolean z4 = cy6Var.g;
            if (z4 != by6Var.g) {
                bundle2.putBoolean(by6.n, z4);
            }
            boolean z5 = cy6Var.h;
            if (z5 != by6Var.h) {
                bundle2.putBoolean(by6.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        iy6 iy6Var = iy6.d;
        iy6 iy6Var2 = this.f;
        if (!iy6Var2.equals(iy6Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = iy6Var2.a;
            if (uri != null) {
                bundle3.putParcelable(iy6.e, uri);
            }
            String str2 = iy6Var2.b;
            if (str2 != null) {
                bundle3.putString(iy6.f, str2);
            }
            Bundle bundle4 = iy6Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(iy6.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (hy6Var = this.b) != null) {
            bu5 bu5Var = hy6Var.g;
            List list = hy6Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(hy6.i, hy6Var.a);
            String str3 = hy6Var.b;
            if (str3 != null) {
                bundle5.putString(hy6.j, str3);
            }
            ey6 ey6Var = hy6Var.c;
            if (ey6Var != null) {
                String str4 = hy6.k;
                bu5 bu5Var2 = ey6Var.g;
                fu5 fu5Var = ey6Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(ey6.i, ey6Var.a.toString());
                Uri uri2 = ey6Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(ey6.j, uri2);
                }
                if (!fu5Var.isEmpty()) {
                    String str5 = ey6.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : fu5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = ey6Var.d;
                if (z6) {
                    bundle6.putBoolean(ey6.l, z6);
                }
                boolean z7 = ey6Var.e;
                if (z7) {
                    bundle6.putBoolean(ey6.m, z7);
                }
                boolean z8 = ey6Var.f;
                if (z8) {
                    bundle6.putBoolean(ey6.n, z8);
                }
                if (!bu5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(ey6.o, new ArrayList<>(bu5Var2));
                }
                byte[] bArr = ey6Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(ey6.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            yx6 yx6Var = hy6Var.d;
            if (yx6Var != null) {
                String str6 = hy6.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(yx6.b, yx6Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(hy6.m, n41.c(list, new y41((byte) 9)));
            }
            String str7 = hy6Var.f;
            if (str7 != null) {
                bundle5.putString(hy6.n, str7);
            }
            if (!bu5Var.isEmpty()) {
                bundle5.putParcelableArrayList(hy6.o, n41.c(bu5Var, new y41((byte) 10)));
            }
            long j6 = hy6Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(hy6.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof my6) {
                my6 my6Var = (my6) obj;
                if (Objects.equals(this.a, my6Var.a) && this.e.equals(my6Var.e) && Objects.equals(this.b, my6Var.b) && this.c.equals(my6Var.c) && Objects.equals(this.d, my6Var.d) && Objects.equals(this.f, my6Var.f)) {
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
        hy6 hy6Var = this.b;
        if (hy6Var != null) {
            i2 = hy6Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
