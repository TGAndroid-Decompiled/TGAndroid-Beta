package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
public final class au2 {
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
    public final w27 a;
    public final fea b;
    public final nk8 c;
    public final nk8 d;
    public final Bundle e;
    public final Bundle f;
    public final yk8 g;
    public final pr5 h;
    public final pr5 i;
    public final MediaSession.Token j;
    public final ce9 k;

    static {
        String str = jhc.a;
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

    public au2(w27 w27Var, pr5 pr5Var, pr5 pr5Var2, ce9 ce9Var, fea feaVar, nk8 nk8Var, nk8 nk8Var2, Bundle bundle, Bundle bundle2, yk8 yk8Var, MediaSession.Token token) {
        this.a = w27Var;
        this.h = pr5Var;
        this.i = pr5Var2;
        this.k = ce9Var;
        this.b = feaVar;
        this.c = nk8Var;
        this.d = nk8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = yk8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        pr5 pr5Var = this.h;
        boolean isEmpty = pr5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(pr5Var.size());
            int size = pr5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = pr5Var.get(i2);
                i2++;
                arrayList.add(((eo2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        pr5 pr5Var2 = this.i;
        if (!pr5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(pr5Var2.size());
                int size2 = pr5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = pr5Var2.get(i3);
                    i3++;
                    arrayList2.add(((eo2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                ce9 f = eo2.f(pr5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                nr5 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((eo2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        ce9 ce9Var = this.k;
        if (!ce9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(ce9Var.d);
            nr5 listIterator2 = ce9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((eo2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        fea feaVar = this.b;
        feaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        yec n2 = feaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((eea) n2.next()).a());
        }
        bundle2.putParcelableArrayList(fea.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        nk8 nk8Var = this.c;
        bundle.putBundle(str2, nk8Var.b());
        String str3 = t;
        nk8 nk8Var2 = this.d;
        bundle.putBundle(str3, nk8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(lze.a(nk8Var, nk8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
