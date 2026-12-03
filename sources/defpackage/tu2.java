package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
public final class tu2 {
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
    public final q37 a;
    public final vea b;
    public final fl8 c;
    public final fl8 d;
    public final Bundle e;
    public final Bundle f;
    public final ql8 g;
    public final ks5 h;
    public final ks5 i;
    public final MediaSession.Token j;
    public final te9 k;

    static {
        String str = hic.a;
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

    public tu2(q37 q37Var, ks5 ks5Var, ks5 ks5Var2, te9 te9Var, vea veaVar, fl8 fl8Var, fl8 fl8Var2, Bundle bundle, Bundle bundle2, ql8 ql8Var, MediaSession.Token token) {
        this.a = q37Var;
        this.h = ks5Var;
        this.i = ks5Var2;
        this.k = te9Var;
        this.b = veaVar;
        this.c = fl8Var;
        this.d = fl8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = ql8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        ks5 ks5Var = this.h;
        boolean isEmpty = ks5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(ks5Var.size());
            int size = ks5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = ks5Var.get(i2);
                i2++;
                arrayList.add(((so2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        ks5 ks5Var2 = this.i;
        if (!ks5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(ks5Var2.size());
                int size2 = ks5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = ks5Var2.get(i3);
                    i3++;
                    arrayList2.add(((so2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                te9 f = so2.f(ks5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                is5 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((so2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        te9 te9Var = this.k;
        if (!te9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(te9Var.d);
            is5 listIterator2 = te9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((so2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        vea veaVar = this.b;
        veaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        vfc n2 = veaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((uea) n2.next()).a());
        }
        bundle2.putParcelableArrayList(vea.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        fl8 fl8Var = this.c;
        bundle.putBundle(str2, fl8Var.b());
        String str3 = t;
        fl8 fl8Var2 = this.d;
        bundle.putBundle(str3, fl8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(j0f.a(fl8Var, fl8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
