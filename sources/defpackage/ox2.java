package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ox2 {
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
    public final uc7 a;
    public final wra b;
    public final vw8 c;
    public final vw8 d;
    public final Bundle e;
    public final Bundle f;
    public final gx8 g;
    public final t06 h;
    public final t06 i;
    public final MediaSession.Token j;
    public final tq9 k;

    static {
        String str = ghe.a;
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

    public ox2(uc7 uc7Var, t06 t06Var, t06 t06Var2, tq9 tq9Var, wra wraVar, vw8 vw8Var, vw8 vw8Var2, Bundle bundle, Bundle bundle2, gx8 gx8Var, MediaSession.Token token) {
        this.a = uc7Var;
        this.h = t06Var;
        this.i = t06Var2;
        this.k = tq9Var;
        this.b = wraVar;
        this.c = vw8Var;
        this.d = vw8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = gx8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        t06 t06Var = this.h;
        boolean isEmpty = t06Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(t06Var.size());
            int size = t06Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = t06Var.get(i2);
                i2++;
                arrayList.add(((mr2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        t06 t06Var2 = this.i;
        if (!t06Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(t06Var2.size());
                int size2 = t06Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = t06Var2.get(i3);
                    i3++;
                    arrayList2.add(((mr2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                tq9 f = mr2.f(t06Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                vv4 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((mr2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        tq9 tq9Var = this.k;
        if (!tq9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(tq9Var.d);
            vv4 listIterator2 = tq9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((mr2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        wra wraVar = this.b;
        wraVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        jee n2 = wraVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((vra) n2.next()).a());
        }
        bundle2.putParcelableArrayList(wra.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        vw8 vw8Var = this.c;
        bundle.putBundle(str2, vw8Var.b());
        String str3 = t;
        vw8 vw8Var2 = this.d;
        bundle.putBundle(str3, vw8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(l1h.a(vw8Var, vw8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
