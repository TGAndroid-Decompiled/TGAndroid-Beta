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
public final class pdb extends FrameLayout implements View.OnClickListener, hq7 {
    public final p75 E;
    public final f28 F;
    public boolean G;
    public id H;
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
    public final udb a0;
    public final ik6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final ra9 f;
    public final e76 h;
    public final ldb n;
    public final ndb r;
    public final View s;
    public final d51 w;
    public final d51 x;
    public final jdb y;

    public pdb(udb udbVar, Context context) {
        super(context);
        this.a0 = udbVar;
        this.b = new ik6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = udb.X1;
        p75 p75Var = new p75(context, udbVar.J0);
        this.E = p75Var;
        jdb jdbVar = new jdb(this, context, udbVar.J0, new gdb(this, (byte) 4));
        this.y = jdbVar;
        int i2 = xrb.h5;
        vsb.h(i2, udbVar.J0, jdbVar);
        jdbVar.setOnSearchTextChange(new hdb(this, (byte) 3));
        f28 f28Var = new f28(context, udbVar.J0);
        this.F = f28Var;
        f28Var.h = new gdb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, hl.M(56.0f) + hl.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, rwe.e(-1, -1, 119));
        ra9 ra9Var = new ra9(context, udbVar.J0);
        this.f = ra9Var;
        ra9Var.setClipToPadding(false);
        ra9Var.setTranslateSelector(true);
        ldb ldbVar = new ldb(this, context, udbVar.J0, jdbVar, new g98(udbVar, (byte) 2));
        this.n = ldbVar;
        ra9Var.setAdapter(ldbVar);
        ldbVar.h = ra9Var;
        e76 e76Var = new e76();
        this.h = e76Var;
        ra9Var.setLayoutManager(e76Var);
        ra9Var.setOnScrollListener(new t52(this, (byte) 2));
        ra9Var.setOnItemClickListener(new r0a(this, context, (byte) 7));
        frameLayout.addView(ra9Var, rwe.c(-1.0f, -1));
        kdb kdbVar = new kdb(this);
        kdbVar.n(350L);
        kdbVar.o(v43.h);
        kdbVar.C = false;
        kdbVar.m = false;
        ra9Var.setItemAnimator(kdbVar);
        frameLayout.addView(jdbVar, rwe.e(-1, -2, 55));
        frameLayout.addView(p75Var, rwe.e(-1, 32, 55));
        addView(f28Var, rwe.e(-1, -2, 55));
        ndb ndbVar = new ndb(this, context);
        this.r = ndbVar;
        ndbVar.setClickable(true);
        ndbVar.setOrientation(1);
        ndbVar.setPadding(hl.M(10.0f) + udbVar.u0, hl.M(10.0f), hl.M(10.0f) + udbVar.u0, hl.M(10.0f));
        vsb.h(i2, udbVar.J0, ndbVar);
        d51 d51Var = new d51(udbVar.J0, context, true);
        this.w = d51Var;
        d51Var.setOnClickListener(new idb(this, (byte) 1));
        d51Var.f();
        ndbVar.addView(d51Var, rwe.r(-1, 48, 87));
        d51 d51Var2 = new d51(udbVar.J0, context, false);
        this.x = d51Var2;
        d51Var2.setOnClickListener(new idb(this, (byte) 2));
        d51Var2.f();
        ndbVar.addView(d51Var2, rwe.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        vsb.h(i2, udbVar.J0, view);
        addView(view, rwe.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(ndbVar, rwe.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = hl.J3(jfc.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !jl9.s(" ", str, lowerCase)) {
                    String lowerCase2 = hl.J3(jfc.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !jl9.s(" ", str, lowerCase2)) {
                        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
                        if (arrayList != null) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                TLRPC.TL_username tL_username = arrayList.get(i);
                                if (tL_username.active && hl.J3(tL_username.username).toLowerCase().startsWith(str)) {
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
                String lowerCase3 = hl.J3(chat.title).toLowerCase();
                if (!lowerCase3.startsWith(str) && !jl9.s(" ", str, lowerCase3)) {
                    String lowerCase4 = hl.J3(gd2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !jl9.s(" ", str, lowerCase4)) {
                        ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
                        if (arrayList2 != null) {
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                                if (tL_username2.active && hl.J3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = udb.X1;
            arrayList.addAll(ef7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                ik6 ik6Var = this.b;
                if (i2 >= ik6Var.m()) {
                    break;
                }
                long j = ik6Var.j(i2);
                if (((Boolean) ik6Var.n(i2)).booleanValue()) {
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
        udb udbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(udbVar.n1);
            hashMap.putAll(udbVar.o1);
        } else if (i == 5) {
            arrayList.addAll(udbVar.D1);
        } else if (i == 1) {
            int i3 = udb.X1;
            ArrayList I0 = udbVar.I0();
            for (int i4 = 0; i4 < I0.size(); i4 = rse.c(i4, 1, ((TLRPC.User) I0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(udbVar.q1);
        } else if (i == 3) {
            arrayList.addAll(udbVar.r1);
            hashMap.putAll(udbVar.s1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        jdb jdbVar = this.y;
        jdbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        jdbVar.setVisibility(i2);
        jdbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        ra9 ra9Var = this.f;
        if (i5 != 0) {
            ra9Var.y0(0);
        }
        ra9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -b00.d(150.0f, Math.min(hl.M(150.0f), this.y.L), 0);
        while (true) {
            ra9 ra9Var = this.f;
            if (i < ra9Var.getChildCount()) {
                View childAt = ra9Var.getChildAt(i);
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
        id idVar;
        if (i == lq7.T && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (idVar = this.H) != null && this.I == chatFull.id) {
            idVar.b(350L);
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
        udb udbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = udb.X1;
                TLRPC.User X1 = ef7.s1(udbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !jfc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
                int i5 = udb.X1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, udbVar.J0, context);
                alertDialog$Builder.a.U = xd6.M0(2131744184, null);
                tn8.y(null, 2131752562, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = udb.X1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, udbVar.J0, context2);
            alertDialog$Builder2.a.U = xd6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(xd6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new ps0(this, j, arrayList, (byte) 10));
            tn8.y(null, 2131752562, alertDialog$Builder2, null);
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
        udb udbVar = this.a0;
        d51 d51Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        d51 d51Var2 = this.w;
        if (i2 == 0) {
            d51Var2.setShowZero(false);
            d51Var2.setEnabled(true);
            d51Var2.c(0, z);
            if (udbVar.F1) {
                d51Var2.i(xd6.M0(2131744200, null), z, true);
            } else if (udbVar.T1) {
                d51Var2.i(xd6.M0(2131744200, null), z, true);
            } else {
                int i4 = udbVar.C1;
                if (i4 == 1) {
                    if (udbVar.E1) {
                        i = 2131744265;
                    } else {
                        i = 2131744204;
                    }
                    d51Var2.i(xd6.M0(i, null), z, true);
                } else {
                    d51Var2.i(xd6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            d51Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            d51Var2.setShowZero(false);
            d51Var2.setEnabled(true);
            d51Var2.i(xd6.M0(2131744199, null), z, true);
            d51Var2.c(arrayList.size(), z);
            d51Var.setVisibility(8);
            return;
        }
        ndb ndbVar = this.r;
        if (i2 == 3) {
            int size = udb.N0(arrayList, this.d).size();
            udbVar.t1 = size;
            d51Var2.i(xd6.M0(2131744200, null), z, true);
            d51Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ndbVar.a(z2, z);
            d51Var2.c(size, z);
            if (size > 0) {
                z3 = true;
            }
            d51Var2.setEnabled(z3);
            d51Var.setVisibility(8);
        } else if (i2 == 2) {
            d51Var2.setShowZero(false);
            d51Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                d51Var2.i(xd6.M0(2131744200, null), z, true);
                d51Var2.c(0, z);
            } else {
                d51Var2.i(xd6.M0(2131744205, null), z, true);
                d51Var2.c(arrayList.size(), z);
            }
            d51Var.setVisibility(8);
        } else if (i2 == 5) {
            d51Var2.setShowZero(true);
            d51Var2.setEnabled(!arrayList.isEmpty());
            d51Var2.c(arrayList.size(), z);
            d51Var.setVisibility(8);
        } else if (i2 == 6) {
            d51Var2.setShowZero(false);
            d51Var2.setEnabled(true);
            d51Var2.i(xd6.M0(2131744199, null), z, true);
            int i5 = udb.X1;
            z9b O1 = ef7.s1(udbVar.a).O1();
            if (!O1.O) {
                while (true) {
                    ik6 ik6Var = this.b;
                    if (i3 >= ik6Var.m()) {
                        break;
                    }
                    long j = ik6Var.j(i3);
                    ((Boolean) ik6Var.n(i3)).getClass();
                    O1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                d51Var2.c(arrayList.size(), z);
            }
            d51Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = udb.N0(udbVar.n1, udbVar.o1).size();
            udbVar.p1 = size2;
            d51Var2.i(xd6.M0(2131744200, null), z, true);
            d51Var2.setShowZero(false);
            ndbVar.a(false, z);
            d51Var2.c(size2, z);
            d51Var2.setEnabled(true);
            d51Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        boolean z2;
        udb udbVar = this.a0;
        ArrayList arrayList2 = udbVar.D1;
        HashMap hashMap = udbVar.s1;
        ArrayList arrayList3 = udbVar.r1;
        ArrayList arrayList4 = udbVar.q1;
        HashMap hashMap2 = udbVar.o1;
        ArrayList arrayList5 = udbVar.n1;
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
        if (this.a == 3 && (udbVar.H1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    udbVar.H1 = i2;
                }
            } else {
                this.S = udbVar.H1;
                udbVar.H1 = 3;
            }
        }
        HashSet N0 = udb.N0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            fdb fdbVar = (fdb) arrayList.get(i3);
            if (fdbVar != null) {
                byte b = fdbVar.i;
                if (b > 0) {
                    if (udbVar.H1 != b) {
                        z3 = false;
                    }
                    fdbVar.k = z3;
                    fdbVar.l = false;
                } else {
                    TLRPC.User user = fdbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        fdbVar.k = contains;
                        if (contains || !N0.contains(Long.valueOf(fdbVar.g.id))) {
                            z3 = false;
                        }
                        fdbVar.l = z3;
                    } else {
                        TLRPC.Chat chat = fdbVar.h;
                        if (chat != null) {
                            fdbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            fdbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            ra9 ra9Var = this.f;
            if (i4 < ra9Var.getChildCount()) {
                View childAt = ra9Var.getChildAt(i4);
                if ((childAt instanceof tdb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                    fdb fdbVar2 = (fdb) arrayList.get(S);
                    tdb tdbVar = (tdb) childAt;
                    if (!fdbVar2.k && !fdbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    tdbVar.c(z2, z);
                    TLRPC.Chat chat2 = fdbVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (udbVar.K0(chat2) > 200) {
                            f = 0.3f;
                        }
                        tdbVar.b(z, f);
                    } else {
                        if (fdbVar2.l && !fdbVar2.k) {
                            f = 0.5f;
                        }
                        tdbVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pdb.h(boolean):void");
    }

    public final void i(boolean z) {
        p75 p75Var = this.E;
        if (p75Var == null) {
            return;
        }
        if (udb.N0(this.c, this.d).size() > 0) {
            p75Var.a(xd6.M0(2131743277, null), new idb(this, (byte) 0));
        } else if (z) {
            p75Var.setRightText(null);
        } else {
            si siVar = p75Var.b;
            siVar.c(null, false, true);
            siVar.setOnClickListener(null);
            siVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        jdb jdbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        HashSet N0 = udb.N0(this.c, this.d);
        int i = this.a;
        udb udbVar = this.a0;
        if (i == 3) {
            udbVar.t1 = N0.size();
        } else if (i == 4) {
            udbVar.p1 = N0.size();
        }
        ef7 s1 = ef7.s1(udbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            jdbVar = this.y;
            ArrayList arrayList4 = jdbVar.e;
            arrayList = jdbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            bf5 bf5Var = (bf5) arrayList.get(i2);
            if (!N0.contains(Long.valueOf(bf5Var.getUid()))) {
                arrayList2.add(bf5Var);
            }
            i2++;
        }
        Iterator it = N0.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            int i3 = 0;
            while (true) {
                if (i3 < arrayList.size()) {
                    if (((bf5) arrayList.get(i3)).getUid() != longValue) {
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
                        bf5 bf5Var2 = new bf5(getContext(), obj, null, true, udbVar.J0);
                        bf5Var2.setOnClickListener(this);
                        arrayList3.add(bf5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        s6a s6aVar = jdbVar.d;
        ArrayList arrayList5 = s6aVar.e;
        ArrayList arrayList6 = s6aVar.d;
        ArrayList arrayList7 = s6aVar.f;
        rdb rdbVar = (rdb) s6aVar.n;
        rdbVar.I = true;
        ArrayList arrayList8 = rdbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = s6aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((bf5) arrayList2.get(i4)).setOnClickListener(null);
        }
        s6aVar.c();
        if (z) {
            s6aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            s6aVar.b = animatorSet;
            animatorSet.addListener(new qdb(s6aVar, arrayList2, (byte) 0));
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
                bf5 bf5Var3 = (bf5) arrayList2.get(i5);
                arrayList5.add(bf5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(bf5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(bf5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(bf5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                bf5 bf5Var4 = (bf5) arrayList3.get(i6);
                arrayList6.add(bf5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(bf5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(bf5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(bf5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                s6aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            s6aVar.b = null;
            s6aVar.c = false;
            rdbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            s6aVar.addView((View) arrayList3.get(i8));
        }
        s6aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        float f = 1.0f;
        jdb jdbVar = this.y;
        if (!z && !this.V && getTranslationX() == 0.0f) {
            if (!this.O || Math.abs(this.P - c) > 1.0f) {
                this.O = true;
                ValueAnimator valueAnimator = this.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Q = null;
                }
                float translationY = jdbVar.getTranslationY();
                this.P = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.Q = ofFloat;
                ofFloat.addUpdateListener(new opa(this, (byte) 18));
                this.Q.addListener(new gs9(this, (byte) 27));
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
            jdbVar.setTranslationY(c);
        }
        boolean z3 = this.G;
        f28 f28Var = this.F;
        if (!z3) {
            f28Var.setVisibility(8);
            return;
        }
        f28Var.setVisibility(0);
        float f2 = -f28Var.getHeight();
        int i = 0;
        while (true) {
            ra9 ra9Var = this.f;
            if (i < ra9Var.getChildCount()) {
                View childAt = ra9Var.getChildAt(i);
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
            gd0 gd0Var = (gd0) f28Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            gd0Var.c(true, f);
        }
        f28Var.setTranslationY(Math.max(hl.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = udb.X1;
        lq7.f(this.a0.a).b(this, lq7.T);
    }

    @Override
    public final void onClick(View view) {
        jdb jdbVar = this.y;
        if (!jdbVar.e.contains(view)) {
            return;
        }
        bf5 bf5Var = (bf5) view;
        if (bf5Var.E) {
            jdbVar.f = null;
            s6a s6aVar = jdbVar.d;
            rdb rdbVar = (rdb) s6aVar.n;
            rdbVar.I = true;
            rdbVar.e.remove(bf5Var);
            bf5Var.setOnClickListener(null);
            s6aVar.c();
            s6aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            s6aVar.b = animatorSet;
            animatorSet.addListener(new fh8((Object) s6aVar, (Object) bf5Var, (byte) 18));
            ArrayList arrayList = s6aVar.h;
            arrayList.clear();
            arrayList.add(bf5Var);
            ArrayList arrayList2 = s6aVar.d;
            arrayList2.clear();
            s6aVar.e.clear();
            arrayList2.add(bf5Var);
            ArrayList arrayList3 = s6aVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(bf5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(bf5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(bf5Var, View.ALPHA, 1.0f, 0.0f));
            s6aVar.requestLayout();
            long uid = bf5Var.getUid();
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
            bf5 bf5Var2 = jdbVar.f;
            if (bf5Var2 != null) {
                bf5Var2.a();
                jdbVar.f = null;
            }
            jdbVar.f = bf5Var;
            bf5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = udb.X1;
        lq7.f(this.a0.a).n(this, lq7.T);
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
        int i3 = udb.X1;
        udb udbVar = this.a0;
        int i4 = udbVar.f;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        int i5 = hl.m;
        if (this.a == 0) {
            M = 0;
        } else {
            M = hl.M(56.0f);
        }
        this.e.setPadding(0, i5 + M, 0, 0);
        boolean z = this.W;
        boolean z2 = udbVar.d;
        ndb ndbVar = this.r;
        ra9 ra9Var = this.f;
        if (z != z2) {
            float c = c();
            if (udbVar.d && c + Math.min(hl.M(150.0f), this.y.L) > ra9Var.getPaddingTop()) {
                g76 g76Var = new g76(getContext(), 2, 0.7f);
                g76Var.a = 1;
                g76Var.p = -hl.M(56.0f);
                this.h.v0(g76Var);
            }
            int i6 = this.a;
            boolean z3 = udbVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.U;
                } else {
                    f2 = 0.0f;
                }
                ndbVar.setTranslationY(f2);
                if (udbVar.d) {
                    f3 = this.U;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.U;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = ndbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    ndbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                ndbVar.d = ofFloat;
                ofFloat.addUpdateListener(new mdb(ndbVar, (byte) 1));
                ndbVar.d.addListener(new gs9(ndbVar, (byte) 28));
                ndbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = ndbVar.d;
                v43 v43Var = hb.w;
                valueAnimator2.setInterpolator(v43Var);
                ndbVar.d.start();
                boolean z4 = udbVar.d;
                int i8 = this.U;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(v43Var).withEndAction(new gdb(this, (byte) 0)).start();
            }
            this.W = udbVar.d;
        }
        ra9Var.setPadding(0, 0, 0, ndbVar.getMeasuredHeight());
    }
}
