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
    public final v27 a;
    public final gea b;
    public final pk8 c;
    public final pk8 d;
    public final Bundle e;
    public final Bundle f;
    public final al8 g;
    public final or5 h;
    public final or5 i;
    public final MediaSession.Token j;
    public final de9 k;

    static {
        String str = mhc.a;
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

    public au2(v27 v27Var, or5 or5Var, or5 or5Var2, de9 de9Var, gea geaVar, pk8 pk8Var, pk8 pk8Var2, Bundle bundle, Bundle bundle2, al8 al8Var, MediaSession.Token token) {
        this.a = v27Var;
        this.h = or5Var;
        this.i = or5Var2;
        this.k = de9Var;
        this.b = geaVar;
        this.c = pk8Var;
        this.d = pk8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = al8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        or5 or5Var = this.h;
        boolean isEmpty = or5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(or5Var.size());
            int size = or5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = or5Var.get(i2);
                i2++;
                arrayList.add(((eo2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        or5 or5Var2 = this.i;
        if (!or5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(or5Var2.size());
                int size2 = or5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = or5Var2.get(i3);
                    i3++;
                    arrayList2.add(((eo2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                de9 f = eo2.f(or5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                mr5 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((eo2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        de9 de9Var = this.k;
        if (!de9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(de9Var.d);
            mr5 listIterator2 = de9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((eo2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        gea geaVar = this.b;
        geaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        afc n2 = geaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((fea) n2.next()).a());
        }
        bundle2.putParcelableArrayList(gea.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        pk8 pk8Var = this.c;
        bundle.putBundle(str2, pk8Var.b());
        String str3 = t;
        pk8 pk8Var2 = this.d;
        bundle.putBundle(str3, pk8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(mze.a(pk8Var, pk8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
