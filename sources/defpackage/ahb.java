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
public final class ahb extends FrameLayout implements View.OnClickListener, nt7 {
    public final q95 E;
    public final i58 F;
    public boolean G;
    public qd H;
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
    public final fhb a0;
    public final lm6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final td9 f;
    public final g96 h;
    public final wgb n;
    public final ygb r;
    public final View s;
    public final b61 w;
    public final b61 x;
    public final ugb y;

    public ahb(fhb fhbVar, Context context) {
        super(context);
        this.a0 = fhbVar;
        this.b = new lm6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = fhb.T1;
        q95 q95Var = new q95(context, fhbVar.H0);
        this.E = q95Var;
        ugb ugbVar = new ugb(this, context, fhbVar.H0, new rgb(this, (byte) 4));
        this.y = ugbVar;
        int i2 = lvb.h5;
        jwb.h(i2, fhbVar.H0, ugbVar);
        ugbVar.setOnSearchTextChange(new sgb(this, (byte) 3));
        i58 i58Var = new i58(context, fhbVar.H0);
        this.F = i58Var;
        i58Var.h = new rgb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, pl.M(56.0f) + pl.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, j0f.e(-1, -1, 119));
        td9 td9Var = new td9(context, fhbVar.H0);
        this.f = td9Var;
        td9Var.setClipToPadding(false);
        td9Var.setTranslateSelector(true);
        wgb wgbVar = new wgb(this, context, fhbVar.H0, ugbVar, new kc8(fhbVar, (byte) 2));
        this.n = wgbVar;
        td9Var.setAdapter(wgbVar);
        wgbVar.h = td9Var;
        g96 g96Var = new g96();
        this.h = g96Var;
        td9Var.setLayoutManager(g96Var);
        td9Var.setOnScrollListener(new y62(this, (byte) 2));
        td9Var.setOnItemClickListener(new q3a(this, context, (byte) 7));
        frameLayout.addView(td9Var, j0f.c(-1.0f, -1));
        vgb vgbVar = new vgb(this);
        vgbVar.n(350L);
        vgbVar.o(j63.h);
        vgbVar.C = false;
        vgbVar.m = false;
        td9Var.setItemAnimator(vgbVar);
        frameLayout.addView(ugbVar, j0f.e(-1, -2, 55));
        frameLayout.addView(q95Var, j0f.e(-1, 32, 55));
        addView(i58Var, j0f.e(-1, -2, 55));
        ygb ygbVar = new ygb(this, context);
        this.r = ygbVar;
        ygbVar.setClickable(true);
        ygbVar.setOrientation(1);
        ygbVar.setPadding(pl.M(10.0f) + fhbVar.s0, pl.M(10.0f), pl.M(10.0f) + fhbVar.s0, pl.M(10.0f));
        jwb.h(i2, fhbVar.H0, ygbVar);
        b61 b61Var = new b61(fhbVar.H0, context, true);
        this.w = b61Var;
        b61Var.setOnClickListener(new tgb(this, (byte) 1));
        b61Var.f();
        ygbVar.addView(b61Var, j0f.r(-1, 48, 87));
        b61 b61Var2 = new b61(fhbVar.H0, context, false);
        this.x = b61Var2;
        b61Var2.setOnClickListener(new tgb(this, (byte) 2));
        b61Var2.f();
        ygbVar.addView(b61Var2, j0f.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        jwb.h(i2, fhbVar.H0, view);
        addView(view, j0f.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(ygbVar, j0f.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = pl.K3(bjc.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !io9.s(" ", str, lowerCase)) {
                    String lowerCase2 = pl.K3(bjc.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !io9.s(" ", str, lowerCase2)) {
                        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
                        if (arrayList != null) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                TLRPC.TL_username tL_username = arrayList.get(i);
                                if (tL_username.active && pl.K3(tL_username.username).toLowerCase().startsWith(str)) {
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
                String lowerCase3 = pl.K3(chat.title).toLowerCase();
                if (!lowerCase3.startsWith(str) && !io9.s(" ", str, lowerCase3)) {
                    String lowerCase4 = pl.K3(ne2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !io9.s(" ", str, lowerCase4)) {
                        ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
                        if (arrayList2 != null) {
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                                if (tL_username2.active && pl.K3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = fhb.T1;
            arrayList.addAll(kh7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                lm6 lm6Var = this.b;
                if (i2 >= lm6Var.m()) {
                    break;
                }
                long j = lm6Var.j(i2);
                if (((Boolean) lm6Var.n(i2)).booleanValue()) {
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
        fhb fhbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(fhbVar.j1);
            hashMap.putAll(fhbVar.k1);
        } else if (i == 5) {
            arrayList.addAll(fhbVar.z1);
        } else if (i == 1) {
            int i3 = fhb.T1;
            ArrayList C0 = fhbVar.C0();
            for (int i4 = 0; i4 < C0.size(); i4 = iwe.c(i4, 1, ((TLRPC.User) C0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(fhbVar.m1);
        } else if (i == 3) {
            arrayList.addAll(fhbVar.n1);
            hashMap.putAll(fhbVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        ugb ugbVar = this.y;
        ugbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        ugbVar.setVisibility(i2);
        ugbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        td9 td9Var = this.f;
        if (i5 != 0) {
            td9Var.z0(0);
        }
        td9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -a10.d(150.0f, Math.min(pl.M(150.0f), this.y.L), 0);
        while (true) {
            td9 td9Var = this.f;
            if (i < td9Var.getChildCount()) {
                View childAt = td9Var.getChildAt(i);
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
        qd qdVar;
        if (i == rt7.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (qdVar = this.H) != null && this.I == chatFull.id) {
            qdVar.b(350L);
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
        fhb fhbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = fhb.T1;
                TLRPC.User X1 = kh7.s1(fhbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !bjc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
                int i5 = fhb.T1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fhbVar.H0, context);
                alertDialog$Builder.a.U = ag6.M0(2131744133, null);
                xq8.y(null, 2131752562, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = fhb.T1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, fhbVar.H0, context2);
            alertDialog$Builder2.a.U = ag6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(ag6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new ot0(this, j, arrayList, (byte) 10));
            xq8.y(null, 2131752562, alertDialog$Builder2, null);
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
        fhb fhbVar = this.a0;
        b61 b61Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        b61 b61Var2 = this.w;
        if (i2 == 0) {
            b61Var2.setShowZero(false);
            b61Var2.setEnabled(true);
            b61Var2.c(0, z);
            if (fhbVar.B1) {
                b61Var2.i(ag6.M0(2131744149, null), z, true);
            } else if (fhbVar.P1) {
                b61Var2.i(ag6.M0(2131744149, null), z, true);
            } else {
                int i4 = fhbVar.y1;
                if (i4 == 1) {
                    if (fhbVar.A1) {
                        i = 2131744214;
                    } else {
                        i = 2131744153;
                    }
                    b61Var2.i(ag6.M0(i, null), z, true);
                } else {
                    b61Var2.i(ag6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            b61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            b61Var2.setShowZero(false);
            b61Var2.setEnabled(true);
            b61Var2.i(ag6.M0(2131744148, null), z, true);
            b61Var2.c(arrayList.size(), z);
            b61Var.setVisibility(8);
            return;
        }
        ygb ygbVar = this.r;
        if (i2 == 3) {
            int size = fhb.H0(arrayList, this.d).size();
            fhbVar.p1 = size;
            b61Var2.i(ag6.M0(2131744149, null), z, true);
            b61Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ygbVar.a(z2, z);
            b61Var2.c(size, z);
            if (size > 0) {
                z3 = true;
            }
            b61Var2.setEnabled(z3);
            b61Var.setVisibility(8);
        } else if (i2 == 2) {
            b61Var2.setShowZero(false);
            b61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                b61Var2.i(ag6.M0(2131744149, null), z, true);
                b61Var2.c(0, z);
            } else {
                b61Var2.i(ag6.M0(2131744154, null), z, true);
                b61Var2.c(arrayList.size(), z);
            }
            b61Var.setVisibility(8);
        } else if (i2 == 5) {
            b61Var2.setShowZero(true);
            b61Var2.setEnabled(!arrayList.isEmpty());
            b61Var2.c(arrayList.size(), z);
            b61Var.setVisibility(8);
        } else if (i2 == 6) {
            b61Var2.setShowZero(false);
            b61Var2.setEnabled(true);
            b61Var2.i(ag6.M0(2131744148, null), z, true);
            int i5 = fhb.T1;
            mdb O1 = kh7.s1(fhbVar.a).O1();
            if (!O1.O) {
                while (true) {
                    lm6 lm6Var = this.b;
                    if (i3 >= lm6Var.m()) {
                        break;
                    }
                    long j = lm6Var.j(i3);
                    ((Boolean) lm6Var.n(i3)).getClass();
                    O1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                b61Var2.c(arrayList.size(), z);
            }
            b61Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = fhb.H0(fhbVar.j1, fhbVar.k1).size();
            fhbVar.l1 = size2;
            b61Var2.i(ag6.M0(2131744149, null), z, true);
            b61Var2.setShowZero(false);
            ygbVar.a(false, z);
            b61Var2.c(size2, z);
            b61Var2.setEnabled(true);
            b61Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        boolean z2;
        fhb fhbVar = this.a0;
        ArrayList arrayList2 = fhbVar.z1;
        HashMap hashMap = fhbVar.o1;
        ArrayList arrayList3 = fhbVar.n1;
        ArrayList arrayList4 = fhbVar.m1;
        HashMap hashMap2 = fhbVar.k1;
        ArrayList arrayList5 = fhbVar.j1;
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
        if (this.a == 3 && (fhbVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    fhbVar.D1 = i2;
                }
            } else {
                this.S = fhbVar.D1;
                fhbVar.D1 = 3;
            }
        }
        HashSet H0 = fhb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            qgb qgbVar = (qgb) arrayList.get(i3);
            if (qgbVar != null) {
                byte b = qgbVar.i;
                if (b > 0) {
                    if (fhbVar.D1 != b) {
                        z3 = false;
                    }
                    qgbVar.k = z3;
                    qgbVar.l = false;
                } else {
                    TLRPC.User user = qgbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        qgbVar.k = contains;
                        if (contains || !H0.contains(Long.valueOf(qgbVar.g.id))) {
                            z3 = false;
                        }
                        qgbVar.l = z3;
                    } else {
                        TLRPC.Chat chat = qgbVar.h;
                        if (chat != null) {
                            qgbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            qgbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            td9 td9Var = this.f;
            if (i4 < td9Var.getChildCount()) {
                View childAt = td9Var.getChildAt(i4);
                if ((childAt instanceof ehb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                    qgb qgbVar2 = (qgb) arrayList.get(S);
                    ehb ehbVar = (ehb) childAt;
                    if (!qgbVar2.k && !qgbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    ehbVar.c(z2, z);
                    TLRPC.Chat chat2 = qgbVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (fhbVar.E0(chat2) > 200) {
                            f = 0.3f;
                        }
                        ehbVar.b(z, f);
                    } else {
                        if (qgbVar2.l && !qgbVar2.k) {
                            f = 0.5f;
                        }
                        ehbVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ahb.h(boolean):void");
    }

    public final void i(boolean z) {
        q95 q95Var = this.E;
        if (q95Var == null) {
            return;
        }
        if (fhb.H0(this.c, this.d).size() > 0) {
            q95Var.a(ag6.M0(2131743226, null), new tgb(this, (byte) 0));
        } else if (z) {
            q95Var.setRightText(null);
        } else {
            aj ajVar = q95Var.b;
            ajVar.c(null, false, true);
            ajVar.setOnClickListener(null);
            ajVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        ugb ugbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        HashSet H0 = fhb.H0(this.c, this.d);
        int i = this.a;
        fhb fhbVar = this.a0;
        if (i == 3) {
            fhbVar.p1 = H0.size();
        } else if (i == 4) {
            fhbVar.l1 = H0.size();
        }
        kh7 s1 = kh7.s1(fhbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            ugbVar = this.y;
            ArrayList arrayList4 = ugbVar.e;
            arrayList = ugbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            ch5 ch5Var = (ch5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(ch5Var.getUid()))) {
                arrayList2.add(ch5Var);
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
                    if (((ch5) arrayList.get(i3)).getUid() != longValue) {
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
                        ch5 ch5Var2 = new ch5(getContext(), obj, null, true, fhbVar.H0);
                        ch5Var2.setOnClickListener(this);
                        arrayList3.add(ch5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        s9a s9aVar = ugbVar.d;
        ArrayList arrayList5 = s9aVar.e;
        ArrayList arrayList6 = s9aVar.d;
        ArrayList arrayList7 = s9aVar.f;
        chb chbVar = (chb) s9aVar.n;
        chbVar.I = true;
        ArrayList arrayList8 = chbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = s9aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((ch5) arrayList2.get(i4)).setOnClickListener(null);
        }
        s9aVar.c();
        if (z) {
            s9aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            s9aVar.b = animatorSet;
            animatorSet.addListener(new bhb(s9aVar, arrayList2, (byte) 0));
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
                ch5 ch5Var3 = (ch5) arrayList2.get(i5);
                arrayList5.add(ch5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(ch5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ch5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ch5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                ch5 ch5Var4 = (ch5) arrayList3.get(i6);
                arrayList6.add(ch5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(ch5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ch5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ch5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                s9aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            s9aVar.b = null;
            s9aVar.c = false;
            chbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            s9aVar.addView((View) arrayList3.get(i8));
        }
        s9aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        float f = 1.0f;
        ugb ugbVar = this.y;
        if (!z && !this.V && getTranslationX() == 0.0f) {
            if (!this.O || Math.abs(this.P - c) > 1.0f) {
                this.O = true;
                ValueAnimator valueAnimator = this.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Q = null;
                }
                float translationY = ugbVar.getTranslationY();
                this.P = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.Q = ofFloat;
                ofFloat.addUpdateListener(new saa(this, (byte) 26));
                this.Q.addListener(new kcb(this, (byte) 3));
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
            ugbVar.setTranslationY(c);
        }
        boolean z3 = this.G;
        i58 i58Var = this.F;
        if (!z3) {
            i58Var.setVisibility(8);
            return;
        }
        i58Var.setVisibility(0);
        float f2 = -i58Var.getHeight();
        int i = 0;
        while (true) {
            td9 td9Var = this.f;
            if (i < td9Var.getChildCount()) {
                View childAt = td9Var.getChildAt(i);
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
            ee0 ee0Var = (ee0) i58Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            ee0Var.c(true, f);
        }
        i58Var.setTranslationY(Math.max(pl.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = fhb.T1;
        rt7.f(this.a0.a).b(this, rt7.V);
    }

    @Override
    public final void onClick(View view) {
        ugb ugbVar = this.y;
        if (!ugbVar.e.contains(view)) {
            return;
        }
        ch5 ch5Var = (ch5) view;
        if (ch5Var.E) {
            ugbVar.f = null;
            s9a s9aVar = ugbVar.d;
            chb chbVar = (chb) s9aVar.n;
            chbVar.I = true;
            chbVar.e.remove(ch5Var);
            ch5Var.setOnClickListener(null);
            s9aVar.c();
            s9aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            s9aVar.b = animatorSet;
            animatorSet.addListener(new ik8((Object) s9aVar, (Object) ch5Var, (byte) 18));
            ArrayList arrayList = s9aVar.h;
            arrayList.clear();
            arrayList.add(ch5Var);
            ArrayList arrayList2 = s9aVar.d;
            arrayList2.clear();
            s9aVar.e.clear();
            arrayList2.add(ch5Var);
            ArrayList arrayList3 = s9aVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(ch5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ch5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ch5Var, View.ALPHA, 1.0f, 0.0f));
            s9aVar.requestLayout();
            long uid = ch5Var.getUid();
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
            ch5 ch5Var2 = ugbVar.f;
            if (ch5Var2 != null) {
                ch5Var2.a();
                ugbVar.f = null;
            }
            ugbVar.f = ch5Var;
            ch5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = fhb.T1;
        rt7.f(this.a0.a).n(this, rt7.V);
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
        int i3 = fhb.T1;
        fhb fhbVar = this.a0;
        int i4 = fhbVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        int i5 = pl.m;
        if (this.a == 0) {
            M = 0;
        } else {
            M = pl.M(56.0f);
        }
        this.e.setPadding(0, i5 + M, 0, 0);
        boolean z = this.W;
        boolean z2 = fhbVar.d;
        ygb ygbVar = this.r;
        td9 td9Var = this.f;
        if (z != z2) {
            float c = c();
            if (fhbVar.d && c + Math.min(pl.M(150.0f), this.y.L) > td9Var.getPaddingTop()) {
                i96 i96Var = new i96(getContext(), 2, 0.7f);
                i96Var.a = 1;
                i96Var.p = -pl.M(56.0f);
                this.h.v0(i96Var);
            }
            int i6 = this.a;
            boolean z3 = fhbVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.U;
                } else {
                    f2 = 0.0f;
                }
                ygbVar.setTranslationY(f2);
                if (fhbVar.d) {
                    f3 = this.U;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.U;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = ygbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    ygbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                ygbVar.d = ofFloat;
                ofFloat.addUpdateListener(new xgb(ygbVar, (byte) 1));
                ygbVar.d.addListener(new kcb(ygbVar, (byte) 4));
                ygbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = ygbVar.d;
                j63 j63Var = hb.w;
                valueAnimator2.setInterpolator(j63Var);
                ygbVar.d.start();
                boolean z4 = fhbVar.d;
                int i8 = this.U;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(j63Var).withEndAction(new rgb(this, (byte) 0)).start();
            }
            this.W = fhbVar.d;
        }
        td9Var.setPadding(0, 0, 0, ygbVar.getMeasuredHeight());
    }
}
