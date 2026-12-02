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
public final class k05 extends lz0 implements as7 {
    public static k05 o2;
    public final boolean O1;
    public final lk0 P1;
    public final g05 Q1;
    public final i05 R1;
    public po2 S1;
    public po2 T1;
    public po2 U1;
    public final LinkedHashMap V1;
    public final a61 W1;
    public final ArrayList X1;
    public final HashMap Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public final ArrayList b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public lfc e2;
    public final boolean f2;
    public String g2;
    public int h2;
    public boolean i2;
    public int j2;
    public int k2;
    public final bra l2;
    public final k25 m2;
    public final zz4 n2;

    public k05(Context context, int i, boolean z, lk0 lk0Var, g05 g05Var, i05 i05Var, stb stbVar) {
        super(context, null, true, false, stbVar);
        lk0 lk0Var2;
        boolean z2;
        boolean z3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.V1 = linkedHashMap;
        ArrayList arrayList = new ArrayList();
        this.X1 = arrayList;
        HashMap hashMap = new HashMap();
        this.Y1 = hashMap;
        ArrayList arrayList2 = new ArrayList();
        this.Z1 = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.a2 = arrayList3;
        this.b2 = new ArrayList();
        this.c2 = new ArrayList();
        this.d2 = new ArrayList();
        this.h2 = -1;
        this.n2 = new zz4(this, (byte) 0);
        this.a = i;
        this.O1 = z;
        if (g05Var != null) {
            lk0Var2 = null;
        } else {
            lk0Var2 = lk0Var;
        }
        this.P1 = lk0Var2;
        this.Q1 = g05Var;
        this.R1 = i05Var;
        this.q1 = 0.35f;
        int i2 = xtb.a7;
        p0(i2);
        I(i2);
        ol.C2(this.k1);
        this.r1 = false;
        ch0 ch0Var = new ch0(this.V0, new iw3(this, (byte) 28));
        mc9 mc9Var = this.j1;
        int i3 = this.s0;
        mc9Var.setPadding(i3, 0, i3, 0);
        this.j1.y1();
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        this.j1.setOnScrollListener(new gq2(this, (byte) 14));
        this.j1.addOnLayoutChangeListener(new ql1(this, (byte) 3));
        this.j1.setOnItemClickListener(new ur(this, i05Var, g05Var, (byte) 1));
        bra braVar = new bra(context, stbVar);
        this.l2 = braVar;
        braVar.setBackButtonImage(2131231246);
        braVar.setTitle(E0());
        if (g05Var != null) {
            braVar.setSubtitle(null);
        }
        braVar.setActionBarMenuOnItemClick(new ep2(this, (byte) 19));
        ira a = braVar.E().a(2, 2131232506);
        a.setContentDescription(pf6.M0(2131745551, null));
        a.N();
        a.E0 = new o20(this, (byte) 11);
        braVar.setSearchFieldHint(pf6.M0(2131745551, null));
        ch0Var.j((FrameLayout) this.b, this.j1, braVar, stbVar);
        int i4 = this.s0;
        ol.w3(braVar, i4, 0, i4, 0);
        k25 b = ch0Var.b(braVar);
        this.m2 = b;
        braVar.setBackground(b);
        this.V0.i(this.b);
        if (g05Var != null) {
            int M = ol.M(72.0f);
            mc9 mc9Var2 = this.j1;
            int i5 = this.s0;
            mc9Var2.setPadding(i5, 0, i5, M);
            this.j1.setClipToPadding(false);
            k02 k02Var = new k02(context);
            k02Var.setupColorKey(i2);
            k02Var.setFadeZoneBottom(M);
            k02Var.setFadeHeightBottom(ol.M(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.s0;
            viewGroup.addView(k02Var, tye.f(72.0f, -1, 80, i6, 0, i6, 0));
            a61 i7 = utb.i(24, stbVar, context, true);
            this.W1 = i7;
            i7.setShowZero(false);
            i7.i(g05Var.b, false, true);
            i7.setOnClickListener(new kj3(this, (byte) 25));
            this.b.addView(i7, tye.f(48.0f, -1, 80, ol.M(12.0f) + this.s0, 0, ol.M(12.0f) + this.s0, ol.M(12.0f)));
            i7.c(linkedHashMap.size(), false);
            i7.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(ix2.r(i).f0);
        hashMap.putAll(ix2.r(i).h0);
        arrayList2.addAll(ix2.r(i).i0);
        arrayList3.addAll(hw6.d0(i).j1);
        if (!z && g05Var == null && i05Var == null) {
            z2 = true;
            lo0.l(i, null, new a05(this, (byte) 1));
            z3 = false;
            c3b.v(i, false).U();
        } else {
            z2 = true;
            z3 = false;
        }
        this.f2 = z2;
        this.e2.O(z3);
    }

    public static boolean X0(Intent intent) {
        String lowerCase;
        String path;
        Uri data = intent.getData();
        if (data != null && data.getScheme() != null) {
            String scheme = data.getScheme();
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    if (uri.startsWith("tg:premium_multigift") || uri.startsWith("tg://premium_multigift")) {
                        a1(false, null);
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
                    a1(false, null);
                    return true;
                }
            }
        }
        return false;
    }

    public static k05 Z0(e eVar, boolean z, lk0 lk0Var, g05 g05Var) {
        if (eVar != null && eVar.getContext() != null) {
            k05 k05Var = o2;
            if (k05Var != null) {
                return k05Var;
            }
            k05 k05Var2 = new k05(eVar.getContext(), eVar.getCurrentAccount(), z, lk0Var, g05Var, null, eVar.getResourceProvider());
            if (!ol.P1() && !ol.t1(eVar)) {
                k05Var2.U(eVar);
            }
            eVar.showDialog(k05Var2);
            o2 = k05Var2;
            return k05Var2;
        }
        return null;
    }

    public static k05 a1(boolean z, lk0 lk0Var) {
        return Z0(LaunchActivity.Q(), z, lk0Var, null);
    }

    public static void b1(lk0 lk0Var) {
        a1(true, lk0Var);
    }

    public static int d1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(cec.D(null));
            i = ol.M(12.0f);
        } else {
            i = 0;
        }
        if (str != null) {
            arrayList.add(cec.v(str));
            return ol.M(40.0f) + i;
        }
        return i;
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, false, new zw4(this, (byte) 2), this.H0);
        this.e2 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override
    public final void E() {
        super.E();
        o2 = null;
        ol.r(this.n2);
        if (this.h2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h2, true);
        }
        this.h2 = -1;
    }

    @Override
    public final CharSequence E0() {
        int i;
        g05 g05Var = this.Q1;
        if (g05Var != null) {
            return g05Var.a;
        }
        i05 i05Var = this.R1;
        if (i05Var != null) {
            return i05Var.a;
        }
        if (this.O1) {
            i = 2131749370;
        } else {
            i = 2131749364;
        }
        return pf6.M0(i, null);
    }

    @Override
    public final void I0(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size != this.j2) {
            this.j2 = size;
            this.k2 = 0;
        }
        int max = Math.max(this.k2, this.m1);
        this.k2 = max;
        this.m1 = max;
    }

    @Override
    public final void M0(Canvas canvas, View view) {
        e1();
        super.M0(canvas, view);
    }

    public final void T0(ArrayList arrayList, HashSet hashSet) {
        zg7 s1 = zg7.s1(this.a);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long n = uh3.n((TLRPC.Peer) obj);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i2 != 0 && hashSet.add(Long.valueOf(n))) {
                if (i2 < 0) {
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-n));
                    if (this.R1 != null && M0 != null && ne2.V(M0)) {
                        this.c2.add(M0);
                    }
                } else {
                    TLRPC.User X1 = s1.X1(Long.valueOf(n));
                    if (X1 != null) {
                        this.b2.add(X1);
                    }
                }
            }
        }
    }

    public final int U0(ArrayList arrayList, int i, String str, ArrayList arrayList2, String str2) {
        g05 g05Var;
        ig3 ig3Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.User user = (TLRPC.User) obj;
            if (user != null && !user.bot && !mhc.C(user.id) && ((g05Var = this.Q1) == null || (!user.self && !mhc.z(user)))) {
                if (z) {
                    i2 += d1(str, arrayList);
                    z = false;
                }
                if (g05Var != null) {
                    boolean containsKey = this.V1.containsKey(Long.valueOf(user.id));
                    int i4 = f05.b;
                    cec L = cec.L(f05.class);
                    L.d = i;
                    L.y = user.id;
                    L.H = user;
                    L.e = containsKey;
                    arrayList.add(L);
                } else {
                    if (str2 == null && this.R1 == null) {
                        ig3Var = new ig3(this, user, (byte) 20);
                    } else {
                        ig3Var = null;
                    }
                    int i5 = j05.b;
                    cec L2 = cec.L(j05.class);
                    L2.d = i;
                    L2.y = user.id;
                    L2.H = user;
                    L2.n = str2;
                    L2.E = ig3Var;
                    arrayList.add(L2);
                }
                i2 += ol.M(56.0f);
            }
        }
        return i2;
    }

    public final po2 V0(int i, int i2) {
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        po2 po2Var = new po2(xtb.K(ol.M(40.0f), i2), mutate);
        int M = ol.M(24.0f);
        int M2 = ol.M(24.0f);
        po2Var.e = M;
        po2Var.f = M2;
        return po2Var;
    }

    @Override
    public final void W(Configuration configuration) {
        this.e2.O(false);
    }

    public final float W0() {
        float f = Float.MAX_VALUE;
        int i = 0;
        while (true) {
            mc9 mc9Var = this.j1;
            if (i < mc9Var.getChildCount()) {
                View childAt = mc9Var.getChildAt(i);
                int S = RecyclerView.S(childAt);
                if (S == 1) {
                    return mc9Var.getY() + childAt.getY();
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

    public final void Y0(String str) {
        if (TextUtils.equals(this.g2, str)) {
            return;
        }
        this.g2 = str;
        zz4 zz4Var = this.n2;
        ol.r(zz4Var);
        if (this.h2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h2, true);
        }
        this.h2 = -1;
        this.b2.clear();
        this.c2.clear();
        if (!TextUtils.isEmpty(this.g2)) {
            this.h2 = 0;
            ol.e3(zz4Var, 350L);
        }
        this.e2.O(true);
    }

    public final void c1(long j) {
        ol.u1(this.l2);
        qic qicVar = this.R1.e;
        if (qicVar != null) {
            qicVar.a(Long.valueOf(j));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.T2) {
            dismiss();
        } else if (i == es7.N) {
            ArrayList arrayList = this.X1;
            if (arrayList.isEmpty()) {
                ix2 r = ix2.r(this.a);
                arrayList.addAll(r.f0);
                this.Y1.putAll(r.h0);
                this.Z1.addAll(r.i0);
                this.e2.O(true);
            }
        } else if (i == es7.S0) {
            ArrayList arrayList2 = this.a2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(hw6.d0(this.a).j1);
                this.e2.O(true);
            }
        } else if (i == es7.E0) {
            this.e2.O(true);
        }
    }

    @Override
    public final void dismiss() {
        ol.u1(this.l2);
        super.dismiss();
    }

    public final void e1() {
        float W0 = W0();
        if (W0 == Float.MAX_VALUE) {
            W0 = this.j1.getHeight();
        }
        float max = Math.max(0.0f, W0 - ol.m);
        this.l2.setTranslationY(max);
        this.m2.setAlpha((int) (Utilities.l(1.0f - (max / ol.M(24.0f))) * 255.0f));
    }

    @Override
    public final void l0() {
        super.l0();
        if (this.S1 == null && this.T1 == null && this.U1 == null) {
            return;
        }
        this.U1 = null;
        this.T1 = null;
        this.S1 = null;
        this.e2.O(false);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7 f = es7.f(this.a);
        f.b(this, es7.T2);
        f.b(this, es7.E0);
        f.b(this, es7.N);
        f.b(this, es7.S0);
    }

    @Override
    public final void onBackPressed() {
        if (this.l2.S()) {
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7 f = es7.f(this.a);
        f.n(this, es7.T2);
        f.n(this, es7.E0);
        f.n(this, es7.N);
        f.n(this, es7.S0);
    }
}
