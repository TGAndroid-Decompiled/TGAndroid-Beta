package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
public final class su2 {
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
    public final o37 a;
    public final uea b;
    public final el8 c;
    public final el8 d;
    public final Bundle e;
    public final Bundle f;
    public final pl8 g;
    public final is5 h;
    public final is5 i;
    public final MediaSession.Token j;
    public final se9 k;

    static {
        String str = gic.a;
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

    public su2(o37 o37Var, is5 is5Var, is5 is5Var2, se9 se9Var, uea ueaVar, el8 el8Var, el8 el8Var2, Bundle bundle, Bundle bundle2, pl8 pl8Var, MediaSession.Token token) {
        this.a = o37Var;
        this.h = is5Var;
        this.i = is5Var2;
        this.k = se9Var;
        this.b = ueaVar;
        this.c = el8Var;
        this.d = el8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = pl8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        is5 is5Var = this.h;
        boolean isEmpty = is5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(is5Var.size());
            int size = is5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = is5Var.get(i2);
                i2++;
                arrayList.add(((ro2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        is5 is5Var2 = this.i;
        if (!is5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(is5Var2.size());
                int size2 = is5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = is5Var2.get(i3);
                    i3++;
                    arrayList2.add(((ro2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                se9 f = ro2.f(is5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                gs5 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((ro2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        se9 se9Var = this.k;
        if (!se9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(se9Var.d);
            gs5 listIterator2 = se9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((ro2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        uea ueaVar = this.b;
        ueaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        ufc n2 = ueaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((tea) n2.next()).a());
        }
        bundle2.putParcelableArrayList(uea.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        el8 el8Var = this.c;
        bundle.putBundle(str2, el8Var.b());
        String str3 = t;
        el8 el8Var2 = this.d;
        bundle.putBundle(str3, el8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(j0f.a(el8Var, el8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
