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
public final class ueb extends FrameLayout implements View.OnClickListener, kr7 {
    public final m85 E;
    public final j38 F;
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
    public final zeb a0;
    public final fl6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final ub9 f;
    public final a86 h;
    public final peb n;
    public final seb r;
    public final View s;
    public final o51 w;
    public final o51 x;
    public final neb y;

    public ueb(zeb zebVar, Context context) {
        super(context);
        this.a0 = zebVar;
        this.b = new fl6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = zeb.T1;
        m85 m85Var = new m85(context, zebVar.H0);
        this.E = m85Var;
        neb nebVar = new neb(this, context, zebVar.H0, new keb(this, (byte) 4));
        this.y = nebVar;
        int i2 = etb.h5;
        cub.h(i2, zebVar.H0, nebVar);
        nebVar.setOnSearchTextChange(new leb(this, (byte) 3));
        j38 j38Var = new j38(context, zebVar.H0);
        this.F = j38Var;
        j38Var.h = new keb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, gl.M(56.0f) + gl.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, vxe.e(-1, -1, 119));
        ub9 ub9Var = new ub9(context, zebVar.H0);
        this.f = ub9Var;
        ub9Var.setClipToPadding(false);
        ub9Var.setTranslateSelector(true);
        peb pebVar = new peb(this, context, zebVar.H0, nebVar, new ka8(zebVar, (byte) 2));
        this.n = pebVar;
        ub9Var.setAdapter(pebVar);
        pebVar.h = ub9Var;
        a86 a86Var = new a86();
        this.h = a86Var;
        ub9Var.setLayoutManager(a86Var);
        ub9Var.setOnScrollListener(new l62(this, (byte) 2));
        ub9Var.setOnItemClickListener(new u1a(this, context, (byte) 7));
        frameLayout.addView(ub9Var, vxe.c(-1.0f, -1));
        oeb oebVar = new oeb(this);
        oebVar.n(350L);
        oebVar.o(q53.h);
        oebVar.C = false;
        oebVar.m = false;
        ub9Var.setItemAnimator(oebVar);
        frameLayout.addView(nebVar, vxe.e(-1, -2, 55));
        frameLayout.addView(m85Var, vxe.e(-1, 32, 55));
        addView(j38Var, vxe.e(-1, -2, 55));
        seb sebVar = new seb(this, context);
        this.r = sebVar;
        sebVar.setClickable(true);
        sebVar.setOrientation(1);
        sebVar.setPadding(gl.M(10.0f) + zebVar.s0, gl.M(10.0f), gl.M(10.0f) + zebVar.s0, gl.M(10.0f));
        cub.h(i2, zebVar.H0, sebVar);
        o51 o51Var = new o51(zebVar.H0, context, true);
        this.w = o51Var;
        o51Var.setOnClickListener(new meb(this, (byte) 1));
        o51Var.f();
        sebVar.addView(o51Var, vxe.r(-1, 48, 87));
        o51 o51Var2 = new o51(zebVar.H0, context, false);
        this.x = o51Var2;
        o51Var2.setOnClickListener(new meb(this, (byte) 2));
        o51Var2.f();
        sebVar.addView(o51Var2, vxe.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        cub.h(i2, zebVar.H0, view);
        addView(view, vxe.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(sebVar, vxe.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = gl.J3(rgc.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !nm9.s(" ", str, lowerCase)) {
                    String lowerCase2 = gl.J3(rgc.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !nm9.s(" ", str, lowerCase2)) {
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
                if (!lowerCase3.startsWith(str) && !nm9.s(" ", str, lowerCase3)) {
                    String lowerCase4 = gl.J3(ae2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !nm9.s(" ", str, lowerCase4)) {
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
            int i = zeb.T1;
            arrayList.addAll(fg7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                fl6 fl6Var = this.b;
                if (i2 >= fl6Var.m()) {
                    break;
                }
                long j = fl6Var.j(i2);
                if (((Boolean) fl6Var.n(i2)).booleanValue()) {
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
        zeb zebVar = this.a0;
        if (i == 4) {
            arrayList.addAll(zebVar.j1);
            hashMap.putAll(zebVar.k1);
        } else if (i == 5) {
            arrayList.addAll(zebVar.z1);
        } else if (i == 1) {
            int i3 = zeb.T1;
            ArrayList C0 = zebVar.C0();
            for (int i4 = 0; i4 < C0.size(); i4 = ute.c(i4, 1, ((TLRPC.User) C0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(zebVar.m1);
        } else if (i == 3) {
            arrayList.addAll(zebVar.n1);
            hashMap.putAll(zebVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        neb nebVar = this.y;
        nebVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        nebVar.setVisibility(i2);
        nebVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        ub9 ub9Var = this.f;
        if (i5 != 0) {
            ub9Var.z0(0);
        }
        ub9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -m00.d(150.0f, Math.min(gl.M(150.0f), this.y.L), 0);
        while (true) {
            ub9 ub9Var = this.f;
            if (i < ub9Var.getChildCount()) {
                View childAt = ub9Var.getChildAt(i);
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
        if (i == or7.T && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (hdVar = this.H) != null && this.I == chatFull.id) {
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
        zeb zebVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = zeb.T1;
                TLRPC.User X1 = fg7.s1(zebVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !rgc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
                int i5 = zeb.T1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zebVar.H0, context);
                alertDialog$Builder.a.U = ue6.M0(2131744182, null);
                zo8.y(null, 2131752562, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = zeb.T1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, zebVar.H0, context2);
            alertDialog$Builder2.a.U = ue6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(ue6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new bt0(this, j, arrayList, (byte) 10));
            zo8.y(null, 2131752562, alertDialog$Builder2, null);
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
        zeb zebVar = this.a0;
        o51 o51Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        o51 o51Var2 = this.w;
        if (i2 == 0) {
            o51Var2.setShowZero(false);
            o51Var2.setEnabled(true);
            o51Var2.c(0, z);
            if (zebVar.B1) {
                o51Var2.i(ue6.M0(2131744198, null), z, true);
            } else if (zebVar.P1) {
                o51Var2.i(ue6.M0(2131744198, null), z, true);
            } else {
                int i4 = zebVar.y1;
                if (i4 == 1) {
                    if (zebVar.A1) {
                        i = 2131744263;
                    } else {
                        i = 2131744202;
                    }
                    o51Var2.i(ue6.M0(i, null), z, true);
                } else {
                    o51Var2.i(ue6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            o51Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            o51Var2.setShowZero(false);
            o51Var2.setEnabled(true);
            o51Var2.i(ue6.M0(2131744197, null), z, true);
            o51Var2.c(arrayList.size(), z);
            o51Var.setVisibility(8);
            return;
        }
        seb sebVar = this.r;
        if (i2 == 3) {
            int size = zeb.H0(arrayList, this.d).size();
            zebVar.p1 = size;
            o51Var2.i(ue6.M0(2131744198, null), z, true);
            o51Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            sebVar.a(z2, z);
            o51Var2.c(size, z);
            if (size > 0) {
                z3 = true;
            }
            o51Var2.setEnabled(z3);
            o51Var.setVisibility(8);
        } else if (i2 == 2) {
            o51Var2.setShowZero(false);
            o51Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                o51Var2.i(ue6.M0(2131744198, null), z, true);
                o51Var2.c(0, z);
            } else {
                o51Var2.i(ue6.M0(2131744203, null), z, true);
                o51Var2.c(arrayList.size(), z);
            }
            o51Var.setVisibility(8);
        } else if (i2 == 5) {
            o51Var2.setShowZero(true);
            o51Var2.setEnabled(!arrayList.isEmpty());
            o51Var2.c(arrayList.size(), z);
            o51Var.setVisibility(8);
        } else if (i2 == 6) {
            o51Var2.setShowZero(false);
            o51Var2.setEnabled(true);
            o51Var2.i(ue6.M0(2131744197, null), z, true);
            int i5 = zeb.T1;
            ebb O1 = fg7.s1(zebVar.a).O1();
            if (!O1.O) {
                while (true) {
                    fl6 fl6Var = this.b;
                    if (i3 >= fl6Var.m()) {
                        break;
                    }
                    long j = fl6Var.j(i3);
                    ((Boolean) fl6Var.n(i3)).getClass();
                    O1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                o51Var2.c(arrayList.size(), z);
            }
            o51Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = zeb.H0(zebVar.j1, zebVar.k1).size();
            zebVar.l1 = size2;
            o51Var2.i(ue6.M0(2131744198, null), z, true);
            o51Var2.setShowZero(false);
            sebVar.a(false, z);
            o51Var2.c(size2, z);
            o51Var2.setEnabled(true);
            o51Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        boolean z2;
        zeb zebVar = this.a0;
        ArrayList arrayList2 = zebVar.z1;
        HashMap hashMap = zebVar.o1;
        ArrayList arrayList3 = zebVar.n1;
        ArrayList arrayList4 = zebVar.m1;
        HashMap hashMap2 = zebVar.k1;
        ArrayList arrayList5 = zebVar.j1;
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
        if (this.a == 3 && (zebVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    zebVar.D1 = i2;
                }
            } else {
                this.S = zebVar.D1;
                zebVar.D1 = 3;
            }
        }
        HashSet H0 = zeb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            jeb jebVar = (jeb) arrayList.get(i3);
            if (jebVar != null) {
                byte b = jebVar.i;
                if (b > 0) {
                    if (zebVar.D1 != b) {
                        z3 = false;
                    }
                    jebVar.k = z3;
                    jebVar.l = false;
                } else {
                    TLRPC.User user = jebVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        jebVar.k = contains;
                        if (contains || !H0.contains(Long.valueOf(jebVar.g.id))) {
                            z3 = false;
                        }
                        jebVar.l = z3;
                    } else {
                        TLRPC.Chat chat = jebVar.h;
                        if (chat != null) {
                            jebVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            jebVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            ub9 ub9Var = this.f;
            if (i4 < ub9Var.getChildCount()) {
                View childAt = ub9Var.getChildAt(i4);
                if ((childAt instanceof yeb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                    jeb jebVar2 = (jeb) arrayList.get(S);
                    yeb yebVar = (yeb) childAt;
                    if (!jebVar2.k && !jebVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    yebVar.c(z2, z);
                    TLRPC.Chat chat2 = jebVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (zebVar.E0(chat2) > 200) {
                            f = 0.3f;
                        }
                        yebVar.b(z, f);
                    } else {
                        if (jebVar2.l && !jebVar2.k) {
                            f = 0.5f;
                        }
                        yebVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ueb.h(boolean):void");
    }

    public final void i(boolean z) {
        m85 m85Var = this.E;
        if (m85Var == null) {
            return;
        }
        if (zeb.H0(this.c, this.d).size() > 0) {
            m85Var.a(ue6.M0(2131743275, null), new meb(this, (byte) 0));
        } else if (z) {
            m85Var.setRightText(null);
        } else {
            ri riVar = m85Var.b;
            riVar.c(null, false, true);
            riVar.setOnClickListener(null);
            riVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        neb nebVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        HashSet H0 = zeb.H0(this.c, this.d);
        int i = this.a;
        zeb zebVar = this.a0;
        if (i == 3) {
            zebVar.p1 = H0.size();
        } else if (i == 4) {
            zebVar.l1 = H0.size();
        }
        fg7 s1 = fg7.s1(zebVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            nebVar = this.y;
            ArrayList arrayList4 = nebVar.e;
            arrayList = nebVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            zf5 zf5Var = (zf5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(zf5Var.getUid()))) {
                arrayList2.add(zf5Var);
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
                    if (((zf5) arrayList.get(i3)).getUid() != longValue) {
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
                        zf5 zf5Var2 = new zf5(getContext(), obj, null, true, zebVar.H0);
                        zf5Var2.setOnClickListener(this);
                        arrayList3.add(zf5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        w7a w7aVar = nebVar.d;
        ArrayList arrayList5 = w7aVar.e;
        ArrayList arrayList6 = w7aVar.d;
        ArrayList arrayList7 = w7aVar.f;
        web webVar = (web) w7aVar.n;
        webVar.I = true;
        ArrayList arrayList8 = webVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = w7aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((zf5) arrayList2.get(i4)).setOnClickListener(null);
        }
        w7aVar.c();
        if (z) {
            w7aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            w7aVar.b = animatorSet;
            animatorSet.addListener(new veb(w7aVar, arrayList2, (byte) 0));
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
                zf5 zf5Var3 = (zf5) arrayList2.get(i5);
                arrayList5.add(zf5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(zf5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(zf5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(zf5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                zf5 zf5Var4 = (zf5) arrayList3.get(i6);
                arrayList6.add(zf5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(zf5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(zf5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(zf5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                w7aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            w7aVar.b = null;
            w7aVar.c = false;
            webVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            w7aVar.addView((View) arrayList3.get(i8));
        }
        w7aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        float f = 1.0f;
        neb nebVar = this.y;
        if (!z && !this.V && getTranslationX() == 0.0f) {
            if (!this.O || Math.abs(this.P - c) > 1.0f) {
                this.O = true;
                ValueAnimator valueAnimator = this.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Q = null;
                }
                float translationY = nebVar.getTranslationY();
                this.P = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.Q = ofFloat;
                ofFloat.addUpdateListener(new nia(this, (byte) 22));
                this.Q.addListener(new za9(this, (byte) 29));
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
            nebVar.setTranslationY(c);
        }
        boolean z3 = this.G;
        j38 j38Var = this.F;
        if (!z3) {
            j38Var.setVisibility(8);
            return;
        }
        j38Var.setVisibility(0);
        float f2 = -j38Var.getHeight();
        int i = 0;
        while (true) {
            ub9 ub9Var = this.f;
            if (i < ub9Var.getChildCount()) {
                View childAt = ub9Var.getChildAt(i);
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
            qd0 qd0Var = (qd0) j38Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            qd0Var.c(true, f);
        }
        j38Var.setTranslationY(Math.max(gl.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = zeb.T1;
        or7.f(this.a0.a).b(this, or7.T);
    }

    @Override
    public final void onClick(View view) {
        neb nebVar = this.y;
        if (!nebVar.e.contains(view)) {
            return;
        }
        zf5 zf5Var = (zf5) view;
        if (zf5Var.E) {
            nebVar.f = null;
            w7a w7aVar = nebVar.d;
            web webVar = (web) w7aVar.n;
            webVar.I = true;
            webVar.e.remove(zf5Var);
            zf5Var.setOnClickListener(null);
            w7aVar.c();
            w7aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            w7aVar.b = animatorSet;
            animatorSet.addListener(new ki8((Object) w7aVar, (Object) zf5Var, (byte) 18));
            ArrayList arrayList = w7aVar.h;
            arrayList.clear();
            arrayList.add(zf5Var);
            ArrayList arrayList2 = w7aVar.d;
            arrayList2.clear();
            w7aVar.e.clear();
            arrayList2.add(zf5Var);
            ArrayList arrayList3 = w7aVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(zf5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(zf5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(zf5Var, View.ALPHA, 1.0f, 0.0f));
            w7aVar.requestLayout();
            long uid = zf5Var.getUid();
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
            zf5 zf5Var2 = nebVar.f;
            if (zf5Var2 != null) {
                zf5Var2.a();
                nebVar.f = null;
            }
            nebVar.f = zf5Var;
            zf5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = zeb.T1;
        or7.f(this.a0.a).n(this, or7.T);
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
        int i3 = zeb.T1;
        zeb zebVar = this.a0;
        int i4 = zebVar.e;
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
        boolean z2 = zebVar.d;
        seb sebVar = this.r;
        ub9 ub9Var = this.f;
        if (z != z2) {
            float c = c();
            if (zebVar.d && c + Math.min(gl.M(150.0f), this.y.L) > ub9Var.getPaddingTop()) {
                c86 c86Var = new c86(getContext(), 2, 0.7f);
                c86Var.a = 1;
                c86Var.p = -gl.M(56.0f);
                this.h.v0(c86Var);
            }
            int i6 = this.a;
            boolean z3 = zebVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.U;
                } else {
                    f2 = 0.0f;
                }
                sebVar.setTranslationY(f2);
                if (zebVar.d) {
                    f3 = this.U;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.U;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = sebVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    sebVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                sebVar.d = ofFloat;
                ofFloat.addUpdateListener(new qeb(sebVar, (byte) 1));
                sebVar.d.addListener(new reb(sebVar, (byte) 0));
                sebVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = sebVar.d;
                q53 q53Var = gb.w;
                valueAnimator2.setInterpolator(q53Var);
                sebVar.d.start();
                boolean z4 = zebVar.d;
                int i8 = this.U;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(q53Var).withEndAction(new keb(this, (byte) 0)).start();
            }
            this.W = zebVar.d;
        }
        ub9Var.setPadding(0, 0, 0, sebVar.getMeasuredHeight());
    }
}
