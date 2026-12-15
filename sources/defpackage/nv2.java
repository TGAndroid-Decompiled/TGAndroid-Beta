package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
public final class nv2 {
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
    public final z57 a;
    public final qia b;
    public final wo8 c;
    public final wo8 d;
    public final Bundle e;
    public final Bundle f;
    public final hp8 g;
    public final bv5 h;
    public final bv5 i;
    public final MediaSession.Token j;
    public final li9 k;

    static {
        String str = smc.a;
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

    public nv2(z57 z57Var, bv5 bv5Var, bv5 bv5Var2, li9 li9Var, qia qiaVar, wo8 wo8Var, wo8 wo8Var2, Bundle bundle, Bundle bundle2, hp8 hp8Var, MediaSession.Token token) {
        this.a = z57Var;
        this.h = bv5Var;
        this.i = bv5Var2;
        this.k = li9Var;
        this.b = qiaVar;
        this.c = wo8Var;
        this.d = wo8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = hp8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        bv5 bv5Var = this.h;
        boolean isEmpty = bv5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(bv5Var.size());
            int size = bv5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = bv5Var.get(i2);
                i2++;
                arrayList.add(((np2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        bv5 bv5Var2 = this.i;
        if (!bv5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(bv5Var2.size());
                int size2 = bv5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = bv5Var2.get(i3);
                    i3++;
                    arrayList2.add(((np2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                li9 f = np2.f(bv5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                zu5 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((np2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        li9 li9Var = this.k;
        if (!li9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(li9Var.d);
            zu5 listIterator2 = li9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((np2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        qia qiaVar = this.b;
        qiaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        fkc n2 = qiaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((pia) n2.next()).a());
        }
        bundle2.putParcelableArrayList(qia.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        wo8 wo8Var = this.c;
        bundle.putBundle(str2, wo8Var.b());
        String str3 = t;
        wo8 wo8Var2 = this.d;
        bundle.putBundle(str3, wo8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(a5f.a(wo8Var, wo8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
