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
public final class nfb extends FrameLayout implements View.OnClickListener, as7 {
    public final h95 E;
    public final z38 F;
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
    public final sfb a0;
    public final am6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final mc9 f;
    public final v86 h;
    public final ifb n;
    public final lfb r;
    public final View s;
    public final a61 w;
    public final a61 x;
    public final gfb y;

    public nfb(sfb sfbVar, Context context) {
        super(context);
        this.a0 = sfbVar;
        this.b = new am6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = sfb.T1;
        h95 h95Var = new h95(context, sfbVar.H0);
        this.E = h95Var;
        gfb gfbVar = new gfb(this, context, sfbVar.H0, new dfb(this, (byte) 4));
        this.y = gfbVar;
        int i2 = xtb.h5;
        vub.h(i2, sfbVar.H0, gfbVar);
        gfbVar.setOnSearchTextChange(new efb(this, (byte) 3));
        z38 z38Var = new z38(context, sfbVar.H0);
        this.F = z38Var;
        z38Var.h = new dfb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, ol.M(56.0f) + ol.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, tye.e(-1, -1, 119));
        mc9 mc9Var = new mc9(context, sfbVar.H0);
        this.f = mc9Var;
        mc9Var.setClipToPadding(false);
        mc9Var.setTranslateSelector(true);
        ifb ifbVar = new ifb(this, context, sfbVar.H0, gfbVar, new ab8(sfbVar, (byte) 2));
        this.n = ifbVar;
        mc9Var.setAdapter(ifbVar);
        ifbVar.h = mc9Var;
        v86 v86Var = new v86();
        this.h = v86Var;
        mc9Var.setLayoutManager(v86Var);
        mc9Var.setOnScrollListener(new y62(this, (byte) 2));
        mc9Var.setOnItemClickListener(new k2a(this, context, (byte) 7));
        frameLayout.addView(mc9Var, tye.c(-1.0f, -1));
        hfb hfbVar = new hfb(this);
        hfbVar.n(350L);
        hfbVar.o(j63.h);
        hfbVar.C = false;
        hfbVar.m = false;
        mc9Var.setItemAnimator(hfbVar);
        frameLayout.addView(gfbVar, tye.e(-1, -2, 55));
        frameLayout.addView(h95Var, tye.e(-1, 32, 55));
        addView(z38Var, tye.e(-1, -2, 55));
        lfb lfbVar = new lfb(this, context);
        this.r = lfbVar;
        lfbVar.setClickable(true);
        lfbVar.setOrientation(1);
        lfbVar.setPadding(ol.M(10.0f) + sfbVar.s0, ol.M(10.0f), ol.M(10.0f) + sfbVar.s0, ol.M(10.0f));
        vub.h(i2, sfbVar.H0, lfbVar);
        a61 a61Var = new a61(sfbVar.H0, context, true);
        this.w = a61Var;
        a61Var.setOnClickListener(new ffb(this, (byte) 1));
        a61Var.f();
        lfbVar.addView(a61Var, tye.r(-1, 48, 87));
        a61 a61Var2 = new a61(sfbVar.H0, context, false);
        this.x = a61Var2;
        a61Var2.setOnClickListener(new ffb(this, (byte) 2));
        a61Var2.f();
        lfbVar.addView(a61Var2, tye.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        vub.h(i2, sfbVar.H0, view);
        addView(view, tye.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(lfbVar, tye.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = ol.J3(mhc.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !dn9.t(" ", str, lowerCase)) {
                    String lowerCase2 = ol.J3(mhc.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !dn9.t(" ", str, lowerCase2)) {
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
                if (!lowerCase3.startsWith(str) && !dn9.t(" ", str, lowerCase3)) {
                    String lowerCase4 = ol.J3(ne2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !dn9.t(" ", str, lowerCase4)) {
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
            int i = sfb.T1;
            arrayList.addAll(zg7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                am6 am6Var = this.b;
                if (i2 >= am6Var.m()) {
                    break;
                }
                long j = am6Var.j(i2);
                if (((Boolean) am6Var.n(i2)).booleanValue()) {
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
        sfb sfbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(sfbVar.j1);
            hashMap.putAll(sfbVar.k1);
        } else if (i == 5) {
            arrayList.addAll(sfbVar.z1);
        } else if (i == 1) {
            int i3 = sfb.T1;
            ArrayList C0 = sfbVar.C0();
            for (int i4 = 0; i4 < C0.size(); i4 = u5f.c(i4, 1, ((TLRPC.User) C0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(sfbVar.m1);
        } else if (i == 3) {
            arrayList.addAll(sfbVar.n1);
            hashMap.putAll(sfbVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        gfb gfbVar = this.y;
        gfbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        gfbVar.setVisibility(i2);
        gfbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        mc9 mc9Var = this.f;
        if (i5 != 0) {
            mc9Var.z0(0);
        }
        mc9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -z00.d(150.0f, Math.min(ol.M(150.0f), this.y.L), 0);
        while (true) {
            mc9 mc9Var = this.f;
            if (i < mc9Var.getChildCount()) {
                View childAt = mc9Var.getChildAt(i);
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
        if (i == es7.T && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (pdVar = this.H) != null && this.I == chatFull.id) {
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
        sfb sfbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = sfb.T1;
                TLRPC.User X1 = zg7.s1(sfbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !mhc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
                int i5 = sfb.T1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sfbVar.H0, context);
                alertDialog$Builder.a.U = pf6.M0(2131744178, null);
                op8.y(null, 2131752562, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = sfb.T1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, sfbVar.H0, context2);
            alertDialog$Builder2.a.U = pf6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(pf6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new nt0(this, j, arrayList, (byte) 10));
            op8.y(null, 2131752562, alertDialog$Builder2, null);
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
        sfb sfbVar = this.a0;
        a61 a61Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        a61 a61Var2 = this.w;
        if (i2 == 0) {
            a61Var2.setShowZero(false);
            a61Var2.setEnabled(true);
            a61Var2.c(0, z);
            if (sfbVar.B1) {
                a61Var2.i(pf6.M0(2131744194, null), z, true);
            } else if (sfbVar.P1) {
                a61Var2.i(pf6.M0(2131744194, null), z, true);
            } else {
                int i4 = sfbVar.y1;
                if (i4 == 1) {
                    if (sfbVar.A1) {
                        i = 2131744259;
                    } else {
                        i = 2131744198;
                    }
                    a61Var2.i(pf6.M0(i, null), z, true);
                } else {
                    a61Var2.i(pf6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            a61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            a61Var2.setShowZero(false);
            a61Var2.setEnabled(true);
            a61Var2.i(pf6.M0(2131744193, null), z, true);
            a61Var2.c(arrayList.size(), z);
            a61Var.setVisibility(8);
            return;
        }
        lfb lfbVar = this.r;
        if (i2 == 3) {
            int size = sfb.H0(arrayList, this.d).size();
            sfbVar.p1 = size;
            a61Var2.i(pf6.M0(2131744194, null), z, true);
            a61Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            lfbVar.a(z2, z);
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
                a61Var2.i(pf6.M0(2131744194, null), z, true);
                a61Var2.c(0, z);
            } else {
                a61Var2.i(pf6.M0(2131744199, null), z, true);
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
            a61Var2.i(pf6.M0(2131744193, null), z, true);
            int i5 = sfb.T1;
            xbb O1 = zg7.s1(sfbVar.a).O1();
            if (!O1.O) {
                while (true) {
                    am6 am6Var = this.b;
                    if (i3 >= am6Var.m()) {
                        break;
                    }
                    long j = am6Var.j(i3);
                    ((Boolean) am6Var.n(i3)).getClass();
                    O1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                a61Var2.c(arrayList.size(), z);
            }
            a61Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = sfb.H0(sfbVar.j1, sfbVar.k1).size();
            sfbVar.l1 = size2;
            a61Var2.i(pf6.M0(2131744194, null), z, true);
            a61Var2.setShowZero(false);
            lfbVar.a(false, z);
            a61Var2.c(size2, z);
            a61Var2.setEnabled(true);
            a61Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        boolean z2;
        sfb sfbVar = this.a0;
        ArrayList arrayList2 = sfbVar.z1;
        HashMap hashMap = sfbVar.o1;
        ArrayList arrayList3 = sfbVar.n1;
        ArrayList arrayList4 = sfbVar.m1;
        HashMap hashMap2 = sfbVar.k1;
        ArrayList arrayList5 = sfbVar.j1;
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
        if (this.a == 3 && (sfbVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    sfbVar.D1 = i2;
                }
            } else {
                this.S = sfbVar.D1;
                sfbVar.D1 = 3;
            }
        }
        HashSet H0 = sfb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            cfb cfbVar = (cfb) arrayList.get(i3);
            if (cfbVar != null) {
                byte b = cfbVar.i;
                if (b > 0) {
                    if (sfbVar.D1 != b) {
                        z3 = false;
                    }
                    cfbVar.k = z3;
                    cfbVar.l = false;
                } else {
                    TLRPC.User user = cfbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        cfbVar.k = contains;
                        if (contains || !H0.contains(Long.valueOf(cfbVar.g.id))) {
                            z3 = false;
                        }
                        cfbVar.l = z3;
                    } else {
                        TLRPC.Chat chat = cfbVar.h;
                        if (chat != null) {
                            cfbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            cfbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            mc9 mc9Var = this.f;
            if (i4 < mc9Var.getChildCount()) {
                View childAt = mc9Var.getChildAt(i4);
                if ((childAt instanceof rfb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                    cfb cfbVar2 = (cfb) arrayList.get(S);
                    rfb rfbVar = (rfb) childAt;
                    if (!cfbVar2.k && !cfbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    rfbVar.c(z2, z);
                    TLRPC.Chat chat2 = cfbVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (sfbVar.E0(chat2) > 200) {
                            f = 0.3f;
                        }
                        rfbVar.b(z, f);
                    } else {
                        if (cfbVar2.l && !cfbVar2.k) {
                            f = 0.5f;
                        }
                        rfbVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nfb.h(boolean):void");
    }

    public final void i(boolean z) {
        h95 h95Var = this.E;
        if (h95Var == null) {
            return;
        }
        if (sfb.H0(this.c, this.d).size() > 0) {
            h95Var.a(pf6.M0(2131743271, null), new ffb(this, (byte) 0));
        } else if (z) {
            h95Var.setRightText(null);
        } else {
            zi ziVar = h95Var.b;
            ziVar.c(null, false, true);
            ziVar.setOnClickListener(null);
            ziVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        gfb gfbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        HashSet H0 = sfb.H0(this.c, this.d);
        int i = this.a;
        sfb sfbVar = this.a0;
        if (i == 3) {
            sfbVar.p1 = H0.size();
        } else if (i == 4) {
            sfbVar.l1 = H0.size();
        }
        zg7 s1 = zg7.s1(sfbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            gfbVar = this.y;
            ArrayList arrayList4 = gfbVar.e;
            arrayList = gfbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            ug5 ug5Var = (ug5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(ug5Var.getUid()))) {
                arrayList2.add(ug5Var);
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
                    if (((ug5) arrayList.get(i3)).getUid() != longValue) {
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
                        ug5 ug5Var2 = new ug5(getContext(), obj, null, true, sfbVar.H0);
                        ug5Var2.setOnClickListener(this);
                        arrayList3.add(ug5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        l8a l8aVar = gfbVar.d;
        ArrayList arrayList5 = l8aVar.e;
        ArrayList arrayList6 = l8aVar.d;
        ArrayList arrayList7 = l8aVar.f;
        pfb pfbVar = (pfb) l8aVar.n;
        pfbVar.I = true;
        ArrayList arrayList8 = pfbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = l8aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((ug5) arrayList2.get(i4)).setOnClickListener(null);
        }
        l8aVar.c();
        if (z) {
            l8aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            l8aVar.b = animatorSet;
            animatorSet.addListener(new ofb(l8aVar, arrayList2, (byte) 0));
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
                ug5 ug5Var3 = (ug5) arrayList2.get(i5);
                arrayList5.add(ug5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(ug5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ug5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ug5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                ug5 ug5Var4 = (ug5) arrayList3.get(i6);
                arrayList6.add(ug5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(ug5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ug5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ug5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                l8aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            l8aVar.b = null;
            l8aVar.c = false;
            pfbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            l8aVar.addView((View) arrayList3.get(i8));
        }
        l8aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        float f = 1.0f;
        gfb gfbVar = this.y;
        if (!z && !this.V && getTranslationX() == 0.0f) {
            if (!this.O || Math.abs(this.P - c) > 1.0f) {
                this.O = true;
                ValueAnimator valueAnimator = this.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Q = null;
                }
                float translationY = gfbVar.getTranslationY();
                this.P = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.Q = ofFloat;
                ofFloat.addUpdateListener(new dja(this, (byte) 22));
                this.Q.addListener(new rb9(this, (byte) 29));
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
            gfbVar.setTranslationY(c);
        }
        boolean z3 = this.G;
        z38 z38Var = this.F;
        if (!z3) {
            z38Var.setVisibility(8);
            return;
        }
        z38Var.setVisibility(0);
        float f2 = -z38Var.getHeight();
        int i = 0;
        while (true) {
            mc9 mc9Var = this.f;
            if (i < mc9Var.getChildCount()) {
                View childAt = mc9Var.getChildAt(i);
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
            de0 de0Var = (de0) z38Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            de0Var.c(true, f);
        }
        z38Var.setTranslationY(Math.max(ol.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = sfb.T1;
        es7.f(this.a0.a).b(this, es7.T);
    }

    @Override
    public final void onClick(View view) {
        gfb gfbVar = this.y;
        if (!gfbVar.e.contains(view)) {
            return;
        }
        ug5 ug5Var = (ug5) view;
        if (ug5Var.E) {
            gfbVar.f = null;
            l8a l8aVar = gfbVar.d;
            pfb pfbVar = (pfb) l8aVar.n;
            pfbVar.I = true;
            pfbVar.e.remove(ug5Var);
            ug5Var.setOnClickListener(null);
            l8aVar.c();
            l8aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            l8aVar.b = animatorSet;
            animatorSet.addListener(new aj8((Object) l8aVar, (Object) ug5Var, (byte) 18));
            ArrayList arrayList = l8aVar.h;
            arrayList.clear();
            arrayList.add(ug5Var);
            ArrayList arrayList2 = l8aVar.d;
            arrayList2.clear();
            l8aVar.e.clear();
            arrayList2.add(ug5Var);
            ArrayList arrayList3 = l8aVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(ug5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ug5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ug5Var, View.ALPHA, 1.0f, 0.0f));
            l8aVar.requestLayout();
            long uid = ug5Var.getUid();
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
            ug5 ug5Var2 = gfbVar.f;
            if (ug5Var2 != null) {
                ug5Var2.a();
                gfbVar.f = null;
            }
            gfbVar.f = ug5Var;
            ug5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = sfb.T1;
        es7.f(this.a0.a).n(this, es7.T);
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
        int i3 = sfb.T1;
        sfb sfbVar = this.a0;
        int i4 = sfbVar.e;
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
        boolean z2 = sfbVar.d;
        lfb lfbVar = this.r;
        mc9 mc9Var = this.f;
        if (z != z2) {
            float c = c();
            if (sfbVar.d && c + Math.min(ol.M(150.0f), this.y.L) > mc9Var.getPaddingTop()) {
                x86 x86Var = new x86(getContext(), 2, 0.7f);
                x86Var.a = 1;
                x86Var.p = -ol.M(56.0f);
                this.h.v0(x86Var);
            }
            int i6 = this.a;
            boolean z3 = sfbVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.U;
                } else {
                    f2 = 0.0f;
                }
                lfbVar.setTranslationY(f2);
                if (sfbVar.d) {
                    f3 = this.U;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.U;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = lfbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    lfbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                lfbVar.d = ofFloat;
                ofFloat.addUpdateListener(new jfb(lfbVar, (byte) 1));
                lfbVar.d.addListener(new kfb(lfbVar, (byte) 0));
                lfbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = lfbVar.d;
                j63 j63Var = hb.w;
                valueAnimator2.setInterpolator(j63Var);
                lfbVar.d.start();
                boolean z4 = sfbVar.d;
                int i8 = this.U;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(j63Var).withEndAction(new dfb(this, (byte) 0)).start();
            }
            this.W = sfbVar.d;
        }
        mc9Var.setPadding(0, 0, 0, lfbVar.getMeasuredHeight());
    }
}
