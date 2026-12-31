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
public final class ncb extends FrameLayout implements View.OnClickListener, ss7 {
    public final qa5 H;
    public final b58 I;
    public boolean J;
    public bf K;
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
    public final bm6 b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public final HashMap d;
    public final tcb d0;
    public final FrameLayout e;
    public final rb9 f;
    public final l86 h;
    public final jcb n;
    public final lcb r;
    public final View s;
    public final k61 w;
    public final k61 x;
    public final hcb y;

    public ncb(tcb tcbVar, Context context) {
        super(context);
        this.d0 = tcbVar;
        this.b = new bm6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.V = -1;
        int i = tcb.W1;
        qa5 qa5Var = new qa5(context, tcbVar.K0);
        this.H = qa5Var;
        hcb hcbVar = new hcb(this, context, tcbVar.K0, new ecb(this, (byte) 4));
        this.y = hcbVar;
        int i2 = ave.b5;
        bwe.h(i2, tcbVar.K0, hcbVar);
        hcbVar.setOnSearchTextChange(new fcb(this, (byte) 3));
        b58 b58Var = new b58(context, tcbVar.K0);
        this.I = b58Var;
        b58Var.h = new ecb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, pm.M(56.0f) + pm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, g2i.e(-1, -1, 119));
        rb9 rb9Var = new rb9(context, tcbVar.K0);
        this.f = rb9Var;
        rb9Var.setClipToPadding(false);
        rb9Var.setTranslateSelector(true);
        jcb jcbVar = new jcb(this, context, tcbVar.K0, hcbVar, new lb8(tcbVar, (byte) 2));
        this.n = jcbVar;
        rb9Var.setAdapter(jcbVar);
        jcbVar.h = rb9Var;
        l86 l86Var = new l86();
        this.h = l86Var;
        rb9Var.setLayoutManager(l86Var);
        rb9Var.setOnScrollListener(new da1(this, (byte) 4));
        rb9Var.setOnItemClickListener(new zs9(this, context, (byte) 11));
        frameLayout.addView(rb9Var, g2i.c(-1.0f, -1));
        icb icbVar = new icb(this);
        icbVar.n(350L);
        icbVar.o(t43.h);
        icbVar.C = false;
        icbVar.m = false;
        rb9Var.setItemAnimator(icbVar);
        frameLayout.addView(hcbVar, g2i.e(-1, -2, 55));
        frameLayout.addView(qa5Var, g2i.e(-1, 32, 55));
        addView(b58Var, g2i.e(-1, -2, 55));
        lcb lcbVar = new lcb(this, context);
        this.r = lcbVar;
        lcbVar.setClickable(true);
        lcbVar.setOrientation(1);
        lcbVar.setPadding(pm.M(10.0f) + tcbVar.v0, pm.M(10.0f), pm.M(10.0f) + tcbVar.v0, pm.M(10.0f));
        bwe.h(i2, tcbVar.K0, lcbVar);
        k61 k61Var = new k61(tcbVar.K0, context, true);
        this.w = k61Var;
        k61Var.setOnClickListener(new gcb(this, (byte) 1));
        k61Var.f();
        lcbVar.addView(k61Var, g2i.r(-1, 48, 87));
        k61 k61Var2 = new k61(tcbVar.K0, context, false);
        this.x = k61Var2;
        k61Var2.setOnClickListener(new gcb(this, (byte) 2));
        k61Var2.f();
        lcbVar.addView(k61Var2, g2i.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        bwe.h(i2, tcbVar.K0, view);
        addView(view, g2i.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(lcbVar, g2i.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof s8d) {
                s8d s8dVar = (s8d) tLObject;
                String lowerCase = pm.N3(iif.r(s8dVar)).toLowerCase();
                if (!lowerCase.startsWith(str) && !dd8.t(" ", str, lowerCase)) {
                    String lowerCase2 = pm.N3(iif.p(s8dVar)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !dd8.t(" ", str, lowerCase2)) {
                        ArrayList<sad> arrayList = s8dVar.usernames;
                        if (arrayList != null) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                sad sadVar = arrayList.get(i);
                                if (sadVar.active && pm.N3(sadVar.username).toLowerCase().startsWith(str)) {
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
            } else if (tLObject instanceof iqb) {
                iqb iqbVar = (iqb) tLObject;
                String lowerCase3 = pm.N3(iqbVar.title).toLowerCase();
                if (!lowerCase3.startsWith(str) && !dd8.t(" ", str, lowerCase3)) {
                    String lowerCase4 = pm.N3(gd2.K(false, iqbVar)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !dd8.t(" ", str, lowerCase4)) {
                        ArrayList<sad> arrayList2 = iqbVar.usernames;
                        if (arrayList2 != null) {
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                sad sadVar2 = arrayList2.get(i2);
                                if (sadVar2.active && pm.N3(sadVar2.username).toLowerCase().startsWith(str)) {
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
            int i = tcb.W1;
            arrayList.addAll(gg7.w1(this.d0.a).S1().L);
            int i2 = 0;
            while (true) {
                bm6 bm6Var = this.b;
                if (i2 >= bm6Var.m()) {
                    break;
                }
                long j = bm6Var.j(i2);
                if (((Boolean) bm6Var.n(i2)).booleanValue()) {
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
        tcb tcbVar = this.d0;
        if (i == 4) {
            arrayList.addAll(tcbVar.m1);
            hashMap.putAll(tcbVar.n1);
        } else if (i == 5) {
            arrayList.addAll(tcbVar.C1);
        } else if (i == 1) {
            int i3 = tcb.W1;
            ArrayList C0 = tcbVar.C0();
            for (int i4 = 0; i4 < C0.size(); i4 = emg.f(i4, 1, ((s8d) C0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(tcbVar.p1);
        } else if (i == 3) {
            arrayList.addAll(tcbVar.q1);
            hashMap.putAll(tcbVar.r1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        hcb hcbVar = this.y;
        hcbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        hcbVar.setVisibility(i2);
        hcbVar.P = true;
        this.M = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        rb9 rb9Var = this.f;
        if (i5 != 0) {
            rb9Var.B0(0);
        }
        rb9Var.requestLayout();
        this.V = -1;
    }

    public final float c() {
        int i = 0;
        float f = -c50.d(150.0f, Math.min(pm.M(150.0f), this.y.O), 0);
        while (true) {
            rb9 rb9Var = this.f;
            if (i < rb9Var.getChildCount()) {
                View childAt = rb9Var.getChildAt(i);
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
        lqb lqbVar;
        bf bfVar;
        if (i == ws7.V && (lqbVar = (lqb) objArr[0]) != null && (bfVar = this.K) != null && this.L == lqbVar.id) {
            bfVar.b(350L);
            this.K = null;
            this.L = -1L;
            e(lqbVar.id, lqbVar.participants);
        }
    }

    public final void e(long j, rsb rsbVar) {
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
        tcb tcbVar = this.d0;
        if (rsbVar != null && rsbVar.participants != null) {
            for (int i3 = 0; i3 < rsbVar.participants.size(); i3++) {
                long j2 = rsbVar.participants.get(i3).user_id;
                int i4 = tcb.W1;
                s8d b2 = gg7.w1(tcbVar.a).b2(Long.valueOf(j2));
                if (b2 != null && !iif.D(b2) && !b2.bot && b2.id != 777000 && j2 != 0) {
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
                int i5 = tcb.W1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tcbVar.K0, context);
                alertDialog$Builder.a.X = rf6.M0(2131743952, null);
                qp8.z(null, 2131752532, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = tcb.W1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, tcbVar.K0, context2);
            alertDialog$Builder2.a.X = rf6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(rf6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new wt0(this, j, arrayList, (byte) 10));
            qp8.z(null, 2131752532, alertDialog$Builder2, null);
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
        tcb tcbVar = this.d0;
        k61 k61Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        k61 k61Var2 = this.w;
        if (i2 == 0) {
            k61Var2.setShowZero(false);
            k61Var2.setEnabled(true);
            k61Var2.c(0, z);
            if (tcbVar.E1) {
                k61Var2.i(rf6.M0(2131743968, null), z, true);
            } else if (tcbVar.S1) {
                k61Var2.i(rf6.M0(2131743968, null), z, true);
            } else {
                int i4 = tcbVar.B1;
                if (i4 == 1) {
                    if (tcbVar.D1) {
                        i = 2131744033;
                    } else {
                        i = 2131743972;
                    }
                    k61Var2.i(rf6.M0(i, null), z, true);
                } else {
                    k61Var2.i(rf6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            k61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            k61Var2.setShowZero(false);
            k61Var2.setEnabled(true);
            k61Var2.i(rf6.M0(2131743967, null), z, true);
            k61Var2.c(arrayList.size(), z);
            k61Var.setVisibility(8);
            return;
        }
        lcb lcbVar = this.r;
        if (i2 == 3) {
            int size = tcb.I0(arrayList, this.d).size();
            tcbVar.s1 = size;
            k61Var2.i(rf6.M0(2131743968, null), z, true);
            k61Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            lcbVar.a(z2, z);
            k61Var2.c(size, z);
            if (size > 0) {
                z3 = true;
            }
            k61Var2.setEnabled(z3);
            k61Var.setVisibility(8);
        } else if (i2 == 2) {
            k61Var2.setShowZero(false);
            k61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                k61Var2.i(rf6.M0(2131743968, null), z, true);
                k61Var2.c(0, z);
            } else {
                k61Var2.i(rf6.M0(2131743973, null), z, true);
                k61Var2.c(arrayList.size(), z);
            }
            k61Var.setVisibility(8);
        } else if (i2 == 5) {
            k61Var2.setShowZero(true);
            k61Var2.setEnabled(!arrayList.isEmpty());
            k61Var2.c(arrayList.size(), z);
            k61Var.setVisibility(8);
        } else if (i2 == 6) {
            k61Var2.setShowZero(false);
            k61Var2.setEnabled(true);
            k61Var2.i(rf6.M0(2131743967, null), z, true);
            int i5 = tcb.W1;
            t8b S1 = gg7.w1(tcbVar.a).S1();
            if (!S1.O) {
                while (true) {
                    bm6 bm6Var = this.b;
                    if (i3 >= bm6Var.m()) {
                        break;
                    }
                    long j = bm6Var.j(i3);
                    ((Boolean) bm6Var.n(i3)).getClass();
                    S1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                k61Var2.c(arrayList.size(), z);
            }
            k61Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = tcb.I0(tcbVar.m1, tcbVar.n1).size();
            tcbVar.o1 = size2;
            k61Var2.i(rf6.M0(2131743968, null), z, true);
            k61Var2.setShowZero(false);
            lcbVar.a(false, z);
            k61Var2.c(size2, z);
            k61Var2.setEnabled(true);
            k61Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int U;
        boolean z2;
        tcb tcbVar = this.d0;
        ArrayList arrayList2 = tcbVar.C1;
        HashMap hashMap = tcbVar.r1;
        ArrayList arrayList3 = tcbVar.q1;
        ArrayList arrayList4 = tcbVar.p1;
        HashMap hashMap2 = tcbVar.n1;
        ArrayList arrayList5 = tcbVar.m1;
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
        if (this.a == 3 && (tcbVar.G1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.V;
                if (i2 != -1) {
                    tcbVar.G1 = i2;
                }
            } else {
                this.V = tcbVar.G1;
                tcbVar.G1 = 3;
            }
        }
        HashSet I0 = tcb.I0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.P;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            dcb dcbVar = (dcb) arrayList.get(i3);
            if (dcbVar != null) {
                byte b = dcbVar.i;
                if (b > 0) {
                    if (tcbVar.G1 != b) {
                        z3 = false;
                    }
                    dcbVar.k = z3;
                    dcbVar.l = false;
                } else {
                    s8d s8dVar = dcbVar.g;
                    if (s8dVar != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(s8dVar.id));
                        dcbVar.k = contains;
                        if (contains || !I0.contains(Long.valueOf(dcbVar.g.id))) {
                            z3 = false;
                        }
                        dcbVar.l = z3;
                    } else {
                        iqb iqbVar = dcbVar.h;
                        if (iqbVar != null) {
                            dcbVar.k = hashMap3.containsKey(Long.valueOf(iqbVar.id));
                            dcbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            rb9 rb9Var = this.f;
            if (i4 < rb9Var.getChildCount()) {
                View childAt = rb9Var.getChildAt(i4);
                if ((childAt instanceof scb) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                    dcb dcbVar2 = (dcb) arrayList.get(U);
                    scb scbVar = (scb) childAt;
                    if (!dcbVar2.k && !dcbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    scbVar.c(z2, z);
                    iqb iqbVar2 = dcbVar2.h;
                    float f = 1.0f;
                    if (iqbVar2 != null) {
                        if (tcbVar.E0(iqbVar2) > 200) {
                            f = 0.3f;
                        }
                        scbVar.b(z, f);
                    } else {
                        if (dcbVar2.l && !dcbVar2.k) {
                            f = 0.5f;
                        }
                        scbVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ncb.h(boolean):void");
    }

    public final void i(boolean z) {
        qa5 qa5Var = this.H;
        if (qa5Var == null) {
            return;
        }
        if (tcb.I0(this.c, this.d).size() > 0) {
            qa5Var.a(rf6.M0(2131743043, null), new gcb(this, (byte) 0));
        } else if (z) {
            qa5Var.setRightText(null);
        } else {
            ek ekVar = qa5Var.b;
            ekVar.c(null, false, true);
            ekVar.setOnClickListener(null);
            ekVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        hcb hcbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object O0;
        HashSet I0 = tcb.I0(this.c, this.d);
        int i = this.a;
        tcb tcbVar = this.d0;
        if (i == 3) {
            tcbVar.s1 = I0.size();
        } else if (i == 4) {
            tcbVar.o1 = I0.size();
        }
        gg7 w1 = gg7.w1(tcbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            hcbVar = this.y;
            ArrayList arrayList4 = hcbVar.e;
            arrayList = hcbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            sg5 sg5Var = (sg5) arrayList.get(i2);
            if (!I0.contains(Long.valueOf(sg5Var.getUid()))) {
                arrayList2.add(sg5Var);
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
                    if (((sg5) arrayList.get(i3)).getUid() != longValue) {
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
                        sg5 sg5Var2 = new sg5(getContext(), obj, null, true, tcbVar.K0);
                        sg5Var2.setOnClickListener(this);
                        arrayList3.add(sg5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        x6a x6aVar = hcbVar.d;
        ArrayList arrayList5 = x6aVar.e;
        ArrayList arrayList6 = x6aVar.d;
        ArrayList arrayList7 = x6aVar.f;
        qcb qcbVar = (qcb) x6aVar.n;
        qcbVar.L = true;
        ArrayList arrayList8 = qcbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = x6aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((sg5) arrayList2.get(i4)).setOnClickListener(null);
        }
        x6aVar.c();
        if (z) {
            x6aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            x6aVar.b = animatorSet;
            animatorSet.addListener(new pcb(x6aVar, arrayList2, (byte) 0));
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
                sg5 sg5Var3 = (sg5) arrayList2.get(i5);
                arrayList5.add(sg5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(sg5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(sg5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(sg5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                sg5 sg5Var4 = (sg5) arrayList3.get(i6);
                arrayList6.add(sg5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(sg5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(sg5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(sg5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                x6aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            x6aVar.b = null;
            x6aVar.c = false;
            qcbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            x6aVar.addView((View) arrayList3.get(i8));
        }
        x6aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.Q;
        boolean z2 = false;
        float f = 1.0f;
        hcb hcbVar = this.y;
        if (!z && !this.b0 && getTranslationX() == 0.0f) {
            if (!this.R || Math.abs(this.S - c) > 1.0f) {
                this.R = true;
                ValueAnimator valueAnimator = this.T;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.T = null;
                }
                float translationY = hcbVar.getTranslationY();
                this.S = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.T = ofFloat;
                ofFloat.addUpdateListener(new fbb(this, (byte) 2));
                this.T.addListener(new msa(this, (byte) 10));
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
            hcbVar.setTranslationY(c);
        }
        boolean z3 = this.J;
        b58 b58Var = this.I;
        if (!z3) {
            b58Var.setVisibility(8);
            return;
        }
        b58Var.setVisibility(0);
        float f2 = -b58Var.getHeight();
        int i = 0;
        while (true) {
            rb9 rb9Var = this.f;
            if (i < rb9Var.getChildCount()) {
                View childAt = rb9Var.getChildAt(i);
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
            ze0 ze0Var = (ze0) b58Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            ze0Var.c(true, f);
        }
        b58Var.setTranslationY(Math.max(pm.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = tcb.W1;
        ws7.f(this.d0.a).b(this, ws7.V);
    }

    @Override
    public final void onClick(View view) {
        hcb hcbVar = this.y;
        if (!hcbVar.e.contains(view)) {
            return;
        }
        sg5 sg5Var = (sg5) view;
        if (sg5Var.H) {
            hcbVar.f = null;
            x6a x6aVar = hcbVar.d;
            qcb qcbVar = (qcb) x6aVar.n;
            qcbVar.L = true;
            qcbVar.e.remove(sg5Var);
            sg5Var.setOnClickListener(null);
            x6aVar.c();
            x6aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            x6aVar.b = animatorSet;
            animatorSet.addListener(new j68((Object) x6aVar, (Object) sg5Var, (byte) 21));
            ArrayList arrayList = x6aVar.h;
            arrayList.clear();
            arrayList.add(sg5Var);
            ArrayList arrayList2 = x6aVar.d;
            arrayList2.clear();
            x6aVar.e.clear();
            arrayList2.add(sg5Var);
            ArrayList arrayList3 = x6aVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(sg5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(sg5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(sg5Var, View.ALPHA, 1.0f, 0.0f));
            x6aVar.requestLayout();
            long uid = sg5Var.getUid();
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
            sg5 sg5Var2 = hcbVar.f;
            if (sg5Var2 != null) {
                sg5Var2.a();
                hcbVar.f = null;
            }
            hcbVar.f = sg5Var;
            sg5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = tcb.W1;
        ws7.f(this.d0.a).n(this, ws7.V);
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
        int i3 = tcb.W1;
        tcb tcbVar = this.d0;
        int i4 = tcbVar.e;
        if (i4 > 0) {
            this.a0 = i4;
        }
        super.onMeasure(i, i2);
        int i5 = pm.m;
        if (this.a == 0) {
            M = 0;
        } else {
            M = pm.M(56.0f);
        }
        this.e.setPadding(0, i5 + M, 0, 0);
        boolean z = this.c0;
        boolean z2 = tcbVar.d;
        lcb lcbVar = this.r;
        rb9 rb9Var = this.f;
        if (z != z2) {
            float c = c();
            if (tcbVar.d && c + Math.min(pm.M(150.0f), this.y.O) > rb9Var.getPaddingTop()) {
                n86 n86Var = new n86(getContext(), 2, 0.7f);
                n86Var.a = 1;
                n86Var.p = -pm.M(56.0f);
                this.h.v0(n86Var);
            }
            int i6 = this.a;
            boolean z3 = tcbVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.a0;
                } else {
                    f2 = 0.0f;
                }
                lcbVar.setTranslationY(f2);
                if (tcbVar.d) {
                    f3 = this.a0;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.a0;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = lcbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    lcbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                lcbVar.d = ofFloat;
                ofFloat.addUpdateListener(new kcb(lcbVar, (byte) 1));
                lcbVar.d.addListener(new msa(lcbVar, (byte) 11));
                lcbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = lcbVar.d;
                t43 t43Var = kb.w;
                valueAnimator2.setInterpolator(t43Var);
                lcbVar.d.start();
                boolean z4 = tcbVar.d;
                int i8 = this.a0;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.b0 = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(t43Var).withEndAction(new ecb(this, (byte) 0)).start();
            }
            this.c0 = tcbVar.d;
        }
        rb9Var.setPadding(0, 0, 0, lcbVar.getMeasuredHeight());
    }
}
