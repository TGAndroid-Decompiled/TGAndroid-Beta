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
public final class hz6 {
    public static final hz6 g = new uy6().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final cz6 b;
    public final bz6 c;
    public final pz6 d;
    public final xy6 e;
    public final dz6 f;

    public hz6(String str, xy6 xy6Var, cz6 cz6Var, bz6 bz6Var, pz6 pz6Var, dz6 dz6Var) {
        this.a = str;
        this.b = cz6Var;
        this.c = bz6Var;
        this.d = pz6Var;
        this.e = xy6Var;
        this.f = dz6Var;
    }

    public static hz6 a(int i2, Bundle bundle) {
        bz6 bz6Var;
        pz6 b;
        boolean z;
        boolean z2;
        boolean z3;
        xy6 xy6Var;
        dz6 dz6Var;
        Map b2;
        byte[] bArr;
        zy6 zy6Var;
        ty6 ty6Var;
        fi9 f;
        fi9 b3;
        cz6 cz6Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            bz6Var = bz6.f;
        } else {
            az6 az6Var = new az6();
            String str = bz6.g;
            bz6 bz6Var2 = bz6.f;
            az6Var.a = bundle2.getLong(str, bz6Var2.a);
            az6Var.b = bundle2.getLong(bz6.h, bz6Var2.b);
            az6Var.c = bundle2.getLong(bz6.i, bz6Var2.c);
            az6Var.d = bundle2.getFloat(bz6.j, bz6Var2.d);
            az6Var.e = bundle2.getFloat(bz6.k, bz6Var2.e);
            bz6Var = new bz6(az6Var);
        }
        bz6 bz6Var3 = bz6Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = pz6.M;
        } else {
            b = pz6.b(i2, bundle3);
        }
        pz6 pz6Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            xy6Var = xy6.r;
        } else {
            vy6 vy6Var = new vy6();
            String str2 = wy6.j;
            wy6 wy6Var = wy6.i;
            long j2 = wy6Var.a;
            long j3 = wy6Var.d;
            long j4 = wy6Var.b;
            long T = gmc.T(bundle4.getLong(str2, j2));
            boolean z4 = true;
            if (T >= 0) {
                z = true;
            } else {
                z = false;
            }
            a7f.f(z);
            vy6Var.a = T;
            long T2 = gmc.T(bundle4.getLong(wy6.k, wy6Var.c));
            if (T2 != Long.MIN_VALUE && T2 < 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            a7f.f(z2);
            vy6Var.b = T2;
            vy6Var.c = bundle4.getBoolean(wy6.l, wy6Var.e);
            vy6Var.d = bundle4.getBoolean(wy6.m, wy6Var.f);
            vy6Var.e = bundle4.getBoolean(wy6.n, wy6Var.g);
            vy6Var.f = bundle4.getBoolean(wy6.q, wy6Var.h);
            long j5 = bundle4.getLong(wy6.o, j4);
            if (j5 != j4) {
                if (j5 >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                a7f.f(z3);
                vy6Var.a = j5;
            }
            long j6 = bundle4.getLong(wy6.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z4 = false;
                }
                a7f.f(z4);
                vy6Var.b = j6;
            }
            xy6Var = new wy6(vy6Var);
        }
        xy6 xy6Var2 = xy6Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            dz6Var = dz6.d;
        } else {
            jp3 jp3Var = new jp3((byte) 17, false);
            jp3Var.b = (Uri) bundle5.getParcelable(dz6.e);
            jp3Var.c = bundle5.getString(dz6.f);
            jp3Var.d = gmc.o(bundle5.getBundle(dz6.g));
            dz6Var = new dz6(jp3Var);
        }
        dz6 dz6Var2 = dz6Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            cz6Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(cz6.k);
            if (bundle7 == null) {
                zy6Var = null;
            } else {
                String string2 = bundle7.getString(zy6.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(zy6.j);
                String str3 = zy6.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = ki9.h;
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
                    b2 = av5.b(hashMap);
                }
                boolean z5 = bundle7.getBoolean(zy6.l, false);
                boolean z6 = bundle7.getBoolean(zy6.m, false);
                boolean z7 = bundle7.getBoolean(zy6.n, false);
                String str5 = zy6.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                wu5 q = wu5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(zy6.p);
                yy6 yy6Var = new yy6();
                yy6Var.a = fromString;
                yy6Var.b = uri;
                yy6Var.c = av5.b(b2);
                yy6Var.d = z5;
                yy6Var.f = z7;
                yy6Var.e = z6;
                yy6Var.g = wu5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                yy6Var.h = bArr;
                zy6Var = new zy6(yy6Var);
            }
            Bundle bundle10 = bundle6.getBundle(cz6.l);
            if (bundle10 == null) {
                ty6Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(ty6.b);
                uri2.getClass();
                vl4 vl4Var = new vl4((byte) 17, false);
                vl4Var.b = uri2;
                ty6Var = new ty6(vl4Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(cz6.m);
            if (parcelableArrayList == null) {
                uu5 uu5Var = wu5.b;
                f = fi9.e;
            } else {
                tu5 p = wu5.p();
                for (int i3 = 0; i3 < parcelableArrayList.size(); i3++) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new nmb(bundle11.getInt(nmb.d, 0), bundle11.getInt(nmb.e, 0), bundle11.getInt(nmb.f, 0)));
                }
                f = p.f();
            }
            fi9 fi9Var = f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(cz6.o);
            if (parcelableArrayList2 == null) {
                uu5 uu5Var2 = wu5.b;
                b3 = fi9.e;
            } else {
                b3 = n41.b(new y41((byte) 11), parcelableArrayList2);
            }
            fi9 fi9Var2 = b3;
            long j7 = bundle6.getLong(cz6.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(cz6.i);
            uri3.getClass();
            cz6Var = new cz6(uri3, bundle6.getString(cz6.j), zy6Var, ty6Var, fi9Var, bundle6.getString(cz6.n), fi9Var2, j7);
        }
        return new hz6(string, xy6Var2, cz6Var, bz6Var3, pz6Var, dz6Var2);
    }

    public final Bundle b(int i2, boolean z) {
        cz6 cz6Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        bz6 bz6Var = bz6.f;
        bz6 bz6Var2 = this.c;
        if (!bz6Var2.equals(bz6Var)) {
            bundle.putBundle(i, bz6Var2.b());
        }
        pz6 pz6Var = pz6.M;
        pz6 pz6Var2 = this.d;
        if (!pz6Var2.equals(pz6Var)) {
            bundle.putBundle(j, pz6Var2.c(i2));
        }
        wy6 wy6Var = wy6.i;
        xy6 xy6Var = this.e;
        if (!xy6Var.equals(wy6Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = xy6Var.a;
            if (j2 != wy6Var.a) {
                bundle2.putLong(wy6.j, j2);
            }
            long j3 = xy6Var.c;
            if (j3 != wy6Var.c) {
                bundle2.putLong(wy6.k, j3);
            }
            long j4 = xy6Var.b;
            if (j4 != wy6Var.b) {
                bundle2.putLong(wy6.o, j4);
            }
            long j5 = xy6Var.d;
            if (j5 != wy6Var.d) {
                bundle2.putLong(wy6.p, j5);
            }
            boolean z2 = xy6Var.e;
            if (z2 != wy6Var.e) {
                bundle2.putBoolean(wy6.l, z2);
            }
            boolean z3 = xy6Var.f;
            if (z3 != wy6Var.f) {
                bundle2.putBoolean(wy6.m, z3);
            }
            boolean z4 = xy6Var.g;
            if (z4 != wy6Var.g) {
                bundle2.putBoolean(wy6.n, z4);
            }
            boolean z5 = xy6Var.h;
            if (z5 != wy6Var.h) {
                bundle2.putBoolean(wy6.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        dz6 dz6Var = dz6.d;
        dz6 dz6Var2 = this.f;
        if (!dz6Var2.equals(dz6Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = dz6Var2.a;
            if (uri != null) {
                bundle3.putParcelable(dz6.e, uri);
            }
            String str2 = dz6Var2.b;
            if (str2 != null) {
                bundle3.putString(dz6.f, str2);
            }
            Bundle bundle4 = dz6Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(dz6.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (cz6Var = this.b) != null) {
            wu5 wu5Var = cz6Var.g;
            List list = cz6Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(cz6.i, cz6Var.a);
            String str3 = cz6Var.b;
            if (str3 != null) {
                bundle5.putString(cz6.j, str3);
            }
            zy6 zy6Var = cz6Var.c;
            if (zy6Var != null) {
                String str4 = cz6.k;
                wu5 wu5Var2 = zy6Var.g;
                av5 av5Var = zy6Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(zy6.i, zy6Var.a.toString());
                Uri uri2 = zy6Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(zy6.j, uri2);
                }
                if (!av5Var.isEmpty()) {
                    String str5 = zy6.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : av5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = zy6Var.d;
                if (z6) {
                    bundle6.putBoolean(zy6.l, z6);
                }
                boolean z7 = zy6Var.e;
                if (z7) {
                    bundle6.putBoolean(zy6.m, z7);
                }
                boolean z8 = zy6Var.f;
                if (z8) {
                    bundle6.putBoolean(zy6.n, z8);
                }
                if (!wu5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(zy6.o, new ArrayList<>(wu5Var2));
                }
                byte[] bArr = zy6Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(zy6.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            ty6 ty6Var = cz6Var.d;
            if (ty6Var != null) {
                String str6 = cz6.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(ty6.b, ty6Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(cz6.m, n41.c(list, new y41((byte) 9)));
            }
            String str7 = cz6Var.f;
            if (str7 != null) {
                bundle5.putString(cz6.n, str7);
            }
            if (!wu5Var.isEmpty()) {
                bundle5.putParcelableArrayList(cz6.o, n41.c(wu5Var, new y41((byte) 10)));
            }
            long j6 = cz6Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(cz6.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof hz6) {
                hz6 hz6Var = (hz6) obj;
                if (Objects.equals(this.a, hz6Var.a) && this.e.equals(hz6Var.e) && Objects.equals(this.b, hz6Var.b) && this.c.equals(hz6Var.c) && Objects.equals(this.d, hz6Var.d) && Objects.equals(this.f, hz6Var.f)) {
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
        cz6 cz6Var = this.b;
        if (cz6Var != null) {
            i2 = cz6Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
