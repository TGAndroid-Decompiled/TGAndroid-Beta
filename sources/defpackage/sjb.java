package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class sjb extends FrameLayout implements View.OnClickListener, ax7 {
    public final kd5 H;
    public final m98 I;
    public boolean J;
    public ze K;
    public long L;
    public String M;
    public final ArrayList N;
    public final ArrayList O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public float S;
    public ValueAnimator T;
    public boolean U;
    public int V;
    public boolean W;
    public int a;
    public int a0;
    public final sp6 b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public final HashMap d;
    public final xjb d0;
    public final FrameLayout e;
    public final ch9 f;
    public final xb6 h;
    public final ojb n;
    public final qjb r;
    public final View s;
    public final w61 w;
    public final w61 x;
    public final mjb y;

    public sjb(xjb xjbVar, Context context) {
        super(context);
        this.d0 = xjbVar;
        this.b = new sp6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.V = -1;
        int i = xjb.W1;
        kd5 kd5Var = new kd5(context, xjbVar.K0);
        this.H = kd5Var;
        mjb mjbVar = new mjb(this, context, xjbVar.K0, new jjb(this, (byte) 4));
        this.y = mjbVar;
        int i2 = yle.b5;
        ane.h(i2, xjbVar.K0, mjbVar);
        mjbVar.setOnSearchTextChange(new kjb(this, (byte) 3));
        m98 m98Var = new m98(context, xjbVar.K0);
        this.I = m98Var;
        m98Var.h = new jjb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, nm.M(56.0f) + nm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, euh.e(-1, -1, 119));
        ch9 ch9Var = new ch9(context, xjbVar.K0);
        this.f = ch9Var;
        ch9Var.setClipToPadding(false);
        ch9Var.setTranslateSelector(true);
        ojb ojbVar = new ojb(this, context, xjbVar.K0, mjbVar, new hg8(xjbVar, (byte) 2));
        this.n = ojbVar;
        ch9Var.setAdapter(ojbVar);
        ojbVar.h = ch9Var;
        xb6 xb6Var = new xb6();
        this.h = xb6Var;
        ch9Var.setLayoutManager(xb6Var);
        ch9Var.setOnScrollListener(new y62(this, (byte) 2));
        ch9Var.setOnItemClickListener(new hv9(this, context, (byte) 12));
        frameLayout.addView(ch9Var, euh.c(-1.0f, -1));
        njb njbVar = new njb(this);
        njbVar.n(350L);
        njbVar.o(i63.h);
        njbVar.C = false;
        njbVar.m = false;
        ch9Var.setItemAnimator(njbVar);
        frameLayout.addView(mjbVar, euh.e(-1, -2, 55));
        frameLayout.addView(kd5Var, euh.e(-1, 32, 55));
        addView(m98Var, euh.e(-1, -2, 55));
        qjb qjbVar = new qjb(this, context);
        this.r = qjbVar;
        qjbVar.setClickable(true);
        qjbVar.setOrientation(1);
        qjbVar.setPadding(nm.M(10.0f) + xjbVar.v0, nm.M(10.0f), nm.M(10.0f) + xjbVar.v0, nm.M(10.0f));
        ane.h(i2, xjbVar.K0, qjbVar);
        w61 w61Var = new w61(xjbVar.K0, context, true);
        this.w = w61Var;
        w61Var.setOnClickListener(new ljb(this, (byte) 1));
        w61Var.f();
        qjbVar.addView(w61Var, euh.r(-1, 48, 87));
        w61 w61Var2 = new w61(xjbVar.K0, context, false);
        this.x = w61Var2;
        w61Var2.setOnClickListener(new ljb(this, (byte) 2));
        w61Var2.f();
        qjbVar.addView(w61Var2, euh.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        ane.h(i2, xjbVar.K0, view);
        addView(view, euh.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(qjbVar, euh.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof k2d) {
                k2d k2dVar = (k2d) tLObject;
                String lowerCase = nm.N3(faf.r(k2dVar)).toLowerCase();
                if (!lowerCase.startsWith(str) && !y69.s(" ", str, lowerCase)) {
                    String lowerCase2 = nm.N3(faf.p(k2dVar)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !y69.s(" ", str, lowerCase2)) {
                        ArrayList<a4d> arrayList = k2dVar.usernames;
                        if (arrayList != null) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                a4d a4dVar = arrayList.get(i);
                                if (a4dVar.active && nm.N3(a4dVar.username).toLowerCase().startsWith(str)) {
                                    return true;
                                }
                            }
                        }
                    } else {
                        return true;
                    }
                } else {
                    return true;
                }
            } else if (tLObject instanceof bxb) {
                bxb bxbVar = (bxb) tLObject;
                String lowerCase3 = nm.N3(bxbVar.title).toLowerCase();
                if (!lowerCase3.startsWith(str) && !y69.s(" ", str, lowerCase3)) {
                    String lowerCase4 = nm.N3(qe2.K(bxbVar, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !y69.s(" ", str, lowerCase4)) {
                        ArrayList<a4d> arrayList2 = bxbVar.usernames;
                        if (arrayList2 != null) {
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                a4d a4dVar2 = arrayList2.get(i2);
                                if (a4dVar2.active && nm.N3(a4dVar2.username).toLowerCase().startsWith(str)) {
                                    return true;
                                }
                            }
                        }
                    } else {
                        return true;
                    }
                } else {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final void a(boolean z) {
        if (this.a == 6) {
            ArrayList arrayList = this.c;
            arrayList.clear();
            int i = xjb.W1;
            arrayList.addAll(mk7.w1(this.d0.a).S1().L);
            int i2 = 0;
            while (true) {
                sp6 sp6Var = this.b;
                if (i2 >= sp6Var.m()) {
                    break;
                }
                long j = sp6Var.j(i2);
                if (((Boolean) sp6Var.n(i2)).booleanValue()) {
                    if (!arrayList.contains(Long.valueOf(j))) {
                        arrayList.add(Long.valueOf(j));
                    }
                } else {
                    arrayList.remove(Long.valueOf(j));
                }
                i2++;
            }
            if (z) {
                h(true);
                f(true);
                g(true);
            }
        }
    }

    public final void b(int i) {
        int i2;
        this.a = i;
        this.b.b();
        ArrayList arrayList = this.c;
        arrayList.clear();
        HashMap hashMap = this.d;
        hashMap.clear();
        xjb xjbVar = this.d0;
        if (i == 4) {
            arrayList.addAll(xjbVar.m1);
            hashMap.putAll(xjbVar.n1);
        } else if (i == 5) {
            arrayList.addAll(xjbVar.C1);
        } else if (i == 1) {
            int i3 = xjb.W1;
            ArrayList D0 = xjbVar.D0();
            for (int i4 = 0; i4 < D0.size(); i4 = zkg.f(i4, 1, ((k2d) D0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(xjbVar.p1);
        } else if (i == 3) {
            arrayList.addAll(xjbVar.q1);
            hashMap.putAll(xjbVar.r1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        mjb mjbVar = this.y;
        mjbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        mjbVar.setVisibility(i2);
        mjbVar.P = true;
        this.M = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        ch9 ch9Var = this.f;
        if (i5 != 0) {
            ch9Var.B0(0);
        }
        ch9Var.requestLayout();
        this.V = -1;
    }

    public final float c() {
        int i = 0;
        float f = -h50.d(150.0f, Math.min(nm.M(150.0f), this.y.O), 0);
        while (true) {
            ch9 ch9Var = this.f;
            if (i < ch9Var.getChildCount()) {
                View childAt = ch9Var.getChildAt(i);
                if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                    return Math.max(f, childAt.getY());
                }
                i++;
            } else {
                return f;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dxb dxbVar;
        ze zeVar;
        if (i == ex7.V && (dxbVar = (dxb) objArr[0]) != null && (zeVar = this.K) != null && this.L == dxbVar.id) {
            zeVar.b(350L);
            this.K = null;
            this.L = -1L;
            e(dxbVar.id, dxbVar.participants);
        }
    }

    public final void e(long j, tyb tybVar) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = this.a;
        int i2 = 0;
        if (i != 1 && i != 2) {
            z = false;
        } else {
            z = true;
        }
        xjb xjbVar = this.d0;
        if (tybVar != null && tybVar.participants != null) {
            for (int i3 = 0; i3 < tybVar.participants.size(); i3++) {
                long j2 = tybVar.participants.get(i3).user_id;
                int i4 = xjb.W1;
                k2d b2 = mk7.w1(xjbVar.a).b2(Long.valueOf(j2));
                if (b2 != null && !faf.D(b2) && !b2.bot && b2.id != 777000 && j2 != 0) {
                    if (z && !b2.contact) {
                        arrayList2.add(Long.valueOf(j2));
                    } else {
                        arrayList.add(Long.valueOf(j2));
                    }
                    this.c.remove(Long.valueOf(j2));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            if (arrayList.isEmpty()) {
                Context context = getContext();
                int i5 = xjb.W1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xjbVar.K0, context);
                alertDialog$Builder.a.X = fj6.M0(2131743954, null);
                nu8.z(null, 2131752532, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = xjb.W1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, xjbVar.K0, context2);
            alertDialog$Builder2.a.X = fj6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(fj6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new hu0(this, j, arrayList, (byte) 10));
            nu8.z(null, 2131752532, alertDialog$Builder2, null);
            return;
        }
        this.d.put(Long.valueOf(j), arrayList);
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            this.b.k(((Long) obj).longValue(), Boolean.TRUE);
        }
        j(true);
        f(true);
        g(true);
        this.y.P = true;
    }

    public final void f(boolean z) {
        boolean z2;
        int i;
        int i2 = this.a;
        xjb xjbVar = this.d0;
        w61 w61Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        w61 w61Var2 = this.w;
        if (i2 == 0) {
            w61Var2.setShowZero(false);
            w61Var2.setEnabled(true);
            w61Var2.c(0, z);
            if (xjbVar.E1) {
                w61Var2.i(fj6.M0(2131743970, null), z, true);
            } else if (xjbVar.S1) {
                w61Var2.i(fj6.M0(2131743970, null), z, true);
            } else {
                int i4 = xjbVar.B1;
                if (i4 == 1) {
                    if (xjbVar.D1) {
                        i = 2131744035;
                    } else {
                        i = 2131743974;
                    }
                    w61Var2.i(fj6.M0(i, null), z, true);
                } else {
                    w61Var2.i(fj6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            w61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            w61Var2.setShowZero(false);
            w61Var2.setEnabled(true);
            w61Var2.i(fj6.M0(2131743969, null), z, true);
            w61Var2.c(arrayList.size(), z);
            w61Var.setVisibility(8);
            return;
        }
        qjb qjbVar = this.r;
        if (i2 == 3) {
            int size = xjb.I0(arrayList, this.d).size();
            xjbVar.s1 = size;
            w61Var2.i(fj6.M0(2131743970, null), z, true);
            w61Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            qjbVar.a(z2, z);
            w61Var2.c(size, z);
            if (size > 0) {
                z3 = true;
            }
            w61Var2.setEnabled(z3);
            w61Var.setVisibility(8);
        } else if (i2 == 2) {
            w61Var2.setShowZero(false);
            w61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                w61Var2.i(fj6.M0(2131743970, null), z, true);
                w61Var2.c(0, z);
            } else {
                w61Var2.i(fj6.M0(2131743975, null), z, true);
                w61Var2.c(arrayList.size(), z);
            }
            w61Var.setVisibility(8);
        } else if (i2 == 5) {
            w61Var2.setShowZero(true);
            w61Var2.setEnabled(!arrayList.isEmpty());
            w61Var2.c(arrayList.size(), z);
            w61Var.setVisibility(8);
        } else if (i2 == 6) {
            w61Var2.setShowZero(false);
            w61Var2.setEnabled(true);
            w61Var2.i(fj6.M0(2131743969, null), z, true);
            int i5 = xjb.W1;
            xfb S1 = mk7.w1(xjbVar.a).S1();
            if (!S1.O) {
                while (true) {
                    sp6 sp6Var = this.b;
                    if (i3 >= sp6Var.m()) {
                        break;
                    }
                    long j = sp6Var.j(i3);
                    ((Boolean) sp6Var.n(i3)).getClass();
                    S1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                w61Var2.c(arrayList.size(), z);
            }
            w61Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = xjb.I0(xjbVar.m1, xjbVar.n1).size();
            xjbVar.o1 = size2;
            w61Var2.i(fj6.M0(2131743970, null), z, true);
            w61Var2.setShowZero(false);
            qjbVar.a(false, z);
            w61Var2.c(size2, z);
            w61Var2.setEnabled(true);
            w61Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int U;
        boolean z2;
        xjb xjbVar = this.d0;
        ArrayList arrayList2 = xjbVar.C1;
        HashMap hashMap = xjbVar.r1;
        ArrayList arrayList3 = xjbVar.q1;
        ArrayList arrayList4 = xjbVar.p1;
        HashMap hashMap2 = xjbVar.n1;
        ArrayList arrayList5 = xjbVar.m1;
        int i = this.a;
        HashMap hashMap3 = this.d;
        ArrayList arrayList6 = this.c;
        if (i == 4) {
            arrayList5.clear();
            hashMap2.clear();
            arrayList5.addAll(arrayList6);
            hashMap2.putAll(hashMap3);
        } else if (i == 2) {
            arrayList4.clear();
            arrayList4.addAll(arrayList6);
        } else if (i == 3) {
            arrayList3.clear();
            hashMap.clear();
            arrayList3.addAll(arrayList6);
            hashMap.putAll(hashMap3);
        } else if (i == 0) {
            arrayList2.clear();
            arrayList2.addAll(arrayList6);
        }
        if (this.a == 3 && (xjbVar.G1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.V;
                if (i2 != -1) {
                    xjbVar.G1 = i2;
                }
            } else {
                this.V = xjbVar.G1;
                xjbVar.G1 = 3;
            }
        }
        HashSet I0 = xjb.I0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.P;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            ijb ijbVar = (ijb) arrayList.get(i3);
            if (ijbVar != null) {
                byte b = ijbVar.i;
                if (b > 0) {
                    if (xjbVar.G1 != b) {
                        z3 = false;
                    }
                    ijbVar.k = z3;
                    ijbVar.l = false;
                } else {
                    k2d k2dVar = ijbVar.g;
                    if (k2dVar != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(k2dVar.id));
                        ijbVar.k = contains;
                        if (contains || !I0.contains(Long.valueOf(ijbVar.g.id))) {
                            z3 = false;
                        }
                        ijbVar.l = z3;
                    } else {
                        bxb bxbVar = ijbVar.h;
                        if (bxbVar != null) {
                            ijbVar.k = hashMap3.containsKey(Long.valueOf(bxbVar.id));
                            ijbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            ch9 ch9Var = this.f;
            if (i4 < ch9Var.getChildCount()) {
                View childAt = ch9Var.getChildAt(i4);
                if ((childAt instanceof wjb) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                    ijb ijbVar2 = (ijb) arrayList.get(U);
                    wjb wjbVar = (wjb) childAt;
                    if (!ijbVar2.k && !ijbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    wjbVar.c(z2, z);
                    bxb bxbVar2 = ijbVar2.h;
                    float f = 1.0f;
                    if (bxbVar2 != null) {
                        if (xjbVar.F0(bxbVar2) > 200) {
                            f = 0.3f;
                        }
                        wjbVar.b(z, f);
                    } else {
                        if (ijbVar2.l && !ijbVar2.k) {
                            f = 0.5f;
                        }
                        wjbVar.b(z, f);
                    }
                }
                i4++;
            } else {
                i(z);
                return;
            }
        }
    }

    public final void h(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sjb.h(boolean):void");
    }

    public final void i(boolean z) {
        kd5 kd5Var = this.H;
        if (kd5Var == null) {
            return;
        }
        if (xjb.I0(this.c, this.d).size() > 0) {
            kd5Var.a(fj6.M0(2131743045, null), new ljb(this, (byte) 0));
        } else if (z) {
            kd5Var.setRightText(null);
        } else {
            ck ckVar = kd5Var.b;
            ckVar.c(null, false, true);
            ckVar.setOnClickListener(null);
            ckVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        mjb mjbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object O0;
        HashSet I0 = xjb.I0(this.c, this.d);
        int i = this.a;
        xjb xjbVar = this.d0;
        if (i == 3) {
            xjbVar.s1 = I0.size();
        } else if (i == 4) {
            xjbVar.o1 = I0.size();
        }
        mk7 w1 = mk7.w1(xjbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            mjbVar = this.y;
            ArrayList arrayList4 = mjbVar.e;
            arrayList = mjbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            rj5 rj5Var = (rj5) arrayList.get(i2);
            if (!I0.contains(Long.valueOf(rj5Var.getUid()))) {
                arrayList2.add(rj5Var);
            }
            i2++;
        }
        Iterator it = I0.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            int i3 = 0;
            while (true) {
                if (i3 < arrayList.size()) {
                    if (((rj5) arrayList.get(i3)).getUid() != longValue) {
                        i3++;
                    }
                } else {
                    if (longValue >= 0) {
                        O0 = w1.b2(l);
                    } else {
                        O0 = w1.O0(l);
                    }
                    Object obj = O0;
                    if (obj != null) {
                        rj5 rj5Var2 = new rj5(getContext(), obj, null, true, xjbVar.K0);
                        rj5Var2.setOnClickListener(this);
                        arrayList3.add(rj5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        xca xcaVar = mjbVar.d;
        ArrayList arrayList5 = xcaVar.e;
        ArrayList arrayList6 = xcaVar.d;
        ArrayList arrayList7 = xcaVar.f;
        ujb ujbVar = (ujb) xcaVar.n;
        ujbVar.L = true;
        ArrayList arrayList8 = ujbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = xcaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((rj5) arrayList2.get(i4)).setOnClickListener(null);
        }
        xcaVar.c();
        if (z) {
            xcaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            xcaVar.b = animatorSet;
            animatorSet.addListener(new tjb(xcaVar, arrayList2, (byte) 0));
            arrayList7.clear();
            arrayList6.clear();
            arrayList5.clear();
            int i5 = 0;
            while (true) {
                int size = arrayList2.size();
                property = View.ALPHA;
                property2 = View.SCALE_Y;
                property3 = View.SCALE_X;
                if (i5 >= size) {
                    break;
                }
                rj5 rj5Var3 = (rj5) arrayList2.get(i5);
                arrayList5.add(rj5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(rj5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(rj5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(rj5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                rj5 rj5Var4 = (rj5) arrayList3.get(i6);
                arrayList6.add(rj5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(rj5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(rj5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(rj5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                xcaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            xcaVar.b = null;
            xcaVar.c = false;
            ujbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            xcaVar.addView((View) arrayList3.get(i8));
        }
        xcaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.Q;
        boolean z2 = false;
        float f = 1.0f;
        mjb mjbVar = this.y;
        if (!z && !this.b0 && getTranslationX() == 0.0f) {
            if (!this.R || Math.abs(this.S - c) > 1.0f) {
                this.R = true;
                ValueAnimator valueAnimator = this.T;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.T = null;
                }
                float translationY = mjbVar.getTranslationY();
                this.S = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.T = ofFloat;
                ofFloat.addUpdateListener(new jib(this, (byte) 2));
                this.T.addListener(new eza(this, (byte) 10));
                this.T.setInterpolator(new LinearInterpolator());
                this.T.setDuration(180L);
                this.T.start();
            }
        } else {
            this.R = false;
            ValueAnimator valueAnimator2 = this.T;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.T = null;
            }
            mjbVar.setTranslationY(c);
        }
        boolean z3 = this.J;
        m98 m98Var = this.I;
        if (!z3) {
            m98Var.setVisibility(8);
            return;
        }
        m98Var.setVisibility(0);
        float f2 = -m98Var.getHeight();
        int i = 0;
        while (true) {
            ch9 ch9Var = this.f;
            if (i < ch9Var.getChildCount()) {
                View childAt = ch9Var.getChildAt(i);
                if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                    f2 = this.e.getPaddingTop() + childAt.getY();
                    break;
                }
                i++;
            } else {
                z2 = true;
                break;
            }
        }
        if (this.U != z2) {
            this.U = z2;
            ff0 ff0Var = (ff0) m98Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            ff0Var.c(true, f);
        }
        m98Var.setTranslationY(Math.max(nm.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = xjb.W1;
        ex7.f(this.d0.a).b(this, ex7.V);
    }

    @Override
    public final void onClick(View view) {
        mjb mjbVar = this.y;
        if (!mjbVar.e.contains(view)) {
            return;
        }
        rj5 rj5Var = (rj5) view;
        if (rj5Var.H) {
            mjbVar.f = null;
            xca xcaVar = mjbVar.d;
            ujb ujbVar = (ujb) xcaVar.n;
            ujbVar.L = true;
            ujbVar.e.remove(rj5Var);
            rj5Var.setOnClickListener(null);
            xcaVar.c();
            xcaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            xcaVar.b = animatorSet;
            animatorSet.addListener(new wa8((Object) xcaVar, (Object) rj5Var, (byte) 21));
            ArrayList arrayList = xcaVar.h;
            arrayList.clear();
            arrayList.add(rj5Var);
            ArrayList arrayList2 = xcaVar.d;
            arrayList2.clear();
            xcaVar.e.clear();
            arrayList2.add(rj5Var);
            ArrayList arrayList3 = xcaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(rj5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(rj5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(rj5Var, View.ALPHA, 1.0f, 0.0f));
            xcaVar.requestLayout();
            long uid = rj5Var.getUid();
            Iterator it = this.d.entrySet().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                ArrayList arrayList4 = this.c;
                if (hasNext) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((ArrayList) entry.getValue()).contains(Long.valueOf(uid))) {
                        it.remove();
                        arrayList4.addAll((Collection) entry.getValue());
                        arrayList4.remove(Long.valueOf(uid));
                    }
                } else {
                    arrayList4.remove(Long.valueOf(uid));
                    g(true);
                    f(true);
                    return;
                }
            }
        } else {
            rj5 rj5Var2 = mjbVar.f;
            if (rj5Var2 != null) {
                rj5Var2.a();
                mjbVar.f = null;
            }
            mjbVar.f = rj5Var;
            rj5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = xjb.W1;
        ex7.f(this.d0.a).n(this, ex7.V);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        float f;
        float f2;
        int i3 = xjb.W1;
        xjb xjbVar = this.d0;
        int i4 = xjbVar.e;
        if (i4 > 0) {
            this.a0 = i4;
        }
        super.onMeasure(i, i2);
        int i5 = nm.m;
        if (this.a == 0) {
            M = 0;
        } else {
            M = nm.M(56.0f);
        }
        this.e.setPadding(0, i5 + M, 0, 0);
        boolean z = this.c0;
        boolean z2 = xjbVar.d;
        qjb qjbVar = this.r;
        ch9 ch9Var = this.f;
        if (z != z2) {
            float c = c();
            if (xjbVar.d && c + Math.min(nm.M(150.0f), this.y.O) > ch9Var.getPaddingTop()) {
                zb6 zb6Var = new zb6(getContext(), 2, 0.7f);
                zb6Var.a = 1;
                zb6Var.p = -nm.M(56.0f);
                this.h.v0(zb6Var);
            }
            int i6 = this.a;
            boolean z3 = xjbVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.a0;
                } else {
                    f2 = 0.0f;
                }
                qjbVar.setTranslationY(f2);
                if (xjbVar.d) {
                    f3 = this.a0;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.a0;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = qjbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    qjbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                qjbVar.d = ofFloat;
                ofFloat.addUpdateListener(new pjb(qjbVar, (byte) 1));
                qjbVar.d.addListener(new eza(qjbVar, (byte) 11));
                qjbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = qjbVar.d;
                i63 i63Var = ib.w;
                valueAnimator2.setInterpolator(i63Var);
                qjbVar.d.start();
                boolean z4 = xjbVar.d;
                int i8 = this.a0;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.b0 = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(i63Var).withEndAction(new jjb(this, (byte) 0)).start();
            }
            this.c0 = xjbVar.d;
        }
        ch9Var.setPadding(0, 0, 0, qjbVar.getMeasuredHeight());
    }
}
