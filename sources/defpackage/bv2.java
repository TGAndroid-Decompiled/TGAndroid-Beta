package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
public final class bv2 {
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
    public final y47 a;
    public final aha b;
    public final qn8 c;
    public final qn8 d;
    public final Bundle e;
    public final Bundle f;
    public final bo8 g;
    public final bu5 h;
    public final bu5 i;
    public final MediaSession.Token j;
    public final dh9 k;

    static {
        String str = nkc.a;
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

    public bv2(y47 y47Var, bu5 bu5Var, bu5 bu5Var2, dh9 dh9Var, aha ahaVar, qn8 qn8Var, qn8 qn8Var2, Bundle bundle, Bundle bundle2, bo8 bo8Var, MediaSession.Token token) {
        this.a = y47Var;
        this.h = bu5Var;
        this.i = bu5Var2;
        this.k = dh9Var;
        this.b = ahaVar;
        this.c = qn8Var;
        this.d = qn8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = bo8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        bu5 bu5Var = this.h;
        boolean isEmpty = bu5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(bu5Var.size());
            int size = bu5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = bu5Var.get(i2);
                i2++;
                arrayList.add(((bp2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        bu5 bu5Var2 = this.i;
        if (!bu5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(bu5Var2.size());
                int size2 = bu5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = bu5Var2.get(i3);
                    i3++;
                    arrayList2.add(((bp2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                dh9 f = bp2.f(bu5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                zt5 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((bp2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        dh9 dh9Var = this.k;
        if (!dh9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(dh9Var.d);
            zt5 listIterator2 = dh9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((bp2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        aha ahaVar = this.b;
        ahaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        bic n2 = ahaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((zga) n2.next()).a());
        }
        bundle2.putParcelableArrayList(aha.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        qn8 qn8Var = this.c;
        bundle.putBundle(str2, qn8Var.b());
        String str3 = t;
        qn8 qn8Var2 = this.d;
        bundle.putBundle(str3, qn8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(q2f.a(qn8Var, qn8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
