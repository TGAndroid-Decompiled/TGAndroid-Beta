package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ht2 {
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
    public final i37 a;
    public final ada b;
    public final jl8 c;
    public final jl8 d;
    public final Bundle e;
    public final Bundle f;
    public final ul8 g;
    public final vr5 h;
    public final vr5 i;
    public final MediaSession.Token j;
    public final wd9 k;

    static {
        String str = pjf.a;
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

    public ht2(i37 i37Var, vr5 vr5Var, vr5 vr5Var2, wd9 wd9Var, ada adaVar, jl8 jl8Var, jl8 jl8Var2, Bundle bundle, Bundle bundle2, ul8 ul8Var, MediaSession.Token token) {
        this.a = i37Var;
        this.h = vr5Var;
        this.i = vr5Var2;
        this.k = wd9Var;
        this.b = adaVar;
        this.c = jl8Var;
        this.d = jl8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = ul8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        vr5 vr5Var = this.h;
        boolean isEmpty = vr5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(vr5Var.size());
            int size = vr5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = vr5Var.get(i2);
                i2++;
                arrayList.add(((kn2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        vr5 vr5Var2 = this.i;
        if (!vr5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(vr5Var2.size());
                int size2 = vr5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = vr5Var2.get(i3);
                    i3++;
                    arrayList2.add(((kn2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                wd9 f = kn2.f(vr5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                mp4 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((kn2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        wd9 wd9Var = this.k;
        if (!wd9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(wd9Var.d);
            mp4 listIterator2 = wd9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((kn2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        ada adaVar = this.b;
        adaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        vgf n2 = adaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((zca) n2.next()).a());
        }
        bundle2.putParcelableArrayList(ada.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        jl8 jl8Var = this.c;
        bundle.putBundle(str2, jl8Var.b());
        String str3 = t;
        jl8 jl8Var2 = this.d;
        bundle.putBundle(str3, jl8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(z3i.a(jl8Var, jl8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
