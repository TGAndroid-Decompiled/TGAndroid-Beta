package defpackage;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class sk9 implements g5b {
    public int A;
    public int B;
    public boolean C;
    public boolean D;
    public final int a;
    public final ArrayList b;
    public String c;
    public final xkc d;
    public final ArrayList e;
    public int f;
    public final ArrayList g;
    public final ArrayList h;
    public final ArrayList i;
    public long j;
    public final HashSet k;
    public final HashSet l;
    public final HashSet m;
    public final HashMap n;
    public final HashMap o;
    public final HashMap p;
    public rk9 q;
    public String r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public sk9(int i, long j, xkc xkcVar) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.e = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.k = new HashSet();
        this.l = new HashSet();
        this.m = new HashSet();
        this.n = new HashMap();
        this.o = new HashMap();
        this.p = new HashMap();
        this.q = rk9.b;
        this.z = false;
        this.A = -1;
        this.a = i;
        arrayList.add(Long.valueOf(j));
        this.d = xkcVar;
        j();
        for (int size = bl9.O.size() - 1; size >= 0; size--) {
            ArrayList arrayList2 = bl9.O;
            if (((WeakReference) arrayList2.get(size)).get() == null) {
                arrayList2.remove(size);
            }
        }
        bl9.O.add(new WeakReference(this));
    }

    @Override
    public final void a() {
        p(false);
    }

    @Override
    public final int b(int i) {
        return -1;
    }

    @Override
    public final int c() {
        return this.f;
    }

    @Override
    public final int e() {
        return this.e.size();
    }

    public final boolean f() {
        if (!this.x && !n() && li7.s1(this.a).n4.s.f && li7.s1(this.a).n4.w0.f) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        return !"hidden".equals(fs.a(li7.s1(this.a).n4.u));
    }

    @Override
    public final Object get(int i) {
        return this.e.get(i);
    }

    public final boolean h() {
        return !"hidden".equals(fs.a(li7.s1(this.a).n4.v));
    }

    public final void i() {
        this.B++;
        if (this.A >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.A, true);
            this.A = -1;
        }
        this.y = false;
    }

    @Override
    public final int indexOf(Object obj) {
        return this.e.indexOf(obj);
    }

    public final void j() {
        boolean z;
        fs fsVar = li7.s1(this.a).n4;
        this.s = "default".equals(fs.a(fsVar.u));
        if ("default".equals(fs.a(fsVar.v)) && h()) {
            z = true;
        } else {
            z = false;
        }
        this.t = z;
        boolean f = f();
        this.u = f;
        if (!this.s && !this.t && !f) {
            this.s = g();
            this.t = h();
        }
    }

    public final boolean k(long j) {
        return this.b.contains(Long.valueOf(j));
    }

    public final void l(ArrayList arrayList, boolean z) {
        int i = 0;
        if (z) {
            HashSet hashSet = this.k;
            if (!hashSet.isEmpty()) {
                ArrayList arrayList2 = this.g;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                    if (!hashSet.contains(Long.valueOf(stargiftattributemodel.document.id))) {
                        TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                        stargiftattributeidmodel.document_id = stargiftattributemodel.document.id;
                        arrayList.add(stargiftattributeidmodel);
                    }
                }
            }
        }
        HashSet hashSet2 = this.l;
        if (!hashSet2.isEmpty()) {
            ArrayList arrayList3 = this.h;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj2;
                if (!hashSet2.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id))) {
                    TL_stars.starGiftAttributeIdBackdrop stargiftattributeidbackdrop = new TL_stars.starGiftAttributeIdBackdrop();
                    stargiftattributeidbackdrop.backdrop_id = stargiftattributebackdrop.backdrop_id;
                    arrayList.add(stargiftattributeidbackdrop);
                }
            }
        }
        HashSet hashSet3 = this.m;
        if (!hashSet3.isEmpty()) {
            ArrayList arrayList4 = this.i;
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj3 = arrayList4.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj3;
                if (!hashSet3.contains(Long.valueOf(stargiftattributepattern.document.id))) {
                    TL_stars.starGiftAttributeIdPattern stargiftattributeidpattern = new TL_stars.starGiftAttributeIdPattern();
                    stargiftattributeidpattern.document_id = stargiftattributepattern.document.id;
                    arrayList.add(stargiftattributeidpattern);
                }
            }
        }
    }

    public final boolean m() {
        if (this.b.size() != 1) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        if (!m() && TextUtils.isEmpty(this.c) && this.q != rk9.c) {
            return false;
        }
        return true;
    }

    public final void o() {
        if (n()) {
            if (!this.s || !g()) {
                if (!this.t || !h()) {
                    this.s = g();
                    this.t = h();
                }
            }
        }
    }

    public final void p(boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk9.p(boolean):void");
    }

    public final void q() {
        boolean z = this.C;
        this.D = z;
        if (!z) {
            i();
            this.r = null;
            this.e.clear();
            p(true);
            xkc xkcVar = this.d;
            if (xkcVar != null) {
                xkcVar.a(Boolean.TRUE);
            }
        }
    }

    public final void r(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        ArrayList arrayList;
        String str;
        int i = 0;
        while (true) {
            arrayList = this.e;
            if (i < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i);
                if (tL_starGiftUnique2 == tL_starGiftUnique || ((str = tL_starGiftUnique2.slug) != null && str.equals(tL_starGiftUnique.slug))) {
                    break;
                }
                i++;
            } else {
                return;
            }
        }
        arrayList.remove(i);
        int i2 = this.f;
        if (i2 > 0) {
            this.f = i2 - 1;
        }
        xkc xkcVar = this.d;
        if (xkcVar != null) {
            xkcVar.a(Boolean.FALSE);
        }
    }

    public final void s(ArrayList arrayList) {
        ArrayList arrayList2 = this.b;
        if (arrayList.equals(arrayList2)) {
            return;
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        this.g.clear();
        this.h.clear();
        this.i.clear();
        this.k.clear();
        this.l.clear();
        this.m.clear();
        this.j = 0L;
        o();
        q();
    }

    public final void t(boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5 = false;
        if (z && g()) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z2 && h()) {
            z5 = true;
        }
        if (z4 || z5 || (z3 && f())) {
            if (!f()) {
                z3 = this.u;
            }
            if (this.s == z4 && this.t == z5 && this.u == z3) {
                return;
            }
            this.s = z4;
            this.t = z5;
            this.u = z3;
            q();
        }
    }

    public final void u(String str) {
        String trim;
        String str2 = null;
        if (str == null) {
            trim = null;
        } else {
            trim = str.trim();
        }
        if (!TextUtils.isEmpty(trim)) {
            str2 = trim;
        }
        if (TextUtils.equals(this.c, str2)) {
            return;
        }
        this.c = str2;
        o();
        q();
    }

    public final void v(rk9 rk9Var) {
        if (this.q != rk9Var) {
            this.q = rk9Var;
            o();
            q();
        }
    }

    public final void w(TL_stars.getResaleStarGifts getresalestargifts) {
        boolean z;
        boolean z2;
        if (!this.x && !this.w) {
            boolean z3 = false;
            if (this.s && g()) {
                z = true;
            } else {
                z = false;
            }
            getresalestargifts.stars_only = z;
            if (this.t && h()) {
                z2 = true;
            } else {
                z2 = false;
            }
            getresalestargifts.ton_only = z2;
            if (this.u && f()) {
                z3 = true;
            }
            getresalestargifts.fragment_only = z3;
        }
    }

    @Override
    public final void d() {
    }
}
