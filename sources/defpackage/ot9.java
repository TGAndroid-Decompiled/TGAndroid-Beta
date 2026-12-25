package defpackage;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_getResaleStarGifts;
public final class ot9 implements rfb {
    public boolean A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public final int a;
    public final ArrayList b;
    public String c;
    public final cxc d;
    public final ArrayList e;
    public int f;
    public int g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public long k;
    public final HashSet l;
    public final HashSet m;
    public final HashSet n;
    public final HashMap o;
    public final HashMap p;
    public final HashMap q;
    public nt9 r;
    public String s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public boolean x;
    public boolean y;
    public boolean z;

    public ot9(int i, long j, cxc cxcVar) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.e = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.l = new HashSet();
        this.m = new HashSet();
        this.n = new HashSet();
        this.o = new HashMap();
        this.p = new HashMap();
        this.q = new HashMap();
        this.r = nt9.b;
        this.A = false;
        this.B = -1;
        this.a = i;
        arrayList.add(Long.valueOf(j));
        this.d = cxcVar;
        j();
        for (int size = zt9.V.size() - 1; size >= 0; size--) {
            ArrayList arrayList2 = zt9.V;
            if (((WeakReference) arrayList2.get(size)).get() == null) {
                arrayList2.remove(size);
            }
        }
        zt9.V.add(new WeakReference(this));
    }

    @Override
    public final void a() {
        q(false);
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
        if (!this.y && !n() && cq7.w1(this.a).r4.s.f && cq7.w1(this.a).r4.B0.f) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        return !"hidden".equals(ht.c(cq7.w1(this.a).r4.u));
    }

    @Override
    public final Object get(int i) {
        return this.e.get(i);
    }

    public final boolean h() {
        return !"hidden".equals(ht.c(cq7.w1(this.a).r4.v));
    }

    public final void i() {
        this.C++;
        if (this.B >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.B, true);
            this.B = -1;
        }
        this.z = false;
    }

    @Override
    public final int indexOf(Object obj) {
        return this.e.indexOf(obj);
    }

    public final void j() {
        boolean z;
        ht htVar = cq7.w1(this.a).r4;
        this.t = "default".equals(ht.c(htVar.u));
        if ("default".equals(ht.c(htVar.v)) && h()) {
            z = true;
        } else {
            z = false;
        }
        this.u = z;
        boolean f = f();
        this.v = f;
        if (!this.t && !this.u && !f) {
            this.t = g();
            this.u = h();
        }
    }

    public final boolean k(long j) {
        return this.b.contains(Long.valueOf(j));
    }

    public final void l(ArrayList arrayList, boolean z) {
        int i = 0;
        if (z) {
            HashSet hashSet = this.l;
            if (!hashSet.isEmpty()) {
                ArrayList arrayList2 = this.h;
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
        HashSet hashSet2 = this.m;
        if (!hashSet2.isEmpty()) {
            ArrayList arrayList3 = this.i;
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
        HashSet hashSet3 = this.n;
        if (!hashSet3.isEmpty()) {
            ArrayList arrayList4 = this.j;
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
        if (!m() && TextUtils.isEmpty(this.c) && this.r != nt9.c) {
            return false;
        }
        return true;
    }

    public final boolean o() {
        if (this.t) {
            if (!this.u || !h()) {
                if (!this.v || !f()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void p() {
        if (n()) {
            if (!this.t || !g()) {
                if (!this.u || !h()) {
                    this.t = g();
                    this.u = h();
                }
            }
        }
    }

    public final void q(boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ot9.q(boolean):void");
    }

    public final void r() {
        boolean z = this.D;
        this.E = z;
        if (!z) {
            i();
            this.s = null;
            this.e.clear();
            q(true);
            cxc cxcVar = this.d;
            if (cxcVar != null) {
                cxcVar.a(Boolean.TRUE);
            }
        }
    }

    public final void s(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        ArrayList arrayList;
        String str;
        if (tL_starGiftUnique != null) {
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
            cxc cxcVar = this.d;
            if (cxcVar != null) {
                cxcVar.a(Boolean.FALSE);
            }
        }
    }

    public final void t(ArrayList arrayList) {
        ArrayList arrayList2 = this.b;
        if (arrayList.equals(arrayList2)) {
            return;
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        this.h.clear();
        this.i.clear();
        this.j.clear();
        this.l.clear();
        this.m.clear();
        this.n.clear();
        this.k = 0L;
        p();
        r();
    }

    public final void u(boolean z, boolean z2, boolean z3) {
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
                z3 = this.v;
            }
            if (this.t == z4 && this.u == z5 && this.v == z3) {
                return;
            }
            this.t = z4;
            this.u = z5;
            this.v = z3;
            r();
        }
    }

    public final void v(String str) {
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
        p();
        r();
    }

    public final void w(nt9 nt9Var) {
        if (this.r != nt9Var) {
            this.r = nt9Var;
            p();
            r();
        }
    }

    public final void x(TLMethod_payments_getResaleStarGifts tLMethod_payments_getResaleStarGifts) {
        boolean z;
        boolean z2;
        if (!this.y && !this.x) {
            boolean z3 = false;
            if (this.t && g()) {
                z = true;
            } else {
                z = false;
            }
            tLMethod_payments_getResaleStarGifts.stars_only = z;
            if (this.u && h()) {
                z2 = true;
            } else {
                z2 = false;
            }
            tLMethod_payments_getResaleStarGifts.ton_only = z2;
            if (this.v && f()) {
                z3 = true;
            }
            tLMethod_payments_getResaleStarGifts.fragment_only = z3;
        }
    }

    @Override
    public final void d() {
    }
}
