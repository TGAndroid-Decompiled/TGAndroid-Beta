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
public final class rcb extends FrameLayout implements View.OnClickListener, kp7 {
    public final h75 E;
    public final j18 F;
    public boolean G;
    public ie H;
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
    public final wcb a0;
    public final zj6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final u99 f;
    public final v66 h;
    public final mcb n;
    public final pcb r;
    public final View s;
    public final c61 w;
    public final c61 x;
    public final kcb y;

    public rcb(wcb wcbVar, Context context) {
        super(context);
        this.a0 = wcbVar;
        this.b = new zj6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = wcb.X1;
        h75 h75Var = new h75(context, wcbVar.J0);
        this.E = h75Var;
        kcb kcbVar = new kcb(this, context, wcbVar.J0, new hcb(this, (byte) 4));
        this.y = kcbVar;
        int i2 = brb.h5;
        asb.h(i2, wcbVar.J0, kcbVar);
        kcbVar.setOnSearchTextChange(new icb(this, (byte) 3));
        j18 j18Var = new j18(context, wcbVar.J0);
        this.F = j18Var;
        j18Var.h = new hcb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, hm.L(56.0f) + hm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, dve.e(-1, -1, 119));
        u99 u99Var = new u99(context, wcbVar.J0);
        this.f = u99Var;
        u99Var.setClipToPadding(false);
        u99Var.setTranslateSelector(true);
        mcb mcbVar = new mcb(this, context, wcbVar.J0, kcbVar, new k88(wcbVar, (byte) 2));
        this.n = mcbVar;
        u99Var.setAdapter(mcbVar);
        mcbVar.h = u99Var;
        v66 v66Var = new v66();
        this.h = v66Var;
        u99Var.setLayoutManager(v66Var);
        u99Var.setOnScrollListener(new p62(this, (byte) 2));
        u99Var.setOnItemClickListener(new sz9(this, context, (byte) 7));
        frameLayout.addView(u99Var, dve.c(-1.0f, -1));
        lcb lcbVar = new lcb(this);
        lcbVar.n(350L);
        lcbVar.o(r53.h);
        lcbVar.C = false;
        lcbVar.m = false;
        u99Var.setItemAnimator(lcbVar);
        frameLayout.addView(kcbVar, dve.e(-1, -2, 55));
        frameLayout.addView(h75Var, dve.e(-1, 32, 55));
        addView(j18Var, dve.e(-1, -2, 55));
        pcb pcbVar = new pcb(this, context);
        this.r = pcbVar;
        pcbVar.setClickable(true);
        pcbVar.setOrientation(1);
        pcbVar.setPadding(hm.L(10.0f) + wcbVar.u0, hm.L(10.0f), hm.L(10.0f) + wcbVar.u0, hm.L(10.0f));
        asb.h(i2, wcbVar.J0, pcbVar);
        c61 c61Var = new c61(wcbVar.J0, context, true);
        this.w = c61Var;
        c61Var.setOnClickListener(new jcb(this, (byte) 1));
        c61Var.f();
        pcbVar.addView(c61Var, dve.r(-1, 48, 87));
        c61 c61Var2 = new c61(wcbVar.J0, context, false);
        this.x = c61Var2;
        c61Var2.setOnClickListener(new jcb(this, (byte) 2));
        c61Var2.f();
        pcbVar.addView(c61Var2, dve.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        asb.h(i2, wcbVar.J0, view);
        addView(view, dve.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(pcbVar, dve.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = hm.I3(nec.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !mk9.t(" ", str, lowerCase)) {
                    String lowerCase2 = hm.I3(nec.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !mk9.t(" ", str, lowerCase2)) {
                        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
                        if (arrayList != null) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                TLRPC.TL_username tL_username = arrayList.get(i);
                                if (tL_username.active && hm.I3(tL_username.username).toLowerCase().startsWith(str)) {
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
                String lowerCase3 = hm.I3(chat.title).toLowerCase();
                if (!lowerCase3.startsWith(str) && !mk9.t(" ", str, lowerCase3)) {
                    String lowerCase4 = hm.I3(de2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !mk9.t(" ", str, lowerCase4)) {
                        ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
                        if (arrayList2 != null) {
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                                if (tL_username2.active && hm.I3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = wcb.X1;
            arrayList.addAll(ye7.t1(this.a0.a).P1().L);
            int i2 = 0;
            while (true) {
                zj6 zj6Var = this.b;
                if (i2 >= zj6Var.m()) {
                    break;
                }
                long j = zj6Var.j(i2);
                if (((Boolean) zj6Var.n(i2)).booleanValue()) {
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
        wcb wcbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(wcbVar.n1);
            hashMap.putAll(wcbVar.o1);
        } else if (i == 5) {
            arrayList.addAll(wcbVar.D1);
        } else if (i == 1) {
            int i3 = wcb.X1;
            ArrayList I0 = wcbVar.I0();
            for (int i4 = 0; i4 < I0.size(); i4 = m2f.c(i4, 1, ((TLRPC.User) I0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(wcbVar.q1);
        } else if (i == 3) {
            arrayList.addAll(wcbVar.r1);
            hashMap.putAll(wcbVar.s1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        kcb kcbVar = this.y;
        kcbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        kcbVar.setVisibility(i2);
        kcbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        u99 u99Var = this.f;
        if (i5 != 0) {
            u99Var.x0(0);
        }
        u99Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -b10.d(150.0f, Math.min(hm.L(150.0f), this.y.L), 0);
        while (true) {
            u99 u99Var = this.f;
            if (i < u99Var.getChildCount()) {
                View childAt = u99Var.getChildAt(i);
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
        ie ieVar;
        if (i == op7.T && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (ieVar = this.H) != null && this.I == chatFull.id) {
            ieVar.b(350L);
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
        wcb wcbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = wcb.X1;
                TLRPC.User Y1 = ye7.t1(wcbVar.a).Y1(Long.valueOf(j2));
                if (Y1 != null && !nec.D(Y1) && !Y1.bot && Y1.id != 777000 && j2 != 0) {
                    if (z && !Y1.contact) {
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
                int i5 = wcb.X1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wcbVar.J0, context);
                alertDialog$Builder.a.U = nd6.M0(2131744160, null);
                um8.y(null, 2131752538, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = wcb.X1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wcbVar.J0, context2);
            alertDialog$Builder2.a.U = nd6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(nd6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new qt0(this, j, arrayList, (byte) 10));
            um8.y(null, 2131752538, alertDialog$Builder2, null);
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
        wcb wcbVar = this.a0;
        c61 c61Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        c61 c61Var2 = this.w;
        if (i2 == 0) {
            c61Var2.setShowZero(false);
            c61Var2.setEnabled(true);
            c61Var2.c(0, z);
            if (wcbVar.F1) {
                c61Var2.i(nd6.M0(2131744176, null), z, true);
            } else if (wcbVar.T1) {
                c61Var2.i(nd6.M0(2131744176, null), z, true);
            } else {
                int i4 = wcbVar.C1;
                if (i4 == 1) {
                    if (wcbVar.E1) {
                        i = 2131744241;
                    } else {
                        i = 2131744180;
                    }
                    c61Var2.i(nd6.M0(i, null), z, true);
                } else {
                    c61Var2.i(nd6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            c61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            c61Var2.setShowZero(false);
            c61Var2.setEnabled(true);
            c61Var2.i(nd6.M0(2131744175, null), z, true);
            c61Var2.c(arrayList.size(), z);
            c61Var.setVisibility(8);
            return;
        }
        pcb pcbVar = this.r;
        if (i2 == 3) {
            int size = wcb.N0(arrayList, this.d).size();
            wcbVar.t1 = size;
            c61Var2.i(nd6.M0(2131744176, null), z, true);
            c61Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            pcbVar.a(z2, z);
            c61Var2.c(size, z);
            if (size > 0) {
                z3 = true;
            }
            c61Var2.setEnabled(z3);
            c61Var.setVisibility(8);
        } else if (i2 == 2) {
            c61Var2.setShowZero(false);
            c61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                c61Var2.i(nd6.M0(2131744176, null), z, true);
                c61Var2.c(0, z);
            } else {
                c61Var2.i(nd6.M0(2131744181, null), z, true);
                c61Var2.c(arrayList.size(), z);
            }
            c61Var.setVisibility(8);
        } else if (i2 == 5) {
            c61Var2.setShowZero(true);
            c61Var2.setEnabled(!arrayList.isEmpty());
            c61Var2.c(arrayList.size(), z);
            c61Var.setVisibility(8);
        } else if (i2 == 6) {
            c61Var2.setShowZero(false);
            c61Var2.setEnabled(true);
            c61Var2.i(nd6.M0(2131744175, null), z, true);
            int i5 = wcb.X1;
            z8b P1 = ye7.t1(wcbVar.a).P1();
            if (!P1.O) {
                while (true) {
                    zj6 zj6Var = this.b;
                    if (i3 >= zj6Var.m()) {
                        break;
                    }
                    long j = zj6Var.j(i3);
                    ((Boolean) zj6Var.n(i3)).getClass();
                    P1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                c61Var2.c(arrayList.size(), z);
            }
            c61Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = wcb.N0(wcbVar.n1, wcbVar.o1).size();
            wcbVar.p1 = size2;
            c61Var2.i(nd6.M0(2131744176, null), z, true);
            c61Var2.setShowZero(false);
            pcbVar.a(false, z);
            c61Var2.c(size2, z);
            c61Var2.setEnabled(true);
            c61Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        boolean z2;
        wcb wcbVar = this.a0;
        ArrayList arrayList2 = wcbVar.D1;
        HashMap hashMap = wcbVar.s1;
        ArrayList arrayList3 = wcbVar.r1;
        ArrayList arrayList4 = wcbVar.q1;
        HashMap hashMap2 = wcbVar.o1;
        ArrayList arrayList5 = wcbVar.n1;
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
        if (this.a == 3 && (wcbVar.H1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    wcbVar.H1 = i2;
                }
            } else {
                this.S = wcbVar.H1;
                wcbVar.H1 = 3;
            }
        }
        HashSet N0 = wcb.N0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            gcb gcbVar = (gcb) arrayList.get(i3);
            if (gcbVar != null) {
                byte b = gcbVar.i;
                if (b > 0) {
                    if (wcbVar.H1 != b) {
                        z3 = false;
                    }
                    gcbVar.k = z3;
                    gcbVar.l = false;
                } else {
                    TLRPC.User user = gcbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        gcbVar.k = contains;
                        if (contains || !N0.contains(Long.valueOf(gcbVar.g.id))) {
                            z3 = false;
                        }
                        gcbVar.l = z3;
                    } else {
                        TLRPC.Chat chat = gcbVar.h;
                        if (chat != null) {
                            gcbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            gcbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            u99 u99Var = this.f;
            if (i4 < u99Var.getChildCount()) {
                View childAt = u99Var.getChildAt(i4);
                if ((childAt instanceof vcb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                    gcb gcbVar2 = (gcb) arrayList.get(S);
                    vcb vcbVar = (vcb) childAt;
                    if (!gcbVar2.k && !gcbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    vcbVar.c(z2, z);
                    TLRPC.Chat chat2 = gcbVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (wcbVar.K0(chat2) > 200) {
                            f = 0.3f;
                        }
                        vcbVar.b(z, f);
                    } else {
                        if (gcbVar2.l && !gcbVar2.k) {
                            f = 0.5f;
                        }
                        vcbVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rcb.h(boolean):void");
    }

    public final void i(boolean z) {
        h75 h75Var = this.E;
        if (h75Var == null) {
            return;
        }
        if (wcb.N0(this.c, this.d).size() > 0) {
            h75Var.a(nd6.M0(2131743253, null), new jcb(this, (byte) 0));
        } else if (z) {
            h75Var.setRightText(null);
        } else {
            sj sjVar = h75Var.b;
            sjVar.c(null, false, true);
            sjVar.setOnClickListener(null);
            sjVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        kcb kcbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object N0;
        HashSet N02 = wcb.N0(this.c, this.d);
        int i = this.a;
        wcb wcbVar = this.a0;
        if (i == 3) {
            wcbVar.t1 = N02.size();
        } else if (i == 4) {
            wcbVar.p1 = N02.size();
        }
        ye7 t1 = ye7.t1(wcbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            kcbVar = this.y;
            ArrayList arrayList4 = kcbVar.e;
            arrayList = kcbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            te5 te5Var = (te5) arrayList.get(i2);
            if (!N02.contains(Long.valueOf(te5Var.getUid()))) {
                arrayList2.add(te5Var);
            }
            i2++;
        }
        Iterator it = N02.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            int i3 = 0;
            while (true) {
                if (i3 < arrayList.size()) {
                    if (((te5) arrayList.get(i3)).getUid() != longValue) {
                        i3++;
                    }
                } else {
                    if (longValue >= 0) {
                        N0 = t1.Y1(l);
                    } else {
                        N0 = t1.N0(l);
                    }
                    Object obj = N0;
                    if (obj != null) {
                        te5 te5Var2 = new te5(getContext(), obj, null, true, wcbVar.J0);
                        te5Var2.setOnClickListener(this);
                        arrayList3.add(te5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        s5a s5aVar = kcbVar.d;
        ArrayList arrayList5 = s5aVar.e;
        ArrayList arrayList6 = s5aVar.d;
        ArrayList arrayList7 = s5aVar.f;
        tcb tcbVar = (tcb) s5aVar.n;
        tcbVar.I = true;
        ArrayList arrayList8 = tcbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = s5aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((te5) arrayList2.get(i4)).setOnClickListener(null);
        }
        s5aVar.c();
        if (z) {
            s5aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            s5aVar.b = animatorSet;
            animatorSet.addListener(new scb(s5aVar, arrayList2, (byte) 0));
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
                te5 te5Var3 = (te5) arrayList2.get(i5);
                arrayList5.add(te5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(te5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(te5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(te5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                te5 te5Var4 = (te5) arrayList3.get(i6);
                arrayList6.add(te5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(te5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(te5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(te5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                s5aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            s5aVar.b = null;
            s5aVar.c = false;
            tcbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            s5aVar.addView((View) arrayList3.get(i8));
        }
        s5aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        float f = 1.0f;
        kcb kcbVar = this.y;
        if (!z && !this.V && getTranslationX() == 0.0f) {
            if (!this.O || Math.abs(this.P - c) > 1.0f) {
                this.O = true;
                ValueAnimator valueAnimator = this.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Q = null;
                }
                float translationY = kcbVar.getTranslationY();
                this.P = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.Q = ofFloat;
                ofFloat.addUpdateListener(new pia(this, (byte) 20));
                this.Q.addListener(new z89(this, (byte) 29));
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
            kcbVar.setTranslationY(c);
        }
        boolean z3 = this.G;
        j18 j18Var = this.F;
        if (!z3) {
            j18Var.setVisibility(8);
            return;
        }
        j18Var.setVisibility(0);
        float f2 = -j18Var.getHeight();
        int i = 0;
        while (true) {
            u99 u99Var = this.f;
            if (i < u99Var.getChildCount()) {
                View childAt = u99Var.getChildAt(i);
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
            ge0 ge0Var = (ge0) j18Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            ge0Var.c(true, f);
        }
        j18Var.setTranslationY(Math.max(hm.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = wcb.X1;
        op7.f(this.a0.a).b(this, op7.T);
    }

    @Override
    public final void onClick(View view) {
        kcb kcbVar = this.y;
        if (!kcbVar.e.contains(view)) {
            return;
        }
        te5 te5Var = (te5) view;
        if (te5Var.E) {
            kcbVar.f = null;
            s5a s5aVar = kcbVar.d;
            tcb tcbVar = (tcb) s5aVar.n;
            tcbVar.I = true;
            tcbVar.e.remove(te5Var);
            te5Var.setOnClickListener(null);
            s5aVar.c();
            s5aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            s5aVar.b = animatorSet;
            animatorSet.addListener(new gg8((Object) s5aVar, (Object) te5Var, (byte) 18));
            ArrayList arrayList = s5aVar.h;
            arrayList.clear();
            arrayList.add(te5Var);
            ArrayList arrayList2 = s5aVar.d;
            arrayList2.clear();
            s5aVar.e.clear();
            arrayList2.add(te5Var);
            ArrayList arrayList3 = s5aVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(te5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(te5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(te5Var, View.ALPHA, 1.0f, 0.0f));
            s5aVar.requestLayout();
            long uid = te5Var.getUid();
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
            te5 te5Var2 = kcbVar.f;
            if (te5Var2 != null) {
                te5Var2.a();
                kcbVar.f = null;
            }
            kcbVar.f = te5Var;
            te5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = wcb.X1;
        op7.f(this.a0.a).n(this, op7.T);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int L;
        float f;
        float f2;
        int i3 = wcb.X1;
        wcb wcbVar = this.a0;
        int i4 = wcbVar.f;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        int i5 = hm.m;
        if (this.a == 0) {
            L = 0;
        } else {
            L = hm.L(56.0f);
        }
        this.e.setPadding(0, i5 + L, 0, 0);
        boolean z = this.W;
        boolean z2 = wcbVar.d;
        pcb pcbVar = this.r;
        u99 u99Var = this.f;
        if (z != z2) {
            float c = c();
            if (wcbVar.d && c + Math.min(hm.L(150.0f), this.y.L) > u99Var.getPaddingTop()) {
                x66 x66Var = new x66(getContext(), 2, 0.7f);
                x66Var.a = 1;
                x66Var.p = -hm.L(56.0f);
                this.h.v0(x66Var);
            }
            int i6 = this.a;
            boolean z3 = wcbVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.U;
                } else {
                    f2 = 0.0f;
                }
                pcbVar.setTranslationY(f2);
                if (wcbVar.d) {
                    f3 = this.U;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.U;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = pcbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    pcbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                pcbVar.d = ofFloat;
                ofFloat.addUpdateListener(new ncb(pcbVar, (byte) 1));
                pcbVar.d.addListener(new ocb(pcbVar, (byte) 0));
                pcbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = pcbVar.d;
                r53 r53Var = hb.w;
                valueAnimator2.setInterpolator(r53Var);
                pcbVar.d.start();
                boolean z4 = wcbVar.d;
                int i8 = this.U;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(r53Var).withEndAction(new hcb(this, (byte) 0)).start();
            }
            this.W = wcbVar.d;
        }
        u99Var.setPadding(0, 0, 0, pcbVar.getMeasuredHeight());
    }
}
