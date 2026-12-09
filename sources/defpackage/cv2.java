package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
public final class cv2 {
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
    public final k57 a;
    public final iha b;
    public final ao8 c;
    public final ao8 d;
    public final Bundle e;
    public final Bundle f;
    public final lo8 g;
    public final cu5 h;
    public final cu5 i;
    public final MediaSession.Token j;
    public final mh9 k;

    static {
        String str = wkc.a;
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

    public cv2(k57 k57Var, cu5 cu5Var, cu5 cu5Var2, mh9 mh9Var, iha ihaVar, ao8 ao8Var, ao8 ao8Var2, Bundle bundle, Bundle bundle2, lo8 lo8Var, MediaSession.Token token) {
        this.a = k57Var;
        this.h = cu5Var;
        this.i = cu5Var2;
        this.k = mh9Var;
        this.b = ihaVar;
        this.c = ao8Var;
        this.d = ao8Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = lo8Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        cu5 cu5Var = this.h;
        boolean isEmpty = cu5Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(cu5Var.size());
            int size = cu5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = cu5Var.get(i2);
                i2++;
                arrayList.add(((bp2) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        cu5 cu5Var2 = this.i;
        if (!cu5Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(cu5Var2.size());
                int size2 = cu5Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = cu5Var2.get(i3);
                    i3++;
                    arrayList2.add(((bp2) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                mh9 f = bp2.f(cu5Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                au5 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((bp2) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        mh9 mh9Var = this.k;
        if (!mh9Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(mh9Var.d);
            au5 listIterator2 = mh9Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((bp2) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        iha ihaVar = this.b;
        ihaVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        lic n2 = ihaVar.a.n();
        while (n2.hasNext()) {
            arrayList5.add(((hha) n2.next()).a());
        }
        bundle2.putParcelableArrayList(iha.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        ao8 ao8Var = this.c;
        bundle.putBundle(str2, ao8Var.b());
        String str3 = t;
        ao8 ao8Var2 = this.d;
        bundle.putBundle(str3, ao8Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(z2f.a(ao8Var, ao8Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
