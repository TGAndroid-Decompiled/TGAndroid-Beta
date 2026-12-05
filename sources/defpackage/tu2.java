package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
public final class tu2 {
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public final a47 a;
    public final cga b;
    public final mm8 c;
    public final mm8 d;
    public final Bundle e;
    public final Bundle f;
    public final xm8 g;
    public final rs5 h;
    public final rs5 i;
    public final MediaSession.Token j;
    public final yf9 k;

    static {
        String str = wjc.a;
        l = "0";
        m = "1";
        n = "2";
        o = "9";
        p = "e";
        q = "d";
        r = "3";
        s = "4";
        t = "5";
        u = "6";
        v = "b";
        w = "7";
        x = "8";
        y = "c";
    }

    public tu2(a47 a47Var, rs5 rs5Var, rs5 rs5Var2, yf9 yf9Var, cga cgaVar, mm8 mm8Var, mm8 mm8Var2, Bundle bundle, Bundle bundle2, xm8 xm8Var, MediaSession.Token token) {
        this.a = a47Var;
        this.h = rs5Var;
        this.i = rs5Var2;
        this.k = yf9Var;
        this.b = cgaVar;
        this.c = mm8Var;
        this.d = mm8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = xm8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        rs5 rs5Var = this.h;
        boolean isEmpty = rs5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(rs5Var.size());
            int size = rs5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = rs5Var.get(i2);
                i2++;
                arrayList.add(((so2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        rs5 rs5Var2 = this.i;
        if (!rs5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(rs5Var2.size());
                int size2 = rs5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = rs5Var2.get(i3);
                    i3++;
                    arrayList2.add(((so2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                yf9 f = so2.f(rs5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                ps5 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((so2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        yf9 yf9Var = this.k;
        if (!yf9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(yf9Var.d);
            ps5 listIterator2 = yf9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((so2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        cga cgaVar = this.b;
        cgaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        khc n2 = cgaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((bga) n2.next()).a());
        }
        bundle2.putParcelableArrayList(cga.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        mm8 mm8Var = this.c;
        bundle.putBundle(str2, mm8Var.b());
        String str3 = t;
        mm8 mm8Var2 = this.d;
        bundle.putBundle(str3, mm8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(a2f.a(mm8Var, mm8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
