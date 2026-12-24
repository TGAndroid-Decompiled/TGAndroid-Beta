package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
public final class lv2 {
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
    public final c77 a;
    public final mka b;
    public final mq8 c;
    public final mq8 d;
    public final Bundle e;
    public final Bundle f;
    public final xq8 g;
    public final lv5 h;
    public final lv5 i;
    public final MediaSession.Token j;
    public final gk9 k;

    static {
        String str = spc.a;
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

    public lv2(c77 c77Var, lv5 lv5Var, lv5 lv5Var2, gk9 gk9Var, mka mkaVar, mq8 mq8Var, mq8 mq8Var2, Bundle bundle, Bundle bundle2, xq8 xq8Var, MediaSession.Token token) {
        this.a = c77Var;
        this.h = lv5Var;
        this.i = lv5Var2;
        this.k = gk9Var;
        this.b = mkaVar;
        this.c = mq8Var;
        this.d = mq8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = xq8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        lv5 lv5Var = this.h;
        boolean isEmpty = lv5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(lv5Var.size());
            int size = lv5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = lv5Var.get(i2);
                i2++;
                arrayList.add(((lp2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        lv5 lv5Var2 = this.i;
        if (!lv5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(lv5Var2.size());
                int size2 = lv5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = lv5Var2.get(i3);
                    i3++;
                    arrayList2.add(((lp2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                gk9 f = lp2.f(lv5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                jv5 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((lp2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        gk9 gk9Var = this.k;
        if (!gk9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(gk9Var.d);
            jv5 listIterator2 = gk9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((lp2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        mka mkaVar = this.b;
        mkaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        xmc n2 = mkaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((lka) n2.next()).a());
        }
        bundle2.putParcelableArrayList(mka.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        mq8 mq8Var = this.c;
        bundle.putBundle(str2, mq8Var.b());
        String str3 = t;
        mq8 mq8Var2 = this.d;
        bundle.putBundle(str3, mq8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(e8f.a(mq8Var, mq8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
