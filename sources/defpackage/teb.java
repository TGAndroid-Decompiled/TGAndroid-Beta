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
public final class teb extends FrameLayout implements View.OnClickListener, jr7 {
    public final n85 E;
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
    public final yeb a0;
    public final gl6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final tb9 f;
    public final b86 h;
    public final oeb n;
    public final reb r;
    public final View s;
    public final o51 w;
    public final o51 x;
    public final meb y;

    public teb(yeb yebVar, Context context) {
        super(context);
        this.a0 = yebVar;
        this.b = new gl6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = yeb.T1;
        n85 n85Var = new n85(context, yebVar.H0);
        this.E = n85Var;
        meb mebVar = new meb(this, context, yebVar.H0, new jeb(this, (byte) 4));
        this.y = mebVar;
        int i2 = ctb.h5;
        aub.h(i2, yebVar.H0, mebVar);
        mebVar.setOnSearchTextChange(new keb(this, (byte) 3));
        j38 j38Var = new j38(context, yebVar.H0);
        this.F = j38Var;
        j38Var.h = new jeb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, gl.M(56.0f) + gl.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, uxe.e(-1, -1, 119));
        tb9 tb9Var = new tb9(context, yebVar.H0);
        this.f = tb9Var;
        tb9Var.setClipToPadding(false);
        tb9Var.setTranslateSelector(true);
        oeb oebVar = new oeb(this, context, yebVar.H0, mebVar, new ja8(yebVar, (byte) 2));
        this.n = oebVar;
        tb9Var.setAdapter(oebVar);
        oebVar.h = tb9Var;
        b86 b86Var = new b86();
        this.h = b86Var;
        tb9Var.setLayoutManager(b86Var);
        tb9Var.setOnScrollListener(new l62(this, (byte) 2));
        tb9Var.setOnItemClickListener(new t1a(this, context, (byte) 7));
        frameLayout.addView(tb9Var, uxe.c(-1.0f, -1));
        neb nebVar = new neb(this);
        nebVar.n(350L);
        nebVar.o(q53.h);
        nebVar.C = false;
        nebVar.m = false;
        tb9Var.setItemAnimator(nebVar);
        frameLayout.addView(mebVar, uxe.e(-1, -2, 55));
        frameLayout.addView(n85Var, uxe.e(-1, 32, 55));
        addView(j38Var, uxe.e(-1, -2, 55));
        reb rebVar = new reb(this, context);
        this.r = rebVar;
        rebVar.setClickable(true);
        rebVar.setOrientation(1);
        rebVar.setPadding(gl.M(10.0f) + yebVar.s0, gl.M(10.0f), gl.M(10.0f) + yebVar.s0, gl.M(10.0f));
        aub.h(i2, yebVar.H0, rebVar);
        o51 o51Var = new o51(yebVar.H0, context, true);
        this.w = o51Var;
        o51Var.setOnClickListener(new leb(this, (byte) 1));
        o51Var.f();
        rebVar.addView(o51Var, uxe.r(-1, 48, 87));
        o51 o51Var2 = new o51(yebVar.H0, context, false);
        this.x = o51Var2;
        o51Var2.setOnClickListener(new leb(this, (byte) 2));
        o51Var2.f();
        rebVar.addView(o51Var2, uxe.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        aub.h(i2, yebVar.H0, view);
        addView(view, uxe.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(rebVar, uxe.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = gl.J3(ogc.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !mm9.s(" ", str, lowerCase)) {
                    String lowerCase2 = gl.J3(ogc.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !mm9.s(" ", str, lowerCase2)) {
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
                if (!lowerCase3.startsWith(str) && !mm9.s(" ", str, lowerCase3)) {
                    String lowerCase4 = gl.J3(ae2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !mm9.s(" ", str, lowerCase4)) {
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
            int i = yeb.T1;
            arrayList.addAll(fg7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                gl6 gl6Var = this.b;
                if (i2 >= gl6Var.m()) {
                    break;
                }
                long j = gl6Var.j(i2);
                if (((Boolean) gl6Var.n(i2)).booleanValue()) {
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
        yeb yebVar = this.a0;
        if (i == 4) {
            arrayList.addAll(yebVar.j1);
            hashMap.putAll(yebVar.k1);
        } else if (i == 5) {
            arrayList.addAll(yebVar.z1);
        } else if (i == 1) {
            int i3 = yeb.T1;
            ArrayList C0 = yebVar.C0();
            for (int i4 = 0; i4 < C0.size(); i4 = tte.c(i4, 1, ((TLRPC.User) C0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(yebVar.m1);
        } else if (i == 3) {
            arrayList.addAll(yebVar.n1);
            hashMap.putAll(yebVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        meb mebVar = this.y;
        mebVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        mebVar.setVisibility(i2);
        mebVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        tb9 tb9Var = this.f;
        if (i5 != 0) {
            tb9Var.z0(0);
        }
        tb9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -m00.d(150.0f, Math.min(gl.M(150.0f), this.y.L), 0);
        while (true) {
            tb9 tb9Var = this.f;
            if (i < tb9Var.getChildCount()) {
                View childAt = tb9Var.getChildAt(i);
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
        if (i == nr7.T && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (hdVar = this.H) != null && this.I == chatFull.id) {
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
        yeb yebVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = yeb.T1;
                TLRPC.User X1 = fg7.s1(yebVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !ogc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
                int i5 = yeb.T1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yebVar.H0, context);
                alertDialog$Builder.a.U = ve6.M0(2131744184, null);
                yo8.y(null, 2131752562, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = yeb.T1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, yebVar.H0, context2);
            alertDialog$Builder2.a.U = ve6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(ve6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new bt0(this, j, arrayList, (byte) 10));
            yo8.y(null, 2131752562, alertDialog$Builder2, null);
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
        yeb yebVar = this.a0;
        o51 o51Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        o51 o51Var2 = this.w;
        if (i2 == 0) {
            o51Var2.setShowZero(false);
            o51Var2.setEnabled(true);
            o51Var2.c(0, z);
            if (yebVar.B1) {
                o51Var2.i(ve6.M0(2131744200, null), z, true);
            } else if (yebVar.P1) {
                o51Var2.i(ve6.M0(2131744200, null), z, true);
            } else {
                int i4 = yebVar.y1;
                if (i4 == 1) {
                    if (yebVar.A1) {
                        i = 2131744265;
                    } else {
                        i = 2131744204;
                    }
                    o51Var2.i(ve6.M0(i, null), z, true);
                } else {
                    o51Var2.i(ve6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            o51Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            o51Var2.setShowZero(false);
            o51Var2.setEnabled(true);
            o51Var2.i(ve6.M0(2131744199, null), z, true);
            o51Var2.c(arrayList.size(), z);
            o51Var.setVisibility(8);
            return;
        }
        reb rebVar = this.r;
        if (i2 == 3) {
            int size = yeb.H0(arrayList, this.d).size();
            yebVar.p1 = size;
            o51Var2.i(ve6.M0(2131744200, null), z, true);
            o51Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            rebVar.a(z2, z);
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
                o51Var2.i(ve6.M0(2131744200, null), z, true);
                o51Var2.c(0, z);
            } else {
                o51Var2.i(ve6.M0(2131744205, null), z, true);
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
            o51Var2.i(ve6.M0(2131744199, null), z, true);
            int i5 = yeb.T1;
            dbb O1 = fg7.s1(yebVar.a).O1();
            if (!O1.O) {
                while (true) {
                    gl6 gl6Var = this.b;
                    if (i3 >= gl6Var.m()) {
                        break;
                    }
                    long j = gl6Var.j(i3);
                    ((Boolean) gl6Var.n(i3)).getClass();
                    O1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                o51Var2.c(arrayList.size(), z);
            }
            o51Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = yeb.H0(yebVar.j1, yebVar.k1).size();
            yebVar.l1 = size2;
            o51Var2.i(ve6.M0(2131744200, null), z, true);
            o51Var2.setShowZero(false);
            rebVar.a(false, z);
            o51Var2.c(size2, z);
            o51Var2.setEnabled(true);
            o51Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        boolean z2;
        yeb yebVar = this.a0;
        ArrayList arrayList2 = yebVar.z1;
        HashMap hashMap = yebVar.o1;
        ArrayList arrayList3 = yebVar.n1;
        ArrayList arrayList4 = yebVar.m1;
        HashMap hashMap2 = yebVar.k1;
        ArrayList arrayList5 = yebVar.j1;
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
        if (this.a == 3 && (yebVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    yebVar.D1 = i2;
                }
            } else {
                this.S = yebVar.D1;
                yebVar.D1 = 3;
            }
        }
        HashSet H0 = yeb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            ieb iebVar = (ieb) arrayList.get(i3);
            if (iebVar != null) {
                byte b = iebVar.i;
                if (b > 0) {
                    if (yebVar.D1 != b) {
                        z3 = false;
                    }
                    iebVar.k = z3;
                    iebVar.l = false;
                } else {
                    TLRPC.User user = iebVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        iebVar.k = contains;
                        if (contains || !H0.contains(Long.valueOf(iebVar.g.id))) {
                            z3 = false;
                        }
                        iebVar.l = z3;
                    } else {
                        TLRPC.Chat chat = iebVar.h;
                        if (chat != null) {
                            iebVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            iebVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            tb9 tb9Var = this.f;
            if (i4 < tb9Var.getChildCount()) {
                View childAt = tb9Var.getChildAt(i4);
                if ((childAt instanceof xeb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                    ieb iebVar2 = (ieb) arrayList.get(S);
                    xeb xebVar = (xeb) childAt;
                    if (!iebVar2.k && !iebVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    xebVar.c(z2, z);
                    TLRPC.Chat chat2 = iebVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (yebVar.E0(chat2) > 200) {
                            f = 0.3f;
                        }
                        xebVar.b(z, f);
                    } else {
                        if (iebVar2.l && !iebVar2.k) {
                            f = 0.5f;
                        }
                        xebVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.teb.h(boolean):void");
    }

    public final void i(boolean z) {
        n85 n85Var = this.E;
        if (n85Var == null) {
            return;
        }
        if (yeb.H0(this.c, this.d).size() > 0) {
            n85Var.a(ve6.M0(2131743277, null), new leb(this, (byte) 0));
        } else if (z) {
            n85Var.setRightText(null);
        } else {
            ri riVar = n85Var.b;
            riVar.c(null, false, true);
            riVar.setOnClickListener(null);
            riVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        meb mebVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        HashSet H0 = yeb.H0(this.c, this.d);
        int i = this.a;
        yeb yebVar = this.a0;
        if (i == 3) {
            yebVar.p1 = H0.size();
        } else if (i == 4) {
            yebVar.l1 = H0.size();
        }
        fg7 s1 = fg7.s1(yebVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            mebVar = this.y;
            ArrayList arrayList4 = mebVar.e;
            arrayList = mebVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            ag5 ag5Var = (ag5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(ag5Var.getUid()))) {
                arrayList2.add(ag5Var);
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
                    if (((ag5) arrayList.get(i3)).getUid() != longValue) {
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
                        ag5 ag5Var2 = new ag5(getContext(), obj, null, true, yebVar.H0);
                        ag5Var2.setOnClickListener(this);
                        arrayList3.add(ag5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        v7a v7aVar = mebVar.d;
        ArrayList arrayList5 = v7aVar.e;
        ArrayList arrayList6 = v7aVar.d;
        ArrayList arrayList7 = v7aVar.f;
        veb vebVar = (veb) v7aVar.n;
        vebVar.I = true;
        ArrayList arrayList8 = vebVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = v7aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((ag5) arrayList2.get(i4)).setOnClickListener(null);
        }
        v7aVar.c();
        if (z) {
            v7aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            v7aVar.b = animatorSet;
            animatorSet.addListener(new ueb(v7aVar, arrayList2, (byte) 0));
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
                ag5 ag5Var3 = (ag5) arrayList2.get(i5);
                arrayList5.add(ag5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(ag5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ag5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ag5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                ag5 ag5Var4 = (ag5) arrayList3.get(i6);
                arrayList6.add(ag5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(ag5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ag5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ag5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                v7aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            v7aVar.b = null;
            v7aVar.c = false;
            vebVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            v7aVar.addView((View) arrayList3.get(i8));
        }
        v7aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        float f = 1.0f;
        meb mebVar = this.y;
        if (!z && !this.V && getTranslationX() == 0.0f) {
            if (!this.O || Math.abs(this.P - c) > 1.0f) {
                this.O = true;
                ValueAnimator valueAnimator = this.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Q = null;
                }
                float translationY = mebVar.getTranslationY();
                this.P = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.Q = ofFloat;
                ofFloat.addUpdateListener(new mia(this, (byte) 22));
                this.Q.addListener(new ya9(this, (byte) 29));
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
            mebVar.setTranslationY(c);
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
            tb9 tb9Var = this.f;
            if (i < tb9Var.getChildCount()) {
                View childAt = tb9Var.getChildAt(i);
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
        int i = yeb.T1;
        nr7.f(this.a0.a).b(this, nr7.T);
    }

    @Override
    public final void onClick(View view) {
        meb mebVar = this.y;
        if (!mebVar.e.contains(view)) {
            return;
        }
        ag5 ag5Var = (ag5) view;
        if (ag5Var.E) {
            mebVar.f = null;
            v7a v7aVar = mebVar.d;
            veb vebVar = (veb) v7aVar.n;
            vebVar.I = true;
            vebVar.e.remove(ag5Var);
            ag5Var.setOnClickListener(null);
            v7aVar.c();
            v7aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            v7aVar.b = animatorSet;
            animatorSet.addListener(new ji8((Object) v7aVar, (Object) ag5Var, (byte) 18));
            ArrayList arrayList = v7aVar.h;
            arrayList.clear();
            arrayList.add(ag5Var);
            ArrayList arrayList2 = v7aVar.d;
            arrayList2.clear();
            v7aVar.e.clear();
            arrayList2.add(ag5Var);
            ArrayList arrayList3 = v7aVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(ag5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ag5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(ag5Var, View.ALPHA, 1.0f, 0.0f));
            v7aVar.requestLayout();
            long uid = ag5Var.getUid();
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
            ag5 ag5Var2 = mebVar.f;
            if (ag5Var2 != null) {
                ag5Var2.a();
                mebVar.f = null;
            }
            mebVar.f = ag5Var;
            ag5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = yeb.T1;
        nr7.f(this.a0.a).n(this, nr7.T);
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
        int i3 = yeb.T1;
        yeb yebVar = this.a0;
        int i4 = yebVar.e;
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
        boolean z2 = yebVar.d;
        reb rebVar = this.r;
        tb9 tb9Var = this.f;
        if (z != z2) {
            float c = c();
            if (yebVar.d && c + Math.min(gl.M(150.0f), this.y.L) > tb9Var.getPaddingTop()) {
                d86 d86Var = new d86(getContext(), 2, 0.7f);
                d86Var.a = 1;
                d86Var.p = -gl.M(56.0f);
                this.h.v0(d86Var);
            }
            int i6 = this.a;
            boolean z3 = yebVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.U;
                } else {
                    f2 = 0.0f;
                }
                rebVar.setTranslationY(f2);
                if (yebVar.d) {
                    f3 = this.U;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.U;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = rebVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    rebVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                rebVar.d = ofFloat;
                ofFloat.addUpdateListener(new peb(rebVar, (byte) 1));
                rebVar.d.addListener(new qeb(rebVar, (byte) 0));
                rebVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = rebVar.d;
                q53 q53Var = gb.w;
                valueAnimator2.setInterpolator(q53Var);
                rebVar.d.start();
                boolean z4 = yebVar.d;
                int i8 = this.U;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(q53Var).withEndAction(new jeb(this, (byte) 0)).start();
            }
            this.W = yebVar.d;
        }
        tb9Var.setPadding(0, 0, 0, rebVar.getMeasuredHeight());
    }
}
