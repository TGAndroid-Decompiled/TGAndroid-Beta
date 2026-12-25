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
public final class ssb extends FrameLayout implements View.OnClickListener, r28 {
    public final rh5 H;
    public final ve8 I;
    public boolean J;
    public ef K;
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
    public final jv6 b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public final HashMap d;
    public final ysb d0;
    public final FrameLayout e;
    public final un9 f;
    public final bi6 h;
    public final osb n;
    public final qsb r;
    public final View s;
    public final d81 w;
    public final d81 x;
    public final msb y;

    public ssb(ysb ysbVar, Context context) {
        super(context);
        this.d0 = ysbVar;
        this.b = new jv6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.V = -1;
        int i = ysb.W1;
        rh5 rh5Var = new rh5(context, ysbVar.K0);
        this.H = rh5Var;
        msb msbVar = new msb(this, context, ysbVar.K0, new jsb(this, (byte) 4));
        this.y = msbVar;
        int i2 = d7c.b5;
        f8c.h(i2, ysbVar.K0, msbVar);
        msbVar.setOnSearchTextChange(new ksb(this, (byte) 3));
        ve8 ve8Var = new ve8(context, ysbVar.K0);
        this.I = ve8Var;
        ve8Var.h = new jsb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, cn.M(56.0f) + cn.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, eff.e(-1, -1, 119));
        un9 un9Var = new un9(context, ysbVar.K0);
        this.f = un9Var;
        un9Var.setClipToPadding(false);
        un9Var.setTranslateSelector(true);
        osb osbVar = new osb(this, context, ysbVar.K0, msbVar, new xl8(ysbVar, (byte) 2));
        this.n = osbVar;
        un9Var.setAdapter(osbVar);
        osbVar.h = un9Var;
        bi6 bi6Var = new bi6();
        this.h = bi6Var;
        un9Var.setLayoutManager(bi6Var);
        un9Var.setOnScrollListener(new c92(this, (byte) 2));
        un9Var.setOnItemClickListener(new l8a(this, context, (byte) 10));
        frameLayout.addView(un9Var, eff.c(-1.0f, -1));
        nsb nsbVar = new nsb(this);
        nsbVar.n(350L);
        nsbVar.o(k93.h);
        nsbVar.C = false;
        nsbVar.m = false;
        un9Var.setItemAnimator(nsbVar);
        frameLayout.addView(msbVar, eff.e(-1, -2, 55));
        frameLayout.addView(rh5Var, eff.e(-1, 32, 55));
        addView(ve8Var, eff.e(-1, -2, 55));
        qsb qsbVar = new qsb(this, context);
        this.r = qsbVar;
        qsbVar.setClickable(true);
        qsbVar.setOrientation(1);
        qsbVar.setPadding(cn.M(10.0f) + ysbVar.v0, cn.M(10.0f), cn.M(10.0f) + ysbVar.v0, cn.M(10.0f));
        f8c.h(i2, ysbVar.K0, qsbVar);
        d81 d81Var = new d81(ysbVar.K0, context, true);
        this.w = d81Var;
        d81Var.setOnClickListener(new lsb(this, (byte) 1));
        d81Var.f();
        qsbVar.addView(d81Var, eff.r(-1, 48, 87));
        d81 d81Var2 = new d81(ysbVar.K0, context, false);
        this.x = d81Var2;
        d81Var2.setOnClickListener(new lsb(this, (byte) 2));
        d81Var2.f();
        qsbVar.addView(d81Var2, eff.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        f8c.h(i2, ysbVar.K0, view);
        addView(view, eff.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(qsbVar, eff.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = cn.M3(lvc.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !hd9.s(" ", str, lowerCase)) {
                    String lowerCase2 = cn.M3(lvc.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !hd9.s(" ", str, lowerCase2)) {
                        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
                        if (arrayList != null) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                TLRPC.TL_username tL_username = arrayList.get(i);
                                if (tL_username.active && cn.M3(tL_username.username).toLowerCase().startsWith(str)) {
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
                String lowerCase3 = cn.M3(chat.title).toLowerCase();
                if (!lowerCase3.startsWith(str) && !hd9.s(" ", str, lowerCase3)) {
                    String lowerCase4 = cn.M3(fh2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !hd9.s(" ", str, lowerCase4)) {
                        ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
                        if (arrayList2 != null) {
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                                if (tL_username2.active && cn.M3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = ysb.W1;
            arrayList.addAll(cq7.w1(this.d0.a).S1().L);
            int i2 = 0;
            while (true) {
                jv6 jv6Var = this.b;
                if (i2 >= jv6Var.m()) {
                    break;
                }
                long j = jv6Var.j(i2);
                if (((Boolean) jv6Var.n(i2)).booleanValue()) {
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
        ysb ysbVar = this.d0;
        if (i == 4) {
            arrayList.addAll(ysbVar.m1);
            hashMap.putAll(ysbVar.n1);
        } else if (i == 5) {
            arrayList.addAll(ysbVar.C1);
        } else if (i == 1) {
            int i3 = ysb.W1;
            ArrayList D0 = ysbVar.D0();
            for (int i4 = 0; i4 < D0.size(); i4 = u9e.f(i4, 1, ((TLRPC.User) D0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(ysbVar.p1);
        } else if (i == 3) {
            arrayList.addAll(ysbVar.q1);
            hashMap.putAll(ysbVar.r1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        msb msbVar = this.y;
        msbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        msbVar.setVisibility(i2);
        msbVar.P = true;
        this.M = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        un9 un9Var = this.f;
        if (i5 != 0) {
            un9Var.B0(0);
        }
        un9Var.requestLayout();
        this.V = -1;
    }

    public final float c() {
        int i = 0;
        float f = -y50.d(150.0f, Math.min(cn.M(150.0f), this.y.O), 0);
        while (true) {
            un9 un9Var = this.f;
            if (i < un9Var.getChildCount()) {
                View childAt = un9Var.getChildAt(i);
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
        ef efVar;
        if (i == v28.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (efVar = this.K) != null && this.L == chatFull.id) {
            efVar.b(350L);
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
        ysb ysbVar = this.d0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = ysb.W1;
                TLRPC.User b2 = cq7.w1(ysbVar.a).b2(Long.valueOf(j2));
                if (b2 != null && !lvc.D(b2) && !b2.bot && b2.id != 777000 && j2 != 0) {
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
                int i5 = ysb.W1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar.K0, context);
                alertDialog$Builder.a.X = uo6.M0(2131743988, null);
                k09.z(null, 2131752532, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = ysb.W1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ysbVar.K0, context2);
            alertDialog$Builder2.a.X = uo6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(uo6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new lv0(this, j, arrayList, (byte) 10));
            k09.z(null, 2131752532, alertDialog$Builder2, null);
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
        ysb ysbVar = this.d0;
        d81 d81Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        d81 d81Var2 = this.w;
        if (i2 == 0) {
            d81Var2.setShowZero(false);
            d81Var2.setEnabled(true);
            d81Var2.c(0, z);
            if (ysbVar.E1) {
                d81Var2.i(uo6.M0(2131744004, null), z, true);
            } else if (ysbVar.S1) {
                d81Var2.i(uo6.M0(2131744004, null), z, true);
            } else {
                int i4 = ysbVar.B1;
                if (i4 == 1) {
                    if (ysbVar.D1) {
                        i = 2131744069;
                    } else {
                        i = 2131744008;
                    }
                    d81Var2.i(uo6.M0(i, null), z, true);
                } else {
                    d81Var2.i(uo6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            d81Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            d81Var2.setShowZero(false);
            d81Var2.setEnabled(true);
            d81Var2.i(uo6.M0(2131744003, null), z, true);
            d81Var2.c(arrayList.size(), z);
            d81Var.setVisibility(8);
            return;
        }
        qsb qsbVar = this.r;
        if (i2 == 3) {
            int size = ysb.I0(arrayList, this.d).size();
            ysbVar.s1 = size;
            d81Var2.i(uo6.M0(2131744004, null), z, true);
            d81Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            qsbVar.a(z2, z);
            d81Var2.c(size, z);
            if (size > 0) {
                z3 = true;
            }
            d81Var2.setEnabled(z3);
            d81Var.setVisibility(8);
        } else if (i2 == 2) {
            d81Var2.setShowZero(false);
            d81Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                d81Var2.i(uo6.M0(2131744004, null), z, true);
                d81Var2.c(0, z);
            } else {
                d81Var2.i(uo6.M0(2131744009, null), z, true);
                d81Var2.c(arrayList.size(), z);
            }
            d81Var.setVisibility(8);
        } else if (i2 == 5) {
            d81Var2.setShowZero(true);
            d81Var2.setEnabled(!arrayList.isEmpty());
            d81Var2.c(arrayList.size(), z);
            d81Var.setVisibility(8);
        } else if (i2 == 6) {
            d81Var2.setShowZero(false);
            d81Var2.setEnabled(true);
            d81Var2.i(uo6.M0(2131744003, null), z, true);
            int i5 = ysb.W1;
            uob S1 = cq7.w1(ysbVar.a).S1();
            if (!S1.O) {
                while (true) {
                    jv6 jv6Var = this.b;
                    if (i3 >= jv6Var.m()) {
                        break;
                    }
                    long j = jv6Var.j(i3);
                    ((Boolean) jv6Var.n(i3)).getClass();
                    S1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                d81Var2.c(arrayList.size(), z);
            }
            d81Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = ysb.I0(ysbVar.m1, ysbVar.n1).size();
            ysbVar.o1 = size2;
            d81Var2.i(uo6.M0(2131744004, null), z, true);
            d81Var2.setShowZero(false);
            qsbVar.a(false, z);
            d81Var2.c(size2, z);
            d81Var2.setEnabled(true);
            d81Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int U;
        boolean z2;
        ysb ysbVar = this.d0;
        ArrayList arrayList2 = ysbVar.C1;
        HashMap hashMap = ysbVar.r1;
        ArrayList arrayList3 = ysbVar.q1;
        ArrayList arrayList4 = ysbVar.p1;
        HashMap hashMap2 = ysbVar.n1;
        ArrayList arrayList5 = ysbVar.m1;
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
        if (this.a == 3 && (ysbVar.G1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.V;
                if (i2 != -1) {
                    ysbVar.G1 = i2;
                }
            } else {
                this.V = ysbVar.G1;
                ysbVar.G1 = 3;
            }
        }
        HashSet I0 = ysb.I0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.P;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            isb isbVar = (isb) arrayList.get(i3);
            if (isbVar != null) {
                byte b = isbVar.i;
                if (b > 0) {
                    if (ysbVar.G1 != b) {
                        z3 = false;
                    }
                    isbVar.k = z3;
                    isbVar.l = false;
                } else {
                    TLRPC.User user = isbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        isbVar.k = contains;
                        if (contains || !I0.contains(Long.valueOf(isbVar.g.id))) {
                            z3 = false;
                        }
                        isbVar.l = z3;
                    } else {
                        TLRPC.Chat chat = isbVar.h;
                        if (chat != null) {
                            isbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            isbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            un9 un9Var = this.f;
            if (i4 < un9Var.getChildCount()) {
                View childAt = un9Var.getChildAt(i4);
                if ((childAt instanceof xsb) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                    isb isbVar2 = (isb) arrayList.get(U);
                    xsb xsbVar = (xsb) childAt;
                    if (!isbVar2.k && !isbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    xsbVar.c(z2, z);
                    TLRPC.Chat chat2 = isbVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (ysbVar.F0(chat2) > 200) {
                            f = 0.3f;
                        }
                        xsbVar.b(z, f);
                    } else {
                        if (isbVar2.l && !isbVar2.k) {
                            f = 0.5f;
                        }
                        xsbVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ssb.h(boolean):void");
    }

    public final void i(boolean z) {
        rh5 rh5Var = this.H;
        if (rh5Var == null) {
            return;
        }
        if (ysb.I0(this.c, this.d).size() > 0) {
            rh5Var.a(uo6.M0(2131743079, null), new lsb(this, (byte) 0));
        } else if (z) {
            rh5Var.setRightText(null);
        } else {
            nk nkVar = rh5Var.b;
            nkVar.c(null, false, true);
            nkVar.setOnClickListener(null);
            nkVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        msb msbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object O0;
        HashSet I0 = ysb.I0(this.c, this.d);
        int i = this.a;
        ysb ysbVar = this.d0;
        if (i == 3) {
            ysbVar.s1 = I0.size();
        } else if (i == 4) {
            ysbVar.o1 = I0.size();
        }
        cq7 w1 = cq7.w1(ysbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            msbVar = this.y;
            ArrayList arrayList4 = msbVar.e;
            arrayList = msbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            hp5 hp5Var = (hp5) arrayList.get(i2);
            if (!I0.contains(Long.valueOf(hp5Var.getUid()))) {
                arrayList2.add(hp5Var);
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
                    if (((hp5) arrayList.get(i3)).getUid() != longValue) {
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
                        hp5 hp5Var2 = new hp5(getContext(), obj, null, true, ysbVar.K0);
                        hp5Var2.setOnClickListener(this);
                        arrayList3.add(hp5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        mka mkaVar = msbVar.d;
        ArrayList arrayList5 = mkaVar.e;
        ArrayList arrayList6 = mkaVar.d;
        ArrayList arrayList7 = mkaVar.f;
        vsb vsbVar = (vsb) mkaVar.n;
        vsbVar.L = true;
        ArrayList arrayList8 = vsbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = mkaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((hp5) arrayList2.get(i4)).setOnClickListener(null);
        }
        mkaVar.c();
        if (z) {
            mkaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            mkaVar.b = animatorSet;
            animatorSet.addListener(new usb(mkaVar, arrayList2, (byte) 0));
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
                hp5 hp5Var3 = (hp5) arrayList2.get(i5);
                arrayList5.add(hp5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(hp5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(hp5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(hp5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                hp5 hp5Var4 = (hp5) arrayList3.get(i6);
                arrayList6.add(hp5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(hp5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(hp5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(hp5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                mkaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            mkaVar.b = null;
            mkaVar.c = false;
            vsbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            mkaVar.addView((View) arrayList3.get(i8));
        }
        mkaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.Q;
        boolean z2 = false;
        float f = 1.0f;
        msb msbVar = this.y;
        if (!z && !this.b0 && getTranslationX() == 0.0f) {
            if (!this.R || Math.abs(this.S - c) > 1.0f) {
                this.R = true;
                ValueAnimator valueAnimator = this.T;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.T = null;
                }
                float translationY = msbVar.getTranslationY();
                this.S = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.T = ofFloat;
                ofFloat.addUpdateListener(new grb(this, (byte) 2));
                this.T.addListener(new rhb(this, (byte) 8));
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
            msbVar.setTranslationY(c);
        }
        boolean z3 = this.J;
        ve8 ve8Var = this.I;
        if (!z3) {
            ve8Var.setVisibility(8);
            return;
        }
        ve8Var.setVisibility(0);
        float f2 = -ve8Var.getHeight();
        int i = 0;
        while (true) {
            un9 un9Var = this.f;
            if (i < un9Var.getChildCount()) {
                View childAt = un9Var.getChildAt(i);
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
            ag0 ag0Var = (ag0) ve8Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            ag0Var.c(true, f);
        }
        ve8Var.setTranslationY(Math.max(cn.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = ysb.W1;
        v28.f(this.d0.a).b(this, v28.V);
    }

    @Override
    public final void onClick(View view) {
        msb msbVar = this.y;
        if (!msbVar.e.contains(view)) {
            return;
        }
        hp5 hp5Var = (hp5) view;
        if (hp5Var.H) {
            msbVar.f = null;
            mka mkaVar = msbVar.d;
            vsb vsbVar = (vsb) mkaVar.n;
            vsbVar.L = true;
            vsbVar.e.remove(hp5Var);
            hp5Var.setOnClickListener(null);
            mkaVar.c();
            mkaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            mkaVar.b = animatorSet;
            animatorSet.addListener(new fg8((Object) mkaVar, (Object) hp5Var, (byte) 20));
            ArrayList arrayList = mkaVar.h;
            arrayList.clear();
            arrayList.add(hp5Var);
            ArrayList arrayList2 = mkaVar.d;
            arrayList2.clear();
            mkaVar.e.clear();
            arrayList2.add(hp5Var);
            ArrayList arrayList3 = mkaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(hp5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(hp5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(hp5Var, View.ALPHA, 1.0f, 0.0f));
            mkaVar.requestLayout();
            long uid = hp5Var.getUid();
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
            hp5 hp5Var2 = msbVar.f;
            if (hp5Var2 != null) {
                hp5Var2.a();
                msbVar.f = null;
            }
            msbVar.f = hp5Var;
            hp5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = ysb.W1;
        v28.f(this.d0.a).n(this, v28.V);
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
        int i3 = ysb.W1;
        ysb ysbVar = this.d0;
        int i4 = ysbVar.e;
        if (i4 > 0) {
            this.a0 = i4;
        }
        super.onMeasure(i, i2);
        int i5 = cn.m;
        if (this.a == 0) {
            M = 0;
        } else {
            M = cn.M(56.0f);
        }
        this.e.setPadding(0, i5 + M, 0, 0);
        boolean z = this.c0;
        boolean z2 = ysbVar.d;
        qsb qsbVar = this.r;
        un9 un9Var = this.f;
        if (z != z2) {
            float c = c();
            if (ysbVar.d && c + Math.min(cn.M(150.0f), this.y.O) > un9Var.getPaddingTop()) {
                di6 di6Var = new di6(getContext(), 2, 0.7f);
                di6Var.a = 1;
                di6Var.p = -cn.M(56.0f);
                this.h.v0(di6Var);
            }
            int i6 = this.a;
            boolean z3 = ysbVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.a0;
                } else {
                    f2 = 0.0f;
                }
                qsbVar.setTranslationY(f2);
                if (ysbVar.d) {
                    f3 = this.a0;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.a0;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = qsbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    qsbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                qsbVar.d = ofFloat;
                ofFloat.addUpdateListener(new psb(qsbVar, (byte) 1));
                qsbVar.d.addListener(new rhb(qsbVar, (byte) 9));
                qsbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = qsbVar.d;
                k93 k93Var = kb.w;
                valueAnimator2.setInterpolator(k93Var);
                qsbVar.d.start();
                boolean z4 = ysbVar.d;
                int i8 = this.a0;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.b0 = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(k93Var).withEndAction(new jsb(this, (byte) 0)).start();
            }
            this.c0 = ysbVar.d;
        }
        un9Var.setPadding(0, 0, 0, qsbVar.getMeasuredHeight());
    }
}
