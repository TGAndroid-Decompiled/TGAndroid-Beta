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
    public final w57 a;
    public final nia b;
    public final to8 c;
    public final to8 d;
    public final Bundle e;
    public final Bundle f;
    public final ep8 g;
    public final yu5 h;
    public final yu5 i;
    public final MediaSession.Token j;
    public final ii9 k;

    static {
        String str = nmc.a;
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

    public nv2(w57 w57Var, yu5 yu5Var, yu5 yu5Var2, ii9 ii9Var, nia niaVar, to8 to8Var, to8 to8Var2, Bundle bundle, Bundle bundle2, ep8 ep8Var, MediaSession.Token token) {
        this.a = w57Var;
        this.h = yu5Var;
        this.i = yu5Var2;
        this.k = ii9Var;
        this.b = niaVar;
        this.c = to8Var;
        this.d = to8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = ep8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        yu5 yu5Var = this.h;
        boolean isEmpty = yu5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(yu5Var.size());
            int size = yu5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = yu5Var.get(i2);
                i2++;
                arrayList.add(((np2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        yu5 yu5Var2 = this.i;
        if (!yu5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(yu5Var2.size());
                int size2 = yu5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = yu5Var2.get(i3);
                    i3++;
                    arrayList2.add(((np2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                ii9 f = np2.f(yu5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                wu5 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((np2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        ii9 ii9Var = this.k;
        if (!ii9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(ii9Var.d);
            wu5 listIterator2 = ii9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((np2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        nia niaVar = this.b;
        niaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        bkc n2 = niaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((mia) n2.next()).a());
        }
        bundle2.putParcelableArrayList(nia.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        to8 to8Var = this.c;
        bundle.putBundle(str2, to8Var.b());
        String str3 = t;
        to8 to8Var2 = this.d;
        bundle.putBundle(str3, to8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(w4f.a(to8Var, to8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
