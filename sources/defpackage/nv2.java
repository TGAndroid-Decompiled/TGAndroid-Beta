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
    public final x57 a;
    public final oia b;
    public final uo8 c;
    public final uo8 d;
    public final Bundle e;
    public final Bundle f;
    public final fp8 g;
    public final zu5 h;
    public final zu5 i;
    public final MediaSession.Token j;
    public final ji9 k;

    static {
        String str = pmc.a;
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

    public nv2(x57 x57Var, zu5 zu5Var, zu5 zu5Var2, ji9 ji9Var, oia oiaVar, uo8 uo8Var, uo8 uo8Var2, Bundle bundle, Bundle bundle2, fp8 fp8Var, MediaSession.Token token) {
        this.a = x57Var;
        this.h = zu5Var;
        this.i = zu5Var2;
        this.k = ji9Var;
        this.b = oiaVar;
        this.c = uo8Var;
        this.d = uo8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = fp8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        zu5 zu5Var = this.h;
        boolean isEmpty = zu5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(zu5Var.size());
            int size = zu5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = zu5Var.get(i2);
                i2++;
                arrayList.add(((np2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        zu5 zu5Var2 = this.i;
        if (!zu5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(zu5Var2.size());
                int size2 = zu5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = zu5Var2.get(i3);
                    i3++;
                    arrayList2.add(((np2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                ji9 f = np2.f(zu5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                xu5 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((np2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        ji9 ji9Var = this.k;
        if (!ji9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(ji9Var.d);
            xu5 listIterator2 = ji9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((np2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        oia oiaVar = this.b;
        oiaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        dkc n2 = oiaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((nia) n2.next()).a());
        }
        bundle2.putParcelableArrayList(oia.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        uo8 uo8Var = this.c;
        bundle.putBundle(str2, uo8Var.b());
        String str3 = t;
        uo8 uo8Var2 = this.d;
        bundle.putBundle(str3, uo8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(y4f.a(uo8Var, uo8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
