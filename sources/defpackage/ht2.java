package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ht2 {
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
    public final x17 a;
    public final bda b;
    public final jj8 c;
    public final jj8 d;
    public final Bundle e;
    public final Bundle f;
    public final uj8 g;
    public final sq5 h;
    public final sq5 i;
    public final MediaSession.Token j;
    public final yc9 k;

    static {
        String str = egc.a;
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

    public ht2(x17 x17Var, sq5 sq5Var, sq5 sq5Var2, yc9 yc9Var, bda bdaVar, jj8 jj8Var, jj8 jj8Var2, Bundle bundle, Bundle bundle2, uj8 uj8Var, MediaSession.Token token) {
        this.a = x17Var;
        this.h = sq5Var;
        this.i = sq5Var2;
        this.k = yc9Var;
        this.b = bdaVar;
        this.c = jj8Var;
        this.d = jj8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = uj8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        sq5 sq5Var = this.h;
        boolean isEmpty = sq5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(sq5Var.size());
            int size = sq5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = sq5Var.get(i2);
                i2++;
                arrayList.add(((ln2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        sq5 sq5Var2 = this.i;
        if (!sq5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(sq5Var2.size());
                int size2 = sq5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = sq5Var2.get(i3);
                    i3++;
                    arrayList2.add(((ln2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                yc9 f = ln2.f(sq5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                qq5 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((ln2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        yc9 yc9Var = this.k;
        if (!yc9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(yc9Var.d);
            qq5 listIterator2 = yc9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((ln2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        bda bdaVar = this.b;
        bdaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        tdc n2 = bdaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((ada) n2.next()).a());
        }
        bundle2.putParcelableArrayList(bda.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        jj8 jj8Var = this.c;
        bundle.putBundle(str2, jj8Var.b());
        String str3 = t;
        jj8 jj8Var2 = this.d;
        bundle.putBundle(str3, jj8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(iye.a(jj8Var, jj8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
