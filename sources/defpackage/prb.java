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
public final class prb extends FrameLayout implements View.OnClickListener, r18 {
    public final og5 H;
    public final he8 I;
    public boolean J;
    public ee K;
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
    public final cu6 b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public final HashMap d;
    public final urb d0;
    public final FrameLayout e;
    public final bn9 f;
    public final ug6 h;
    public final lrb n;
    public final nrb r;
    public final View s;
    public final f71 w;
    public final f71 x;
    public final jrb y;

    public prb(urb urbVar, Context context) {
        super(context);
        this.d0 = urbVar;
        this.b = new cu6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.V = -1;
        int i = urb.W1;
        og5 og5Var = new og5(context, urbVar.K0);
        this.H = og5Var;
        jrb jrbVar = new jrb(this, context, urbVar.K0, new frb(this, (byte) 4));
        this.y = jrbVar;
        int i2 = j6c.b5;
        m7c.h(i2, urbVar.K0, jrbVar);
        jrbVar.setOnSearchTextChange(new hrb(this, (byte) 3));
        he8 he8Var = new he8(context, urbVar.K0);
        this.I = he8Var;
        he8Var.h = new frb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, cm.M(56.0f) + cm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, zdf.e(-1, -1, 119));
        bn9 bn9Var = new bn9(context, urbVar.K0);
        this.f = bn9Var;
        bn9Var.setClipToPadding(false);
        bn9Var.setTranslateSelector(true);
        lrb lrbVar = new lrb(this, context, urbVar.K0, jrbVar, new ll8(urbVar, (byte) 2));
        this.n = lrbVar;
        bn9Var.setAdapter(lrbVar);
        lrbVar.h = bn9Var;
        ug6 ug6Var = new ug6();
        this.h = ug6Var;
        bn9Var.setLayoutManager(ug6Var);
        bn9Var.setOnScrollListener(new h82(this, (byte) 2));
        bn9Var.setOnItemClickListener(new g8a(this, context, (byte) 10));
        frameLayout.addView(bn9Var, zdf.c(-1.0f, -1));
        krb krbVar = new krb(this);
        krbVar.n(350L);
        krbVar.o(i83.h);
        krbVar.C = false;
        krbVar.m = false;
        bn9Var.setItemAnimator(krbVar);
        frameLayout.addView(jrbVar, zdf.e(-1, -2, 55));
        frameLayout.addView(og5Var, zdf.e(-1, 32, 55));
        addView(he8Var, zdf.e(-1, -2, 55));
        nrb nrbVar = new nrb(this, context);
        this.r = nrbVar;
        nrbVar.setClickable(true);
        nrbVar.setOrientation(1);
        nrbVar.setPadding(cm.M(10.0f) + urbVar.v0, cm.M(10.0f), cm.M(10.0f) + urbVar.v0, cm.M(10.0f));
        m7c.h(i2, urbVar.K0, nrbVar);
        f71 f71Var = new f71(urbVar.K0, context, true);
        this.w = f71Var;
        f71Var.setOnClickListener(new irb(this, (byte) 1));
        f71Var.f();
        nrbVar.addView(f71Var, zdf.r(-1, 48, 87));
        f71 f71Var2 = new f71(urbVar.K0, context, false);
        this.x = f71Var2;
        f71Var2.setOnClickListener(new irb(this, (byte) 2));
        f71Var2.f();
        nrbVar.addView(f71Var2, zdf.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        m7c.h(i2, urbVar.K0, view);
        addView(view, zdf.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(nrbVar, zdf.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = cm.L3(muc.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !le9.t(" ", str, lowerCase)) {
                    String lowerCase2 = cm.L3(muc.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !le9.t(" ", str, lowerCase2)) {
                        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
                        if (arrayList != null) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                TLRPC.TL_username tL_username = arrayList.get(i);
                                if (tL_username.active && cm.L3(tL_username.username).toLowerCase().startsWith(str)) {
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
                String lowerCase3 = cm.L3(chat.title).toLowerCase();
                if (!lowerCase3.startsWith(str) && !le9.t(" ", str, lowerCase3)) {
                    String lowerCase4 = cm.L3(dg2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !le9.t(" ", str, lowerCase4)) {
                        ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
                        if (arrayList2 != null) {
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                                if (tL_username2.active && cm.L3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = urb.W1;
            arrayList.addAll(ep7.s1(this.d0.a).O1().L);
            int i2 = 0;
            while (true) {
                cu6 cu6Var = this.b;
                if (i2 >= cu6Var.m()) {
                    break;
                }
                long j = cu6Var.j(i2);
                if (((Boolean) cu6Var.n(i2)).booleanValue()) {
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
        urb urbVar = this.d0;
        if (i == 4) {
            arrayList.addAll(urbVar.m1);
            hashMap.putAll(urbVar.n1);
        } else if (i == 5) {
            arrayList.addAll(urbVar.C1);
        } else if (i == 1) {
            int i3 = urb.W1;
            ArrayList C0 = urbVar.C0();
            for (int i4 = 0; i4 < C0.size(); i4 = mke.f(i4, 1, ((TLRPC.User) C0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(urbVar.p1);
        } else if (i == 3) {
            arrayList.addAll(urbVar.q1);
            hashMap.putAll(urbVar.r1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        jrb jrbVar = this.y;
        jrbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        jrbVar.setVisibility(i2);
        jrbVar.P = true;
        this.M = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        bn9 bn9Var = this.f;
        if (i5 != 0) {
            bn9Var.B0(0);
        }
        bn9Var.requestLayout();
        this.V = -1;
    }

    public final float c() {
        int i = 0;
        float f = -y40.d(150.0f, Math.min(cm.M(150.0f), this.y.O), 0);
        while (true) {
            bn9 bn9Var = this.f;
            if (i < bn9Var.getChildCount()) {
                View childAt = bn9Var.getChildAt(i);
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
        ee eeVar;
        if (i == v18.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (eeVar = this.K) != null && this.L == chatFull.id) {
            eeVar.b(350L);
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
        urb urbVar = this.d0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = urb.W1;
                TLRPC.User X1 = ep7.s1(urbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !muc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
                int i5 = urb.W1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, urbVar.K0, context);
                alertDialog$Builder.a.X = on6.M0(2131744059, null);
                wz8.z(null, 2131752564, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = urb.W1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, urbVar.K0, context2);
            alertDialog$Builder2.a.X = on6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(on6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new mu0(this, j, arrayList, (byte) 10));
            wz8.z(null, 2131752564, alertDialog$Builder2, null);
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
        urb urbVar = this.d0;
        f71 f71Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        f71 f71Var2 = this.w;
        if (i2 == 0) {
            f71Var2.setShowZero(false);
            f71Var2.setEnabled(true);
            f71Var2.c(0, z);
            if (urbVar.E1) {
                f71Var2.i(on6.M0(2131744075, null), z, true);
            } else if (urbVar.S1) {
                f71Var2.i(on6.M0(2131744075, null), z, true);
            } else {
                int i4 = urbVar.B1;
                if (i4 == 1) {
                    if (urbVar.D1) {
                        i = 2131744140;
                    } else {
                        i = 2131744079;
                    }
                    f71Var2.i(on6.M0(i, null), z, true);
                } else {
                    f71Var2.i(on6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            f71Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            f71Var2.setShowZero(false);
            f71Var2.setEnabled(true);
            f71Var2.i(on6.M0(2131744074, null), z, true);
            f71Var2.c(arrayList.size(), z);
            f71Var.setVisibility(8);
            return;
        }
        nrb nrbVar = this.r;
        if (i2 == 3) {
            int size = urb.H0(arrayList, this.d).size();
            urbVar.s1 = size;
            f71Var2.i(on6.M0(2131744075, null), z, true);
            f71Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            nrbVar.a(z2, z);
            f71Var2.c(size, z);
            if (size > 0) {
                z3 = true;
            }
            f71Var2.setEnabled(z3);
            f71Var.setVisibility(8);
        } else if (i2 == 2) {
            f71Var2.setShowZero(false);
            f71Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                f71Var2.i(on6.M0(2131744075, null), z, true);
                f71Var2.c(0, z);
            } else {
                f71Var2.i(on6.M0(2131744080, null), z, true);
                f71Var2.c(arrayList.size(), z);
            }
            f71Var.setVisibility(8);
        } else if (i2 == 5) {
            f71Var2.setShowZero(true);
            f71Var2.setEnabled(!arrayList.isEmpty());
            f71Var2.c(arrayList.size(), z);
            f71Var.setVisibility(8);
        } else if (i2 == 6) {
            f71Var2.setShowZero(false);
            f71Var2.setEnabled(true);
            f71Var2.i(on6.M0(2131744074, null), z, true);
            int i5 = urb.W1;
            vnb O1 = ep7.s1(urbVar.a).O1();
            if (!O1.O) {
                while (true) {
                    cu6 cu6Var = this.b;
                    if (i3 >= cu6Var.m()) {
                        break;
                    }
                    long j = cu6Var.j(i3);
                    ((Boolean) cu6Var.n(i3)).getClass();
                    O1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                f71Var2.c(arrayList.size(), z);
            }
            f71Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = urb.H0(urbVar.m1, urbVar.n1).size();
            urbVar.o1 = size2;
            f71Var2.i(on6.M0(2131744075, null), z, true);
            f71Var2.setShowZero(false);
            nrbVar.a(false, z);
            f71Var2.c(size2, z);
            f71Var2.setEnabled(true);
            f71Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int U;
        boolean z2;
        urb urbVar = this.d0;
        ArrayList arrayList2 = urbVar.C1;
        HashMap hashMap = urbVar.r1;
        ArrayList arrayList3 = urbVar.q1;
        ArrayList arrayList4 = urbVar.p1;
        HashMap hashMap2 = urbVar.n1;
        ArrayList arrayList5 = urbVar.m1;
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
        if (this.a == 3 && (urbVar.G1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.V;
                if (i2 != -1) {
                    urbVar.G1 = i2;
                }
            } else {
                this.V = urbVar.G1;
                urbVar.G1 = 3;
            }
        }
        HashSet H0 = urb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.P;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            erb erbVar = (erb) arrayList.get(i3);
            if (erbVar != null) {
                byte b = erbVar.i;
                if (b > 0) {
                    if (urbVar.G1 != b) {
                        z3 = false;
                    }
                    erbVar.k = z3;
                    erbVar.l = false;
                } else {
                    TLRPC.User user = erbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        erbVar.k = contains;
                        if (contains || !H0.contains(Long.valueOf(erbVar.g.id))) {
                            z3 = false;
                        }
                        erbVar.l = z3;
                    } else {
                        TLRPC.Chat chat = erbVar.h;
                        if (chat != null) {
                            erbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            erbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            bn9 bn9Var = this.f;
            if (i4 < bn9Var.getChildCount()) {
                View childAt = bn9Var.getChildAt(i4);
                if ((childAt instanceof trb) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                    erb erbVar2 = (erb) arrayList.get(U);
                    trb trbVar = (trb) childAt;
                    if (!erbVar2.k && !erbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    trbVar.c(z2, z);
                    TLRPC.Chat chat2 = erbVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (urbVar.E0(chat2) > 200) {
                            f = 0.3f;
                        }
                        trbVar.b(z, f);
                    } else {
                        if (erbVar2.l && !erbVar2.k) {
                            f = 0.5f;
                        }
                        trbVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.prb.h(boolean):void");
    }

    public final void i(boolean z) {
        og5 og5Var = this.H;
        if (og5Var == null) {
            return;
        }
        if (urb.H0(this.c, this.d).size() > 0) {
            og5Var.a(on6.M0(2131743152, null), new irb(this, (byte) 0));
        } else if (z) {
            og5Var.setRightText(null);
        } else {
            nj njVar = og5Var.b;
            njVar.c(null, false, true);
            njVar.setOnClickListener(null);
            njVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        jrb jrbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        HashSet H0 = urb.H0(this.c, this.d);
        int i = this.a;
        urb urbVar = this.d0;
        if (i == 3) {
            urbVar.s1 = H0.size();
        } else if (i == 4) {
            urbVar.o1 = H0.size();
        }
        ep7 s1 = ep7.s1(urbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            jrbVar = this.y;
            ArrayList arrayList4 = jrbVar.e;
            arrayList = jrbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            eo5 eo5Var = (eo5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(eo5Var.getUid()))) {
                arrayList2.add(eo5Var);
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
                    if (((eo5) arrayList.get(i3)).getUid() != longValue) {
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
                        eo5 eo5Var2 = new eo5(getContext(), obj, null, true, urbVar.K0);
                        eo5Var2.setOnClickListener(this);
                        arrayList3.add(eo5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        uja ujaVar = jrbVar.d;
        ArrayList arrayList5 = ujaVar.e;
        ArrayList arrayList6 = ujaVar.d;
        ArrayList arrayList7 = ujaVar.f;
        rrb rrbVar = (rrb) ujaVar.n;
        rrbVar.L = true;
        ArrayList arrayList8 = rrbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = ujaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((eo5) arrayList2.get(i4)).setOnClickListener(null);
        }
        ujaVar.c();
        if (z) {
            ujaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            ujaVar.b = animatorSet;
            animatorSet.addListener(new qrb(ujaVar, arrayList2, (byte) 0));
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
                eo5 eo5Var3 = (eo5) arrayList2.get(i5);
                arrayList5.add(eo5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(eo5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(eo5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(eo5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                eo5 eo5Var4 = (eo5) arrayList3.get(i6);
                arrayList6.add(eo5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(eo5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(eo5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(eo5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                ujaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            ujaVar.b = null;
            ujaVar.c = false;
            rrbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            ujaVar.addView((View) arrayList3.get(i8));
        }
        ujaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.Q;
        boolean z2 = false;
        float f = 1.0f;
        jrb jrbVar = this.y;
        if (!z && !this.b0 && getTranslationX() == 0.0f) {
            if (!this.R || Math.abs(this.S - c) > 1.0f) {
                this.R = true;
                ValueAnimator valueAnimator = this.T;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.T = null;
                }
                float translationY = jrbVar.getTranslationY();
                this.S = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.T = ofFloat;
                ofFloat.addUpdateListener(new grb(this, (byte) 0));
                this.T.addListener(new ckb(this, (byte) 6));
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
            jrbVar.setTranslationY(c);
        }
        boolean z3 = this.J;
        he8 he8Var = this.I;
        if (!z3) {
            he8Var.setVisibility(8);
            return;
        }
        he8Var.setVisibility(0);
        float f2 = -he8Var.getHeight();
        int i = 0;
        while (true) {
            bn9 bn9Var = this.f;
            if (i < bn9Var.getChildCount()) {
                View childAt = bn9Var.getChildAt(i);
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
            af0 af0Var = (af0) he8Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            af0Var.c(true, f);
        }
        he8Var.setTranslationY(Math.max(cm.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = urb.W1;
        v18.f(this.d0.a).b(this, v18.V);
    }

    @Override
    public final void onClick(View view) {
        jrb jrbVar = this.y;
        if (!jrbVar.e.contains(view)) {
            return;
        }
        eo5 eo5Var = (eo5) view;
        if (eo5Var.H) {
            jrbVar.f = null;
            uja ujaVar = jrbVar.d;
            rrb rrbVar = (rrb) ujaVar.n;
            rrbVar.L = true;
            rrbVar.e.remove(eo5Var);
            eo5Var.setOnClickListener(null);
            ujaVar.c();
            ujaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            ujaVar.b = animatorSet;
            animatorSet.addListener(new sf8((Object) ujaVar, (Object) eo5Var, (byte) 20));
            ArrayList arrayList = ujaVar.h;
            arrayList.clear();
            arrayList.add(eo5Var);
            ArrayList arrayList2 = ujaVar.d;
            arrayList2.clear();
            ujaVar.e.clear();
            arrayList2.add(eo5Var);
            ArrayList arrayList3 = ujaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(eo5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(eo5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(eo5Var, View.ALPHA, 1.0f, 0.0f));
            ujaVar.requestLayout();
            long uid = eo5Var.getUid();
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
            eo5 eo5Var2 = jrbVar.f;
            if (eo5Var2 != null) {
                eo5Var2.a();
                jrbVar.f = null;
            }
            jrbVar.f = eo5Var;
            eo5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = urb.W1;
        v18.f(this.d0.a).n(this, v18.V);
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
        int i3 = urb.W1;
        urb urbVar = this.d0;
        int i4 = urbVar.e;
        if (i4 > 0) {
            this.a0 = i4;
        }
        super.onMeasure(i, i2);
        int i5 = cm.m;
        if (this.a == 0) {
            M = 0;
        } else {
            M = cm.M(56.0f);
        }
        this.e.setPadding(0, i5 + M, 0, 0);
        boolean z = this.c0;
        boolean z2 = urbVar.d;
        nrb nrbVar = this.r;
        bn9 bn9Var = this.f;
        if (z != z2) {
            float c = c();
            if (urbVar.d && c + Math.min(cm.M(150.0f), this.y.O) > bn9Var.getPaddingTop()) {
                wg6 wg6Var = new wg6(getContext(), 2, 0.7f);
                wg6Var.a = 1;
                wg6Var.p = -cm.M(56.0f);
                this.h.v0(wg6Var);
            }
            int i6 = this.a;
            boolean z3 = urbVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.a0;
                } else {
                    f2 = 0.0f;
                }
                nrbVar.setTranslationY(f2);
                if (urbVar.d) {
                    f3 = this.a0;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.a0;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = nrbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    nrbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                nrbVar.d = ofFloat;
                ofFloat.addUpdateListener(new mrb(nrbVar, (byte) 1));
                nrbVar.d.addListener(new ckb(nrbVar, (byte) 7));
                nrbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = nrbVar.d;
                i83 i83Var = kb.w;
                valueAnimator2.setInterpolator(i83Var);
                nrbVar.d.start();
                boolean z4 = urbVar.d;
                int i8 = this.a0;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.b0 = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(i83Var).withEndAction(new frb(this, (byte) 0)).start();
            }
            this.c0 = urbVar.d;
        }
        bn9Var.setPadding(0, 0, 0, nrbVar.getMeasuredHeight());
    }
}
