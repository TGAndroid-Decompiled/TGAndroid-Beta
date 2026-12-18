package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
public final class tw2 {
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
    public final pb7 a;
    public final nqa b;
    public final nv8 c;
    public final nv8 d;
    public final Bundle e;
    public final Bundle f;
    public final yv8 g;
    public final uz5 h;
    public final uz5 i;
    public final MediaSession.Token j;
    public final hp9 k;

    static {
        String str = ovc.a;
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

    public tw2(pb7 pb7Var, uz5 uz5Var, uz5 uz5Var2, hp9 hp9Var, nqa nqaVar, nv8 nv8Var, nv8 nv8Var2, Bundle bundle, Bundle bundle2, yv8 yv8Var, MediaSession.Token token) {
        this.a = pb7Var;
        this.h = uz5Var;
        this.i = uz5Var2;
        this.k = hp9Var;
        this.b = nqaVar;
        this.c = nv8Var;
        this.d = nv8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = yv8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        uz5 uz5Var = this.h;
        boolean isEmpty = uz5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(uz5Var.size());
            int size = uz5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = uz5Var.get(i2);
                i2++;
                arrayList.add(((rq2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        uz5 uz5Var2 = this.i;
        if (!uz5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(uz5Var2.size());
                int size2 = uz5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = uz5Var2.get(i3);
                    i3++;
                    arrayList2.add(((rq2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                hp9 f = rq2.f(uz5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                xu4 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((rq2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        hp9 hp9Var = this.k;
        if (!hp9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(hp9Var.d);
            xu4 listIterator2 = hp9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((rq2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        nqa nqaVar = this.b;
        nqaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        xsc n2 = nqaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((mqa) n2.next()).a());
        }
        bundle2.putParcelableArrayList(nqa.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        nv8 nv8Var = this.c;
        bundle.putBundle(str2, nv8Var.b());
        String str3 = t;
        nv8 nv8Var2 = this.d;
        bundle.putBundle(str3, nv8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(rff.a(nv8Var, nv8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
