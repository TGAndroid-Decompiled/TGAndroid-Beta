package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
public final class gt2 {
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
    public final w07 a;
    public final vba b;
    public final bi8 c;
    public final bi8 d;
    public final Bundle e;
    public final Bundle f;
    public final mi8 g;
    public final op5 h;
    public final op5 i;
    public final MediaSession.Token j;
    public final rb9 k;

    static {
        String str = xec.a;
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

    public gt2(w07 w07Var, op5 op5Var, op5 op5Var2, rb9 rb9Var, vba vbaVar, bi8 bi8Var, bi8 bi8Var2, Bundle bundle, Bundle bundle2, mi8 mi8Var, MediaSession.Token token) {
        this.a = w07Var;
        this.h = op5Var;
        this.i = op5Var2;
        this.k = rb9Var;
        this.b = vbaVar;
        this.c = bi8Var;
        this.d = bi8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = mi8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        op5 op5Var = this.h;
        boolean isEmpty = op5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(op5Var.size());
            int size = op5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = op5Var.get(i2);
                i2++;
                arrayList.add(((kn2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        op5 op5Var2 = this.i;
        if (!op5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(op5Var2.size());
                int size2 = op5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = op5Var2.get(i3);
                    i3++;
                    arrayList2.add(((kn2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                rb9 f = kn2.f(op5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                mp5 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((kn2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        rb9 rb9Var = this.k;
        if (!rb9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(rb9Var.d);
            mp5 listIterator2 = rb9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((kn2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        vba vbaVar = this.b;
        vbaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        mcc n2 = vbaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((uba) n2.next()).a());
        }
        bundle2.putParcelableArrayList(vba.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        bi8 bi8Var = this.c;
        bundle.putBundle(str2, bi8Var.b());
        String str3 = t;
        bi8 bi8Var2 = this.d;
        bundle.putBundle(str3, bi8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(lwe.a(bi8Var, bi8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
