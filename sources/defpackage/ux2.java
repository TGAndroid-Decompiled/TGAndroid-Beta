package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ux2 {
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
    public final nc7 a;
    public final era b;
    public final aw8 c;
    public final aw8 d;
    public final Bundle e;
    public final Bundle f;
    public final lw8 g;
    public final x06 h;
    public final x06 i;
    public final MediaSession.Token j;
    public final zp9 k;

    static {
        String str = swc.a;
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

    public ux2(nc7 nc7Var, x06 x06Var, x06 x06Var2, zp9 zp9Var, era eraVar, aw8 aw8Var, aw8 aw8Var2, Bundle bundle, Bundle bundle2, lw8 lw8Var, MediaSession.Token token) {
        this.a = nc7Var;
        this.h = x06Var;
        this.i = x06Var2;
        this.k = zp9Var;
        this.b = eraVar;
        this.c = aw8Var;
        this.d = aw8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = lw8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        x06 x06Var = this.h;
        boolean isEmpty = x06Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(x06Var.size());
            int size = x06Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = x06Var.get(i2);
                i2++;
                arrayList.add(((sr2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        x06 x06Var2 = this.i;
        if (!x06Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(x06Var2.size());
                int size2 = x06Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = x06Var2.get(i3);
                    i3++;
                    arrayList2.add(((sr2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                zp9 f = sr2.f(x06Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                zv4 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((sr2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        zp9 zp9Var = this.k;
        if (!zp9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(zp9Var.d);
            zv4 listIterator2 = zp9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((sr2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        era eraVar = this.b;
        eraVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        wtc n2 = eraVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((dra) n2.next()).a());
        }
        bundle2.putParcelableArrayList(era.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        aw8 aw8Var = this.c;
        bundle.putBundle(str2, aw8Var.b());
        String str3 = t;
        aw8 aw8Var2 = this.d;
        bundle.putBundle(str3, aw8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(wgf.a(aw8Var, aw8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
