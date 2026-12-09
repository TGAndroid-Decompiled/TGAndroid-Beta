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
public final class fib extends FrameLayout implements View.OnClickListener, zu7 {
    public final bb5 E;
    public final w68 F;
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
    public final kib a0;
    public final wn6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final hf9 f;
    public final ra6 h;
    public final bib n;
    public final dib r;
    public final View s;
    public final l61 w;
    public final l61 x;
    public final zhb y;

    public fib(kib kibVar, Context context) {
        super(context);
        this.a0 = kibVar;
        this.b = new wn6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = kib.T1;
        bb5 bb5Var = new bb5(context, kibVar.H0);
        this.E = bb5Var;
        zhb zhbVar = new zhb(this, context, kibVar.H0, new vhb(this, (byte) 4));
        this.y = zhbVar;
        int i2 = nwb.h5;
        lxb.h(i2, kibVar.H0, zhbVar);
        zhbVar.setOnSearchTextChange(new xhb(this, (byte) 3));
        w68 w68Var = new w68(context, kibVar.H0);
        this.F = w68Var;
        w68Var.h = new vhb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, bm.M(56.0f) + bm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, k1f.e(-1, -1, 119));
        hf9 hf9Var = new hf9(context, kibVar.H0);
        this.f = hf9Var;
        hf9Var.setClipToPadding(false);
        hf9Var.setTranslateSelector(true);
        bib bibVar = new bib(this, context, kibVar.H0, zhbVar, new vd8(kibVar, (byte) 2));
        this.n = bibVar;
        hf9Var.setAdapter(bibVar);
        bibVar.h = hf9Var;
        ra6 ra6Var = new ra6();
        this.h = ra6Var;
        hf9Var.setLayoutManager(ra6Var);
        hf9Var.setOnScrollListener(new h72(this, (byte) 2));
        hf9Var.setOnItemClickListener(new v7a(this, context, (byte) 7));
        frameLayout.addView(hf9Var, k1f.c(-1.0f, -1));
        aib aibVar = new aib(this);
        aibVar.n(350L);
        aibVar.o(t63.h);
        aibVar.C = false;
        aibVar.m = false;
        hf9Var.setItemAnimator(aibVar);
        frameLayout.addView(zhbVar, k1f.e(-1, -2, 55));
        frameLayout.addView(bb5Var, k1f.e(-1, 32, 55));
        addView(w68Var, k1f.e(-1, -2, 55));
        dib dibVar = new dib(this, context);
        this.r = dibVar;
        dibVar.setClickable(true);
        dibVar.setOrientation(1);
        dibVar.setPadding(bm.M(10.0f) + kibVar.s0, bm.M(10.0f), bm.M(10.0f) + kibVar.s0, bm.M(10.0f));
        lxb.h(i2, kibVar.H0, dibVar);
        l61 l61Var = new l61(kibVar.H0, context, true);
        this.w = l61Var;
        l61Var.setOnClickListener(new yhb(this, (byte) 1));
        l61Var.f();
        dibVar.addView(l61Var, k1f.r(-1, 48, 87));
        l61 l61Var2 = new l61(kibVar.H0, context, false);
        this.x = l61Var2;
        l61Var2.setOnClickListener(new yhb(this, (byte) 2));
        l61Var2.f();
        dibVar.addView(l61Var2, k1f.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        lxb.h(i2, kibVar.H0, view);
        addView(view, k1f.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(dibVar, k1f.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = bm.L3(bkc.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !op9.t(" ", str, lowerCase)) {
                    String lowerCase2 = bm.L3(bkc.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !op9.t(" ", str, lowerCase2)) {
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
                if (!lowerCase3.startsWith(str) && !op9.t(" ", str, lowerCase3)) {
                    String lowerCase4 = bm.L3(we2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !op9.t(" ", str, lowerCase4)) {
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
            int i = kib.T1;
            arrayList.addAll(xi7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                wn6 wn6Var = this.b;
                if (i2 >= wn6Var.m()) {
                    break;
                }
                long j = wn6Var.j(i2);
                if (((Boolean) wn6Var.n(i2)).booleanValue()) {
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
        kib kibVar = this.a0;
        if (i == 4) {
            arrayList.addAll(kibVar.j1);
            hashMap.putAll(kibVar.k1);
        } else if (i == 5) {
            arrayList.addAll(kibVar.z1);
        } else if (i == 1) {
            int i3 = kib.T1;
            ArrayList C0 = kibVar.C0();
            for (int i4 = 0; i4 < C0.size(); i4 = i8f.c(i4, 1, ((TLRPC.User) C0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(kibVar.m1);
        } else if (i == 3) {
            arrayList.addAll(kibVar.n1);
            hashMap.putAll(kibVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        zhb zhbVar = this.y;
        zhbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        zhbVar.setVisibility(i2);
        zhbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        hf9 hf9Var = this.f;
        if (i5 != 0) {
            hf9Var.z0(0);
        }
        hf9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -k10.d(150.0f, Math.min(bm.M(150.0f), this.y.L), 0);
        while (true) {
            hf9 hf9Var = this.f;
            if (i < hf9Var.getChildCount()) {
                View childAt = hf9Var.getChildAt(i);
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
        if (i == dv7.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (deVar = this.H) != null && this.I == chatFull.id) {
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
        kib kibVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = kib.T1;
                TLRPC.User X1 = xi7.s1(kibVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !bkc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
                int i5 = kib.T1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kibVar.H0, context);
                alertDialog$Builder.a.U = kh6.M0(2131744125, null);
                js8.y(null, 2131752563, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = kib.T1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, kibVar.H0, context2);
            alertDialog$Builder2.a.U = kh6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(kh6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new yt0(this, j, arrayList, (byte) 10));
            js8.y(null, 2131752563, alertDialog$Builder2, null);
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
        kib kibVar = this.a0;
        l61 l61Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        l61 l61Var2 = this.w;
        if (i2 == 0) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            l61Var2.c(0, z);
            if (kibVar.B1) {
                l61Var2.i(kh6.M0(2131744141, null), z, true);
            } else if (kibVar.P1) {
                l61Var2.i(kh6.M0(2131744141, null), z, true);
            } else {
                int i4 = kibVar.y1;
                if (i4 == 1) {
                    if (kibVar.A1) {
                        i = 2131744206;
                    } else {
                        i = 2131744145;
                    }
                    l61Var2.i(kh6.M0(i, null), z, true);
                } else {
                    l61Var2.i(kh6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            l61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            l61Var2.i(kh6.M0(2131744140, null), z, true);
            l61Var2.c(arrayList.size(), z);
            l61Var.setVisibility(8);
            return;
        }
        dib dibVar = this.r;
        if (i2 == 3) {
            int size = kib.H0(arrayList, this.d).size();
            kibVar.p1 = size;
            l61Var2.i(kh6.M0(2131744141, null), z, true);
            l61Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            dibVar.a(z2, z);
            l61Var2.c(size, z);
            if (size > 0) {
                z3 = true;
            }
            l61Var2.setEnabled(z3);
            l61Var.setVisibility(8);
        } else if (i2 == 2) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                l61Var2.i(kh6.M0(2131744141, null), z, true);
                l61Var2.c(0, z);
            } else {
                l61Var2.i(kh6.M0(2131744146, null), z, true);
                l61Var2.c(arrayList.size(), z);
            }
            l61Var.setVisibility(8);
        } else if (i2 == 5) {
            l61Var2.setShowZero(true);
            l61Var2.setEnabled(!arrayList.isEmpty());
            l61Var2.c(arrayList.size(), z);
            l61Var.setVisibility(8);
        } else if (i2 == 6) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            l61Var2.i(kh6.M0(2131744140, null), z, true);
            int i5 = kib.T1;
            reb O1 = xi7.s1(kibVar.a).O1();
            if (!O1.O) {
                while (true) {
                    wn6 wn6Var = this.b;
                    if (i3 >= wn6Var.m()) {
                        break;
                    }
                    long j = wn6Var.j(i3);
                    ((Boolean) wn6Var.n(i3)).getClass();
                    O1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                l61Var2.c(arrayList.size(), z);
            }
            l61Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = kib.H0(kibVar.j1, kibVar.k1).size();
            kibVar.l1 = size2;
            l61Var2.i(kh6.M0(2131744141, null), z, true);
            l61Var2.setShowZero(false);
            dibVar.a(false, z);
            l61Var2.c(size2, z);
            l61Var2.setEnabled(true);
            l61Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        boolean z2;
        kib kibVar = this.a0;
        ArrayList arrayList2 = kibVar.z1;
        HashMap hashMap = kibVar.o1;
        ArrayList arrayList3 = kibVar.n1;
        ArrayList arrayList4 = kibVar.m1;
        HashMap hashMap2 = kibVar.k1;
        ArrayList arrayList5 = kibVar.j1;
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
        if (this.a == 3 && (kibVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    kibVar.D1 = i2;
                }
            } else {
                this.S = kibVar.D1;
                kibVar.D1 = 3;
            }
        }
        HashSet H0 = kib.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            uhb uhbVar = (uhb) arrayList.get(i3);
            if (uhbVar != null) {
                byte b = uhbVar.i;
                if (b > 0) {
                    if (kibVar.D1 != b) {
                        z3 = false;
                    }
                    uhbVar.k = z3;
                    uhbVar.l = false;
                } else {
                    TLRPC.User user = uhbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        uhbVar.k = contains;
                        if (contains || !H0.contains(Long.valueOf(uhbVar.g.id))) {
                            z3 = false;
                        }
                        uhbVar.l = z3;
                    } else {
                        TLRPC.Chat chat = uhbVar.h;
                        if (chat != null) {
                            uhbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            uhbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            hf9 hf9Var = this.f;
            if (i4 < hf9Var.getChildCount()) {
                View childAt = hf9Var.getChildAt(i4);
                if ((childAt instanceof jib) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                    uhb uhbVar2 = (uhb) arrayList.get(S);
                    jib jibVar = (jib) childAt;
                    if (!uhbVar2.k && !uhbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    jibVar.c(z2, z);
                    TLRPC.Chat chat2 = uhbVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (kibVar.E0(chat2) > 200) {
                            f = 0.3f;
                        }
                        jibVar.b(z, f);
                    } else {
                        if (uhbVar2.l && !uhbVar2.k) {
                            f = 0.5f;
                        }
                        jibVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fib.h(boolean):void");
    }

    public final void i(boolean z) {
        bb5 bb5Var = this.E;
        if (bb5Var == null) {
            return;
        }
        if (kib.H0(this.c, this.d).size() > 0) {
            bb5Var.a(kh6.M0(2131743218, null), new yhb(this, (byte) 0));
        } else if (z) {
            bb5Var.setRightText(null);
        } else {
            mj mjVar = bb5Var.b;
            mjVar.c(null, false, true);
            mjVar.setOnClickListener(null);
            mjVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        zhb zhbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        HashSet H0 = kib.H0(this.c, this.d);
        int i = this.a;
        kib kibVar = this.a0;
        if (i == 3) {
            kibVar.p1 = H0.size();
        } else if (i == 4) {
            kibVar.l1 = H0.size();
        }
        xi7 s1 = xi7.s1(kibVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            zhbVar = this.y;
            ArrayList arrayList4 = zhbVar.e;
            arrayList = zhbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            mi5 mi5Var = (mi5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(mi5Var.getUid()))) {
                arrayList2.add(mi5Var);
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
                    if (((mi5) arrayList.get(i3)).getUid() != longValue) {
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
                        mi5 mi5Var2 = new mi5(getContext(), obj, null, true, kibVar.H0);
                        mi5Var2.setOnClickListener(this);
                        arrayList3.add(mi5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        yaa yaaVar = zhbVar.d;
        ArrayList arrayList5 = yaaVar.e;
        ArrayList arrayList6 = yaaVar.d;
        ArrayList arrayList7 = yaaVar.f;
        hib hibVar = (hib) yaaVar.n;
        hibVar.I = true;
        ArrayList arrayList8 = hibVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = yaaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((mi5) arrayList2.get(i4)).setOnClickListener(null);
        }
        yaaVar.c();
        if (z) {
            yaaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            yaaVar.b = animatorSet;
            animatorSet.addListener(new gib(yaaVar, arrayList2, (byte) 0));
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
                mi5 mi5Var3 = (mi5) arrayList2.get(i5);
                arrayList5.add(mi5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(mi5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(mi5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(mi5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                mi5 mi5Var4 = (mi5) arrayList3.get(i6);
                arrayList6.add(mi5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(mi5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(mi5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(mi5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                yaaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            yaaVar.b = null;
            yaaVar.c = false;
            hibVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            yaaVar.addView((View) arrayList3.get(i8));
        }
        yaaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        float f = 1.0f;
        zhb zhbVar = this.y;
        if (!z && !this.V && getTranslationX() == 0.0f) {
            if (!this.O || Math.abs(this.P - c) > 1.0f) {
                this.O = true;
                ValueAnimator valueAnimator = this.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Q = null;
                }
                float translationY = zhbVar.getTranslationY();
                this.P = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.Q = ofFloat;
                ofFloat.addUpdateListener(new whb(this, (byte) 0));
                this.Q.addListener(new tcb(this, (byte) 5));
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
            zhbVar.setTranslationY(c);
        }
        boolean z3 = this.G;
        w68 w68Var = this.F;
        if (!z3) {
            w68Var.setVisibility(8);
            return;
        }
        w68Var.setVisibility(0);
        float f2 = -w68Var.getHeight();
        int i = 0;
        while (true) {
            hf9 hf9Var = this.f;
            if (i < hf9Var.getChildCount()) {
                View childAt = hf9Var.getChildAt(i);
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
            oe0 oe0Var = (oe0) w68Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            oe0Var.c(true, f);
        }
        w68Var.setTranslationY(Math.max(bm.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = kib.T1;
        dv7.f(this.a0.a).b(this, dv7.V);
    }

    @Override
    public final void onClick(View view) {
        zhb zhbVar = this.y;
        if (!zhbVar.e.contains(view)) {
            return;
        }
        mi5 mi5Var = (mi5) view;
        if (mi5Var.E) {
            zhbVar.f = null;
            yaa yaaVar = zhbVar.d;
            hib hibVar = (hib) yaaVar.n;
            hibVar.I = true;
            hibVar.e.remove(mi5Var);
            mi5Var.setOnClickListener(null);
            yaaVar.c();
            yaaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            yaaVar.b = animatorSet;
            animatorSet.addListener(new qj8((Object) yaaVar, (Object) mi5Var, (byte) 19));
            ArrayList arrayList = yaaVar.h;
            arrayList.clear();
            arrayList.add(mi5Var);
            ArrayList arrayList2 = yaaVar.d;
            arrayList2.clear();
            yaaVar.e.clear();
            arrayList2.add(mi5Var);
            ArrayList arrayList3 = yaaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(mi5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(mi5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(mi5Var, View.ALPHA, 1.0f, 0.0f));
            yaaVar.requestLayout();
            long uid = mi5Var.getUid();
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
            mi5 mi5Var2 = zhbVar.f;
            if (mi5Var2 != null) {
                mi5Var2.a();
                zhbVar.f = null;
            }
            zhbVar.f = mi5Var;
            mi5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = kib.T1;
        dv7.f(this.a0.a).n(this, dv7.V);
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
        int i3 = kib.T1;
        kib kibVar = this.a0;
        int i4 = kibVar.e;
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
        boolean z2 = kibVar.d;
        dib dibVar = this.r;
        hf9 hf9Var = this.f;
        if (z != z2) {
            float c = c();
            if (kibVar.d && c + Math.min(bm.M(150.0f), this.y.L) > hf9Var.getPaddingTop()) {
                ta6 ta6Var = new ta6(getContext(), 2, 0.7f);
                ta6Var.a = 1;
                ta6Var.p = -bm.M(56.0f);
                this.h.v0(ta6Var);
            }
            int i6 = this.a;
            boolean z3 = kibVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.U;
                } else {
                    f2 = 0.0f;
                }
                dibVar.setTranslationY(f2);
                if (kibVar.d) {
                    f3 = this.U;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.U;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = dibVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    dibVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                dibVar.d = ofFloat;
                ofFloat.addUpdateListener(new cib(dibVar, (byte) 1));
                dibVar.d.addListener(new tcb(dibVar, (byte) 6));
                dibVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = dibVar.d;
                t63 t63Var = kb.w;
                valueAnimator2.setInterpolator(t63Var);
                dibVar.d.start();
                boolean z4 = kibVar.d;
                int i8 = this.U;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(t63Var).withEndAction(new vhb(this, (byte) 0)).start();
            }
            this.W = kibVar.d;
        }
        hf9Var.setPadding(0, 0, 0, dibVar.getMeasuredHeight());
    }
}
