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
public final class ju6 {
    public static final ju6 g = new wt6().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final eu6 b;
    public final du6 c;
    public final ru6 d;
    public final zt6 e;
    public final fu6 f;

    public ju6(String str, zt6 zt6Var, eu6 eu6Var, du6 du6Var, ru6 ru6Var, fu6 fu6Var) {
        this.a = str;
        this.b = eu6Var;
        this.c = du6Var;
        this.d = ru6Var;
        this.e = zt6Var;
        this.f = fu6Var;
    }

    public static ju6 a(int i2, Bundle bundle) {
        du6 du6Var;
        ru6 b;
        boolean z;
        boolean z2;
        boolean z3;
        zt6 zt6Var;
        fu6 fu6Var;
        Map b2;
        byte[] bArr;
        bu6 bu6Var;
        vt6 vt6Var;
        rb9 f;
        rb9 b3;
        eu6 eu6Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            du6Var = du6.f;
        } else {
            cu6 cu6Var = new cu6();
            String str = du6.g;
            du6 du6Var2 = du6.f;
            cu6Var.a = bundle2.getLong(str, du6Var2.a);
            cu6Var.b = bundle2.getLong(du6.h, du6Var2.b);
            cu6Var.c = bundle2.getLong(du6.i, du6Var2.c);
            cu6Var.d = bundle2.getFloat(du6.j, du6Var2.d);
            cu6Var.e = bundle2.getFloat(du6.k, du6Var2.e);
            du6Var = new du6(cu6Var);
        }
        du6 du6Var3 = du6Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = ru6.M;
        } else {
            b = ru6.b(i2, bundle3);
        }
        ru6 ru6Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            zt6Var = zt6.r;
        } else {
            xt6 xt6Var = new xt6();
            String str2 = yt6.j;
            yt6 yt6Var = yt6.i;
            long j2 = yt6Var.a;
            long j3 = yt6Var.d;
            long j4 = yt6Var.b;
            long T = xec.T(bundle4.getLong(str2, j2));
            boolean z4 = true;
            if (T >= 0) {
                z = true;
            } else {
                z = false;
            }
            yye.f(z);
            xt6Var.a = T;
            long T2 = xec.T(bundle4.getLong(yt6.k, yt6Var.c));
            if (T2 != Long.MIN_VALUE && T2 < 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            yye.f(z2);
            xt6Var.b = T2;
            xt6Var.c = bundle4.getBoolean(yt6.l, yt6Var.e);
            xt6Var.d = bundle4.getBoolean(yt6.m, yt6Var.f);
            xt6Var.e = bundle4.getBoolean(yt6.n, yt6Var.g);
            xt6Var.f = bundle4.getBoolean(yt6.q, yt6Var.h);
            long j5 = bundle4.getLong(yt6.o, j4);
            if (j5 != j4) {
                if (j5 >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                yye.f(z3);
                xt6Var.a = j5;
            }
            long j6 = bundle4.getLong(yt6.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z4 = false;
                }
                yye.f(z4);
                xt6Var.b = j6;
            }
            zt6Var = new yt6(xt6Var);
        }
        zt6 zt6Var2 = zt6Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            fu6Var = fu6.d;
        } else {
            zm3 zm3Var = new zm3((byte) 16, false);
            zm3Var.b = (Uri) bundle5.getParcelable(fu6.e);
            zm3Var.c = bundle5.getString(fu6.f);
            zm3Var.d = xec.o(bundle5.getBundle(fu6.g));
            fu6Var = new fu6(zm3Var);
        }
        fu6 fu6Var2 = fu6Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            eu6Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(eu6.k);
            if (bundle7 == null) {
                bu6Var = null;
            } else {
                String string2 = bundle7.getString(bu6.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(bu6.j);
                String str3 = bu6.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = wb9.h;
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
                    b2 = sp5.b(hashMap);
                }
                boolean z5 = bundle7.getBoolean(bu6.l, false);
                boolean z6 = bundle7.getBoolean(bu6.m, false);
                boolean z7 = bundle7.getBoolean(bu6.n, false);
                String str5 = bu6.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                op5 q = op5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(bu6.p);
                au6 au6Var = new au6();
                au6Var.a = fromString;
                au6Var.b = uri;
                au6Var.c = sp5.b(b2);
                au6Var.d = z5;
                au6Var.f = z7;
                au6Var.e = z6;
                au6Var.g = op5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                au6Var.h = bArr;
                bu6Var = new bu6(au6Var);
            }
            Bundle bundle10 = bundle6.getBundle(eu6.l);
            if (bundle10 == null) {
                vt6Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(vt6.b);
                uri2.getClass();
                ui4 ui4Var = new ui4((byte) 14, false);
                ui4Var.b = uri2;
                vt6Var = new vt6(ui4Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(eu6.m);
            if (parcelableArrayList == null) {
                mp5 mp5Var = op5.b;
                f = rb9.e;
            } else {
                lp5 p = op5.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new jfb(bundle11.getInt(jfb.d, 0), bundle11.getInt(jfb.e, 0), bundle11.getInt(jfb.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                f = p.f();
            }
            rb9 rb9Var = f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(eu6.o);
            if (parcelableArrayList2 == null) {
                mp5 mp5Var2 = op5.b;
                b3 = rb9.e;
            } else {
                b3 = f31.b(new q31((byte) 11), parcelableArrayList2);
            }
            rb9 rb9Var2 = b3;
            long j7 = bundle6.getLong(eu6.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(eu6.i);
            uri3.getClass();
            eu6Var = new eu6(uri3, bundle6.getString(eu6.j), bu6Var, vt6Var, rb9Var, bundle6.getString(eu6.n), rb9Var2, j7);
        }
        return new ju6(string, zt6Var2, eu6Var, du6Var3, ru6Var, fu6Var2);
    }

    public final Bundle b(int i2, boolean z) {
        eu6 eu6Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        du6 du6Var = du6.f;
        du6 du6Var2 = this.c;
        if (!du6Var2.equals(du6Var)) {
            bundle.putBundle(i, du6Var2.b());
        }
        ru6 ru6Var = ru6.M;
        ru6 ru6Var2 = this.d;
        if (!ru6Var2.equals(ru6Var)) {
            bundle.putBundle(j, ru6Var2.c(i2));
        }
        yt6 yt6Var = yt6.i;
        zt6 zt6Var = this.e;
        if (!zt6Var.equals(yt6Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = zt6Var.a;
            if (j2 != yt6Var.a) {
                bundle2.putLong(yt6.j, j2);
            }
            long j3 = zt6Var.c;
            if (j3 != yt6Var.c) {
                bundle2.putLong(yt6.k, j3);
            }
            long j4 = zt6Var.b;
            if (j4 != yt6Var.b) {
                bundle2.putLong(yt6.o, j4);
            }
            long j5 = zt6Var.d;
            if (j5 != yt6Var.d) {
                bundle2.putLong(yt6.p, j5);
            }
            boolean z2 = zt6Var.e;
            if (z2 != yt6Var.e) {
                bundle2.putBoolean(yt6.l, z2);
            }
            boolean z3 = zt6Var.f;
            if (z3 != yt6Var.f) {
                bundle2.putBoolean(yt6.m, z3);
            }
            boolean z4 = zt6Var.g;
            if (z4 != yt6Var.g) {
                bundle2.putBoolean(yt6.n, z4);
            }
            boolean z5 = zt6Var.h;
            if (z5 != yt6Var.h) {
                bundle2.putBoolean(yt6.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        fu6 fu6Var = fu6.d;
        fu6 fu6Var2 = this.f;
        if (!fu6Var2.equals(fu6Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = fu6Var2.a;
            if (uri != null) {
                bundle3.putParcelable(fu6.e, uri);
            }
            String str2 = fu6Var2.b;
            if (str2 != null) {
                bundle3.putString(fu6.f, str2);
            }
            Bundle bundle4 = fu6Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(fu6.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (eu6Var = this.b) != null) {
            op5 op5Var = eu6Var.g;
            List list = eu6Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(eu6.i, eu6Var.a);
            String str3 = eu6Var.b;
            if (str3 != null) {
                bundle5.putString(eu6.j, str3);
            }
            bu6 bu6Var = eu6Var.c;
            if (bu6Var != null) {
                String str4 = eu6.k;
                op5 op5Var2 = bu6Var.g;
                sp5 sp5Var = bu6Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(bu6.i, bu6Var.a.toString());
                Uri uri2 = bu6Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(bu6.j, uri2);
                }
                if (!sp5Var.isEmpty()) {
                    String str5 = bu6.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : sp5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = bu6Var.d;
                if (z6) {
                    bundle6.putBoolean(bu6.l, z6);
                }
                boolean z7 = bu6Var.e;
                if (z7) {
                    bundle6.putBoolean(bu6.m, z7);
                }
                boolean z8 = bu6Var.f;
                if (z8) {
                    bundle6.putBoolean(bu6.n, z8);
                }
                if (!op5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(bu6.o, new ArrayList<>(op5Var2));
                }
                byte[] bArr = bu6Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(bu6.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            vt6 vt6Var = eu6Var.d;
            if (vt6Var != null) {
                String str6 = eu6.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(vt6.b, vt6Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(eu6.m, f31.c(list, new q31((byte) 9)));
            }
            String str7 = eu6Var.f;
            if (str7 != null) {
                bundle5.putString(eu6.n, str7);
            }
            if (!op5Var.isEmpty()) {
                bundle5.putParcelableArrayList(eu6.o, f31.c(op5Var, new q31((byte) 10)));
            }
            long j6 = eu6Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(eu6.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ju6) {
                ju6 ju6Var = (ju6) obj;
                if (Objects.equals(this.a, ju6Var.a) && this.e.equals(ju6Var.e) && Objects.equals(this.b, ju6Var.b) && this.c.equals(ju6Var.c) && Objects.equals(this.d, ju6Var.d) && Objects.equals(this.f, ju6Var.f)) {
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
        eu6 eu6Var = this.b;
        if (eu6Var != null) {
            i2 = eu6Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
