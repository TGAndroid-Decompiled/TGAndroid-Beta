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
    public final t57 a;
    public final kia b;
    public final qo8 c;
    public final qo8 d;
    public final Bundle e;
    public final Bundle f;
    public final bp8 g;
    public final wu5 h;
    public final wu5 i;
    public final MediaSession.Token j;
    public final fi9 k;

    static {
        String str = gmc.a;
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

    public nv2(t57 t57Var, wu5 wu5Var, wu5 wu5Var2, fi9 fi9Var, kia kiaVar, qo8 qo8Var, qo8 qo8Var2, Bundle bundle, Bundle bundle2, bp8 bp8Var, MediaSession.Token token) {
        this.a = t57Var;
        this.h = wu5Var;
        this.i = wu5Var2;
        this.k = fi9Var;
        this.b = kiaVar;
        this.c = qo8Var;
        this.d = qo8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = bp8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        wu5 wu5Var = this.h;
        boolean isEmpty = wu5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(wu5Var.size());
            int size = wu5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = wu5Var.get(i2);
                i2++;
                arrayList.add(((np2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        wu5 wu5Var2 = this.i;
        if (!wu5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(wu5Var2.size());
                int size2 = wu5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = wu5Var2.get(i3);
                    i3++;
                    arrayList2.add(((np2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                fi9 f = np2.f(wu5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                uu5 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((np2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        fi9 fi9Var = this.k;
        if (!fi9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(fi9Var.d);
            uu5 listIterator2 = fi9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((np2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        kia kiaVar = this.b;
        kiaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        ujc n2 = kiaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((jia) n2.next()).a());
        }
        bundle2.putParcelableArrayList(kia.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        qo8 qo8Var = this.c;
        bundle.putBundle(str2, qo8Var.b());
        String str3 = t;
        qo8 qo8Var2 = this.d;
        bundle.putBundle(str3, qo8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(m4f.a(qo8Var, qo8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
