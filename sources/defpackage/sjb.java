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
public final class sjb extends FrameLayout implements View.OnClickListener, nv7 {
    public final ub5 E;
    public final o78 F;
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
    public final yjb a0;
    public final to6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final dg9 f;
    public final nb6 h;
    public final ojb n;
    public final qjb r;
    public final View s;
    public final o61 w;
    public final o61 x;
    public final mjb y;

    public sjb(yjb yjbVar, Context context) {
        super(context);
        this.a0 = yjbVar;
        this.b = new to6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = yjb.T1;
        ub5 ub5Var = new ub5(context, yjbVar.H0);
        this.E = ub5Var;
        mjb mjbVar = new mjb(this, context, yjbVar.H0, new jjb(this, (byte) 4));
        this.y = mjbVar;
        int i2 = cyb.b5;
        ezb.h(i2, yjbVar.H0, mjbVar);
        mjbVar.setOnSearchTextChange(new kjb(this, (byte) 3));
        o78 o78Var = new o78(context, yjbVar.H0);
        this.F = o78Var;
        o78Var.h = new jjb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, bm.M(56.0f) + bm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, h3f.e(-1, -1, 119));
        dg9 dg9Var = new dg9(context, yjbVar.H0);
        this.f = dg9Var;
        dg9Var.setClipToPadding(false);
        dg9Var.setTranslateSelector(true);
        ojb ojbVar = new ojb(this, context, yjbVar.H0, mjbVar, new se8(yjbVar, (byte) 2));
        this.n = ojbVar;
        dg9Var.setAdapter(ojbVar);
        ojbVar.h = dg9Var;
        nb6 nb6Var = new nb6();
        this.h = nb6Var;
        dg9Var.setLayoutManager(nb6Var);
        dg9Var.setOnScrollListener(new e72(this, (byte) 2));
        dg9Var.setOnItemClickListener(new x0a(this, context, (byte) 9));
        frameLayout.addView(dg9Var, h3f.c(-1.0f, -1));
        njb njbVar = new njb(this);
        njbVar.n(350L);
        njbVar.o(f73.h);
        njbVar.C = false;
        njbVar.m = false;
        dg9Var.setItemAnimator(njbVar);
        frameLayout.addView(mjbVar, h3f.e(-1, -2, 55));
        frameLayout.addView(ub5Var, h3f.e(-1, 32, 55));
        addView(o78Var, h3f.e(-1, -2, 55));
        qjb qjbVar = new qjb(this, context);
        this.r = qjbVar;
        qjbVar.setClickable(true);
        qjbVar.setOrientation(1);
        qjbVar.setPadding(bm.M(10.0f) + yjbVar.s0, bm.M(10.0f), bm.M(10.0f) + yjbVar.s0, bm.M(10.0f));
        ezb.h(i2, yjbVar.H0, qjbVar);
        o61 o61Var = new o61(yjbVar.H0, context, true);
        this.w = o61Var;
        o61Var.setOnClickListener(new ljb(this, (byte) 1));
        o61Var.f();
        qjbVar.addView(o61Var, h3f.r(-1, 48, 87));
        o61 o61Var2 = new o61(yjbVar.H0, context, false);
        this.x = o61Var2;
        o61Var2.setOnClickListener(new ljb(this, (byte) 2));
        o61Var2.f();
        qjbVar.addView(o61Var2, h3f.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        ezb.h(i2, yjbVar.H0, view);
        addView(view, h3f.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(qjbVar, h3f.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = bm.L3(rlc.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !ps9.s(" ", str, lowerCase)) {
                    String lowerCase2 = bm.L3(rlc.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !ps9.s(" ", str, lowerCase2)) {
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
                if (!lowerCase3.startsWith(str) && !ps9.s(" ", str, lowerCase3)) {
                    String lowerCase4 = bm.L3(bf2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !ps9.s(" ", str, lowerCase4)) {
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
            int i = yjb.T1;
            arrayList.addAll(lj7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                to6 to6Var = this.b;
                if (i2 >= to6Var.m()) {
                    break;
                }
                long j = to6Var.j(i2);
                if (((Boolean) to6Var.n(i2)).booleanValue()) {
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
        yjb yjbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(yjbVar.j1);
            hashMap.putAll(yjbVar.k1);
        } else if (i == 5) {
            arrayList.addAll(yjbVar.z1);
        } else if (i == 1) {
            int i3 = yjb.T1;
            ArrayList C0 = yjbVar.C0();
            for (int i4 = 0; i4 < C0.size(); i4 = caf.c(i4, 1, ((TLRPC.User) C0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(yjbVar.m1);
        } else if (i == 3) {
            arrayList.addAll(yjbVar.n1);
            hashMap.putAll(yjbVar.o1);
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
        mjbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        dg9 dg9Var = this.f;
        if (i5 != 0) {
            dg9Var.A0(0);
        }
        dg9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -o40.d(150.0f, Math.min(bm.M(150.0f), this.y.L), 0);
        while (true) {
            dg9 dg9Var = this.f;
            if (i < dg9Var.getChildCount()) {
                View childAt = dg9Var.getChildAt(i);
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
        if (i == rv7.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (deVar = this.H) != null && this.I == chatFull.id) {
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
        yjb yjbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = yjb.T1;
                TLRPC.User X1 = lj7.s1(yjbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !rlc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
                int i5 = yjb.T1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yjbVar.H0, context);
                alertDialog$Builder.a.U = hi6.M0(2131744095, null);
                ct8.z(null, 2131752564, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = yjb.T1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, yjbVar.H0, context2);
            alertDialog$Builder2.a.U = hi6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(hi6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new yt0(this, j, arrayList, (byte) 10));
            ct8.z(null, 2131752564, alertDialog$Builder2, null);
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
        yjb yjbVar = this.a0;
        o61 o61Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        o61 o61Var2 = this.w;
        if (i2 == 0) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            o61Var2.c(0, z);
            if (yjbVar.B1) {
                o61Var2.i(hi6.M0(2131744111, null), z, true);
            } else if (yjbVar.P1) {
                o61Var2.i(hi6.M0(2131744111, null), z, true);
            } else {
                int i4 = yjbVar.y1;
                if (i4 == 1) {
                    if (yjbVar.A1) {
                        i = 2131744176;
                    } else {
                        i = 2131744115;
                    }
                    o61Var2.i(hi6.M0(i, null), z, true);
                } else {
                    o61Var2.i(hi6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            o61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            o61Var2.i(hi6.M0(2131744110, null), z, true);
            o61Var2.c(arrayList.size(), z);
            o61Var.setVisibility(8);
            return;
        }
        qjb qjbVar = this.r;
        if (i2 == 3) {
            int size = yjb.H0(arrayList, this.d).size();
            yjbVar.p1 = size;
            o61Var2.i(hi6.M0(2131744111, null), z, true);
            o61Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            qjbVar.a(z2, z);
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
                o61Var2.i(hi6.M0(2131744111, null), z, true);
                o61Var2.c(0, z);
            } else {
                o61Var2.i(hi6.M0(2131744116, null), z, true);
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
            o61Var2.i(hi6.M0(2131744110, null), z, true);
            int i5 = yjb.T1;
            bgb O1 = lj7.s1(yjbVar.a).O1();
            if (!O1.O) {
                while (true) {
                    to6 to6Var = this.b;
                    if (i3 >= to6Var.m()) {
                        break;
                    }
                    long j = to6Var.j(i3);
                    ((Boolean) to6Var.n(i3)).getClass();
                    O1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                o61Var2.c(arrayList.size(), z);
            }
            o61Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = yjb.H0(yjbVar.j1, yjbVar.k1).size();
            yjbVar.l1 = size2;
            o61Var2.i(hi6.M0(2131744111, null), z, true);
            o61Var2.setShowZero(false);
            qjbVar.a(false, z);
            o61Var2.c(size2, z);
            o61Var2.setEnabled(true);
            o61Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int T;
        boolean z2;
        yjb yjbVar = this.a0;
        ArrayList arrayList2 = yjbVar.z1;
        HashMap hashMap = yjbVar.o1;
        ArrayList arrayList3 = yjbVar.n1;
        ArrayList arrayList4 = yjbVar.m1;
        HashMap hashMap2 = yjbVar.k1;
        ArrayList arrayList5 = yjbVar.j1;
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
        if (this.a == 3 && (yjbVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    yjbVar.D1 = i2;
                }
            } else {
                this.S = yjbVar.D1;
                yjbVar.D1 = 3;
            }
        }
        HashSet H0 = yjb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            ijb ijbVar = (ijb) arrayList.get(i3);
            if (ijbVar != null) {
                byte b = ijbVar.i;
                if (b > 0) {
                    if (yjbVar.D1 != b) {
                        z3 = false;
                    }
                    ijbVar.k = z3;
                    ijbVar.l = false;
                } else {
                    TLRPC.User user = ijbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        ijbVar.k = contains;
                        if (contains || !H0.contains(Long.valueOf(ijbVar.g.id))) {
                            z3 = false;
                        }
                        ijbVar.l = z3;
                    } else {
                        TLRPC.Chat chat = ijbVar.h;
                        if (chat != null) {
                            ijbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            ijbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            dg9 dg9Var = this.f;
            if (i4 < dg9Var.getChildCount()) {
                View childAt = dg9Var.getChildAt(i4);
                if ((childAt instanceof xjb) && (T = RecyclerView.T(childAt)) >= 0 && T < arrayList.size()) {
                    ijb ijbVar2 = (ijb) arrayList.get(T);
                    xjb xjbVar = (xjb) childAt;
                    if (!ijbVar2.k && !ijbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    xjbVar.c(z2, z);
                    TLRPC.Chat chat2 = ijbVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (yjbVar.E0(chat2) > 200) {
                            f = 0.3f;
                        }
                        xjbVar.b(z, f);
                    } else {
                        if (ijbVar2.l && !ijbVar2.k) {
                            f = 0.5f;
                        }
                        xjbVar.b(z, f);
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
        ub5 ub5Var = this.E;
        if (ub5Var == null) {
            return;
        }
        if (yjb.H0(this.c, this.d).size() > 0) {
            ub5Var.a(hi6.M0(2131743188, null), new ljb(this, (byte) 0));
        } else if (z) {
            ub5Var.setRightText(null);
        } else {
            mj mjVar = ub5Var.b;
            mjVar.c(null, false, true);
            mjVar.setOnClickListener(null);
            mjVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        mjb mjbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        HashSet H0 = yjb.H0(this.c, this.d);
        int i = this.a;
        yjb yjbVar = this.a0;
        if (i == 3) {
            yjbVar.p1 = H0.size();
        } else if (i == 4) {
            yjbVar.l1 = H0.size();
        }
        lj7 s1 = lj7.s1(yjbVar.a);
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
            ij5 ij5Var = (ij5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(ij5Var.getUid()))) {
                arrayList2.add(ij5Var);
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
                    if (((ij5) arrayList.get(i3)).getUid() != longValue) {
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
                        ij5 ij5Var2 = new ij5(getContext(), obj, null, true, yjbVar.H0);
                        ij5Var2.setOnClickListener(this);
                        arrayList3.add(ij5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        yba ybaVar = mjbVar.d;
        ArrayList arrayList5 = ybaVar.e;
        ArrayList arrayList6 = ybaVar.d;
        ArrayList arrayList7 = ybaVar.f;
        vjb vjbVar = (vjb) ybaVar.n;
        vjbVar.I = true;
        ArrayList arrayList8 = vjbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = ybaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((ij5) arrayList2.get(i4)).setOnClickListener(null);
        }
        ybaVar.c();
        if (z) {
            ybaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            ybaVar.b = animatorSet;
            animatorSet.addListener(new ujb(ybaVar, arrayList2, (byte) 0));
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
                ij5 ij5Var3 = (ij5) arrayList2.get(i5);
                arrayList5.add(ij5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(ij5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ij5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ij5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                ij5 ij5Var4 = (ij5) arrayList3.get(i6);
                arrayList6.add(ij5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(ij5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ij5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ij5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                ybaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            ybaVar.b = null;
            ybaVar.c = false;
            vjbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            ybaVar.addView((View) arrayList3.get(i8));
        }
        ybaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        float f = 1.0f;
        mjb mjbVar = this.y;
        if (!z && !this.V && getTranslationX() == 0.0f) {
            if (!this.O || Math.abs(this.P - c) > 1.0f) {
                this.O = true;
                ValueAnimator valueAnimator = this.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Q = null;
                }
                float translationY = mjbVar.getTranslationY();
                this.P = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.Q = ofFloat;
                ofFloat.addUpdateListener(new daa(this, (byte) 29));
                this.Q.addListener(new hcb(this, (byte) 6));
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
            mjbVar.setTranslationY(c);
        }
        boolean z3 = this.G;
        o78 o78Var = this.F;
        if (!z3) {
            o78Var.setVisibility(8);
            return;
        }
        o78Var.setVisibility(0);
        float f2 = -o78Var.getHeight();
        int i = 0;
        while (true) {
            dg9 dg9Var = this.f;
            if (i < dg9Var.getChildCount()) {
                View childAt = dg9Var.getChildAt(i);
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
            pe0 pe0Var = (pe0) o78Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            pe0Var.c(true, f);
        }
        o78Var.setTranslationY(Math.max(bm.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = yjb.T1;
        rv7.f(this.a0.a).b(this, rv7.V);
    }

    @Override
    public final void onClick(View view) {
        mjb mjbVar = this.y;
        if (!mjbVar.e.contains(view)) {
            return;
        }
        ij5 ij5Var = (ij5) view;
        if (ij5Var.E) {
            mjbVar.f = null;
            yba ybaVar = mjbVar.d;
            vjb vjbVar = (vjb) ybaVar.n;
            vjbVar.I = true;
            vjbVar.e.remove(ij5Var);
            ij5Var.setOnClickListener(null);
            ybaVar.c();
            ybaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            ybaVar.b = animatorSet;
            animatorSet.addListener(new z88((Object) ybaVar, (Object) ij5Var, (byte) 20));
            ArrayList arrayList = ybaVar.h;
            arrayList.clear();
            arrayList.add(ij5Var);
            ArrayList arrayList2 = ybaVar.d;
            arrayList2.clear();
            ybaVar.e.clear();
            arrayList2.add(ij5Var);
            ArrayList arrayList3 = ybaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(ij5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ij5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ij5Var, View.ALPHA, 1.0f, 0.0f));
            ybaVar.requestLayout();
            long uid = ij5Var.getUid();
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
            ij5 ij5Var2 = mjbVar.f;
            if (ij5Var2 != null) {
                ij5Var2.a();
                mjbVar.f = null;
            }
            mjbVar.f = ij5Var;
            ij5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = yjb.T1;
        rv7.f(this.a0.a).n(this, rv7.V);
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
        int i3 = yjb.T1;
        yjb yjbVar = this.a0;
        int i4 = yjbVar.e;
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
        boolean z2 = yjbVar.d;
        qjb qjbVar = this.r;
        dg9 dg9Var = this.f;
        if (z != z2) {
            float c = c();
            if (yjbVar.d && c + Math.min(bm.M(150.0f), this.y.L) > dg9Var.getPaddingTop()) {
                pb6 pb6Var = new pb6(getContext(), 2, 0.7f);
                pb6Var.a = 1;
                pb6Var.p = -bm.M(56.0f);
                this.h.v0(pb6Var);
            }
            int i6 = this.a;
            boolean z3 = yjbVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.U;
                } else {
                    f2 = 0.0f;
                }
                qjbVar.setTranslationY(f2);
                if (yjbVar.d) {
                    f3 = this.U;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.U;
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
                qjbVar.d.addListener(new hcb(qjbVar, (byte) 7));
                qjbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = qjbVar.d;
                f73 f73Var = kb.w;
                valueAnimator2.setInterpolator(f73Var);
                qjbVar.d.start();
                boolean z4 = yjbVar.d;
                int i8 = this.U;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(f73Var).withEndAction(new jjb(this, (byte) 0)).start();
            }
            this.W = yjbVar.d;
        }
        dg9Var.setPadding(0, 0, 0, qjbVar.getMeasuredHeight());
    }
}
