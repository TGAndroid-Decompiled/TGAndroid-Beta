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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ktb extends FrameLayout implements View.OnClickListener, a38 {
    public final mh5 H;
    public final qf8 I;
    public boolean J;
    public df K;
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
    public final fv6 b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public final HashMap d;
    public final ptb d0;
    public final FrameLayout e;
    public final oo9 f;
    public final xh6 h;
    public final gtb n;
    public final itb r;
    public final View s;
    public final z71 w;
    public final z71 x;
    public final etb y;

    public ktb(ptb ptbVar, Context context) {
        super(context);
        this.d0 = ptbVar;
        this.b = new fv6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.V = -1;
        int i = ptb.W1;
        mh5 mh5Var = new mh5(context, ptbVar.K0);
        this.H = mh5Var;
        etb etbVar = new etb(this, context, ptbVar.K0, new btb(this, (byte) 4));
        this.y = etbVar;
        int i2 = ord.b5;
        qsd.h(i2, ptbVar.K0, etbVar);
        etbVar.setOnSearchTextChange(new ctb(this, (byte) 3));
        qf8 qf8Var = new qf8(context, ptbVar.K0);
        this.I = qf8Var;
        qf8Var.h = new btb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, an.M(56.0f) + an.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, tzg.e(-1, -1, 119));
        oo9 oo9Var = new oo9(context, ptbVar.K0);
        this.f = oo9Var;
        oo9Var.setClipToPadding(false);
        oo9Var.setTranslateSelector(true);
        gtb gtbVar = new gtb(this, context, ptbVar.K0, etbVar, new tm8(ptbVar, (byte) 2));
        this.n = gtbVar;
        oo9Var.setAdapter(gtbVar);
        gtbVar.h = oo9Var;
        xh6 xh6Var = new xh6();
        this.h = xh6Var;
        oo9Var.setLayoutManager(xh6Var);
        oo9Var.setOnScrollListener(new x82(this, (byte) 2));
        oo9Var.setOnItemClickListener(new m6a(this, context, (byte) 11));
        frameLayout.addView(oo9Var, tzg.c(-1.0f, -1));
        ftb ftbVar = new ftb(this);
        ftbVar.n(350L);
        ftbVar.o(d93.h);
        ftbVar.C = false;
        ftbVar.m = false;
        oo9Var.setItemAnimator(ftbVar);
        frameLayout.addView(etbVar, tzg.e(-1, -2, 55));
        frameLayout.addView(mh5Var, tzg.e(-1, 32, 55));
        addView(qf8Var, tzg.e(-1, -2, 55));
        itb itbVar = new itb(this, context);
        this.r = itbVar;
        itbVar.setClickable(true);
        itbVar.setOrientation(1);
        itbVar.setPadding(an.M(10.0f) + ptbVar.v0, an.M(10.0f), an.M(10.0f) + ptbVar.v0, an.M(10.0f));
        qsd.h(i2, ptbVar.K0, itbVar);
        z71 z71Var = new z71(ptbVar.K0, context, true);
        this.w = z71Var;
        z71Var.setOnClickListener(new dtb(this, (byte) 1));
        z71Var.f();
        itbVar.addView(z71Var, tzg.r(-1, 48, 87));
        z71 z71Var2 = new z71(ptbVar.K0, context, false);
        this.x = z71Var2;
        z71Var2.setOnClickListener(new dtb(this, (byte) 2));
        z71Var2.f();
        itbVar.addView(z71Var2, tzg.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        qsd.h(i2, ptbVar.K0, view);
        addView(view, tzg.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(itbVar, tzg.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = an.N3(zfe.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !de9.s(" ", str, lowerCase)) {
                    String lowerCase2 = an.N3(zfe.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !de9.s(" ", str, lowerCase2)) {
                        ArrayList<cgc> arrayList = user.usernames;
                        if (arrayList != null) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                cgc cgcVar = arrayList.get(i);
                                if (cgcVar.active && an.N3(cgcVar.username).toLowerCase().startsWith(str)) {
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
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                String lowerCase3 = an.N3(chat.title).toLowerCase();
                if (!lowerCase3.startsWith(str) && !de9.s(" ", str, lowerCase3)) {
                    String lowerCase4 = an.N3(yg2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !de9.s(" ", str, lowerCase4)) {
                        ArrayList<cgc> arrayList2 = chat.usernames;
                        if (arrayList2 != null) {
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                cgc cgcVar2 = arrayList2.get(i2);
                                if (cgcVar2.active && an.N3(cgcVar2.username).toLowerCase().startsWith(str)) {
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
            int i = ptb.W1;
            arrayList.addAll(kq7.w1(this.d0.a).S1().L);
            int i2 = 0;
            while (true) {
                fv6 fv6Var = this.b;
                if (i2 >= fv6Var.m()) {
                    break;
                }
                long j = fv6Var.j(i2);
                if (((Boolean) fv6Var.n(i2)).booleanValue()) {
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
        ptb ptbVar = this.d0;
        if (i == 4) {
            arrayList.addAll(ptbVar.m1);
            hashMap.putAll(ptbVar.n1);
        } else if (i == 5) {
            arrayList.addAll(ptbVar.C1);
        } else if (i == 1) {
            int i3 = ptb.W1;
            ArrayList D0 = ptbVar.D0();
            for (int i4 = 0; i4 < D0.size(); i4 = kuf.f(i4, 1, ((TLRPC.User) D0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(ptbVar.p1);
        } else if (i == 3) {
            arrayList.addAll(ptbVar.q1);
            hashMap.putAll(ptbVar.r1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        etb etbVar = this.y;
        etbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        etbVar.setVisibility(i2);
        etbVar.P = true;
        this.M = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        oo9 oo9Var = this.f;
        if (i5 != 0) {
            oo9Var.B0(0);
        }
        oo9Var.requestLayout();
        this.V = -1;
    }

    public final float c() {
        int i = 0;
        float f = -w50.d(150.0f, Math.min(an.M(150.0f), this.y.O), 0);
        while (true) {
            oo9 oo9Var = this.f;
            if (i < oo9Var.getChildCount()) {
                View childAt = oo9Var.getChildAt(i);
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
        TLRPC.ChatFull chatFull;
        df dfVar;
        if (i == e38.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (dfVar = this.K) != null && this.L == chatFull.id) {
            dfVar.b(350L);
            this.K = null;
            this.L = -1L;
            e(chatFull.id, chatFull.participants);
        }
    }

    public final void e(long j, TLRPC.ChatParticipants chatParticipants) {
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
        ptb ptbVar = this.d0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = ptb.W1;
                TLRPC.User b2 = kq7.w1(ptbVar.a).b2(Long.valueOf(j2));
                if (b2 != null && !zfe.D(b2) && !b2.bot && b2.id != 777000 && j2 != 0) {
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
                int i5 = ptb.W1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ptbVar.K0, context);
                alertDialog$Builder.a.X = qo6.M0(2131743988, null);
                g19.z(null, 2131752532, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = ptb.W1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ptbVar.K0, context2);
            alertDialog$Builder2.a.X = qo6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(qo6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new hv0(this, j, arrayList, (byte) 10));
            g19.z(null, 2131752532, alertDialog$Builder2, null);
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
        ptb ptbVar = this.d0;
        z71 z71Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        z71 z71Var2 = this.w;
        if (i2 == 0) {
            z71Var2.setShowZero(false);
            z71Var2.setEnabled(true);
            z71Var2.c(0, z);
            if (ptbVar.E1) {
                z71Var2.i(qo6.M0(2131744004, null), z, true);
            } else if (ptbVar.S1) {
                z71Var2.i(qo6.M0(2131744004, null), z, true);
            } else {
                int i4 = ptbVar.B1;
                if (i4 == 1) {
                    if (ptbVar.D1) {
                        i = 2131744069;
                    } else {
                        i = 2131744008;
                    }
                    z71Var2.i(qo6.M0(i, null), z, true);
                } else {
                    z71Var2.i(qo6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            z71Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            z71Var2.setShowZero(false);
            z71Var2.setEnabled(true);
            z71Var2.i(qo6.M0(2131744003, null), z, true);
            z71Var2.c(arrayList.size(), z);
            z71Var.setVisibility(8);
            return;
        }
        itb itbVar = this.r;
        if (i2 == 3) {
            int size = ptb.I0(arrayList, this.d).size();
            ptbVar.s1 = size;
            z71Var2.i(qo6.M0(2131744004, null), z, true);
            z71Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            itbVar.a(z2, z);
            z71Var2.c(size, z);
            if (size > 0) {
                z3 = true;
            }
            z71Var2.setEnabled(z3);
            z71Var.setVisibility(8);
        } else if (i2 == 2) {
            z71Var2.setShowZero(false);
            z71Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                z71Var2.i(qo6.M0(2131744004, null), z, true);
                z71Var2.c(0, z);
            } else {
                z71Var2.i(qo6.M0(2131744009, null), z, true);
                z71Var2.c(arrayList.size(), z);
            }
            z71Var.setVisibility(8);
        } else if (i2 == 5) {
            z71Var2.setShowZero(true);
            z71Var2.setEnabled(!arrayList.isEmpty());
            z71Var2.c(arrayList.size(), z);
            z71Var.setVisibility(8);
        } else if (i2 == 6) {
            z71Var2.setShowZero(false);
            z71Var2.setEnabled(true);
            z71Var2.i(qo6.M0(2131744003, null), z, true);
            int i5 = ptb.W1;
            npb S1 = kq7.w1(ptbVar.a).S1();
            if (!S1.O) {
                while (true) {
                    fv6 fv6Var = this.b;
                    if (i3 >= fv6Var.m()) {
                        break;
                    }
                    long j = fv6Var.j(i3);
                    ((Boolean) fv6Var.n(i3)).getClass();
                    S1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                z71Var2.c(arrayList.size(), z);
            }
            z71Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = ptb.I0(ptbVar.m1, ptbVar.n1).size();
            ptbVar.o1 = size2;
            z71Var2.i(qo6.M0(2131744004, null), z, true);
            z71Var2.setShowZero(false);
            itbVar.a(false, z);
            z71Var2.c(size2, z);
            z71Var2.setEnabled(true);
            z71Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int U;
        boolean z2;
        ptb ptbVar = this.d0;
        ArrayList arrayList2 = ptbVar.C1;
        HashMap hashMap = ptbVar.r1;
        ArrayList arrayList3 = ptbVar.q1;
        ArrayList arrayList4 = ptbVar.p1;
        HashMap hashMap2 = ptbVar.n1;
        ArrayList arrayList5 = ptbVar.m1;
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
        if (this.a == 3 && (ptbVar.G1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.V;
                if (i2 != -1) {
                    ptbVar.G1 = i2;
                }
            } else {
                this.V = ptbVar.G1;
                ptbVar.G1 = 3;
            }
        }
        HashSet I0 = ptb.I0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.P;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            atb atbVar = (atb) arrayList.get(i3);
            if (atbVar != null) {
                byte b = atbVar.i;
                if (b > 0) {
                    if (ptbVar.G1 != b) {
                        z3 = false;
                    }
                    atbVar.k = z3;
                    atbVar.l = false;
                } else {
                    TLRPC.User user = atbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        atbVar.k = contains;
                        if (contains || !I0.contains(Long.valueOf(atbVar.g.id))) {
                            z3 = false;
                        }
                        atbVar.l = z3;
                    } else {
                        TLRPC.Chat chat = atbVar.h;
                        if (chat != null) {
                            atbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            atbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            oo9 oo9Var = this.f;
            if (i4 < oo9Var.getChildCount()) {
                View childAt = oo9Var.getChildAt(i4);
                if ((childAt instanceof otb) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                    atb atbVar2 = (atb) arrayList.get(U);
                    otb otbVar = (otb) childAt;
                    if (!atbVar2.k && !atbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    otbVar.c(z2, z);
                    TLRPC.Chat chat2 = atbVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (ptbVar.F0(chat2) > 200) {
                            f = 0.3f;
                        }
                        otbVar.b(z, f);
                    } else {
                        if (atbVar2.l && !atbVar2.k) {
                            f = 0.5f;
                        }
                        otbVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ktb.h(boolean):void");
    }

    public final void i(boolean z) {
        mh5 mh5Var = this.H;
        if (mh5Var == null) {
            return;
        }
        if (ptb.I0(this.c, this.d).size() > 0) {
            mh5Var.a(qo6.M0(2131743079, null), new dtb(this, (byte) 0));
        } else if (z) {
            mh5Var.setRightText(null);
        } else {
            mk mkVar = mh5Var.b;
            mkVar.c(null, false, true);
            mkVar.setOnClickListener(null);
            mkVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        etb etbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object O0;
        HashSet I0 = ptb.I0(this.c, this.d);
        int i = this.a;
        ptb ptbVar = this.d0;
        if (i == 3) {
            ptbVar.s1 = I0.size();
        } else if (i == 4) {
            ptbVar.o1 = I0.size();
        }
        kq7 w1 = kq7.w1(ptbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            etbVar = this.y;
            ArrayList arrayList4 = etbVar.e;
            arrayList = etbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            cp5 cp5Var = (cp5) arrayList.get(i2);
            if (!I0.contains(Long.valueOf(cp5Var.getUid()))) {
                arrayList2.add(cp5Var);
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
                    if (((cp5) arrayList.get(i3)).getUid() != longValue) {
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
                        cp5 cp5Var2 = new cp5(getContext(), obj, null, true, ptbVar.K0);
                        cp5Var2.setOnClickListener(this);
                        arrayList3.add(cp5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        fla flaVar = etbVar.d;
        ArrayList arrayList5 = flaVar.e;
        ArrayList arrayList6 = flaVar.d;
        ArrayList arrayList7 = flaVar.f;
        mtb mtbVar = (mtb) flaVar.n;
        mtbVar.L = true;
        ArrayList arrayList8 = mtbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = flaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((cp5) arrayList2.get(i4)).setOnClickListener(null);
        }
        flaVar.c();
        if (z) {
            flaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            flaVar.b = animatorSet;
            animatorSet.addListener(new ltb(flaVar, arrayList2, (byte) 0));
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
                cp5 cp5Var3 = (cp5) arrayList2.get(i5);
                arrayList5.add(cp5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(cp5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(cp5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(cp5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                cp5 cp5Var4 = (cp5) arrayList3.get(i6);
                arrayList6.add(cp5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(cp5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(cp5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(cp5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                flaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            flaVar.b = null;
            flaVar.c = false;
            mtbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            flaVar.addView((View) arrayList3.get(i8));
        }
        flaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.Q;
        boolean z2 = false;
        float f = 1.0f;
        etb etbVar = this.y;
        if (!z && !this.b0 && getTranslationX() == 0.0f) {
            if (!this.R || Math.abs(this.S - c) > 1.0f) {
                this.R = true;
                ValueAnimator valueAnimator = this.T;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.T = null;
                }
                float translationY = etbVar.getTranslationY();
                this.S = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.T = ofFloat;
                ofFloat.addUpdateListener(new yrb(this, (byte) 2));
                this.T.addListener(new wcb(this, (byte) 9));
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
            etbVar.setTranslationY(c);
        }
        boolean z3 = this.J;
        qf8 qf8Var = this.I;
        if (!z3) {
            qf8Var.setVisibility(8);
            return;
        }
        qf8Var.setVisibility(0);
        float f2 = -qf8Var.getHeight();
        int i = 0;
        while (true) {
            oo9 oo9Var = this.f;
            if (i < oo9Var.getChildCount()) {
                View childAt = oo9Var.getChildAt(i);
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
            yf0 yf0Var = (yf0) qf8Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            yf0Var.c(true, f);
        }
        qf8Var.setTranslationY(Math.max(an.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = ptb.W1;
        e38.f(this.d0.a).b(this, e38.V);
    }

    @Override
    public final void onClick(View view) {
        etb etbVar = this.y;
        if (!etbVar.e.contains(view)) {
            return;
        }
        cp5 cp5Var = (cp5) view;
        if (cp5Var.H) {
            etbVar.f = null;
            fla flaVar = etbVar.d;
            mtb mtbVar = (mtb) flaVar.n;
            mtbVar.L = true;
            mtbVar.e.remove(cp5Var);
            cp5Var.setOnClickListener(null);
            flaVar.c();
            flaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            flaVar.b = animatorSet;
            animatorSet.addListener(new ah8((Object) flaVar, (Object) cp5Var, (byte) 20));
            ArrayList arrayList = flaVar.h;
            arrayList.clear();
            arrayList.add(cp5Var);
            ArrayList arrayList2 = flaVar.d;
            arrayList2.clear();
            flaVar.e.clear();
            arrayList2.add(cp5Var);
            ArrayList arrayList3 = flaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(cp5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(cp5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(cp5Var, View.ALPHA, 1.0f, 0.0f));
            flaVar.requestLayout();
            long uid = cp5Var.getUid();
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
            cp5 cp5Var2 = etbVar.f;
            if (cp5Var2 != null) {
                cp5Var2.a();
                etbVar.f = null;
            }
            etbVar.f = cp5Var;
            cp5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = ptb.W1;
        e38.f(this.d0.a).n(this, e38.V);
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
        int i3 = ptb.W1;
        ptb ptbVar = this.d0;
        int i4 = ptbVar.e;
        if (i4 > 0) {
            this.a0 = i4;
        }
        super.onMeasure(i, i2);
        int i5 = an.m;
        if (this.a == 0) {
            M = 0;
        } else {
            M = an.M(56.0f);
        }
        this.e.setPadding(0, i5 + M, 0, 0);
        boolean z = this.c0;
        boolean z2 = ptbVar.d;
        itb itbVar = this.r;
        oo9 oo9Var = this.f;
        if (z != z2) {
            float c = c();
            if (ptbVar.d && c + Math.min(an.M(150.0f), this.y.O) > oo9Var.getPaddingTop()) {
                zh6 zh6Var = new zh6(getContext(), 2, 0.7f);
                zh6Var.a = 1;
                zh6Var.p = -an.M(56.0f);
                this.h.v0(zh6Var);
            }
            int i6 = this.a;
            boolean z3 = ptbVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.a0;
                } else {
                    f2 = 0.0f;
                }
                itbVar.setTranslationY(f2);
                if (ptbVar.d) {
                    f3 = this.a0;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.a0;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = itbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    itbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                itbVar.d = ofFloat;
                ofFloat.addUpdateListener(new htb(itbVar, (byte) 1));
                itbVar.d.addListener(new wcb(itbVar, (byte) 10));
                itbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = itbVar.d;
                d93 d93Var = kb.w;
                valueAnimator2.setInterpolator(d93Var);
                itbVar.d.start();
                boolean z4 = ptbVar.d;
                int i8 = this.a0;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.b0 = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(d93Var).withEndAction(new btb(this, (byte) 0)).start();
            }
            this.c0 = ptbVar.d;
        }
        oo9Var.setPadding(0, 0, 0, itbVar.getMeasuredHeight());
    }
}
