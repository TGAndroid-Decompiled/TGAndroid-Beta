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
public final class vlb extends FrameLayout implements View.OnClickListener, tw7 {
    public final ec5 E;
    public final i98 F;
    public boolean G;
    public de H;
    public long I;
    public String J;
    public final ArrayList K;
    public final ArrayList L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public float P;
    public ValueAnimator Q;
    public boolean R;
    public int S;
    public boolean T;
    public int U;
    public boolean V;
    public boolean W;
    public int a;
    public final bmb a0;
    public final kp6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final bi9 f;
    public final cc6 h;
    public final rlb n;
    public final tlb r;
    public final View s;
    public final l61 w;
    public final l61 x;
    public final plb y;

    public vlb(bmb bmbVar, Context context) {
        super(context);
        this.a0 = bmbVar;
        this.b = new kp6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = bmb.T1;
        ec5 ec5Var = new ec5(context, bmbVar.H0);
        this.E = ec5Var;
        plb plbVar = new plb(this, context, bmbVar.H0, new mlb(this, (byte) 4));
        this.y = plbVar;
        int i2 = p0c.b5;
        r1c.h(i2, bmbVar.H0, plbVar);
        plbVar.setOnSearchTextChange(new nlb(this, (byte) 3));
        i98 i98Var = new i98(context, bmbVar.H0);
        this.F = i98Var;
        i98Var.h = new mlb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, bm.M(56.0f) + bm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, n6f.e(-1, -1, 119));
        bi9 bi9Var = new bi9(context, bmbVar.H0);
        this.f = bi9Var;
        bi9Var.setClipToPadding(false);
        bi9Var.setTranslateSelector(true);
        rlb rlbVar = new rlb(this, context, bmbVar.H0, plbVar, new jg8(bmbVar, (byte) 2));
        this.n = rlbVar;
        bi9Var.setAdapter(rlbVar);
        rlbVar.h = bi9Var;
        cc6 cc6Var = new cc6();
        this.h = cc6Var;
        bi9Var.setLayoutManager(cc6Var);
        bi9Var.setOnScrollListener(new z62(this, (byte) 2));
        bi9Var.setOnItemClickListener(new n2a(this, context, (byte) 9));
        frameLayout.addView(bi9Var, n6f.c(-1.0f, -1));
        qlb qlbVar = new qlb(this);
        qlbVar.n(350L);
        qlbVar.o(a73.h);
        qlbVar.C = false;
        qlbVar.m = false;
        bi9Var.setItemAnimator(qlbVar);
        frameLayout.addView(plbVar, n6f.e(-1, -2, 55));
        frameLayout.addView(ec5Var, n6f.e(-1, 32, 55));
        addView(i98Var, n6f.e(-1, -2, 55));
        tlb tlbVar = new tlb(this, context);
        this.r = tlbVar;
        tlbVar.setClickable(true);
        tlbVar.setOrientation(1);
        tlbVar.setPadding(bm.M(10.0f) + bmbVar.s0, bm.M(10.0f), bm.M(10.0f) + bmbVar.s0, bm.M(10.0f));
        r1c.h(i2, bmbVar.H0, tlbVar);
        l61 l61Var = new l61(bmbVar.H0, context, true);
        this.w = l61Var;
        l61Var.setOnClickListener(new olb(this, (byte) 1));
        l61Var.f();
        tlbVar.addView(l61Var, n6f.r(-1, 48, 87));
        l61 l61Var2 = new l61(bmbVar.H0, context, false);
        this.x = l61Var2;
        l61Var2.setOnClickListener(new olb(this, (byte) 2));
        l61Var2.f();
        tlbVar.addView(l61Var2, n6f.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        r1c.h(i2, bmbVar.H0, view);
        addView(view, n6f.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(tlbVar, n6f.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = bm.M3(moc.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !nu9.t(" ", str, lowerCase)) {
                    String lowerCase2 = bm.M3(moc.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !nu9.t(" ", str, lowerCase2)) {
                        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
                        if (arrayList != null) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                TLRPC.TL_username tL_username = arrayList.get(i);
                                if (tL_username.active && bm.M3(tL_username.username).toLowerCase().startsWith(str)) {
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
                String lowerCase3 = bm.M3(chat.title).toLowerCase();
                if (!lowerCase3.startsWith(str) && !nu9.t(" ", str, lowerCase3)) {
                    String lowerCase4 = bm.M3(bf2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !nu9.t(" ", str, lowerCase4)) {
                        ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
                        if (arrayList2 != null) {
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                                if (tL_username2.active && bm.M3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = bmb.T1;
            arrayList.addAll(pk7.u1(this.a0.a).Q1().L);
            int i2 = 0;
            while (true) {
                kp6 kp6Var = this.b;
                if (i2 >= kp6Var.m()) {
                    break;
                }
                long j = kp6Var.j(i2);
                if (((Boolean) kp6Var.n(i2)).booleanValue()) {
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
        bmb bmbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(bmbVar.j1);
            hashMap.putAll(bmbVar.k1);
        } else if (i == 5) {
            arrayList.addAll(bmbVar.z1);
        } else if (i == 1) {
            int i3 = bmb.T1;
            ArrayList D0 = bmbVar.D0();
            for (int i4 = 0; i4 < D0.size(); i4 = odf.c(i4, 1, ((TLRPC.User) D0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(bmbVar.m1);
        } else if (i == 3) {
            arrayList.addAll(bmbVar.n1);
            hashMap.putAll(bmbVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        plb plbVar = this.y;
        plbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        plbVar.setVisibility(i2);
        plbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        bi9 bi9Var = this.f;
        if (i5 != 0) {
            bi9Var.B0(0);
        }
        bi9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -o40.d(150.0f, Math.min(bm.M(150.0f), this.y.L), 0);
        while (true) {
            bi9 bi9Var = this.f;
            if (i < bi9Var.getChildCount()) {
                View childAt = bi9Var.getChildAt(i);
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
        de deVar;
        if (i == xw7.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (deVar = this.H) != null && this.I == chatFull.id) {
            deVar.b(350L);
            this.H = null;
            this.I = -1L;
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
        bmb bmbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = bmb.T1;
                TLRPC.User Z1 = pk7.u1(bmbVar.a).Z1(Long.valueOf(j2));
                if (Z1 != null && !moc.D(Z1) && !Z1.bot && Z1.id != 777000 && j2 != 0) {
                    if (z && !Z1.contact) {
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
                int i5 = bmb.T1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bmbVar.H0, context);
                alertDialog$Builder.a.U = wi6.M0(2131744016, null);
                vu8.z(null, 2131752564, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = bmb.T1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, bmbVar.H0, context2);
            alertDialog$Builder2.a.U = wi6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(wi6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new ut0(this, j, arrayList, (byte) 10));
            vu8.z(null, 2131752564, alertDialog$Builder2, null);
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
        this.y.M = true;
    }

    public final void f(boolean z) {
        boolean z2;
        int i;
        int i2 = this.a;
        bmb bmbVar = this.a0;
        l61 l61Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        l61 l61Var2 = this.w;
        if (i2 == 0) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            l61Var2.c(0, z);
            if (bmbVar.B1) {
                l61Var2.i(wi6.M0(2131744032, null), z, true);
            } else if (bmbVar.P1) {
                l61Var2.i(wi6.M0(2131744032, null), z, true);
            } else {
                int i4 = bmbVar.y1;
                if (i4 == 1) {
                    if (bmbVar.A1) {
                        i = 2131744097;
                    } else {
                        i = 2131744036;
                    }
                    l61Var2.i(wi6.M0(i, null), z, true);
                } else {
                    l61Var2.i(wi6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            l61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            l61Var2.i(wi6.M0(2131744031, null), z, true);
            l61Var2.c(arrayList.size(), z);
            l61Var.setVisibility(8);
            return;
        }
        tlb tlbVar = this.r;
        if (i2 == 3) {
            int size = bmb.I0(arrayList, this.d).size();
            bmbVar.p1 = size;
            l61Var2.i(wi6.M0(2131744032, null), z, true);
            l61Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            tlbVar.a(z2, z);
            l61Var2.c(size, z);
            if (size > 0) {
                z3 = true;
            }
            l61Var2.setEnabled(z3);
            l61Var.setVisibility(8);
        } else if (i2 == 2) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                l61Var2.i(wi6.M0(2131744032, null), z, true);
                l61Var2.c(0, z);
            } else {
                l61Var2.i(wi6.M0(2131744037, null), z, true);
                l61Var2.c(arrayList.size(), z);
            }
            l61Var.setVisibility(8);
        } else if (i2 == 5) {
            l61Var2.setShowZero(true);
            l61Var2.setEnabled(!arrayList.isEmpty());
            l61Var2.c(arrayList.size(), z);
            l61Var.setVisibility(8);
        } else if (i2 == 6) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            l61Var2.i(wi6.M0(2131744031, null), z, true);
            int i5 = bmb.T1;
            yhb Q1 = pk7.u1(bmbVar.a).Q1();
            if (!Q1.O) {
                while (true) {
                    kp6 kp6Var = this.b;
                    if (i3 >= kp6Var.m()) {
                        break;
                    }
                    long j = kp6Var.j(i3);
                    ((Boolean) kp6Var.n(i3)).getClass();
                    Q1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                l61Var2.c(arrayList.size(), z);
            }
            l61Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = bmb.I0(bmbVar.j1, bmbVar.k1).size();
            bmbVar.l1 = size2;
            l61Var2.i(wi6.M0(2131744032, null), z, true);
            l61Var2.setShowZero(false);
            tlbVar.a(false, z);
            l61Var2.c(size2, z);
            l61Var2.setEnabled(true);
            l61Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int U;
        boolean z2;
        bmb bmbVar = this.a0;
        ArrayList arrayList2 = bmbVar.z1;
        HashMap hashMap = bmbVar.o1;
        ArrayList arrayList3 = bmbVar.n1;
        ArrayList arrayList4 = bmbVar.m1;
        HashMap hashMap2 = bmbVar.k1;
        ArrayList arrayList5 = bmbVar.j1;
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
        if (this.a == 3 && (bmbVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    bmbVar.D1 = i2;
                }
            } else {
                this.S = bmbVar.D1;
                bmbVar.D1 = 3;
            }
        }
        HashSet I0 = bmb.I0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            llb llbVar = (llb) arrayList.get(i3);
            if (llbVar != null) {
                byte b = llbVar.i;
                if (b > 0) {
                    if (bmbVar.D1 != b) {
                        z3 = false;
                    }
                    llbVar.k = z3;
                    llbVar.l = false;
                } else {
                    TLRPC.User user = llbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        llbVar.k = contains;
                        if (contains || !I0.contains(Long.valueOf(llbVar.g.id))) {
                            z3 = false;
                        }
                        llbVar.l = z3;
                    } else {
                        TLRPC.Chat chat = llbVar.h;
                        if (chat != null) {
                            llbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            llbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            bi9 bi9Var = this.f;
            if (i4 < bi9Var.getChildCount()) {
                View childAt = bi9Var.getChildAt(i4);
                if ((childAt instanceof amb) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                    llb llbVar2 = (llb) arrayList.get(U);
                    amb ambVar = (amb) childAt;
                    if (!llbVar2.k && !llbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    ambVar.c(z2, z);
                    TLRPC.Chat chat2 = llbVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (bmbVar.F0(chat2) > 200) {
                            f = 0.3f;
                        }
                        ambVar.b(z, f);
                    } else {
                        if (llbVar2.l && !llbVar2.k) {
                            f = 0.5f;
                        }
                        ambVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vlb.h(boolean):void");
    }

    public final void i(boolean z) {
        ec5 ec5Var = this.E;
        if (ec5Var == null) {
            return;
        }
        if (bmb.I0(this.c, this.d).size() > 0) {
            ec5Var.a(wi6.M0(2131743107, null), new olb(this, (byte) 0));
        } else if (z) {
            ec5Var.setRightText(null);
        } else {
            mj mjVar = ec5Var.b;
            mjVar.c(null, false, true);
            mjVar.setOnClickListener(null);
            mjVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        plb plbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        HashSet I0 = bmb.I0(this.c, this.d);
        int i = this.a;
        bmb bmbVar = this.a0;
        if (i == 3) {
            bmbVar.p1 = I0.size();
        } else if (i == 4) {
            bmbVar.l1 = I0.size();
        }
        pk7 u1 = pk7.u1(bmbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            plbVar = this.y;
            ArrayList arrayList4 = plbVar.e;
            arrayList = plbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            wj5 wj5Var = (wj5) arrayList.get(i2);
            if (!I0.contains(Long.valueOf(wj5Var.getUid()))) {
                arrayList2.add(wj5Var);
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
                    if (((wj5) arrayList.get(i3)).getUid() != longValue) {
                        i3++;
                    }
                } else {
                    if (longValue >= 0) {
                        M0 = u1.Z1(l);
                    } else {
                        M0 = u1.M0(l);
                    }
                    Object obj = M0;
                    if (obj != null) {
                        wj5 wj5Var2 = new wj5(getContext(), obj, null, true, bmbVar.H0);
                        wj5Var2.setOnClickListener(this);
                        arrayList3.add(wj5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        wda wdaVar = plbVar.d;
        ArrayList arrayList5 = wdaVar.e;
        ArrayList arrayList6 = wdaVar.d;
        ArrayList arrayList7 = wdaVar.f;
        ylb ylbVar = (ylb) wdaVar.n;
        ylbVar.I = true;
        ArrayList arrayList8 = ylbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = wdaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((wj5) arrayList2.get(i4)).setOnClickListener(null);
        }
        wdaVar.c();
        if (z) {
            wdaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            wdaVar.b = animatorSet;
            animatorSet.addListener(new xlb(wdaVar, arrayList2, (byte) 0));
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
                wj5 wj5Var3 = (wj5) arrayList2.get(i5);
                arrayList5.add(wj5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(wj5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(wj5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(wj5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                wj5 wj5Var4 = (wj5) arrayList3.get(i6);
                arrayList6.add(wj5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(wj5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(wj5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(wj5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                wdaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            wdaVar.b = null;
            wdaVar.c = false;
            ylbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            wdaVar.addView((View) arrayList3.get(i8));
        }
        wdaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        float f = 1.0f;
        plb plbVar = this.y;
        if (!z && !this.V && getTranslationX() == 0.0f) {
            if (!this.O || Math.abs(this.P - c) > 1.0f) {
                this.O = true;
                ValueAnimator valueAnimator = this.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Q = null;
                }
                float translationY = plbVar.getTranslationY();
                this.P = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.Q = ofFloat;
                ofFloat.addUpdateListener(new bca(this, (byte) 29));
                this.Q.addListener(new eeb(this, (byte) 6));
                this.Q.setInterpolator(new LinearInterpolator());
                this.Q.setDuration(180L);
                this.Q.start();
            }
        } else {
            this.O = false;
            ValueAnimator valueAnimator2 = this.Q;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.Q = null;
            }
            plbVar.setTranslationY(c);
        }
        boolean z3 = this.G;
        i98 i98Var = this.F;
        if (!z3) {
            i98Var.setVisibility(8);
            return;
        }
        i98Var.setVisibility(0);
        float f2 = -i98Var.getHeight();
        int i = 0;
        while (true) {
            bi9 bi9Var = this.f;
            if (i < bi9Var.getChildCount()) {
                View childAt = bi9Var.getChildAt(i);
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
        if (this.R != z2) {
            this.R = z2;
            pe0 pe0Var = (pe0) i98Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            pe0Var.c(true, f);
        }
        i98Var.setTranslationY(Math.max(bm.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = bmb.T1;
        xw7.f(this.a0.a).b(this, xw7.V);
    }

    @Override
    public final void onClick(View view) {
        plb plbVar = this.y;
        if (!plbVar.e.contains(view)) {
            return;
        }
        wj5 wj5Var = (wj5) view;
        if (wj5Var.E) {
            plbVar.f = null;
            wda wdaVar = plbVar.d;
            ylb ylbVar = (ylb) wdaVar.n;
            ylbVar.I = true;
            ylbVar.e.remove(wj5Var);
            wj5Var.setOnClickListener(null);
            wdaVar.c();
            wdaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            wdaVar.b = animatorSet;
            animatorSet.addListener(new sa8((Object) wdaVar, (Object) wj5Var, (byte) 20));
            ArrayList arrayList = wdaVar.h;
            arrayList.clear();
            arrayList.add(wj5Var);
            ArrayList arrayList2 = wdaVar.d;
            arrayList2.clear();
            wdaVar.e.clear();
            arrayList2.add(wj5Var);
            ArrayList arrayList3 = wdaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(wj5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(wj5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(wj5Var, View.ALPHA, 1.0f, 0.0f));
            wdaVar.requestLayout();
            long uid = wj5Var.getUid();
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
            wj5 wj5Var2 = plbVar.f;
            if (wj5Var2 != null) {
                wj5Var2.a();
                plbVar.f = null;
            }
            plbVar.f = wj5Var;
            wj5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = bmb.T1;
        xw7.f(this.a0.a).n(this, xw7.V);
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
        int i3 = bmb.T1;
        bmb bmbVar = this.a0;
        int i4 = bmbVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        int i5 = bm.m;
        if (this.a == 0) {
            M = 0;
        } else {
            M = bm.M(56.0f);
        }
        this.e.setPadding(0, i5 + M, 0, 0);
        boolean z = this.W;
        boolean z2 = bmbVar.d;
        tlb tlbVar = this.r;
        bi9 bi9Var = this.f;
        if (z != z2) {
            float c = c();
            if (bmbVar.d && c + Math.min(bm.M(150.0f), this.y.L) > bi9Var.getPaddingTop()) {
                ec6 ec6Var = new ec6(getContext(), 2, 0.7f);
                ec6Var.a = 1;
                ec6Var.p = -bm.M(56.0f);
                this.h.v0(ec6Var);
            }
            int i6 = this.a;
            boolean z3 = bmbVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.U;
                } else {
                    f2 = 0.0f;
                }
                tlbVar.setTranslationY(f2);
                if (bmbVar.d) {
                    f3 = this.U;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.U;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = tlbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    tlbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                tlbVar.d = ofFloat;
                ofFloat.addUpdateListener(new slb(tlbVar, (byte) 1));
                tlbVar.d.addListener(new eeb(tlbVar, (byte) 7));
                tlbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = tlbVar.d;
                a73 a73Var = kb.w;
                valueAnimator2.setInterpolator(a73Var);
                tlbVar.d.start();
                boolean z4 = bmbVar.d;
                int i8 = this.U;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(a73Var).withEndAction(new mlb(this, (byte) 0)).start();
            }
            this.W = bmbVar.d;
        }
        bi9Var.setPadding(0, 0, 0, tlbVar.getMeasuredHeight());
    }
}
