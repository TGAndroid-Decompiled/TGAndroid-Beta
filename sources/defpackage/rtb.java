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
public final class rtb extends FrameLayout implements View.OnClickListener, f38 {
    public final vh5 H;
    public final vf8 I;
    public boolean J;
    public ef K;
    public long L;
    public String M;
    public final ArrayList N;
    public final ArrayList O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public float S;
    public ValueAnimator T;
    public boolean U;
    public int V;
    public boolean W;
    public int a;
    public int a0;
    public final mv6 b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public final HashMap d;
    public final wtb d0;
    public final FrameLayout e;
    public final uo9 f;
    public final di6 h;
    public final ntb n;
    public final ptb r;
    public final View s;
    public final f81 w;
    public final f81 x;
    public final ltb y;

    public rtb(wtb wtbVar, Context context) {
        super(context);
        this.d0 = wtbVar;
        this.b = new mv6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.V = -1;
        int i = wtb.W1;
        vh5 vh5Var = new vh5(context, wtbVar.K0);
        this.H = vh5Var;
        ltb ltbVar = new ltb(this, context, wtbVar.K0, new itb(this, (byte) 4));
        this.y = ltbVar;
        int i2 = l8c.b5;
        n9c.h(i2, wtbVar.K0, ltbVar);
        ltbVar.setOnSearchTextChange(new jtb(this, (byte) 3));
        vf8 vf8Var = new vf8(context, wtbVar.K0);
        this.I = vf8Var;
        vf8Var.h = new itb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, cn.M(56.0f) + cn.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, mgf.e(-1, -1, 119));
        uo9 uo9Var = new uo9(context, wtbVar.K0);
        this.f = uo9Var;
        uo9Var.setClipToPadding(false);
        uo9Var.setTranslateSelector(true);
        ntb ntbVar = new ntb(this, context, wtbVar.K0, ltbVar, new xm8(wtbVar, (byte) 2));
        this.n = ntbVar;
        uo9Var.setAdapter(ntbVar);
        ntbVar.h = uo9Var;
        di6 di6Var = new di6();
        this.h = di6Var;
        uo9Var.setLayoutManager(di6Var);
        uo9Var.setOnScrollListener(new e92(this, (byte) 2));
        uo9Var.setOnItemClickListener(new l9a(this, context, (byte) 10));
        frameLayout.addView(uo9Var, mgf.c(-1.0f, -1));
        mtb mtbVar = new mtb(this);
        mtbVar.n(350L);
        mtbVar.o(m93.h);
        mtbVar.C = false;
        mtbVar.m = false;
        uo9Var.setItemAnimator(mtbVar);
        frameLayout.addView(ltbVar, mgf.e(-1, -2, 55));
        frameLayout.addView(vh5Var, mgf.e(-1, 32, 55));
        addView(vf8Var, mgf.e(-1, -2, 55));
        ptb ptbVar = new ptb(this, context);
        this.r = ptbVar;
        ptbVar.setClickable(true);
        ptbVar.setOrientation(1);
        ptbVar.setPadding(cn.M(10.0f) + wtbVar.v0, cn.M(10.0f), cn.M(10.0f) + wtbVar.v0, cn.M(10.0f));
        n9c.h(i2, wtbVar.K0, ptbVar);
        f81 f81Var = new f81(wtbVar.K0, context, true);
        this.w = f81Var;
        f81Var.setOnClickListener(new ktb(this, (byte) 1));
        f81Var.f();
        ptbVar.addView(f81Var, mgf.r(-1, 48, 87));
        f81 f81Var2 = new f81(wtbVar.K0, context, false);
        this.x = f81Var2;
        f81Var2.setOnClickListener(new ktb(this, (byte) 2));
        f81Var2.f();
        ptbVar.addView(f81Var2, mgf.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        n9c.h(i2, wtbVar.K0, view);
        addView(view, mgf.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(ptbVar, mgf.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = cn.M3(uwc.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !dg9.t(" ", str, lowerCase)) {
                    String lowerCase2 = cn.M3(uwc.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !dg9.t(" ", str, lowerCase2)) {
                        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
                        if (arrayList != null) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                TLRPC.TL_username tL_username = arrayList.get(i);
                                if (tL_username.active && cn.M3(tL_username.username).toLowerCase().startsWith(str)) {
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
                String lowerCase3 = cn.M3(chat.title).toLowerCase();
                if (!lowerCase3.startsWith(str) && !dg9.t(" ", str, lowerCase3)) {
                    String lowerCase4 = cn.M3(hh2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !dg9.t(" ", str, lowerCase4)) {
                        ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
                        if (arrayList2 != null) {
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                                if (tL_username2.active && cn.M3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = wtb.W1;
            arrayList.addAll(pq7.v1(this.d0.a).R1().L);
            int i2 = 0;
            while (true) {
                mv6 mv6Var = this.b;
                if (i2 >= mv6Var.m()) {
                    break;
                }
                long j = mv6Var.j(i2);
                if (((Boolean) mv6Var.n(i2)).booleanValue()) {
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
        wtb wtbVar = this.d0;
        if (i == 4) {
            arrayList.addAll(wtbVar.m1);
            hashMap.putAll(wtbVar.n1);
        } else if (i == 5) {
            arrayList.addAll(wtbVar.C1);
        } else if (i == 1) {
            int i3 = wtb.W1;
            ArrayList D0 = wtbVar.D0();
            for (int i4 = 0; i4 < D0.size(); i4 = ide.f(i4, 1, ((TLRPC.User) D0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(wtbVar.p1);
        } else if (i == 3) {
            arrayList.addAll(wtbVar.q1);
            hashMap.putAll(wtbVar.r1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        ltb ltbVar = this.y;
        ltbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        ltbVar.setVisibility(i2);
        ltbVar.P = true;
        this.M = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        uo9 uo9Var = this.f;
        if (i5 != 0) {
            uo9Var.B0(0);
        }
        uo9Var.requestLayout();
        this.V = -1;
    }

    public final float c() {
        int i = 0;
        float f = -y50.d(150.0f, Math.min(cn.M(150.0f), this.y.O), 0);
        while (true) {
            uo9 uo9Var = this.f;
            if (i < uo9Var.getChildCount()) {
                View childAt = uo9Var.getChildAt(i);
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
        ef efVar;
        if (i == j38.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (efVar = this.K) != null && this.L == chatFull.id) {
            efVar.b(350L);
            this.K = null;
            this.L = -1L;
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
        wtb wtbVar = this.d0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = wtb.W1;
                TLRPC.User a2 = pq7.v1(wtbVar.a).a2(Long.valueOf(j2));
                if (a2 != null && !uwc.D(a2) && !a2.bot && a2.id != 777000 && j2 != 0) {
                    if (z && !a2.contact) {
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
                int i5 = wtb.W1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wtbVar.K0, context);
                alertDialog$Builder.a.X = xo6.M0(2131743985, null);
                j19.z(null, 2131752532, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = wtb.W1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wtbVar.K0, context2);
            alertDialog$Builder2.a.X = xo6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(xo6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new mv0(this, j, arrayList, (byte) 10));
            j19.z(null, 2131752532, alertDialog$Builder2, null);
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
        this.y.P = true;
    }

    public final void f(boolean z) {
        boolean z2;
        int i;
        int i2 = this.a;
        wtb wtbVar = this.d0;
        f81 f81Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        f81 f81Var2 = this.w;
        if (i2 == 0) {
            f81Var2.setShowZero(false);
            f81Var2.setEnabled(true);
            f81Var2.c(0, z);
            if (wtbVar.E1) {
                f81Var2.i(xo6.M0(2131744001, null), z, true);
            } else if (wtbVar.S1) {
                f81Var2.i(xo6.M0(2131744001, null), z, true);
            } else {
                int i4 = wtbVar.B1;
                if (i4 == 1) {
                    if (wtbVar.D1) {
                        i = 2131744066;
                    } else {
                        i = 2131744005;
                    }
                    f81Var2.i(xo6.M0(i, null), z, true);
                } else {
                    f81Var2.i(xo6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            f81Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            f81Var2.setShowZero(false);
            f81Var2.setEnabled(true);
            f81Var2.i(xo6.M0(2131744000, null), z, true);
            f81Var2.c(arrayList.size(), z);
            f81Var.setVisibility(8);
            return;
        }
        ptb ptbVar = this.r;
        if (i2 == 3) {
            int size = wtb.I0(arrayList, this.d).size();
            wtbVar.s1 = size;
            f81Var2.i(xo6.M0(2131744001, null), z, true);
            f81Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ptbVar.a(z2, z);
            f81Var2.c(size, z);
            if (size > 0) {
                z3 = true;
            }
            f81Var2.setEnabled(z3);
            f81Var.setVisibility(8);
        } else if (i2 == 2) {
            f81Var2.setShowZero(false);
            f81Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                f81Var2.i(xo6.M0(2131744001, null), z, true);
                f81Var2.c(0, z);
            } else {
                f81Var2.i(xo6.M0(2131744006, null), z, true);
                f81Var2.c(arrayList.size(), z);
            }
            f81Var.setVisibility(8);
        } else if (i2 == 5) {
            f81Var2.setShowZero(true);
            f81Var2.setEnabled(!arrayList.isEmpty());
            f81Var2.c(arrayList.size(), z);
            f81Var.setVisibility(8);
        } else if (i2 == 6) {
            f81Var2.setShowZero(false);
            f81Var2.setEnabled(true);
            f81Var2.i(xo6.M0(2131744000, null), z, true);
            int i5 = wtb.W1;
            upb R1 = pq7.v1(wtbVar.a).R1();
            if (!R1.O) {
                while (true) {
                    mv6 mv6Var = this.b;
                    if (i3 >= mv6Var.m()) {
                        break;
                    }
                    long j = mv6Var.j(i3);
                    ((Boolean) mv6Var.n(i3)).getClass();
                    R1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                f81Var2.c(arrayList.size(), z);
            }
            f81Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = wtb.I0(wtbVar.m1, wtbVar.n1).size();
            wtbVar.o1 = size2;
            f81Var2.i(xo6.M0(2131744001, null), z, true);
            f81Var2.setShowZero(false);
            ptbVar.a(false, z);
            f81Var2.c(size2, z);
            f81Var2.setEnabled(true);
            f81Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int U;
        boolean z2;
        wtb wtbVar = this.d0;
        ArrayList arrayList2 = wtbVar.C1;
        HashMap hashMap = wtbVar.r1;
        ArrayList arrayList3 = wtbVar.q1;
        ArrayList arrayList4 = wtbVar.p1;
        HashMap hashMap2 = wtbVar.n1;
        ArrayList arrayList5 = wtbVar.m1;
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
        if (this.a == 3 && (wtbVar.G1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.V;
                if (i2 != -1) {
                    wtbVar.G1 = i2;
                }
            } else {
                this.V = wtbVar.G1;
                wtbVar.G1 = 3;
            }
        }
        HashSet I0 = wtb.I0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.P;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            htb htbVar = (htb) arrayList.get(i3);
            if (htbVar != null) {
                byte b = htbVar.i;
                if (b > 0) {
                    if (wtbVar.G1 != b) {
                        z3 = false;
                    }
                    htbVar.k = z3;
                    htbVar.l = false;
                } else {
                    TLRPC.User user = htbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        htbVar.k = contains;
                        if (contains || !I0.contains(Long.valueOf(htbVar.g.id))) {
                            z3 = false;
                        }
                        htbVar.l = z3;
                    } else {
                        TLRPC.Chat chat = htbVar.h;
                        if (chat != null) {
                            htbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            htbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            uo9 uo9Var = this.f;
            if (i4 < uo9Var.getChildCount()) {
                View childAt = uo9Var.getChildAt(i4);
                if ((childAt instanceof vtb) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                    htb htbVar2 = (htb) arrayList.get(U);
                    vtb vtbVar = (vtb) childAt;
                    if (!htbVar2.k && !htbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    vtbVar.c(z2, z);
                    TLRPC.Chat chat2 = htbVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (wtbVar.F0(chat2) > 200) {
                            f = 0.3f;
                        }
                        vtbVar.b(z, f);
                    } else {
                        if (htbVar2.l && !htbVar2.k) {
                            f = 0.5f;
                        }
                        vtbVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rtb.h(boolean):void");
    }

    public final void i(boolean z) {
        vh5 vh5Var = this.H;
        if (vh5Var == null) {
            return;
        }
        if (wtb.I0(this.c, this.d).size() > 0) {
            vh5Var.a(xo6.M0(2131743076, null), new ktb(this, (byte) 0));
        } else if (z) {
            vh5Var.setRightText(null);
        } else {
            nk nkVar = vh5Var.b;
            nkVar.c(null, false, true);
            nkVar.setOnClickListener(null);
            nkVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        ltb ltbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object N0;
        HashSet I0 = wtb.I0(this.c, this.d);
        int i = this.a;
        wtb wtbVar = this.d0;
        if (i == 3) {
            wtbVar.s1 = I0.size();
        } else if (i == 4) {
            wtbVar.o1 = I0.size();
        }
        pq7 v1 = pq7.v1(wtbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            ltbVar = this.y;
            ArrayList arrayList4 = ltbVar.e;
            arrayList = ltbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            lp5 lp5Var = (lp5) arrayList.get(i2);
            if (!I0.contains(Long.valueOf(lp5Var.getUid()))) {
                arrayList2.add(lp5Var);
            }
            i2++;
        }
        Iterator it = I0.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            int i3 = 0;
            while (true) {
                if (i3 < arrayList.size()) {
                    if (((lp5) arrayList.get(i3)).getUid() != longValue) {
                        i3++;
                    }
                } else {
                    if (longValue >= 0) {
                        N0 = v1.a2(l);
                    } else {
                        N0 = v1.N0(l);
                    }
                    Object obj = N0;
                    if (obj != null) {
                        lp5 lp5Var2 = new lp5(getContext(), obj, null, true, wtbVar.K0);
                        lp5Var2.setOnClickListener(this);
                        arrayList3.add(lp5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        nla nlaVar = ltbVar.d;
        ArrayList arrayList5 = nlaVar.e;
        ArrayList arrayList6 = nlaVar.d;
        ArrayList arrayList7 = nlaVar.f;
        ttb ttbVar = (ttb) nlaVar.n;
        ttbVar.L = true;
        ArrayList arrayList8 = ttbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = nlaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((lp5) arrayList2.get(i4)).setOnClickListener(null);
        }
        nlaVar.c();
        if (z) {
            nlaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            nlaVar.b = animatorSet;
            animatorSet.addListener(new stb(nlaVar, arrayList2, (byte) 0));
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
                lp5 lp5Var3 = (lp5) arrayList2.get(i5);
                arrayList5.add(lp5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(lp5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(lp5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(lp5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                lp5 lp5Var4 = (lp5) arrayList3.get(i6);
                arrayList6.add(lp5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(lp5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(lp5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(lp5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                nlaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            nlaVar.b = null;
            nlaVar.c = false;
            ttbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            nlaVar.addView((View) arrayList3.get(i8));
        }
        nlaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.Q;
        boolean z2 = false;
        float f = 1.0f;
        ltb ltbVar = this.y;
        if (!z && !this.b0 && getTranslationX() == 0.0f) {
            if (!this.R || Math.abs(this.S - c) > 1.0f) {
                this.R = true;
                ValueAnimator valueAnimator = this.T;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.T = null;
                }
                float translationY = ltbVar.getTranslationY();
                this.S = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.T = ofFloat;
                ofFloat.addUpdateListener(new usb(this, (byte) 1));
                this.T.addListener(new qib(this, (byte) 8));
                this.T.setInterpolator(new LinearInterpolator());
                this.T.setDuration(180L);
                this.T.start();
            }
        } else {
            this.R = false;
            ValueAnimator valueAnimator2 = this.T;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.T = null;
            }
            ltbVar.setTranslationY(c);
        }
        boolean z3 = this.J;
        vf8 vf8Var = this.I;
        if (!z3) {
            vf8Var.setVisibility(8);
            return;
        }
        vf8Var.setVisibility(0);
        float f2 = -vf8Var.getHeight();
        int i = 0;
        while (true) {
            uo9 uo9Var = this.f;
            if (i < uo9Var.getChildCount()) {
                View childAt = uo9Var.getChildAt(i);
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
        if (this.U != z2) {
            this.U = z2;
            ag0 ag0Var = (ag0) vf8Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            ag0Var.c(true, f);
        }
        vf8Var.setTranslationY(Math.max(cn.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = wtb.W1;
        j38.f(this.d0.a).b(this, j38.V);
    }

    @Override
    public final void onClick(View view) {
        ltb ltbVar = this.y;
        if (!ltbVar.e.contains(view)) {
            return;
        }
        lp5 lp5Var = (lp5) view;
        if (lp5Var.H) {
            ltbVar.f = null;
            nla nlaVar = ltbVar.d;
            ttb ttbVar = (ttb) nlaVar.n;
            ttbVar.L = true;
            ttbVar.e.remove(lp5Var);
            lp5Var.setOnClickListener(null);
            nlaVar.c();
            nlaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            nlaVar.b = animatorSet;
            animatorSet.addListener(new fh8((Object) nlaVar, (Object) lp5Var, (byte) 20));
            ArrayList arrayList = nlaVar.h;
            arrayList.clear();
            arrayList.add(lp5Var);
            ArrayList arrayList2 = nlaVar.d;
            arrayList2.clear();
            nlaVar.e.clear();
            arrayList2.add(lp5Var);
            ArrayList arrayList3 = nlaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(lp5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(lp5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(lp5Var, View.ALPHA, 1.0f, 0.0f));
            nlaVar.requestLayout();
            long uid = lp5Var.getUid();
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
            lp5 lp5Var2 = ltbVar.f;
            if (lp5Var2 != null) {
                lp5Var2.a();
                ltbVar.f = null;
            }
            ltbVar.f = lp5Var;
            lp5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = wtb.W1;
        j38.f(this.d0.a).n(this, j38.V);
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
        int i3 = wtb.W1;
        wtb wtbVar = this.d0;
        int i4 = wtbVar.e;
        if (i4 > 0) {
            this.a0 = i4;
        }
        super.onMeasure(i, i2);
        int i5 = cn.m;
        if (this.a == 0) {
            M = 0;
        } else {
            M = cn.M(56.0f);
        }
        this.e.setPadding(0, i5 + M, 0, 0);
        boolean z = this.c0;
        boolean z2 = wtbVar.d;
        ptb ptbVar = this.r;
        uo9 uo9Var = this.f;
        if (z != z2) {
            float c = c();
            if (wtbVar.d && c + Math.min(cn.M(150.0f), this.y.O) > uo9Var.getPaddingTop()) {
                fi6 fi6Var = new fi6(getContext(), 2, 0.7f);
                fi6Var.a = 1;
                fi6Var.p = -cn.M(56.0f);
                this.h.v0(fi6Var);
            }
            int i6 = this.a;
            boolean z3 = wtbVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.a0;
                } else {
                    f2 = 0.0f;
                }
                ptbVar.setTranslationY(f2);
                if (wtbVar.d) {
                    f3 = this.a0;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.a0;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = ptbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    ptbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                ptbVar.d = ofFloat;
                ofFloat.addUpdateListener(new otb(ptbVar, (byte) 1));
                ptbVar.d.addListener(new qib(ptbVar, (byte) 9));
                ptbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = ptbVar.d;
                m93 m93Var = kb.w;
                valueAnimator2.setInterpolator(m93Var);
                ptbVar.d.start();
                boolean z4 = wtbVar.d;
                int i8 = this.a0;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.b0 = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(m93Var).withEndAction(new itb(this, (byte) 0)).start();
            }
            this.c0 = wtbVar.d;
        }
        uo9Var.setPadding(0, 0, 0, ptbVar.getMeasuredHeight());
    }
}
