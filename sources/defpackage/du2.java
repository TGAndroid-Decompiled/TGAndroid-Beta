package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
public final class du2 {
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
    public final p17 a;
    public final bca b;
    public final ki8 c;
    public final ki8 d;
    public final Bundle e;
    public final Bundle f;
    public final vi8 g;
    public final kq5 h;
    public final kq5 i;
    public final MediaSession.Token j;
    public final bc9 k;

    static {
        String str = ifc.a;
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

    public du2(p17 p17Var, kq5 kq5Var, kq5 kq5Var2, bc9 bc9Var, bca bcaVar, ki8 ki8Var, ki8 ki8Var2, Bundle bundle, Bundle bundle2, vi8 vi8Var, MediaSession.Token token) {
        this.a = p17Var;
        this.h = kq5Var;
        this.i = kq5Var2;
        this.k = bc9Var;
        this.b = bcaVar;
        this.c = ki8Var;
        this.d = ki8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = vi8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        kq5 kq5Var = this.h;
        boolean isEmpty = kq5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(kq5Var.size());
            int size = kq5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = kq5Var.get(i2);
                i2++;
                arrayList.add(((io2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        kq5 kq5Var2 = this.i;
        if (!kq5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(kq5Var2.size());
                int size2 = kq5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = kq5Var2.get(i3);
                    i3++;
                    arrayList2.add(((io2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                bc9 f = io2.f(kq5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                iq5 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((io2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        bc9 bc9Var = this.k;
        if (!bc9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(bc9Var.d);
            iq5 listIterator2 = bc9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((io2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        bca bcaVar = this.b;
        bcaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        xcc n2 = bcaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((aca) n2.next()).a());
        }
        bundle2.putParcelableArrayList(bca.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        ki8 ki8Var = this.c;
        bundle.putBundle(str2, ki8Var.b());
        String str3 = t;
        ki8 ki8Var2 = this.d;
        bundle.putBundle(str3, ki8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(axe.a(ki8Var, ki8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
