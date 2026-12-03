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
public final class mfb extends FrameLayout implements View.OnClickListener, zr7 {
    public final g95 E;
    public final y38 F;
    public boolean G;
    public pd H;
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
    public final rfb a0;
    public final zl6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final lc9 f;
    public final u86 h;
    public final hfb n;
    public final kfb r;
    public final View s;
    public final a61 w;
    public final a61 x;
    public final ffb y;

    public mfb(rfb rfbVar, Context context) {
        super(context);
        this.a0 = rfbVar;
        this.b = new zl6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = rfb.T1;
        g95 g95Var = new g95(context, rfbVar.H0);
        this.E = g95Var;
        ffb ffbVar = new ffb(this, context, rfbVar.H0, new cfb(this, (byte) 4));
        this.y = ffbVar;
        int i2 = wtb.h5;
        uub.h(i2, rfbVar.H0, ffbVar);
        ffbVar.setOnSearchTextChange(new dfb(this, (byte) 3));
        y38 y38Var = new y38(context, rfbVar.H0);
        this.F = y38Var;
        y38Var.h = new cfb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, ol.M(56.0f) + ol.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, sye.e(-1, -1, 119));
        lc9 lc9Var = new lc9(context, rfbVar.H0);
        this.f = lc9Var;
        lc9Var.setClipToPadding(false);
        lc9Var.setTranslateSelector(true);
        hfb hfbVar = new hfb(this, context, rfbVar.H0, ffbVar, new za8(rfbVar, (byte) 2));
        this.n = hfbVar;
        lc9Var.setAdapter(hfbVar);
        hfbVar.h = lc9Var;
        u86 u86Var = new u86();
        this.h = u86Var;
        lc9Var.setLayoutManager(u86Var);
        lc9Var.setOnScrollListener(new y62(this, (byte) 2));
        lc9Var.setOnItemClickListener(new j2a(this, context, (byte) 7));
        frameLayout.addView(lc9Var, sye.c(-1.0f, -1));
        gfb gfbVar = new gfb(this);
        gfbVar.n(350L);
        gfbVar.o(j63.h);
        gfbVar.C = false;
        gfbVar.m = false;
        lc9Var.setItemAnimator(gfbVar);
        frameLayout.addView(ffbVar, sye.e(-1, -2, 55));
        frameLayout.addView(g95Var, sye.e(-1, 32, 55));
        addView(y38Var, sye.e(-1, -2, 55));
        kfb kfbVar = new kfb(this, context);
        this.r = kfbVar;
        kfbVar.setClickable(true);
        kfbVar.setOrientation(1);
        kfbVar.setPadding(ol.M(10.0f) + rfbVar.s0, ol.M(10.0f), ol.M(10.0f) + rfbVar.s0, ol.M(10.0f));
        uub.h(i2, rfbVar.H0, kfbVar);
        a61 a61Var = new a61(rfbVar.H0, context, true);
        this.w = a61Var;
        a61Var.setOnClickListener(new efb(this, (byte) 1));
        a61Var.f();
        kfbVar.addView(a61Var, sye.r(-1, 48, 87));
        a61 a61Var2 = new a61(rfbVar.H0, context, false);
        this.x = a61Var2;
        a61Var2.setOnClickListener(new efb(this, (byte) 2));
        a61Var2.f();
        kfbVar.addView(a61Var2, sye.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        uub.h(i2, rfbVar.H0, view);
        addView(view, sye.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(kfbVar, sye.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = ol.J3(lhc.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !cn9.t(" ", str, lowerCase)) {
                    String lowerCase2 = ol.J3(lhc.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !cn9.t(" ", str, lowerCase2)) {
                        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
                        if (arrayList != null) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                TLRPC.TL_username tL_username = arrayList.get(i);
                                if (tL_username.active && ol.J3(tL_username.username).toLowerCase().startsWith(str)) {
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
                String lowerCase3 = ol.J3(chat.title).toLowerCase();
                if (!lowerCase3.startsWith(str) && !cn9.t(" ", str, lowerCase3)) {
                    String lowerCase4 = ol.J3(ne2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !cn9.t(" ", str, lowerCase4)) {
                        ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
                        if (arrayList2 != null) {
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                                if (tL_username2.active && ol.J3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = rfb.T1;
            arrayList.addAll(yg7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                zl6 zl6Var = this.b;
                if (i2 >= zl6Var.m()) {
                    break;
                }
                long j = zl6Var.j(i2);
                if (((Boolean) zl6Var.n(i2)).booleanValue()) {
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
        rfb rfbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(rfbVar.j1);
            hashMap.putAll(rfbVar.k1);
        } else if (i == 5) {
            arrayList.addAll(rfbVar.z1);
        } else if (i == 1) {
            int i3 = rfb.T1;
            ArrayList C0 = rfbVar.C0();
            for (int i4 = 0; i4 < C0.size(); i4 = t5f.c(i4, 1, ((TLRPC.User) C0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(rfbVar.m1);
        } else if (i == 3) {
            arrayList.addAll(rfbVar.n1);
            hashMap.putAll(rfbVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        ffb ffbVar = this.y;
        ffbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        ffbVar.setVisibility(i2);
        ffbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        lc9 lc9Var = this.f;
        if (i5 != 0) {
            lc9Var.z0(0);
        }
        lc9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -z00.d(150.0f, Math.min(ol.M(150.0f), this.y.L), 0);
        while (true) {
            lc9 lc9Var = this.f;
            if (i < lc9Var.getChildCount()) {
                View childAt = lc9Var.getChildAt(i);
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
        pd pdVar;
        if (i == ds7.T && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (pdVar = this.H) != null && this.I == chatFull.id) {
            pdVar.b(350L);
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
        rfb rfbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = rfb.T1;
                TLRPC.User X1 = yg7.s1(rfbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !lhc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
                int i5 = rfb.T1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rfbVar.H0, context);
                alertDialog$Builder.a.U = of6.M0(2131744178, null);
                np8.y(null, 2131752562, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = rfb.T1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, rfbVar.H0, context2);
            alertDialog$Builder2.a.U = of6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(of6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new nt0(this, j, arrayList, (byte) 10));
            np8.y(null, 2131752562, alertDialog$Builder2, null);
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
        rfb rfbVar = this.a0;
        a61 a61Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        a61 a61Var2 = this.w;
        if (i2 == 0) {
            a61Var2.setShowZero(false);
            a61Var2.setEnabled(true);
            a61Var2.c(0, z);
            if (rfbVar.B1) {
                a61Var2.i(of6.M0(2131744194, null), z, true);
            } else if (rfbVar.P1) {
                a61Var2.i(of6.M0(2131744194, null), z, true);
            } else {
                int i4 = rfbVar.y1;
                if (i4 == 1) {
                    if (rfbVar.A1) {
                        i = 2131744259;
                    } else {
                        i = 2131744198;
                    }
                    a61Var2.i(of6.M0(i, null), z, true);
                } else {
                    a61Var2.i(of6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            a61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            a61Var2.setShowZero(false);
            a61Var2.setEnabled(true);
            a61Var2.i(of6.M0(2131744193, null), z, true);
            a61Var2.c(arrayList.size(), z);
            a61Var.setVisibility(8);
            return;
        }
        kfb kfbVar = this.r;
        if (i2 == 3) {
            int size = rfb.H0(arrayList, this.d).size();
            rfbVar.p1 = size;
            a61Var2.i(of6.M0(2131744194, null), z, true);
            a61Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            kfbVar.a(z2, z);
            a61Var2.c(size, z);
            if (size > 0) {
                z3 = true;
            }
            a61Var2.setEnabled(z3);
            a61Var.setVisibility(8);
        } else if (i2 == 2) {
            a61Var2.setShowZero(false);
            a61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                a61Var2.i(of6.M0(2131744194, null), z, true);
                a61Var2.c(0, z);
            } else {
                a61Var2.i(of6.M0(2131744199, null), z, true);
                a61Var2.c(arrayList.size(), z);
            }
            a61Var.setVisibility(8);
        } else if (i2 == 5) {
            a61Var2.setShowZero(true);
            a61Var2.setEnabled(!arrayList.isEmpty());
            a61Var2.c(arrayList.size(), z);
            a61Var.setVisibility(8);
        } else if (i2 == 6) {
            a61Var2.setShowZero(false);
            a61Var2.setEnabled(true);
            a61Var2.i(of6.M0(2131744193, null), z, true);
            int i5 = rfb.T1;
            wbb O1 = yg7.s1(rfbVar.a).O1();
            if (!O1.O) {
                while (true) {
                    zl6 zl6Var = this.b;
                    if (i3 >= zl6Var.m()) {
                        break;
                    }
                    long j = zl6Var.j(i3);
                    ((Boolean) zl6Var.n(i3)).getClass();
                    O1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                a61Var2.c(arrayList.size(), z);
            }
            a61Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = rfb.H0(rfbVar.j1, rfbVar.k1).size();
            rfbVar.l1 = size2;
            a61Var2.i(of6.M0(2131744194, null), z, true);
            a61Var2.setShowZero(false);
            kfbVar.a(false, z);
            a61Var2.c(size2, z);
            a61Var2.setEnabled(true);
            a61Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        boolean z2;
        rfb rfbVar = this.a0;
        ArrayList arrayList2 = rfbVar.z1;
        HashMap hashMap = rfbVar.o1;
        ArrayList arrayList3 = rfbVar.n1;
        ArrayList arrayList4 = rfbVar.m1;
        HashMap hashMap2 = rfbVar.k1;
        ArrayList arrayList5 = rfbVar.j1;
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
        if (this.a == 3 && (rfbVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    rfbVar.D1 = i2;
                }
            } else {
                this.S = rfbVar.D1;
                rfbVar.D1 = 3;
            }
        }
        HashSet H0 = rfb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            bfb bfbVar = (bfb) arrayList.get(i3);
            if (bfbVar != null) {
                byte b = bfbVar.i;
                if (b > 0) {
                    if (rfbVar.D1 != b) {
                        z3 = false;
                    }
                    bfbVar.k = z3;
                    bfbVar.l = false;
                } else {
                    TLRPC.User user = bfbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        bfbVar.k = contains;
                        if (contains || !H0.contains(Long.valueOf(bfbVar.g.id))) {
                            z3 = false;
                        }
                        bfbVar.l = z3;
                    } else {
                        TLRPC.Chat chat = bfbVar.h;
                        if (chat != null) {
                            bfbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            bfbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            lc9 lc9Var = this.f;
            if (i4 < lc9Var.getChildCount()) {
                View childAt = lc9Var.getChildAt(i4);
                if ((childAt instanceof qfb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                    bfb bfbVar2 = (bfb) arrayList.get(S);
                    qfb qfbVar = (qfb) childAt;
                    if (!bfbVar2.k && !bfbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    qfbVar.c(z2, z);
                    TLRPC.Chat chat2 = bfbVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (rfbVar.E0(chat2) > 200) {
                            f = 0.3f;
                        }
                        qfbVar.b(z, f);
                    } else {
                        if (bfbVar2.l && !bfbVar2.k) {
                            f = 0.5f;
                        }
                        qfbVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mfb.h(boolean):void");
    }

    public final void i(boolean z) {
        g95 g95Var = this.E;
        if (g95Var == null) {
            return;
        }
        if (rfb.H0(this.c, this.d).size() > 0) {
            g95Var.a(of6.M0(2131743271, null), new efb(this, (byte) 0));
        } else if (z) {
            g95Var.setRightText(null);
        } else {
            zi ziVar = g95Var.b;
            ziVar.c(null, false, true);
            ziVar.setOnClickListener(null);
            ziVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        ffb ffbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        HashSet H0 = rfb.H0(this.c, this.d);
        int i = this.a;
        rfb rfbVar = this.a0;
        if (i == 3) {
            rfbVar.p1 = H0.size();
        } else if (i == 4) {
            rfbVar.l1 = H0.size();
        }
        yg7 s1 = yg7.s1(rfbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            ffbVar = this.y;
            ArrayList arrayList4 = ffbVar.e;
            arrayList = ffbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            tg5 tg5Var = (tg5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(tg5Var.getUid()))) {
                arrayList2.add(tg5Var);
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
                    if (((tg5) arrayList.get(i3)).getUid() != longValue) {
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
                        tg5 tg5Var2 = new tg5(getContext(), obj, null, true, rfbVar.H0);
                        tg5Var2.setOnClickListener(this);
                        arrayList3.add(tg5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        k8a k8aVar = ffbVar.d;
        ArrayList arrayList5 = k8aVar.e;
        ArrayList arrayList6 = k8aVar.d;
        ArrayList arrayList7 = k8aVar.f;
        ofb ofbVar = (ofb) k8aVar.n;
        ofbVar.I = true;
        ArrayList arrayList8 = ofbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = k8aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((tg5) arrayList2.get(i4)).setOnClickListener(null);
        }
        k8aVar.c();
        if (z) {
            k8aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            k8aVar.b = animatorSet;
            animatorSet.addListener(new nfb(k8aVar, arrayList2, (byte) 0));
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
                tg5 tg5Var3 = (tg5) arrayList2.get(i5);
                arrayList5.add(tg5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(tg5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(tg5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(tg5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                tg5 tg5Var4 = (tg5) arrayList3.get(i6);
                arrayList6.add(tg5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(tg5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(tg5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(tg5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                k8aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            k8aVar.b = null;
            k8aVar.c = false;
            ofbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            k8aVar.addView((View) arrayList3.get(i8));
        }
        k8aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        float f = 1.0f;
        ffb ffbVar = this.y;
        if (!z && !this.V && getTranslationX() == 0.0f) {
            if (!this.O || Math.abs(this.P - c) > 1.0f) {
                this.O = true;
                ValueAnimator valueAnimator = this.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Q = null;
                }
                float translationY = ffbVar.getTranslationY();
                this.P = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.Q = ofFloat;
                ofFloat.addUpdateListener(new cja(this, (byte) 22));
                this.Q.addListener(new qb9(this, (byte) 29));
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
            ffbVar.setTranslationY(c);
        }
        boolean z3 = this.G;
        y38 y38Var = this.F;
        if (!z3) {
            y38Var.setVisibility(8);
            return;
        }
        y38Var.setVisibility(0);
        float f2 = -y38Var.getHeight();
        int i = 0;
        while (true) {
            lc9 lc9Var = this.f;
            if (i < lc9Var.getChildCount()) {
                View childAt = lc9Var.getChildAt(i);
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
            de0 de0Var = (de0) y38Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            de0Var.c(true, f);
        }
        y38Var.setTranslationY(Math.max(ol.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = rfb.T1;
        ds7.f(this.a0.a).b(this, ds7.T);
    }

    @Override
    public final void onClick(View view) {
        ffb ffbVar = this.y;
        if (!ffbVar.e.contains(view)) {
            return;
        }
        tg5 tg5Var = (tg5) view;
        if (tg5Var.E) {
            ffbVar.f = null;
            k8a k8aVar = ffbVar.d;
            ofb ofbVar = (ofb) k8aVar.n;
            ofbVar.I = true;
            ofbVar.e.remove(tg5Var);
            tg5Var.setOnClickListener(null);
            k8aVar.c();
            k8aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            k8aVar.b = animatorSet;
            animatorSet.addListener(new zi8((Object) k8aVar, (Object) tg5Var, (byte) 18));
            ArrayList arrayList = k8aVar.h;
            arrayList.clear();
            arrayList.add(tg5Var);
            ArrayList arrayList2 = k8aVar.d;
            arrayList2.clear();
            k8aVar.e.clear();
            arrayList2.add(tg5Var);
            ArrayList arrayList3 = k8aVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(tg5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(tg5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(tg5Var, View.ALPHA, 1.0f, 0.0f));
            k8aVar.requestLayout();
            long uid = tg5Var.getUid();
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
            tg5 tg5Var2 = ffbVar.f;
            if (tg5Var2 != null) {
                tg5Var2.a();
                ffbVar.f = null;
            }
            ffbVar.f = tg5Var;
            tg5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = rfb.T1;
        ds7.f(this.a0.a).n(this, ds7.T);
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
        int i3 = rfb.T1;
        rfb rfbVar = this.a0;
        int i4 = rfbVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        int i5 = ol.m;
        if (this.a == 0) {
            M = 0;
        } else {
            M = ol.M(56.0f);
        }
        this.e.setPadding(0, i5 + M, 0, 0);
        boolean z = this.W;
        boolean z2 = rfbVar.d;
        kfb kfbVar = this.r;
        lc9 lc9Var = this.f;
        if (z != z2) {
            float c = c();
            if (rfbVar.d && c + Math.min(ol.M(150.0f), this.y.L) > lc9Var.getPaddingTop()) {
                w86 w86Var = new w86(getContext(), 2, 0.7f);
                w86Var.a = 1;
                w86Var.p = -ol.M(56.0f);
                this.h.v0(w86Var);
            }
            int i6 = this.a;
            boolean z3 = rfbVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.U;
                } else {
                    f2 = 0.0f;
                }
                kfbVar.setTranslationY(f2);
                if (rfbVar.d) {
                    f3 = this.U;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.U;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = kfbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    kfbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                kfbVar.d = ofFloat;
                ofFloat.addUpdateListener(new ifb(kfbVar, (byte) 1));
                kfbVar.d.addListener(new jfb(kfbVar, (byte) 0));
                kfbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = kfbVar.d;
                j63 j63Var = hb.w;
                valueAnimator2.setInterpolator(j63Var);
                kfbVar.d.start();
                boolean z4 = rfbVar.d;
                int i8 = this.U;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(j63Var).withEndAction(new cfb(this, (byte) 0)).start();
            }
            this.W = rfbVar.d;
        }
        lc9Var.setPadding(0, 0, 0, kfbVar.getMeasuredHeight());
    }
}
