package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class uy4 extends nz0 implements kp7 {
    public static uy4 s2;
    public final boolean S1;
    public final nk0 T1;
    public final qy4 U1;
    public final sy4 V1;
    public go2 W1;
    public go2 X1;
    public go2 Y1;
    public final LinkedHashMap Z1;
    public final c61 a2;
    public final ArrayList b2;
    public final HashMap c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final ArrayList f2;
    public final ArrayList g2;
    public final ArrayList h2;
    public ncc i2;
    public final boolean j2;
    public String k2;
    public int l2;
    public boolean m2;
    public int n2;
    public int o2;
    public final eoa p2;
    public final u05 q2;
    public final jy4 r2;

    public uy4(Context context, int i, boolean z, nk0 nk0Var, qy4 qy4Var, sy4 sy4Var, wqb wqbVar) {
        super(context, null, true, false, wqbVar);
        nk0 nk0Var2;
        boolean z2;
        boolean z3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.Z1 = linkedHashMap;
        ArrayList arrayList = new ArrayList();
        this.b2 = arrayList;
        HashMap hashMap = new HashMap();
        this.c2 = hashMap;
        ArrayList arrayList2 = new ArrayList();
        this.d2 = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.e2 = arrayList3;
        this.f2 = new ArrayList();
        this.g2 = new ArrayList();
        this.h2 = new ArrayList();
        this.l2 = -1;
        this.r2 = new jy4(this, (byte) 0);
        this.a = i;
        this.S1 = z;
        if (qy4Var != null) {
            nk0Var2 = null;
        } else {
            nk0Var2 = nk0Var;
        }
        this.T1 = nk0Var2;
        this.U1 = qy4Var;
        this.V1 = sy4Var;
        this.u1 = 0.35f;
        int i2 = brb.a7;
        u0(i2);
        L(i2);
        hm.B2(this.o1);
        this.v1 = false;
        fh0 fh0Var = new fh0(this.X0, new ux4(this, (byte) 1));
        u99 u99Var = this.n1;
        int i3 = this.u0;
        u99Var.setPadding(i3, 0, i3, 0);
        this.n1.t1();
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        this.n1.setItemAnimator(hd3Var);
        this.n1.setOnScrollListener(new wp2(this, (byte) 14));
        this.n1.addOnLayoutChangeListener(new pl1(this, (byte) 2));
        this.n1.setOnItemClickListener(new is(this, sy4Var, qy4Var, (byte) 1));
        eoa eoaVar = new eoa(context, wqbVar);
        this.p2 = eoaVar;
        eoaVar.setBackButtonImage(2131231244);
        eoaVar.setTitle(K0());
        if (qy4Var != null) {
            eoaVar.setSubtitle(null);
        }
        eoaVar.setActionBarMenuOnItemClick(new qh2(this, (byte) 20));
        moa a = eoaVar.v().a(2, 2131232503);
        a.setContentDescription(nd6.M0(2131745532, null));
        a.N();
        a.C0 = new q20(this, (byte) 11);
        eoaVar.setSearchFieldHint(nd6.M0(2131745532, null));
        fh0Var.h((FrameLayout) this.b, this.n1, eoaVar, wqbVar);
        int i4 = this.u0;
        hm.v3(eoaVar, i4, 0, i4, 0);
        u05 a2 = fh0Var.a(eoaVar);
        this.q2 = a2;
        eoaVar.setBackground(a2);
        this.X0.i(this.b);
        if (qy4Var != null) {
            int L = hm.L(72.0f);
            u99 u99Var2 = this.n1;
            int i5 = this.u0;
            u99Var2.setPadding(i5, 0, i5, L);
            this.n1.setClipToPadding(false);
            i02 i02Var = new i02(context);
            i02Var.setupColorKey(i2);
            i02Var.setFadeZoneBottom(L);
            i02Var.setFadeHeightBottom(hm.L(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.u0;
            viewGroup.addView(i02Var, dve.f(72.0f, -1, 80, i6, 0, i6, 0));
            c61 i7 = yqb.i(24, wqbVar, context, true);
            this.a2 = i7;
            i7.setShowZero(false);
            i7.i(qy4Var.b, false, true);
            i7.setOnClickListener(new jg3(this, (byte) 26));
            this.b.addView(i7, dve.f(48.0f, -1, 80, hm.L(12.0f) + this.u0, 0, hm.L(12.0f) + this.u0, hm.L(12.0f)));
            i7.c(linkedHashMap.size(), false);
            i7.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(rw2.r(i).f0);
        hashMap.putAll(rw2.r(i).h0);
        arrayList2.addAll(rw2.r(i).i0);
        arrayList3.addAll(iu6.d0(i).j1);
        if (!z && qy4Var == null && sy4Var == null) {
            z3 = true;
            oo0.l(i, null, new ky4(this, (byte) 1));
            z2 = false;
            e0b.v(i, false).U();
        } else {
            z2 = false;
            z3 = true;
        }
        this.j2 = z3;
        this.i2.O(z2);
    }

    public static boolean d1(Intent intent) {
        String lowerCase;
        String path;
        Uri data = intent.getData();
        if (data != null && data.getScheme() != null) {
            String scheme = data.getScheme();
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    if (uri.startsWith("tg:premium_multigift") || uri.startsWith("tg://premium_multigift")) {
                        g1(false, null);
                        return true;
                    }
                }
            } else {
                if (data.getHost() == null) {
                    lowerCase = "";
                } else {
                    lowerCase = data.getHost().toLowerCase();
                }
                if ((lowerCase.equals("telegram.me") || lowerCase.equals("t.me") || lowerCase.equals("telegram.dog")) && (path = data.getPath()) != null && path.startsWith("/premium_multigift")) {
                    g1(false, null);
                    return true;
                }
            }
        }
        return false;
    }

    public static uy4 f1(e eVar, boolean z, nk0 nk0Var, qy4 qy4Var) {
        if (eVar != null && eVar.getContext() != null) {
            uy4 uy4Var = s2;
            if (uy4Var != null) {
                return uy4Var;
            }
            uy4 uy4Var2 = new uy4(eVar.getContext(), eVar.getCurrentAccount(), z, nk0Var, qy4Var, null, eVar.getResourceProvider());
            if (!hm.O1() && !hm.s1(eVar)) {
                uy4Var2.Y(eVar);
            }
            eVar.showDialog(uy4Var2);
            s2 = uy4Var2;
            return uy4Var2;
        }
        return null;
    }

    public static uy4 g1(boolean z, nk0 nk0Var) {
        return f1(LaunchActivity.Q(), z, nk0Var, null);
    }

    public static void h1(nk0 nk0Var) {
        g1(true, nk0Var);
    }

    public static int j1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(ebc.C(null));
            i = hm.L(12.0f);
        } else {
            i = 0;
        }
        if (str != null) {
            arrayList.add(ebc.u(str));
            return hm.L(40.0f) + i;
        }
        return i;
    }

    @Override
    public final void H() {
        super.H();
        s2 = null;
        hm.r(this.r2);
        if (this.l2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.l2, true);
        }
        this.l2 = -1;
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, false, new iv4(this, (byte) 2), this.J0);
        this.i2 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        int i;
        qy4 qy4Var = this.U1;
        if (qy4Var != null) {
            return qy4Var.a;
        }
        sy4 sy4Var = this.V1;
        if (sy4Var != null) {
            return sy4Var.a;
        }
        if (this.S1) {
            i = 2131749346;
        } else {
            i = 2131749340;
        }
        return nd6.M0(i, null);
    }

    @Override
    public final void O0(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size != this.n2) {
            this.n2 = size;
            this.o2 = 0;
        }
        int max = Math.max(this.o2, this.q1);
        this.o2 = max;
        this.q1 = max;
    }

    @Override
    public final void S0(Canvas canvas, View view) {
        k1();
        super.S0(canvas, view);
    }

    public final void Z0(ArrayList arrayList, HashSet hashSet) {
        ye7 t1 = ye7.t1(this.a);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long n = fh3.n((TLRPC.Peer) obj);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i2 != 0 && hashSet.add(Long.valueOf(n))) {
                if (i2 < 0) {
                    TLRPC.Chat N0 = t1.N0(Long.valueOf(-n));
                    if (this.V1 != null && N0 != null && de2.V(N0)) {
                        this.g2.add(N0);
                    }
                } else {
                    TLRPC.User Y1 = t1.Y1(Long.valueOf(n));
                    if (Y1 != null) {
                        this.f2.add(Y1);
                    }
                }
            }
        }
    }

    @Override
    public final void a0(Configuration configuration) {
        this.i2.O(false);
    }

    public final int a1(ArrayList arrayList, int i, String str, ArrayList arrayList2, String str2) {
        qy4 qy4Var;
        sf3 sf3Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.User user = (TLRPC.User) obj;
            if (user != null && !user.bot && !nec.C(user.id) && ((qy4Var = this.U1) == null || (!user.self && !nec.z(user)))) {
                if (z) {
                    i2 += j1(str, arrayList);
                    z = false;
                }
                if (qy4Var != null) {
                    boolean containsKey = this.Z1.containsKey(Long.valueOf(user.id));
                    int i4 = py4.b;
                    ebc K = ebc.K(py4.class);
                    K.d = i;
                    K.y = user.id;
                    K.H = user;
                    K.e = containsKey;
                    arrayList.add(K);
                } else {
                    if (str2 == null && this.V1 == null) {
                        sf3Var = new sf3(this, user, (byte) 20);
                    } else {
                        sf3Var = null;
                    }
                    int i5 = ty4.b;
                    ebc K2 = ebc.K(ty4.class);
                    K2.d = i;
                    K2.y = user.id;
                    K2.H = user;
                    K2.n = str2;
                    K2.E = sf3Var;
                    arrayList.add(K2);
                }
                i2 += hm.L(56.0f);
            }
        }
        return i2;
    }

    public final go2 b1(int i, int i2) {
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        go2 go2Var = new go2(brb.K(hm.L(40.0f), i2), mutate);
        int L = hm.L(24.0f);
        int L2 = hm.L(24.0f);
        go2Var.e = L;
        go2Var.f = L2;
        return go2Var;
    }

    public final float c1() {
        float f = Float.MAX_VALUE;
        int i = 0;
        while (true) {
            u99 u99Var = this.n1;
            if (i < u99Var.getChildCount()) {
                View childAt = u99Var.getChildAt(i);
                int S = RecyclerView.S(childAt);
                if (S == 1) {
                    return u99Var.getY() + childAt.getY();
                }
                if (S > 1) {
                    f = -3.4028235E38f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.T2) {
            dismiss();
        } else if (i == op7.N) {
            ArrayList arrayList = this.b2;
            if (arrayList.isEmpty()) {
                rw2 r = rw2.r(this.a);
                arrayList.addAll(r.f0);
                this.c2.putAll(r.h0);
                this.d2.addAll(r.i0);
                this.i2.O(true);
            }
        } else if (i == op7.S0) {
            ArrayList arrayList2 = this.e2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(iu6.d0(this.a).j1);
                this.i2.O(true);
            }
        } else if (i == op7.E0) {
            this.i2.O(true);
        }
    }

    @Override
    public final void dismiss() {
        hm.t1(this.p2);
        super.dismiss();
    }

    public final void e1(String str) {
        if (TextUtils.equals(this.k2, str)) {
            return;
        }
        this.k2 = str;
        jy4 jy4Var = this.r2;
        hm.r(jy4Var);
        if (this.l2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.l2, true);
        }
        this.l2 = -1;
        this.f2.clear();
        this.g2.clear();
        if (!TextUtils.isEmpty(this.k2)) {
            this.l2 = 0;
            hm.d3(jy4Var, 350L);
        }
        this.i2.O(true);
    }

    public final void i1(long j) {
        hm.t1(this.p2);
        rfc rfcVar = this.V1.e;
        if (rfcVar != null) {
            rfcVar.a(Long.valueOf(j));
        }
    }

    public final void k1() {
        float c1 = c1();
        if (c1 == Float.MAX_VALUE) {
            c1 = this.n1.getHeight();
        }
        float max = Math.max(0.0f, c1 - hm.m);
        this.p2.setTranslationY(max);
        this.q2.setAlpha((int) (Utilities.l(1.0f - (max / hm.L(24.0f))) * 255.0f));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7 f = op7.f(this.a);
        f.b(this, op7.T2);
        f.b(this, op7.E0);
        f.b(this, op7.N);
        f.b(this, op7.S0);
    }

    @Override
    public final void onBackPressed() {
        if (this.p2.F()) {
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7 f = op7.f(this.a);
        f.n(this, op7.T2);
        f.n(this, op7.E0);
        f.n(this, op7.N);
        f.n(this, op7.S0);
    }

    @Override
    public final void q0() {
        super.q0();
        if (this.W1 == null && this.X1 == null && this.Y1 == null) {
            return;
        }
        this.Y1 = null;
        this.X1 = null;
        this.W1 = null;
        this.i2.O(false);
    }
}
