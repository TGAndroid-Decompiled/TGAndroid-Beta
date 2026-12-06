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
public final class jhb extends FrameLayout implements View.OnClickListener, ut7 {
    public final w95 E;
    public final q58 F;
    public boolean G;
    public wd H;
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
    public final ohb a0;
    public final qm6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final ce9 f;
    public final l96 h;
    public final fhb n;
    public final hhb r;
    public final View s;
    public final g61 w;
    public final g61 x;
    public final dhb y;

    public jhb(ohb ohbVar, Context context) {
        super(context);
        this.a0 = ohbVar;
        this.b = new qm6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = ohb.T1;
        w95 w95Var = new w95(context, ohbVar.H0);
        this.E = w95Var;
        dhb dhbVar = new dhb(this, context, ohbVar.H0, new ahb(this, (byte) 4));
        this.y = dhbVar;
        int i2 = svb.h5;
        qwb.h(i2, ohbVar.H0, dhbVar);
        dhbVar.setOnSearchTextChange(new bhb(this, (byte) 3));
        q58 q58Var = new q58(context, ohbVar.H0);
        this.F = q58Var;
        q58Var.h = new ahb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, ul.M(56.0f) + ul.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, n0f.e(-1, -1, 119));
        ce9 ce9Var = new ce9(context, ohbVar.H0);
        this.f = ce9Var;
        ce9Var.setClipToPadding(false);
        ce9Var.setTranslateSelector(true);
        fhb fhbVar = new fhb(this, context, ohbVar.H0, dhbVar, new rc8(ohbVar, (byte) 2));
        this.n = fhbVar;
        ce9Var.setAdapter(fhbVar);
        fhbVar.h = ce9Var;
        l96 l96Var = new l96();
        this.h = l96Var;
        ce9Var.setLayoutManager(l96Var);
        ce9Var.setOnScrollListener(new d72(this, (byte) 2));
        ce9Var.setOnItemClickListener(new b7a(this, context, (byte) 7));
        frameLayout.addView(ce9Var, n0f.c(-1.0f, -1));
        ehb ehbVar = new ehb(this);
        ehbVar.n(350L);
        ehbVar.o(n63.h);
        ehbVar.C = false;
        ehbVar.m = false;
        ce9Var.setItemAnimator(ehbVar);
        frameLayout.addView(dhbVar, n0f.e(-1, -2, 55));
        frameLayout.addView(w95Var, n0f.e(-1, 32, 55));
        addView(q58Var, n0f.e(-1, -2, 55));
        hhb hhbVar = new hhb(this, context);
        this.r = hhbVar;
        hhbVar.setClickable(true);
        hhbVar.setOrientation(1);
        hhbVar.setPadding(ul.M(10.0f) + ohbVar.s0, ul.M(10.0f), ul.M(10.0f) + ohbVar.s0, ul.M(10.0f));
        qwb.h(i2, ohbVar.H0, hhbVar);
        g61 g61Var = new g61(ohbVar.H0, context, true);
        this.w = g61Var;
        g61Var.setOnClickListener(new chb(this, (byte) 1));
        g61Var.f();
        hhbVar.addView(g61Var, n0f.r(-1, 48, 87));
        g61 g61Var2 = new g61(ohbVar.H0, context, false);
        this.x = g61Var2;
        g61Var2.setOnClickListener(new chb(this, (byte) 2));
        g61Var2.f();
        hhbVar.addView(g61Var2, n0f.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        qwb.h(i2, ohbVar.H0, view);
        addView(view, n0f.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(hhbVar, n0f.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = ul.K3(ijc.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !to9.t(" ", str, lowerCase)) {
                    String lowerCase2 = ul.K3(ijc.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !to9.t(" ", str, lowerCase2)) {
                        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
                        if (arrayList != null) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                TLRPC.TL_username tL_username = arrayList.get(i);
                                if (tL_username.active && ul.K3(tL_username.username).toLowerCase().startsWith(str)) {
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
                String lowerCase3 = ul.K3(chat.title).toLowerCase();
                if (!lowerCase3.startsWith(str) && !to9.t(" ", str, lowerCase3)) {
                    String lowerCase4 = ul.K3(se2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !to9.t(" ", str, lowerCase4)) {
                        ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
                        if (arrayList2 != null) {
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                                if (tL_username2.active && ul.K3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = ohb.T1;
            arrayList.addAll(qh7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                qm6 qm6Var = this.b;
                if (i2 >= qm6Var.m()) {
                    break;
                }
                long j = qm6Var.j(i2);
                if (((Boolean) qm6Var.n(i2)).booleanValue()) {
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
        ohb ohbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(ohbVar.j1);
            hashMap.putAll(ohbVar.k1);
        } else if (i == 5) {
            arrayList.addAll(ohbVar.z1);
        } else if (i == 1) {
            int i3 = ohb.T1;
            ArrayList C0 = ohbVar.C0();
            for (int i4 = 0; i4 < C0.size(); i4 = o7f.c(i4, 1, ((TLRPC.User) C0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(ohbVar.m1);
        } else if (i == 3) {
            arrayList.addAll(ohbVar.n1);
            hashMap.putAll(ohbVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        dhb dhbVar = this.y;
        dhbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        dhbVar.setVisibility(i2);
        dhbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        ce9 ce9Var = this.f;
        if (i5 != 0) {
            ce9Var.z0(0);
        }
        ce9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -f10.d(150.0f, Math.min(ul.M(150.0f), this.y.L), 0);
        while (true) {
            ce9 ce9Var = this.f;
            if (i < ce9Var.getChildCount()) {
                View childAt = ce9Var.getChildAt(i);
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
        wd wdVar;
        if (i == yt7.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (wdVar = this.H) != null && this.I == chatFull.id) {
            wdVar.d(350L);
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
        ohb ohbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = ohb.T1;
                TLRPC.User X1 = qh7.s1(ohbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !ijc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
                int i5 = ohb.T1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ohbVar.H0, context);
                alertDialog$Builder.a.U = fg6.M0(2131744134, null);
                er8.y(null, 2131752563, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = ohb.T1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ohbVar.H0, context2);
            alertDialog$Builder2.a.U = fg6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(fg6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new tt0(this, j, arrayList, (byte) 10));
            er8.y(null, 2131752563, alertDialog$Builder2, null);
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
        ohb ohbVar = this.a0;
        g61 g61Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        g61 g61Var2 = this.w;
        if (i2 == 0) {
            g61Var2.setShowZero(false);
            g61Var2.setEnabled(true);
            g61Var2.c(0, z);
            if (ohbVar.B1) {
                g61Var2.i(fg6.M0(2131744150, null), z, true);
            } else if (ohbVar.P1) {
                g61Var2.i(fg6.M0(2131744150, null), z, true);
            } else {
                int i4 = ohbVar.y1;
                if (i4 == 1) {
                    if (ohbVar.A1) {
                        i = 2131744215;
                    } else {
                        i = 2131744154;
                    }
                    g61Var2.i(fg6.M0(i, null), z, true);
                } else {
                    g61Var2.i(fg6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            g61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            g61Var2.setShowZero(false);
            g61Var2.setEnabled(true);
            g61Var2.i(fg6.M0(2131744149, null), z, true);
            g61Var2.c(arrayList.size(), z);
            g61Var.setVisibility(8);
            return;
        }
        hhb hhbVar = this.r;
        if (i2 == 3) {
            int size = ohb.H0(arrayList, this.d).size();
            ohbVar.p1 = size;
            g61Var2.i(fg6.M0(2131744150, null), z, true);
            g61Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            hhbVar.a(z2, z);
            g61Var2.c(size, z);
            if (size > 0) {
                z3 = true;
            }
            g61Var2.setEnabled(z3);
            g61Var.setVisibility(8);
        } else if (i2 == 2) {
            g61Var2.setShowZero(false);
            g61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                g61Var2.i(fg6.M0(2131744150, null), z, true);
                g61Var2.c(0, z);
            } else {
                g61Var2.i(fg6.M0(2131744155, null), z, true);
                g61Var2.c(arrayList.size(), z);
            }
            g61Var.setVisibility(8);
        } else if (i2 == 5) {
            g61Var2.setShowZero(true);
            g61Var2.setEnabled(!arrayList.isEmpty());
            g61Var2.c(arrayList.size(), z);
            g61Var.setVisibility(8);
        } else if (i2 == 6) {
            g61Var2.setShowZero(false);
            g61Var2.setEnabled(true);
            g61Var2.i(fg6.M0(2131744149, null), z, true);
            int i5 = ohb.T1;
            vdb O1 = qh7.s1(ohbVar.a).O1();
            if (!O1.O) {
                while (true) {
                    qm6 qm6Var = this.b;
                    if (i3 >= qm6Var.m()) {
                        break;
                    }
                    long j = qm6Var.j(i3);
                    ((Boolean) qm6Var.n(i3)).getClass();
                    O1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                g61Var2.c(arrayList.size(), z);
            }
            g61Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = ohb.H0(ohbVar.j1, ohbVar.k1).size();
            ohbVar.l1 = size2;
            g61Var2.i(fg6.M0(2131744150, null), z, true);
            g61Var2.setShowZero(false);
            hhbVar.a(false, z);
            g61Var2.c(size2, z);
            g61Var2.setEnabled(true);
            g61Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        boolean z2;
        ohb ohbVar = this.a0;
        ArrayList arrayList2 = ohbVar.z1;
        HashMap hashMap = ohbVar.o1;
        ArrayList arrayList3 = ohbVar.n1;
        ArrayList arrayList4 = ohbVar.m1;
        HashMap hashMap2 = ohbVar.k1;
        ArrayList arrayList5 = ohbVar.j1;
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
        if (this.a == 3 && (ohbVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    ohbVar.D1 = i2;
                }
            } else {
                this.S = ohbVar.D1;
                ohbVar.D1 = 3;
            }
        }
        HashSet H0 = ohb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            zgb zgbVar = (zgb) arrayList.get(i3);
            if (zgbVar != null) {
                byte b = zgbVar.i;
                if (b > 0) {
                    if (ohbVar.D1 != b) {
                        z3 = false;
                    }
                    zgbVar.k = z3;
                    zgbVar.l = false;
                } else {
                    TLRPC.User user = zgbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        zgbVar.k = contains;
                        if (contains || !H0.contains(Long.valueOf(zgbVar.g.id))) {
                            z3 = false;
                        }
                        zgbVar.l = z3;
                    } else {
                        TLRPC.Chat chat = zgbVar.h;
                        if (chat != null) {
                            zgbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            zgbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            ce9 ce9Var = this.f;
            if (i4 < ce9Var.getChildCount()) {
                View childAt = ce9Var.getChildAt(i4);
                if ((childAt instanceof nhb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                    zgb zgbVar2 = (zgb) arrayList.get(S);
                    nhb nhbVar = (nhb) childAt;
                    if (!zgbVar2.k && !zgbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    nhbVar.c(z2, z);
                    TLRPC.Chat chat2 = zgbVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (ohbVar.E0(chat2) > 200) {
                            f = 0.3f;
                        }
                        nhbVar.b(z, f);
                    } else {
                        if (zgbVar2.l && !zgbVar2.k) {
                            f = 0.5f;
                        }
                        nhbVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jhb.h(boolean):void");
    }

    public final void i(boolean z) {
        w95 w95Var = this.E;
        if (w95Var == null) {
            return;
        }
        if (ohb.H0(this.c, this.d).size() > 0) {
            w95Var.a(fg6.M0(2131743227, null), new chb(this, (byte) 0));
        } else if (z) {
            w95Var.setRightText(null);
        } else {
            gj gjVar = w95Var.b;
            gjVar.c(null, false, true);
            gjVar.setOnClickListener(null);
            gjVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        dhb dhbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        HashSet H0 = ohb.H0(this.c, this.d);
        int i = this.a;
        ohb ohbVar = this.a0;
        if (i == 3) {
            ohbVar.p1 = H0.size();
        } else if (i == 4) {
            ohbVar.l1 = H0.size();
        }
        qh7 s1 = qh7.s1(ohbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            dhbVar = this.y;
            ArrayList arrayList4 = dhbVar.e;
            arrayList = dhbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            ih5 ih5Var = (ih5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(ih5Var.getUid()))) {
                arrayList2.add(ih5Var);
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
                    if (((ih5) arrayList.get(i3)).getUid() != longValue) {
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
                        ih5 ih5Var2 = new ih5(getContext(), obj, null, true, ohbVar.H0);
                        ih5Var2.setOnClickListener(this);
                        arrayList3.add(ih5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        daa daaVar = dhbVar.d;
        ArrayList arrayList5 = daaVar.e;
        ArrayList arrayList6 = daaVar.d;
        ArrayList arrayList7 = daaVar.f;
        lhb lhbVar = (lhb) daaVar.n;
        lhbVar.I = true;
        ArrayList arrayList8 = lhbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = daaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((ih5) arrayList2.get(i4)).setOnClickListener(null);
        }
        daaVar.c();
        if (z) {
            daaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            daaVar.b = animatorSet;
            animatorSet.addListener(new khb(daaVar, arrayList2, (byte) 0));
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
                ih5 ih5Var3 = (ih5) arrayList2.get(i5);
                arrayList5.add(ih5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(ih5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ih5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ih5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                ih5 ih5Var4 = (ih5) arrayList3.get(i6);
                arrayList6.add(ih5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(ih5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ih5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ih5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                daaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            daaVar.b = null;
            daaVar.c = false;
            lhbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            daaVar.addView((View) arrayList3.get(i8));
        }
        daaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        float f = 1.0f;
        dhb dhbVar = this.y;
        if (!z && !this.V && getTranslationX() == 0.0f) {
            if (!this.O || Math.abs(this.P - c) > 1.0f) {
                this.O = true;
                ValueAnimator valueAnimator = this.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Q = null;
                }
                float translationY = dhbVar.getTranslationY();
                this.P = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.Q = ofFloat;
                ofFloat.addUpdateListener(new dba(this, (byte) 26));
                this.Q.addListener(new tcb(this, (byte) 3));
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
            dhbVar.setTranslationY(c);
        }
        boolean z3 = this.G;
        q58 q58Var = this.F;
        if (!z3) {
            q58Var.setVisibility(8);
            return;
        }
        q58Var.setVisibility(0);
        float f2 = -q58Var.getHeight();
        int i = 0;
        while (true) {
            ce9 ce9Var = this.f;
            if (i < ce9Var.getChildCount()) {
                View childAt = ce9Var.getChildAt(i);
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
            je0 je0Var = (je0) q58Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            je0Var.c(true, f);
        }
        q58Var.setTranslationY(Math.max(ul.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = ohb.T1;
        yt7.f(this.a0.a).b(this, yt7.V);
    }

    @Override
    public final void onClick(View view) {
        dhb dhbVar = this.y;
        if (!dhbVar.e.contains(view)) {
            return;
        }
        ih5 ih5Var = (ih5) view;
        if (ih5Var.E) {
            dhbVar.f = null;
            daa daaVar = dhbVar.d;
            lhb lhbVar = (lhb) daaVar.n;
            lhbVar.I = true;
            lhbVar.e.remove(ih5Var);
            ih5Var.setOnClickListener(null);
            daaVar.c();
            daaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            daaVar.b = animatorSet;
            animatorSet.addListener(new li8((Object) daaVar, (Object) ih5Var, (byte) 19));
            ArrayList arrayList = daaVar.h;
            arrayList.clear();
            arrayList.add(ih5Var);
            ArrayList arrayList2 = daaVar.d;
            arrayList2.clear();
            daaVar.e.clear();
            arrayList2.add(ih5Var);
            ArrayList arrayList3 = daaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(ih5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ih5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ih5Var, View.ALPHA, 1.0f, 0.0f));
            daaVar.requestLayout();
            long uid = ih5Var.getUid();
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
            ih5 ih5Var2 = dhbVar.f;
            if (ih5Var2 != null) {
                ih5Var2.a();
                dhbVar.f = null;
            }
            dhbVar.f = ih5Var;
            ih5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = ohb.T1;
        yt7.f(this.a0.a).n(this, yt7.V);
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
        int i3 = ohb.T1;
        ohb ohbVar = this.a0;
        int i4 = ohbVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        int i5 = ul.m;
        if (this.a == 0) {
            M = 0;
        } else {
            M = ul.M(56.0f);
        }
        this.e.setPadding(0, i5 + M, 0, 0);
        boolean z = this.W;
        boolean z2 = ohbVar.d;
        hhb hhbVar = this.r;
        ce9 ce9Var = this.f;
        if (z != z2) {
            float c = c();
            if (ohbVar.d && c + Math.min(ul.M(150.0f), this.y.L) > ce9Var.getPaddingTop()) {
                n96 n96Var = new n96(getContext(), 2, 0.7f);
                n96Var.a = 1;
                n96Var.p = -ul.M(56.0f);
                this.h.v0(n96Var);
            }
            int i6 = this.a;
            boolean z3 = ohbVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.U;
                } else {
                    f2 = 0.0f;
                }
                hhbVar.setTranslationY(f2);
                if (ohbVar.d) {
                    f3 = this.U;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.U;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = hhbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    hhbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                hhbVar.d = ofFloat;
                ofFloat.addUpdateListener(new ghb(hhbVar, (byte) 1));
                hhbVar.d.addListener(new tcb(hhbVar, (byte) 4));
                hhbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = hhbVar.d;
                n63 n63Var = jb.w;
                valueAnimator2.setInterpolator(n63Var);
                hhbVar.d.start();
                boolean z4 = ohbVar.d;
                int i8 = this.U;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(n63Var).withEndAction(new ahb(this, (byte) 0)).start();
            }
            this.W = ohbVar.d;
        }
        ce9Var.setPadding(0, 0, 0, hhbVar.getMeasuredHeight());
    }
}
