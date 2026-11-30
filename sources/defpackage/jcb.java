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
public final class jcb extends FrameLayout implements View.OnClickListener, ap7 {
    public final m65 E;
    public final z08 F;
    public boolean G;
    public hd H;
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
    public final ocb a0;
    public final ej6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final l99 f;
    public final a66 h;
    public final fcb n;
    public final hcb r;
    public final View s;
    public final d51 w;
    public final d51 x;
    public final dcb y;

    public jcb(ocb ocbVar, Context context) {
        super(context);
        this.a0 = ocbVar;
        this.b = new ej6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = ocb.X1;
        m65 m65Var = new m65(context, ocbVar.J0);
        this.E = m65Var;
        dcb dcbVar = new dcb(this, context, ocbVar.J0, new acb(this, (byte) 4));
        this.y = dcbVar;
        int i2 = pqb.h5;
        nrb.h(i2, ocbVar.J0, dcbVar);
        dcbVar.setOnSearchTextChange(new bcb(this, (byte) 3));
        z08 z08Var = new z08(context, ocbVar.J0);
        this.F = z08Var;
        z08Var.h = new acb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, gl.M(56.0f) + gl.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, que.e(-1, -1, 119));
        l99 l99Var = new l99(context, ocbVar.J0);
        this.f = l99Var;
        l99Var.setClipToPadding(false);
        l99Var.setTranslateSelector(true);
        fcb fcbVar = new fcb(this, context, ocbVar.J0, dcbVar, new z78(ocbVar, (byte) 2));
        this.n = fcbVar;
        l99Var.setAdapter(fcbVar);
        fcbVar.h = l99Var;
        a66 a66Var = new a66();
        this.h = a66Var;
        l99Var.setLayoutManager(a66Var);
        l99Var.setOnScrollListener(new t52(this, (byte) 2));
        l99Var.setOnItemClickListener(new kz9(this, context, (byte) 7));
        frameLayout.addView(l99Var, que.c(-1.0f, -1));
        ecb ecbVar = new ecb(this);
        ecbVar.n(350L);
        ecbVar.o(t43.h);
        ecbVar.C = false;
        ecbVar.m = false;
        l99Var.setItemAnimator(ecbVar);
        frameLayout.addView(dcbVar, que.e(-1, -2, 55));
        frameLayout.addView(m65Var, que.e(-1, 32, 55));
        addView(z08Var, que.e(-1, -2, 55));
        hcb hcbVar = new hcb(this, context);
        this.r = hcbVar;
        hcbVar.setClickable(true);
        hcbVar.setOrientation(1);
        hcbVar.setPadding(gl.M(10.0f) + ocbVar.u0, gl.M(10.0f), gl.M(10.0f) + ocbVar.u0, gl.M(10.0f));
        nrb.h(i2, ocbVar.J0, hcbVar);
        d51 d51Var = new d51(ocbVar.J0, context, true);
        this.w = d51Var;
        d51Var.setOnClickListener(new ccb(this, (byte) 1));
        d51Var.f();
        hcbVar.addView(d51Var, que.r(-1, 48, 87));
        d51 d51Var2 = new d51(ocbVar.J0, context, false);
        this.x = d51Var2;
        d51Var2.setOnClickListener(new ccb(this, (byte) 2));
        d51Var2.f();
        hcbVar.addView(d51Var2, que.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        nrb.h(i2, ocbVar.J0, view);
        addView(view, que.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(hcbVar, que.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = gl.J3(cec.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !ck9.t(" ", str, lowerCase)) {
                    String lowerCase2 = gl.J3(cec.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !ck9.t(" ", str, lowerCase2)) {
                        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
                        if (arrayList != null) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                TLRPC.TL_username tL_username = arrayList.get(i);
                                if (tL_username.active && gl.J3(tL_username.username).toLowerCase().startsWith(str)) {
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
                String lowerCase3 = gl.J3(chat.title).toLowerCase();
                if (!lowerCase3.startsWith(str) && !ck9.t(" ", str, lowerCase3)) {
                    String lowerCase4 = gl.J3(fd2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !ck9.t(" ", str, lowerCase4)) {
                        ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
                        if (arrayList2 != null) {
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                                if (tL_username2.active && gl.J3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = ocb.X1;
            arrayList.addAll(ce7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                ej6 ej6Var = this.b;
                if (i2 >= ej6Var.m()) {
                    break;
                }
                long j = ej6Var.j(i2);
                if (((Boolean) ej6Var.n(i2)).booleanValue()) {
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
        ocb ocbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(ocbVar.n1);
            hashMap.putAll(ocbVar.o1);
        } else if (i == 5) {
            arrayList.addAll(ocbVar.D1);
        } else if (i == 1) {
            int i3 = ocb.X1;
            ArrayList I0 = ocbVar.I0();
            for (int i4 = 0; i4 < I0.size(); i4 = a2f.c(i4, 1, ((TLRPC.User) I0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(ocbVar.q1);
        } else if (i == 3) {
            arrayList.addAll(ocbVar.r1);
            hashMap.putAll(ocbVar.s1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        dcb dcbVar = this.y;
        dcbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        dcbVar.setVisibility(i2);
        dcbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        l99 l99Var = this.f;
        if (i5 != 0) {
            l99Var.y0(0);
        }
        l99Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -b00.d(150.0f, Math.min(gl.M(150.0f), this.y.L), 0);
        while (true) {
            l99 l99Var = this.f;
            if (i < l99Var.getChildCount()) {
                View childAt = l99Var.getChildAt(i);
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
        hd hdVar;
        if (i == ep7.T && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (hdVar = this.H) != null && this.I == chatFull.id) {
            hdVar.b(350L);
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
        ocb ocbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = ocb.X1;
                TLRPC.User X1 = ce7.s1(ocbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !cec.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
                int i5 = ocb.X1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ocbVar.J0, context);
                alertDialog$Builder.a.U = sc6.M0(2131744184, null);
                km8.y(null, 2131752562, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = ocb.X1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ocbVar.J0, context2);
            alertDialog$Builder2.a.U = sc6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(sc6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new ps0(this, j, arrayList, (byte) 10));
            km8.y(null, 2131752562, alertDialog$Builder2, null);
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
        ocb ocbVar = this.a0;
        d51 d51Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        d51 d51Var2 = this.w;
        if (i2 == 0) {
            d51Var2.setShowZero(false);
            d51Var2.setEnabled(true);
            d51Var2.c(0, z);
            if (ocbVar.F1) {
                d51Var2.i(sc6.M0(2131744200, null), z, true);
            } else if (ocbVar.T1) {
                d51Var2.i(sc6.M0(2131744200, null), z, true);
            } else {
                int i4 = ocbVar.C1;
                if (i4 == 1) {
                    if (ocbVar.E1) {
                        i = 2131744265;
                    } else {
                        i = 2131744204;
                    }
                    d51Var2.i(sc6.M0(i, null), z, true);
                } else {
                    d51Var2.i(sc6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            d51Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            d51Var2.setShowZero(false);
            d51Var2.setEnabled(true);
            d51Var2.i(sc6.M0(2131744199, null), z, true);
            d51Var2.c(arrayList.size(), z);
            d51Var.setVisibility(8);
            return;
        }
        hcb hcbVar = this.r;
        if (i2 == 3) {
            int size = ocb.N0(arrayList, this.d).size();
            ocbVar.t1 = size;
            d51Var2.i(sc6.M0(2131744200, null), z, true);
            d51Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            hcbVar.a(z2, z);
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
                d51Var2.i(sc6.M0(2131744200, null), z, true);
                d51Var2.c(0, z);
            } else {
                d51Var2.i(sc6.M0(2131744205, null), z, true);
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
            d51Var2.i(sc6.M0(2131744199, null), z, true);
            int i5 = ocb.X1;
            s8b O1 = ce7.s1(ocbVar.a).O1();
            if (!O1.O) {
                while (true) {
                    ej6 ej6Var = this.b;
                    if (i3 >= ej6Var.m()) {
                        break;
                    }
                    long j = ej6Var.j(i3);
                    ((Boolean) ej6Var.n(i3)).getClass();
                    O1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                d51Var2.c(arrayList.size(), z);
            }
            d51Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = ocb.N0(ocbVar.n1, ocbVar.o1).size();
            ocbVar.p1 = size2;
            d51Var2.i(sc6.M0(2131744200, null), z, true);
            d51Var2.setShowZero(false);
            hcbVar.a(false, z);
            d51Var2.c(size2, z);
            d51Var2.setEnabled(true);
            d51Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        boolean z2;
        ocb ocbVar = this.a0;
        ArrayList arrayList2 = ocbVar.D1;
        HashMap hashMap = ocbVar.s1;
        ArrayList arrayList3 = ocbVar.r1;
        ArrayList arrayList4 = ocbVar.q1;
        HashMap hashMap2 = ocbVar.o1;
        ArrayList arrayList5 = ocbVar.n1;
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
        if (this.a == 3 && (ocbVar.H1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    ocbVar.H1 = i2;
                }
            } else {
                this.S = ocbVar.H1;
                ocbVar.H1 = 3;
            }
        }
        HashSet N0 = ocb.N0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            zbb zbbVar = (zbb) arrayList.get(i3);
            if (zbbVar != null) {
                byte b = zbbVar.i;
                if (b > 0) {
                    if (ocbVar.H1 != b) {
                        z3 = false;
                    }
                    zbbVar.k = z3;
                    zbbVar.l = false;
                } else {
                    TLRPC.User user = zbbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        zbbVar.k = contains;
                        if (contains || !N0.contains(Long.valueOf(zbbVar.g.id))) {
                            z3 = false;
                        }
                        zbbVar.l = z3;
                    } else {
                        TLRPC.Chat chat = zbbVar.h;
                        if (chat != null) {
                            zbbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            zbbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            l99 l99Var = this.f;
            if (i4 < l99Var.getChildCount()) {
                View childAt = l99Var.getChildAt(i4);
                if ((childAt instanceof ncb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                    zbb zbbVar2 = (zbb) arrayList.get(S);
                    ncb ncbVar = (ncb) childAt;
                    if (!zbbVar2.k && !zbbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    ncbVar.c(z2, z);
                    TLRPC.Chat chat2 = zbbVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (ocbVar.K0(chat2) > 200) {
                            f = 0.3f;
                        }
                        ncbVar.b(z, f);
                    } else {
                        if (zbbVar2.l && !zbbVar2.k) {
                            f = 0.5f;
                        }
                        ncbVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jcb.h(boolean):void");
    }

    public final void i(boolean z) {
        m65 m65Var = this.E;
        if (m65Var == null) {
            return;
        }
        if (ocb.N0(this.c, this.d).size() > 0) {
            m65Var.a(sc6.M0(2131743277, null), new ccb(this, (byte) 0));
        } else if (z) {
            m65Var.setRightText(null);
        } else {
            ri riVar = m65Var.b;
            riVar.c(null, false, true);
            riVar.setOnClickListener(null);
            riVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        dcb dcbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        HashSet N0 = ocb.N0(this.c, this.d);
        int i = this.a;
        ocb ocbVar = this.a0;
        if (i == 3) {
            ocbVar.t1 = N0.size();
        } else if (i == 4) {
            ocbVar.p1 = N0.size();
        }
        ce7 s1 = ce7.s1(ocbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            dcbVar = this.y;
            ArrayList arrayList4 = dcbVar.e;
            arrayList = dcbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            xd5 xd5Var = (xd5) arrayList.get(i2);
            if (!N0.contains(Long.valueOf(xd5Var.getUid()))) {
                arrayList2.add(xd5Var);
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
                    if (((xd5) arrayList.get(i3)).getUid() != longValue) {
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
                        xd5 xd5Var2 = new xd5(getContext(), obj, null, true, ocbVar.J0);
                        xd5Var2.setOnClickListener(this);
                        arrayList3.add(xd5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        l5a l5aVar = dcbVar.d;
        ArrayList arrayList5 = l5aVar.e;
        ArrayList arrayList6 = l5aVar.d;
        ArrayList arrayList7 = l5aVar.f;
        lcb lcbVar = (lcb) l5aVar.n;
        lcbVar.I = true;
        ArrayList arrayList8 = lcbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = l5aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((xd5) arrayList2.get(i4)).setOnClickListener(null);
        }
        l5aVar.c();
        if (z) {
            l5aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            l5aVar.b = animatorSet;
            animatorSet.addListener(new kcb(l5aVar, arrayList2, (byte) 0));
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
                xd5 xd5Var3 = (xd5) arrayList2.get(i5);
                arrayList5.add(xd5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(xd5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(xd5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(xd5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                xd5 xd5Var4 = (xd5) arrayList3.get(i6);
                arrayList6.add(xd5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(xd5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(xd5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(xd5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                l5aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            l5aVar.b = null;
            l5aVar.c = false;
            lcbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            l5aVar.addView((View) arrayList3.get(i8));
        }
        l5aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        float f = 1.0f;
        dcb dcbVar = this.y;
        if (!z && !this.V && getTranslationX() == 0.0f) {
            if (!this.O || Math.abs(this.P - c) > 1.0f) {
                this.O = true;
                ValueAnimator valueAnimator = this.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Q = null;
                }
                float translationY = dcbVar.getTranslationY();
                this.P = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.Q = ofFloat;
                ofFloat.addUpdateListener(new hoa(this, (byte) 18));
                this.Q.addListener(new zq9(this, (byte) 27));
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
            dcbVar.setTranslationY(c);
        }
        boolean z3 = this.G;
        z08 z08Var = this.F;
        if (!z3) {
            z08Var.setVisibility(8);
            return;
        }
        z08Var.setVisibility(0);
        float f2 = -z08Var.getHeight();
        int i = 0;
        while (true) {
            l99 l99Var = this.f;
            if (i < l99Var.getChildCount()) {
                View childAt = l99Var.getChildAt(i);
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
            gd0 gd0Var = (gd0) z08Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            gd0Var.c(true, f);
        }
        z08Var.setTranslationY(Math.max(gl.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = ocb.X1;
        ep7.f(this.a0.a).b(this, ep7.T);
    }

    @Override
    public final void onClick(View view) {
        dcb dcbVar = this.y;
        if (!dcbVar.e.contains(view)) {
            return;
        }
        xd5 xd5Var = (xd5) view;
        if (xd5Var.E) {
            dcbVar.f = null;
            l5a l5aVar = dcbVar.d;
            lcb lcbVar = (lcb) l5aVar.n;
            lcbVar.I = true;
            lcbVar.e.remove(xd5Var);
            xd5Var.setOnClickListener(null);
            l5aVar.c();
            l5aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            l5aVar.b = animatorSet;
            animatorSet.addListener(new xf8((Object) l5aVar, (Object) xd5Var, (byte) 18));
            ArrayList arrayList = l5aVar.h;
            arrayList.clear();
            arrayList.add(xd5Var);
            ArrayList arrayList2 = l5aVar.d;
            arrayList2.clear();
            l5aVar.e.clear();
            arrayList2.add(xd5Var);
            ArrayList arrayList3 = l5aVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(xd5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(xd5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(xd5Var, View.ALPHA, 1.0f, 0.0f));
            l5aVar.requestLayout();
            long uid = xd5Var.getUid();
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
            xd5 xd5Var2 = dcbVar.f;
            if (xd5Var2 != null) {
                xd5Var2.a();
                dcbVar.f = null;
            }
            dcbVar.f = xd5Var;
            xd5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = ocb.X1;
        ep7.f(this.a0.a).n(this, ep7.T);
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
        int i3 = ocb.X1;
        ocb ocbVar = this.a0;
        int i4 = ocbVar.f;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        int i5 = gl.m;
        if (this.a == 0) {
            M = 0;
        } else {
            M = gl.M(56.0f);
        }
        this.e.setPadding(0, i5 + M, 0, 0);
        boolean z = this.W;
        boolean z2 = ocbVar.d;
        hcb hcbVar = this.r;
        l99 l99Var = this.f;
        if (z != z2) {
            float c = c();
            if (ocbVar.d && c + Math.min(gl.M(150.0f), this.y.L) > l99Var.getPaddingTop()) {
                c66 c66Var = new c66(getContext(), 2, 0.7f);
                c66Var.a = 1;
                c66Var.p = -gl.M(56.0f);
                this.h.v0(c66Var);
            }
            int i6 = this.a;
            boolean z3 = ocbVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.U;
                } else {
                    f2 = 0.0f;
                }
                hcbVar.setTranslationY(f2);
                if (ocbVar.d) {
                    f3 = this.U;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.U;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = hcbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    hcbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                hcbVar.d = ofFloat;
                ofFloat.addUpdateListener(new gcb(hcbVar, (byte) 1));
                hcbVar.d.addListener(new zq9(hcbVar, (byte) 28));
                hcbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = hcbVar.d;
                t43 t43Var = gb.w;
                valueAnimator2.setInterpolator(t43Var);
                hcbVar.d.start();
                boolean z4 = ocbVar.d;
                int i8 = this.U;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(t43Var).withEndAction(new acb(this, (byte) 0)).start();
            }
            this.W = ocbVar.d;
        }
        l99Var.setPadding(0, 0, 0, hcbVar.getMeasuredHeight());
    }
}
