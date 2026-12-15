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
public final class ljb extends FrameLayout implements View.OnClickListener, kv7 {
    public final sb5 E;
    public final l78 F;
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
    public final rjb a0;
    public final ro6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final ag9 f;
    public final lb6 h;
    public final hjb n;
    public final jjb r;
    public final View s;
    public final o61 w;
    public final o61 x;
    public final fjb y;

    public ljb(rjb rjbVar, Context context) {
        super(context);
        this.a0 = rjbVar;
        this.b = new ro6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = rjb.T1;
        sb5 sb5Var = new sb5(context, rjbVar.H0);
        this.E = sb5Var;
        fjb fjbVar = new fjb(this, context, rjbVar.H0, new cjb(this, (byte) 4));
        this.y = fjbVar;
        int i2 = vxb.b5;
        xyb.h(i2, rjbVar.H0, fjbVar);
        fjbVar.setOnSearchTextChange(new djb(this, (byte) 3));
        l78 l78Var = new l78(context, rjbVar.H0);
        this.F = l78Var;
        l78Var.h = new cjb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, bm.M(56.0f) + bm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, x2f.e(-1, -1, 119));
        ag9 ag9Var = new ag9(context, rjbVar.H0);
        this.f = ag9Var;
        ag9Var.setClipToPadding(false);
        ag9Var.setTranslateSelector(true);
        hjb hjbVar = new hjb(this, context, rjbVar.H0, fjbVar, new pe8(rjbVar, (byte) 2));
        this.n = hjbVar;
        ag9Var.setAdapter(hjbVar);
        hjbVar.h = ag9Var;
        lb6 lb6Var = new lb6();
        this.h = lb6Var;
        ag9Var.setLayoutManager(lb6Var);
        ag9Var.setOnScrollListener(new e72(this, (byte) 2));
        ag9Var.setOnItemClickListener(new u0a(this, context, (byte) 9));
        frameLayout.addView(ag9Var, x2f.c(-1.0f, -1));
        gjb gjbVar = new gjb(this);
        gjbVar.n(350L);
        gjbVar.o(f73.h);
        gjbVar.C = false;
        gjbVar.m = false;
        ag9Var.setItemAnimator(gjbVar);
        frameLayout.addView(fjbVar, x2f.e(-1, -2, 55));
        frameLayout.addView(sb5Var, x2f.e(-1, 32, 55));
        addView(l78Var, x2f.e(-1, -2, 55));
        jjb jjbVar = new jjb(this, context);
        this.r = jjbVar;
        jjbVar.setClickable(true);
        jjbVar.setOrientation(1);
        jjbVar.setPadding(bm.M(10.0f) + rjbVar.s0, bm.M(10.0f), bm.M(10.0f) + rjbVar.s0, bm.M(10.0f));
        xyb.h(i2, rjbVar.H0, jjbVar);
        o61 o61Var = new o61(rjbVar.H0, context, true);
        this.w = o61Var;
        o61Var.setOnClickListener(new ejb(this, (byte) 1));
        o61Var.f();
        jjbVar.addView(o61Var, x2f.r(-1, 48, 87));
        o61 o61Var2 = new o61(rjbVar.H0, context, false);
        this.x = o61Var2;
        o61Var2.setOnClickListener(new ejb(this, (byte) 2));
        o61Var2.f();
        jjbVar.addView(o61Var2, x2f.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        xyb.h(i2, rjbVar.H0, view);
        addView(view, x2f.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(jjbVar, x2f.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = bm.L3(klc.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !ms9.s(" ", str, lowerCase)) {
                    String lowerCase2 = bm.L3(klc.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !ms9.s(" ", str, lowerCase2)) {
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
                if (!lowerCase3.startsWith(str) && !ms9.s(" ", str, lowerCase3)) {
                    String lowerCase4 = bm.L3(bf2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !ms9.s(" ", str, lowerCase4)) {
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
            int i = rjb.T1;
            arrayList.addAll(ij7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                ro6 ro6Var = this.b;
                if (i2 >= ro6Var.m()) {
                    break;
                }
                long j = ro6Var.j(i2);
                if (((Boolean) ro6Var.n(i2)).booleanValue()) {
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
        rjb rjbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(rjbVar.j1);
            hashMap.putAll(rjbVar.k1);
        } else if (i == 5) {
            arrayList.addAll(rjbVar.z1);
        } else if (i == 1) {
            int i3 = rjb.T1;
            ArrayList C0 = rjbVar.C0();
            for (int i4 = 0; i4 < C0.size(); i4 = s9f.c(i4, 1, ((TLRPC.User) C0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(rjbVar.m1);
        } else if (i == 3) {
            arrayList.addAll(rjbVar.n1);
            hashMap.putAll(rjbVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        fjb fjbVar = this.y;
        fjbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        fjbVar.setVisibility(i2);
        fjbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        ag9 ag9Var = this.f;
        if (i5 != 0) {
            ag9Var.A0(0);
        }
        ag9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -o40.d(150.0f, Math.min(bm.M(150.0f), this.y.L), 0);
        while (true) {
            ag9 ag9Var = this.f;
            if (i < ag9Var.getChildCount()) {
                View childAt = ag9Var.getChildAt(i);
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
        if (i == ov7.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (deVar = this.H) != null && this.I == chatFull.id) {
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
        rjb rjbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = rjb.T1;
                TLRPC.User X1 = ij7.s1(rjbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !klc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
                int i5 = rjb.T1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rjbVar.H0, context);
                alertDialog$Builder.a.U = fi6.M0(2131744095, null);
                zs8.z(null, 2131752564, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = rjb.T1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, rjbVar.H0, context2);
            alertDialog$Builder2.a.U = fi6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(fi6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new yt0(this, j, arrayList, (byte) 10));
            zs8.z(null, 2131752564, alertDialog$Builder2, null);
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
        rjb rjbVar = this.a0;
        o61 o61Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        o61 o61Var2 = this.w;
        if (i2 == 0) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            o61Var2.c(0, z);
            if (rjbVar.B1) {
                o61Var2.i(fi6.M0(2131744111, null), z, true);
            } else if (rjbVar.P1) {
                o61Var2.i(fi6.M0(2131744111, null), z, true);
            } else {
                int i4 = rjbVar.y1;
                if (i4 == 1) {
                    if (rjbVar.A1) {
                        i = 2131744176;
                    } else {
                        i = 2131744115;
                    }
                    o61Var2.i(fi6.M0(i, null), z, true);
                } else {
                    o61Var2.i(fi6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            o61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            o61Var2.i(fi6.M0(2131744110, null), z, true);
            o61Var2.c(arrayList.size(), z);
            o61Var.setVisibility(8);
            return;
        }
        jjb jjbVar = this.r;
        if (i2 == 3) {
            int size = rjb.H0(arrayList, this.d).size();
            rjbVar.p1 = size;
            o61Var2.i(fi6.M0(2131744111, null), z, true);
            o61Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            jjbVar.a(z2, z);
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
                o61Var2.i(fi6.M0(2131744111, null), z, true);
                o61Var2.c(0, z);
            } else {
                o61Var2.i(fi6.M0(2131744116, null), z, true);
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
            o61Var2.i(fi6.M0(2131744110, null), z, true);
            int i5 = rjb.T1;
            yfb O1 = ij7.s1(rjbVar.a).O1();
            if (!O1.O) {
                while (true) {
                    ro6 ro6Var = this.b;
                    if (i3 >= ro6Var.m()) {
                        break;
                    }
                    long j = ro6Var.j(i3);
                    ((Boolean) ro6Var.n(i3)).getClass();
                    O1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                o61Var2.c(arrayList.size(), z);
            }
            o61Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = rjb.H0(rjbVar.j1, rjbVar.k1).size();
            rjbVar.l1 = size2;
            o61Var2.i(fi6.M0(2131744111, null), z, true);
            o61Var2.setShowZero(false);
            jjbVar.a(false, z);
            o61Var2.c(size2, z);
            o61Var2.setEnabled(true);
            o61Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int T;
        boolean z2;
        rjb rjbVar = this.a0;
        ArrayList arrayList2 = rjbVar.z1;
        HashMap hashMap = rjbVar.o1;
        ArrayList arrayList3 = rjbVar.n1;
        ArrayList arrayList4 = rjbVar.m1;
        HashMap hashMap2 = rjbVar.k1;
        ArrayList arrayList5 = rjbVar.j1;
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
        if (this.a == 3 && (rjbVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    rjbVar.D1 = i2;
                }
            } else {
                this.S = rjbVar.D1;
                rjbVar.D1 = 3;
            }
        }
        HashSet H0 = rjb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            bjb bjbVar = (bjb) arrayList.get(i3);
            if (bjbVar != null) {
                byte b = bjbVar.i;
                if (b > 0) {
                    if (rjbVar.D1 != b) {
                        z3 = false;
                    }
                    bjbVar.k = z3;
                    bjbVar.l = false;
                } else {
                    TLRPC.User user = bjbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        bjbVar.k = contains;
                        if (contains || !H0.contains(Long.valueOf(bjbVar.g.id))) {
                            z3 = false;
                        }
                        bjbVar.l = z3;
                    } else {
                        TLRPC.Chat chat = bjbVar.h;
                        if (chat != null) {
                            bjbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            bjbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            ag9 ag9Var = this.f;
            if (i4 < ag9Var.getChildCount()) {
                View childAt = ag9Var.getChildAt(i4);
                if ((childAt instanceof qjb) && (T = RecyclerView.T(childAt)) >= 0 && T < arrayList.size()) {
                    bjb bjbVar2 = (bjb) arrayList.get(T);
                    qjb qjbVar = (qjb) childAt;
                    if (!bjbVar2.k && !bjbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    qjbVar.c(z2, z);
                    TLRPC.Chat chat2 = bjbVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (rjbVar.E0(chat2) > 200) {
                            f = 0.3f;
                        }
                        qjbVar.b(z, f);
                    } else {
                        if (bjbVar2.l && !bjbVar2.k) {
                            f = 0.5f;
                        }
                        qjbVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ljb.h(boolean):void");
    }

    public final void i(boolean z) {
        sb5 sb5Var = this.E;
        if (sb5Var == null) {
            return;
        }
        if (rjb.H0(this.c, this.d).size() > 0) {
            sb5Var.a(fi6.M0(2131743188, null), new ejb(this, (byte) 0));
        } else if (z) {
            sb5Var.setRightText(null);
        } else {
            mj mjVar = sb5Var.b;
            mjVar.c(null, false, true);
            mjVar.setOnClickListener(null);
            mjVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        fjb fjbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        HashSet H0 = rjb.H0(this.c, this.d);
        int i = this.a;
        rjb rjbVar = this.a0;
        if (i == 3) {
            rjbVar.p1 = H0.size();
        } else if (i == 4) {
            rjbVar.l1 = H0.size();
        }
        ij7 s1 = ij7.s1(rjbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            fjbVar = this.y;
            ArrayList arrayList4 = fjbVar.e;
            arrayList = fjbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            gj5 gj5Var = (gj5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(gj5Var.getUid()))) {
                arrayList2.add(gj5Var);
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
                    if (((gj5) arrayList.get(i3)).getUid() != longValue) {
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
                        gj5 gj5Var2 = new gj5(getContext(), obj, null, true, rjbVar.H0);
                        gj5Var2.setOnClickListener(this);
                        arrayList3.add(gj5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        vba vbaVar = fjbVar.d;
        ArrayList arrayList5 = vbaVar.e;
        ArrayList arrayList6 = vbaVar.d;
        ArrayList arrayList7 = vbaVar.f;
        ojb ojbVar = (ojb) vbaVar.n;
        ojbVar.I = true;
        ArrayList arrayList8 = ojbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = vbaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((gj5) arrayList2.get(i4)).setOnClickListener(null);
        }
        vbaVar.c();
        if (z) {
            vbaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            vbaVar.b = animatorSet;
            animatorSet.addListener(new njb(vbaVar, arrayList2, (byte) 0));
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
                gj5 gj5Var3 = (gj5) arrayList2.get(i5);
                arrayList5.add(gj5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(gj5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(gj5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(gj5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                gj5 gj5Var4 = (gj5) arrayList3.get(i6);
                arrayList6.add(gj5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(gj5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(gj5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(gj5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                vbaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            vbaVar.b = null;
            vbaVar.c = false;
            ojbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            vbaVar.addView((View) arrayList3.get(i8));
        }
        vbaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        float f = 1.0f;
        fjb fjbVar = this.y;
        if (!z && !this.V && getTranslationX() == 0.0f) {
            if (!this.O || Math.abs(this.P - c) > 1.0f) {
                this.O = true;
                ValueAnimator valueAnimator = this.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Q = null;
                }
                float translationY = fjbVar.getTranslationY();
                this.P = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.Q = ofFloat;
                ofFloat.addUpdateListener(new aaa(this, (byte) 29));
                this.Q.addListener(new ecb(this, (byte) 6));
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
            fjbVar.setTranslationY(c);
        }
        boolean z3 = this.G;
        l78 l78Var = this.F;
        if (!z3) {
            l78Var.setVisibility(8);
            return;
        }
        l78Var.setVisibility(0);
        float f2 = -l78Var.getHeight();
        int i = 0;
        while (true) {
            ag9 ag9Var = this.f;
            if (i < ag9Var.getChildCount()) {
                View childAt = ag9Var.getChildAt(i);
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
            pe0 pe0Var = (pe0) l78Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            pe0Var.c(true, f);
        }
        l78Var.setTranslationY(Math.max(bm.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = rjb.T1;
        ov7.f(this.a0.a).b(this, ov7.V);
    }

    @Override
    public final void onClick(View view) {
        fjb fjbVar = this.y;
        if (!fjbVar.e.contains(view)) {
            return;
        }
        gj5 gj5Var = (gj5) view;
        if (gj5Var.E) {
            fjbVar.f = null;
            vba vbaVar = fjbVar.d;
            ojb ojbVar = (ojb) vbaVar.n;
            ojbVar.I = true;
            ojbVar.e.remove(gj5Var);
            gj5Var.setOnClickListener(null);
            vbaVar.c();
            vbaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            vbaVar.b = animatorSet;
            animatorSet.addListener(new w88((Object) vbaVar, (Object) gj5Var, (byte) 20));
            ArrayList arrayList = vbaVar.h;
            arrayList.clear();
            arrayList.add(gj5Var);
            ArrayList arrayList2 = vbaVar.d;
            arrayList2.clear();
            vbaVar.e.clear();
            arrayList2.add(gj5Var);
            ArrayList arrayList3 = vbaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(gj5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(gj5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(gj5Var, View.ALPHA, 1.0f, 0.0f));
            vbaVar.requestLayout();
            long uid = gj5Var.getUid();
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
            gj5 gj5Var2 = fjbVar.f;
            if (gj5Var2 != null) {
                gj5Var2.a();
                fjbVar.f = null;
            }
            fjbVar.f = gj5Var;
            gj5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = rjb.T1;
        ov7.f(this.a0.a).n(this, ov7.V);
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
        int i3 = rjb.T1;
        rjb rjbVar = this.a0;
        int i4 = rjbVar.e;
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
        boolean z2 = rjbVar.d;
        jjb jjbVar = this.r;
        ag9 ag9Var = this.f;
        if (z != z2) {
            float c = c();
            if (rjbVar.d && c + Math.min(bm.M(150.0f), this.y.L) > ag9Var.getPaddingTop()) {
                nb6 nb6Var = new nb6(getContext(), 2, 0.7f);
                nb6Var.a = 1;
                nb6Var.p = -bm.M(56.0f);
                this.h.v0(nb6Var);
            }
            int i6 = this.a;
            boolean z3 = rjbVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.U;
                } else {
                    f2 = 0.0f;
                }
                jjbVar.setTranslationY(f2);
                if (rjbVar.d) {
                    f3 = this.U;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.U;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = jjbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    jjbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                jjbVar.d = ofFloat;
                ofFloat.addUpdateListener(new ijb(jjbVar, (byte) 1));
                jjbVar.d.addListener(new ecb(jjbVar, (byte) 7));
                jjbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = jjbVar.d;
                f73 f73Var = kb.w;
                valueAnimator2.setInterpolator(f73Var);
                jjbVar.d.start();
                boolean z4 = rjbVar.d;
                int i8 = this.U;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(f73Var).withEndAction(new cjb(this, (byte) 0)).start();
            }
            this.W = rjbVar.d;
        }
        ag9Var.setPadding(0, 0, 0, jjbVar.getMeasuredHeight());
    }
}
