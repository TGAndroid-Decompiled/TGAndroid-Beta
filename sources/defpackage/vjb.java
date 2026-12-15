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
public final class vjb extends FrameLayout implements View.OnClickListener, ov7 {
    public final vb5 E;
    public final p78 F;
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
    public final bkb a0;
    public final uo6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final eg9 f;
    public final ob6 h;
    public final rjb n;
    public final tjb r;
    public final View s;
    public final o61 w;
    public final o61 x;
    public final pjb y;

    public vjb(bkb bkbVar, Context context) {
        super(context);
        this.a0 = bkbVar;
        this.b = new uo6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = bkb.T1;
        vb5 vb5Var = new vb5(context, bkbVar.H0);
        this.E = vb5Var;
        pjb pjbVar = new pjb(this, context, bkbVar.H0, new mjb(this, (byte) 4));
        this.y = pjbVar;
        int i2 = eyb.b5;
        gzb.h(i2, bkbVar.H0, pjbVar);
        pjbVar.setOnSearchTextChange(new njb(this, (byte) 3));
        p78 p78Var = new p78(context, bkbVar.H0);
        this.F = p78Var;
        p78Var.h = new mjb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, bm.M(56.0f) + bm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, j3f.e(-1, -1, 119));
        eg9 eg9Var = new eg9(context, bkbVar.H0);
        this.f = eg9Var;
        eg9Var.setClipToPadding(false);
        eg9Var.setTranslateSelector(true);
        rjb rjbVar = new rjb(this, context, bkbVar.H0, pjbVar, new te8(bkbVar, (byte) 2));
        this.n = rjbVar;
        eg9Var.setAdapter(rjbVar);
        rjbVar.h = eg9Var;
        ob6 ob6Var = new ob6();
        this.h = ob6Var;
        eg9Var.setLayoutManager(ob6Var);
        eg9Var.setOnScrollListener(new e72(this, (byte) 2));
        eg9Var.setOnItemClickListener(new y0a(this, context, (byte) 9));
        frameLayout.addView(eg9Var, j3f.c(-1.0f, -1));
        qjb qjbVar = new qjb(this);
        qjbVar.n(350L);
        qjbVar.o(f73.h);
        qjbVar.C = false;
        qjbVar.m = false;
        eg9Var.setItemAnimator(qjbVar);
        frameLayout.addView(pjbVar, j3f.e(-1, -2, 55));
        frameLayout.addView(vb5Var, j3f.e(-1, 32, 55));
        addView(p78Var, j3f.e(-1, -2, 55));
        tjb tjbVar = new tjb(this, context);
        this.r = tjbVar;
        tjbVar.setClickable(true);
        tjbVar.setOrientation(1);
        tjbVar.setPadding(bm.M(10.0f) + bkbVar.s0, bm.M(10.0f), bm.M(10.0f) + bkbVar.s0, bm.M(10.0f));
        gzb.h(i2, bkbVar.H0, tjbVar);
        o61 o61Var = new o61(bkbVar.H0, context, true);
        this.w = o61Var;
        o61Var.setOnClickListener(new ojb(this, (byte) 1));
        o61Var.f();
        tjbVar.addView(o61Var, j3f.r(-1, 48, 87));
        o61 o61Var2 = new o61(bkbVar.H0, context, false);
        this.x = o61Var2;
        o61Var2.setOnClickListener(new ojb(this, (byte) 2));
        o61Var2.f();
        tjbVar.addView(o61Var2, j3f.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        gzb.h(i2, bkbVar.H0, view);
        addView(view, j3f.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(tjbVar, j3f.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = bm.L3(tlc.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !qs9.s(" ", str, lowerCase)) {
                    String lowerCase2 = bm.L3(tlc.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !qs9.s(" ", str, lowerCase2)) {
                        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
                        if (arrayList != null) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                TLRPC.TL_username tL_username = arrayList.get(i);
                                if (tL_username.active && bm.L3(tL_username.username).toLowerCase().startsWith(str)) {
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
                String lowerCase3 = bm.L3(chat.title).toLowerCase();
                if (!lowerCase3.startsWith(str) && !qs9.s(" ", str, lowerCase3)) {
                    String lowerCase4 = bm.L3(bf2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !qs9.s(" ", str, lowerCase4)) {
                        ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
                        if (arrayList2 != null) {
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                                if (tL_username2.active && bm.L3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = bkb.T1;
            arrayList.addAll(mj7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                uo6 uo6Var = this.b;
                if (i2 >= uo6Var.m()) {
                    break;
                }
                long j = uo6Var.j(i2);
                if (((Boolean) uo6Var.n(i2)).booleanValue()) {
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
        bkb bkbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(bkbVar.j1);
            hashMap.putAll(bkbVar.k1);
        } else if (i == 5) {
            arrayList.addAll(bkbVar.z1);
        } else if (i == 1) {
            int i3 = bkb.T1;
            ArrayList C0 = bkbVar.C0();
            for (int i4 = 0; i4 < C0.size(); i4 = eaf.c(i4, 1, ((TLRPC.User) C0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(bkbVar.m1);
        } else if (i == 3) {
            arrayList.addAll(bkbVar.n1);
            hashMap.putAll(bkbVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        pjb pjbVar = this.y;
        pjbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        pjbVar.setVisibility(i2);
        pjbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        eg9 eg9Var = this.f;
        if (i5 != 0) {
            eg9Var.A0(0);
        }
        eg9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -o40.d(150.0f, Math.min(bm.M(150.0f), this.y.L), 0);
        while (true) {
            eg9 eg9Var = this.f;
            if (i < eg9Var.getChildCount()) {
                View childAt = eg9Var.getChildAt(i);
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
        if (i == sv7.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (deVar = this.H) != null && this.I == chatFull.id) {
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
        bkb bkbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = bkb.T1;
                TLRPC.User X1 = mj7.s1(bkbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !tlc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
                    if (z && !X1.contact) {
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
                int i5 = bkb.T1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bkbVar.H0, context);
                alertDialog$Builder.a.U = ii6.M0(2131744095, null);
                dt8.z(null, 2131752564, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = bkb.T1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, bkbVar.H0, context2);
            alertDialog$Builder2.a.U = ii6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(ii6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new yt0(this, j, arrayList, (byte) 10));
            dt8.z(null, 2131752564, alertDialog$Builder2, null);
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
        bkb bkbVar = this.a0;
        o61 o61Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        o61 o61Var2 = this.w;
        if (i2 == 0) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            o61Var2.c(0, z);
            if (bkbVar.B1) {
                o61Var2.i(ii6.M0(2131744111, null), z, true);
            } else if (bkbVar.P1) {
                o61Var2.i(ii6.M0(2131744111, null), z, true);
            } else {
                int i4 = bkbVar.y1;
                if (i4 == 1) {
                    if (bkbVar.A1) {
                        i = 2131744176;
                    } else {
                        i = 2131744115;
                    }
                    o61Var2.i(ii6.M0(i, null), z, true);
                } else {
                    o61Var2.i(ii6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            o61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            o61Var2.i(ii6.M0(2131744110, null), z, true);
            o61Var2.c(arrayList.size(), z);
            o61Var.setVisibility(8);
            return;
        }
        tjb tjbVar = this.r;
        if (i2 == 3) {
            int size = bkb.H0(arrayList, this.d).size();
            bkbVar.p1 = size;
            o61Var2.i(ii6.M0(2131744111, null), z, true);
            o61Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            tjbVar.a(z2, z);
            o61Var2.c(size, z);
            if (size > 0) {
                z3 = true;
            }
            o61Var2.setEnabled(z3);
            o61Var.setVisibility(8);
        } else if (i2 == 2) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                o61Var2.i(ii6.M0(2131744111, null), z, true);
                o61Var2.c(0, z);
            } else {
                o61Var2.i(ii6.M0(2131744116, null), z, true);
                o61Var2.c(arrayList.size(), z);
            }
            o61Var.setVisibility(8);
        } else if (i2 == 5) {
            o61Var2.setShowZero(true);
            o61Var2.setEnabled(!arrayList.isEmpty());
            o61Var2.c(arrayList.size(), z);
            o61Var.setVisibility(8);
        } else if (i2 == 6) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            o61Var2.i(ii6.M0(2131744110, null), z, true);
            int i5 = bkb.T1;
            cgb O1 = mj7.s1(bkbVar.a).O1();
            if (!O1.O) {
                while (true) {
                    uo6 uo6Var = this.b;
                    if (i3 >= uo6Var.m()) {
                        break;
                    }
                    long j = uo6Var.j(i3);
                    ((Boolean) uo6Var.n(i3)).getClass();
                    O1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                o61Var2.c(arrayList.size(), z);
            }
            o61Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = bkb.H0(bkbVar.j1, bkbVar.k1).size();
            bkbVar.l1 = size2;
            o61Var2.i(ii6.M0(2131744111, null), z, true);
            o61Var2.setShowZero(false);
            tjbVar.a(false, z);
            o61Var2.c(size2, z);
            o61Var2.setEnabled(true);
            o61Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int T;
        boolean z2;
        bkb bkbVar = this.a0;
        ArrayList arrayList2 = bkbVar.z1;
        HashMap hashMap = bkbVar.o1;
        ArrayList arrayList3 = bkbVar.n1;
        ArrayList arrayList4 = bkbVar.m1;
        HashMap hashMap2 = bkbVar.k1;
        ArrayList arrayList5 = bkbVar.j1;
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
        if (this.a == 3 && (bkbVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    bkbVar.D1 = i2;
                }
            } else {
                this.S = bkbVar.D1;
                bkbVar.D1 = 3;
            }
        }
        HashSet H0 = bkb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            ljb ljbVar = (ljb) arrayList.get(i3);
            if (ljbVar != null) {
                byte b = ljbVar.i;
                if (b > 0) {
                    if (bkbVar.D1 != b) {
                        z3 = false;
                    }
                    ljbVar.k = z3;
                    ljbVar.l = false;
                } else {
                    TLRPC.User user = ljbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        ljbVar.k = contains;
                        if (contains || !H0.contains(Long.valueOf(ljbVar.g.id))) {
                            z3 = false;
                        }
                        ljbVar.l = z3;
                    } else {
                        TLRPC.Chat chat = ljbVar.h;
                        if (chat != null) {
                            ljbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            ljbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            eg9 eg9Var = this.f;
            if (i4 < eg9Var.getChildCount()) {
                View childAt = eg9Var.getChildAt(i4);
                if ((childAt instanceof akb) && (T = RecyclerView.T(childAt)) >= 0 && T < arrayList.size()) {
                    ljb ljbVar2 = (ljb) arrayList.get(T);
                    akb akbVar = (akb) childAt;
                    if (!ljbVar2.k && !ljbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    akbVar.c(z2, z);
                    TLRPC.Chat chat2 = ljbVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (bkbVar.E0(chat2) > 200) {
                            f = 0.3f;
                        }
                        akbVar.b(z, f);
                    } else {
                        if (ljbVar2.l && !ljbVar2.k) {
                            f = 0.5f;
                        }
                        akbVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vjb.h(boolean):void");
    }

    public final void i(boolean z) {
        vb5 vb5Var = this.E;
        if (vb5Var == null) {
            return;
        }
        if (bkb.H0(this.c, this.d).size() > 0) {
            vb5Var.a(ii6.M0(2131743188, null), new ojb(this, (byte) 0));
        } else if (z) {
            vb5Var.setRightText(null);
        } else {
            mj mjVar = vb5Var.b;
            mjVar.c(null, false, true);
            mjVar.setOnClickListener(null);
            mjVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        pjb pjbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        HashSet H0 = bkb.H0(this.c, this.d);
        int i = this.a;
        bkb bkbVar = this.a0;
        if (i == 3) {
            bkbVar.p1 = H0.size();
        } else if (i == 4) {
            bkbVar.l1 = H0.size();
        }
        mj7 s1 = mj7.s1(bkbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            pjbVar = this.y;
            ArrayList arrayList4 = pjbVar.e;
            arrayList = pjbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            jj5 jj5Var = (jj5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(jj5Var.getUid()))) {
                arrayList2.add(jj5Var);
            }
            i2++;
        }
        Iterator it = H0.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            int i3 = 0;
            while (true) {
                if (i3 < arrayList.size()) {
                    if (((jj5) arrayList.get(i3)).getUid() != longValue) {
                        i3++;
                    }
                } else {
                    if (longValue >= 0) {
                        M0 = s1.X1(l);
                    } else {
                        M0 = s1.M0(l);
                    }
                    Object obj = M0;
                    if (obj != null) {
                        jj5 jj5Var2 = new jj5(getContext(), obj, null, true, bkbVar.H0);
                        jj5Var2.setOnClickListener(this);
                        arrayList3.add(jj5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        zba zbaVar = pjbVar.d;
        ArrayList arrayList5 = zbaVar.e;
        ArrayList arrayList6 = zbaVar.d;
        ArrayList arrayList7 = zbaVar.f;
        yjb yjbVar = (yjb) zbaVar.n;
        yjbVar.I = true;
        ArrayList arrayList8 = yjbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = zbaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((jj5) arrayList2.get(i4)).setOnClickListener(null);
        }
        zbaVar.c();
        if (z) {
            zbaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            zbaVar.b = animatorSet;
            animatorSet.addListener(new xjb(zbaVar, arrayList2, (byte) 0));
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
                jj5 jj5Var3 = (jj5) arrayList2.get(i5);
                arrayList5.add(jj5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(jj5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(jj5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(jj5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                jj5 jj5Var4 = (jj5) arrayList3.get(i6);
                arrayList6.add(jj5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(jj5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(jj5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(jj5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                zbaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            zbaVar.b = null;
            zbaVar.c = false;
            yjbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            zbaVar.addView((View) arrayList3.get(i8));
        }
        zbaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        float f = 1.0f;
        pjb pjbVar = this.y;
        if (!z && !this.V && getTranslationX() == 0.0f) {
            if (!this.O || Math.abs(this.P - c) > 1.0f) {
                this.O = true;
                ValueAnimator valueAnimator = this.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Q = null;
                }
                float translationY = pjbVar.getTranslationY();
                this.P = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.Q = ofFloat;
                ofFloat.addUpdateListener(new eaa(this, (byte) 29));
                this.Q.addListener(new icb(this, (byte) 6));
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
            pjbVar.setTranslationY(c);
        }
        boolean z3 = this.G;
        p78 p78Var = this.F;
        if (!z3) {
            p78Var.setVisibility(8);
            return;
        }
        p78Var.setVisibility(0);
        float f2 = -p78Var.getHeight();
        int i = 0;
        while (true) {
            eg9 eg9Var = this.f;
            if (i < eg9Var.getChildCount()) {
                View childAt = eg9Var.getChildAt(i);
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
            pe0 pe0Var = (pe0) p78Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            pe0Var.c(true, f);
        }
        p78Var.setTranslationY(Math.max(bm.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = bkb.T1;
        sv7.f(this.a0.a).b(this, sv7.V);
    }

    @Override
    public final void onClick(View view) {
        pjb pjbVar = this.y;
        if (!pjbVar.e.contains(view)) {
            return;
        }
        jj5 jj5Var = (jj5) view;
        if (jj5Var.E) {
            pjbVar.f = null;
            zba zbaVar = pjbVar.d;
            yjb yjbVar = (yjb) zbaVar.n;
            yjbVar.I = true;
            yjbVar.e.remove(jj5Var);
            jj5Var.setOnClickListener(null);
            zbaVar.c();
            zbaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            zbaVar.b = animatorSet;
            animatorSet.addListener(new a98((Object) zbaVar, (Object) jj5Var, (byte) 20));
            ArrayList arrayList = zbaVar.h;
            arrayList.clear();
            arrayList.add(jj5Var);
            ArrayList arrayList2 = zbaVar.d;
            arrayList2.clear();
            zbaVar.e.clear();
            arrayList2.add(jj5Var);
            ArrayList arrayList3 = zbaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(jj5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(jj5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(jj5Var, View.ALPHA, 1.0f, 0.0f));
            zbaVar.requestLayout();
            long uid = jj5Var.getUid();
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
            jj5 jj5Var2 = pjbVar.f;
            if (jj5Var2 != null) {
                jj5Var2.a();
                pjbVar.f = null;
            }
            pjbVar.f = jj5Var;
            jj5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = bkb.T1;
        sv7.f(this.a0.a).n(this, sv7.V);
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
        int i3 = bkb.T1;
        bkb bkbVar = this.a0;
        int i4 = bkbVar.e;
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
        boolean z2 = bkbVar.d;
        tjb tjbVar = this.r;
        eg9 eg9Var = this.f;
        if (z != z2) {
            float c = c();
            if (bkbVar.d && c + Math.min(bm.M(150.0f), this.y.L) > eg9Var.getPaddingTop()) {
                qb6 qb6Var = new qb6(getContext(), 2, 0.7f);
                qb6Var.a = 1;
                qb6Var.p = -bm.M(56.0f);
                this.h.v0(qb6Var);
            }
            int i6 = this.a;
            boolean z3 = bkbVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.U;
                } else {
                    f2 = 0.0f;
                }
                tjbVar.setTranslationY(f2);
                if (bkbVar.d) {
                    f3 = this.U;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.U;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = tjbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    tjbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                tjbVar.d = ofFloat;
                ofFloat.addUpdateListener(new sjb(tjbVar, (byte) 1));
                tjbVar.d.addListener(new icb(tjbVar, (byte) 7));
                tjbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = tjbVar.d;
                f73 f73Var = kb.w;
                valueAnimator2.setInterpolator(f73Var);
                tjbVar.d.start();
                boolean z4 = bkbVar.d;
                int i8 = this.U;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(f73Var).withEndAction(new mjb(this, (byte) 0)).start();
            }
            this.W = bkbVar.d;
        }
        eg9Var.setPadding(0, 0, 0, tjbVar.getMeasuredHeight());
    }
}
