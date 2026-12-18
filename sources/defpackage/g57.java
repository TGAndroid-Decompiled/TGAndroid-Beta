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
public final class g57 {
    public static final g57 g = new t47().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final b57 b;
    public final a57 c;
    public final o57 d;
    public final w47 e;
    public final c57 f;

    public g57(String str, w47 w47Var, b57 b57Var, a57 a57Var, o57 o57Var, c57 c57Var) {
        this.a = str;
        this.b = b57Var;
        this.c = a57Var;
        this.d = o57Var;
        this.e = w47Var;
        this.f = c57Var;
    }

    public static g57 a(int i2, Bundle bundle) {
        a57 a57Var;
        o57 b;
        boolean z;
        w47 w47Var;
        c57 c57Var;
        Map b2;
        byte[] bArr;
        y47 y47Var;
        s47 s47Var;
        hp9 g2;
        hp9 b3;
        b57 b57Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            a57Var = a57.f;
        } else {
            z47 z47Var = new z47();
            String str = a57.g;
            a57 a57Var2 = a57.f;
            z47Var.a = bundle2.getLong(str, a57Var2.a);
            z47Var.b = bundle2.getLong(a57.h, a57Var2.b);
            z47Var.c = bundle2.getLong(a57.i, a57Var2.c);
            z47Var.d = bundle2.getFloat(a57.j, a57Var2.d);
            z47Var.e = bundle2.getFloat(a57.k, a57Var2.e);
            a57Var = new a57(z47Var);
        }
        a57 a57Var3 = a57Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = o57.M;
        } else {
            b = o57.b(i2, bundle3);
        }
        o57 o57Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            w47Var = w47.r;
        } else {
            u47 u47Var = new u47();
            String str2 = v47.j;
            v47 v47Var = v47.i;
            long j2 = v47Var.a;
            long j3 = v47Var.d;
            long j4 = v47Var.b;
            long X = ovc.X(bundle4.getLong(str2, j2));
            boolean z2 = true;
            if (X >= 0) {
                z = true;
            } else {
                z = false;
            }
            nif.f(z);
            u47Var.a = X;
            u47Var.a(ovc.X(bundle4.getLong(v47.k, v47Var.c)));
            u47Var.c = bundle4.getBoolean(v47.l, v47Var.e);
            u47Var.d = bundle4.getBoolean(v47.m, v47Var.f);
            u47Var.e = bundle4.getBoolean(v47.n, v47Var.g);
            u47Var.f = bundle4.getBoolean(v47.q, v47Var.h);
            long j5 = bundle4.getLong(v47.o, j4);
            if (j5 != j4) {
                if (j5 < 0) {
                    z2 = false;
                }
                nif.f(z2);
                u47Var.a = j5;
            }
            long j6 = bundle4.getLong(v47.p, j3);
            if (j6 != j3) {
                u47Var.a(j6);
            }
            w47Var = new v47(u47Var);
        }
        w47 w47Var2 = w47Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            c57Var = c57.d;
        } else {
            re3 re3Var = new re3((byte) 21, false);
            re3Var.b = (Uri) bundle5.getParcelable(c57.e);
            re3Var.c = bundle5.getString(c57.f);
            re3Var.d = ovc.p(bundle5.getBundle(c57.g));
            c57Var = new c57(re3Var);
        }
        c57 c57Var2 = c57Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            b57Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(b57.k);
            if (bundle7 == null) {
                y47Var = null;
            } else {
                String string2 = bundle7.getString(y47.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(y47.j);
                String str3 = y47.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = mp9.h;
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
                    b2 = yz5.b(hashMap);
                }
                boolean z3 = bundle7.getBoolean(y47.l, false);
                boolean z4 = bundle7.getBoolean(y47.m, false);
                boolean z5 = bundle7.getBoolean(y47.n, false);
                String str5 = y47.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                uz5 q = uz5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(y47.p);
                x47 x47Var = new x47();
                x47Var.a = fromString;
                x47Var.b = uri;
                x47Var.c = yz5.b(b2);
                x47Var.d = z3;
                x47Var.f = z5;
                x47Var.e = z4;
                x47Var.g = uz5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                x47Var.h = bArr;
                y47Var = new y47(x47Var);
            }
            Bundle bundle10 = bundle6.getBundle(b57.l);
            if (bundle10 == null) {
                s47Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(s47.b);
                uri2.getClass();
                hn4 hn4Var = new hn4((byte) 17);
                hn4Var.b = uri2;
                s47Var = new s47(hn4Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(b57.m);
            if (parcelableArrayList == null) {
                xu4 xu4Var = uz5.b;
                g2 = hp9.e;
            } else {
                sz5 p = uz5.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new rub(bundle11.getInt(rub.d, 0), bundle11.getInt(rub.e, 0), bundle11.getInt(rub.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                g2 = p.g();
            }
            hp9 hp9Var = g2;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(b57.o);
            if (parcelableArrayList2 == null) {
                xu4 xu4Var2 = uz5.b;
                b3 = hp9.e;
            } else {
                b3 = e51.b(new p51((byte) 11), parcelableArrayList2);
            }
            hp9 hp9Var2 = b3;
            long j7 = bundle6.getLong(b57.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(b57.i);
            uri3.getClass();
            b57Var = new b57(uri3, bundle6.getString(b57.j), y47Var, s47Var, hp9Var, bundle6.getString(b57.n), hp9Var2, j7);
        }
        return new g57(string, w47Var2, b57Var, a57Var3, o57Var, c57Var2);
    }

    public final Bundle b(int i2, boolean z) {
        b57 b57Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        a57 a57Var = a57.f;
        a57 a57Var2 = this.c;
        if (!a57Var2.equals(a57Var)) {
            bundle.putBundle(i, a57Var2.b());
        }
        o57 o57Var = o57.M;
        o57 o57Var2 = this.d;
        if (!o57Var2.equals(o57Var)) {
            bundle.putBundle(j, o57Var2.c(i2));
        }
        v47 v47Var = v47.i;
        w47 w47Var = this.e;
        if (!w47Var.equals(v47Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = w47Var.a;
            if (j2 != v47Var.a) {
                bundle2.putLong(v47.j, j2);
            }
            long j3 = w47Var.c;
            if (j3 != v47Var.c) {
                bundle2.putLong(v47.k, j3);
            }
            long j4 = w47Var.b;
            if (j4 != v47Var.b) {
                bundle2.putLong(v47.o, j4);
            }
            long j5 = w47Var.d;
            if (j5 != v47Var.d) {
                bundle2.putLong(v47.p, j5);
            }
            boolean z2 = w47Var.e;
            if (z2 != v47Var.e) {
                bundle2.putBoolean(v47.l, z2);
            }
            boolean z3 = w47Var.f;
            if (z3 != v47Var.f) {
                bundle2.putBoolean(v47.m, z3);
            }
            boolean z4 = w47Var.g;
            if (z4 != v47Var.g) {
                bundle2.putBoolean(v47.n, z4);
            }
            boolean z5 = w47Var.h;
            if (z5 != v47Var.h) {
                bundle2.putBoolean(v47.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        c57 c57Var = c57.d;
        c57 c57Var2 = this.f;
        if (!c57Var2.equals(c57Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = c57Var2.a;
            if (uri != null) {
                bundle3.putParcelable(c57.e, uri);
            }
            String str2 = c57Var2.b;
            if (str2 != null) {
                bundle3.putString(c57.f, str2);
            }
            Bundle bundle4 = c57Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(c57.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (b57Var = this.b) != null) {
            uz5 uz5Var = b57Var.g;
            List list = b57Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(b57.i, b57Var.a);
            String str3 = b57Var.b;
            if (str3 != null) {
                bundle5.putString(b57.j, str3);
            }
            y47 y47Var = b57Var.c;
            if (y47Var != null) {
                String str4 = b57.k;
                uz5 uz5Var2 = y47Var.g;
                yz5 yz5Var = y47Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(y47.i, y47Var.a.toString());
                Uri uri2 = y47Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(y47.j, uri2);
                }
                if (!yz5Var.isEmpty()) {
                    String str5 = y47.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : yz5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = y47Var.d;
                if (z6) {
                    bundle6.putBoolean(y47.l, z6);
                }
                boolean z7 = y47Var.e;
                if (z7) {
                    bundle6.putBoolean(y47.m, z7);
                }
                boolean z8 = y47Var.f;
                if (z8) {
                    bundle6.putBoolean(y47.n, z8);
                }
                if (!uz5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(y47.o, new ArrayList<>(uz5Var2));
                }
                byte[] bArr = y47Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(y47.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            s47 s47Var = b57Var.d;
            if (s47Var != null) {
                String str6 = b57.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(s47.b, s47Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(b57.m, e51.c(list, new p51((byte) 9)));
            }
            String str7 = b57Var.f;
            if (str7 != null) {
                bundle5.putString(b57.n, str7);
            }
            if (!uz5Var.isEmpty()) {
                bundle5.putParcelableArrayList(b57.o, e51.c(uz5Var, new p51((byte) 10)));
            }
            long j6 = b57Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(b57.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof g57) {
                g57 g57Var = (g57) obj;
                if (Objects.equals(this.a, g57Var.a) && this.e.equals(g57Var.e) && Objects.equals(this.b, g57Var.b) && this.c.equals(g57Var.c) && Objects.equals(this.d, g57Var.d) && Objects.equals(this.f, g57Var.f)) {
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
        b57 b57Var = this.b;
        if (b57Var != null) {
            i2 = b57Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
