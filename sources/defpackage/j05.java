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
public final class j05 extends lz0 implements zr7 {
    public static j05 o2;
    public final boolean O1;
    public final lk0 P1;
    public final f05 Q1;
    public final h05 R1;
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
    public kfc e2;
    public final boolean f2;
    public String g2;
    public int h2;
    public boolean i2;
    public int j2;
    public int k2;
    public final ara l2;
    public final j25 m2;
    public final yz4 n2;

    public j05(Context context, int i, boolean z, lk0 lk0Var, f05 f05Var, h05 h05Var, rtb rtbVar) {
        super(context, null, true, false, rtbVar);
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
        this.n2 = new yz4(this, (byte) 0);
        this.a = i;
        this.O1 = z;
        if (f05Var != null) {
            lk0Var2 = null;
        } else {
            lk0Var2 = lk0Var;
        }
        this.P1 = lk0Var2;
        this.Q1 = f05Var;
        this.R1 = h05Var;
        this.q1 = 0.35f;
        int i2 = wtb.a7;
        p0(i2);
        I(i2);
        ol.C2(this.k1);
        this.r1 = false;
        ch0 ch0Var = new ch0(this.V0, new iw3(this, (byte) 28));
        lc9 lc9Var = this.j1;
        int i3 = this.s0;
        lc9Var.setPadding(i3, 0, i3, 0);
        this.j1.y1();
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        this.j1.setOnScrollListener(new gq2(this, (byte) 14));
        this.j1.addOnLayoutChangeListener(new ql1(this, (byte) 3));
        this.j1.setOnItemClickListener(new ur(this, h05Var, f05Var, (byte) 1));
        ara araVar = new ara(context, rtbVar);
        this.l2 = araVar;
        araVar.setBackButtonImage(2131231246);
        araVar.setTitle(E0());
        if (f05Var != null) {
            araVar.setSubtitle(null);
        }
        araVar.setActionBarMenuOnItemClick(new ep2(this, (byte) 19));
        hra a = araVar.E().a(2, 2131232506);
        a.setContentDescription(of6.M0(2131745551, null));
        a.N();
        a.E0 = new o20(this, (byte) 11);
        araVar.setSearchFieldHint(of6.M0(2131745551, null));
        ch0Var.j((FrameLayout) this.b, this.j1, araVar, rtbVar);
        int i4 = this.s0;
        ol.w3(araVar, i4, 0, i4, 0);
        j25 b = ch0Var.b(araVar);
        this.m2 = b;
        araVar.setBackground(b);
        this.V0.i(this.b);
        if (f05Var != null) {
            int M = ol.M(72.0f);
            lc9 lc9Var2 = this.j1;
            int i5 = this.s0;
            lc9Var2.setPadding(i5, 0, i5, M);
            this.j1.setClipToPadding(false);
            k02 k02Var = new k02(context);
            k02Var.setupColorKey(i2);
            k02Var.setFadeZoneBottom(M);
            k02Var.setFadeHeightBottom(ol.M(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.s0;
            viewGroup.addView(k02Var, sye.f(72.0f, -1, 80, i6, 0, i6, 0));
            a61 i7 = ttb.i(24, rtbVar, context, true);
            this.W1 = i7;
            i7.setShowZero(false);
            i7.i(f05Var.b, false, true);
            i7.setOnClickListener(new kj3(this, (byte) 25));
            this.b.addView(i7, sye.f(48.0f, -1, 80, ol.M(12.0f) + this.s0, 0, ol.M(12.0f) + this.s0, ol.M(12.0f)));
            i7.c(linkedHashMap.size(), false);
            i7.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(ix2.r(i).f0);
        hashMap.putAll(ix2.r(i).h0);
        arrayList2.addAll(ix2.r(i).i0);
        arrayList3.addAll(gw6.d0(i).j1);
        if (!z && f05Var == null && h05Var == null) {
            z2 = true;
            lo0.l(i, null, new zz4(this, (byte) 1));
            z3 = false;
            b3b.v(i, false).U();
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

    public static j05 Z0(e eVar, boolean z, lk0 lk0Var, f05 f05Var) {
        if (eVar != null && eVar.getContext() != null) {
            j05 j05Var = o2;
            if (j05Var != null) {
                return j05Var;
            }
            j05 j05Var2 = new j05(eVar.getContext(), eVar.getCurrentAccount(), z, lk0Var, f05Var, null, eVar.getResourceProvider());
            if (!ol.P1() && !ol.t1(eVar)) {
                j05Var2.U(eVar);
            }
            eVar.showDialog(j05Var2);
            o2 = j05Var2;
            return j05Var2;
        }
        return null;
    }

    public static j05 a1(boolean z, lk0 lk0Var) {
        return Z0(LaunchActivity.Q(), z, lk0Var, null);
    }

    public static void b1(lk0 lk0Var) {
        a1(true, lk0Var);
    }

    public static int d1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(bec.D(null));
            i = ol.M(12.0f);
        } else {
            i = 0;
        }
        if (str != null) {
            arrayList.add(bec.v(str));
            return ol.M(40.0f) + i;
        }
        return i;
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(lc9Var, getContext(), this.a, 0, false, new yw4(this, (byte) 2), this.H0);
        this.e2 = kfcVar;
        kfcVar.r = false;
        return kfcVar;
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
        f05 f05Var = this.Q1;
        if (f05Var != null) {
            return f05Var.a;
        }
        h05 h05Var = this.R1;
        if (h05Var != null) {
            return h05Var.a;
        }
        if (this.O1) {
            i = 2131749370;
        } else {
            i = 2131749364;
        }
        return of6.M0(i, null);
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
        yg7 s1 = yg7.s1(this.a);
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
        f05 f05Var;
        ig3 ig3Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.User user = (TLRPC.User) obj;
            if (user != null && !user.bot && !lhc.C(user.id) && ((f05Var = this.Q1) == null || (!user.self && !lhc.z(user)))) {
                if (z) {
                    i2 += d1(str, arrayList);
                    z = false;
                }
                if (f05Var != null) {
                    boolean containsKey = this.V1.containsKey(Long.valueOf(user.id));
                    int i4 = e05.b;
                    bec L = bec.L(e05.class);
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
                    int i5 = i05.b;
                    bec L2 = bec.L(i05.class);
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
        po2 po2Var = new po2(wtb.K(ol.M(40.0f), i2), mutate);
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
            lc9 lc9Var = this.j1;
            if (i < lc9Var.getChildCount()) {
                View childAt = lc9Var.getChildAt(i);
                int S = RecyclerView.S(childAt);
                if (S == 1) {
                    return lc9Var.getY() + childAt.getY();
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
        yz4 yz4Var = this.n2;
        ol.r(yz4Var);
        if (this.h2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h2, true);
        }
        this.h2 = -1;
        this.b2.clear();
        this.c2.clear();
        if (!TextUtils.isEmpty(this.g2)) {
            this.h2 = 0;
            ol.e3(yz4Var, 350L);
        }
        this.e2.O(true);
    }

    public final void c1(long j) {
        ol.u1(this.l2);
        pic picVar = this.R1.e;
        if (picVar != null) {
            picVar.a(Long.valueOf(j));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.T2) {
            dismiss();
        } else if (i == ds7.N) {
            ArrayList arrayList = this.X1;
            if (arrayList.isEmpty()) {
                ix2 r = ix2.r(this.a);
                arrayList.addAll(r.f0);
                this.Y1.putAll(r.h0);
                this.Z1.addAll(r.i0);
                this.e2.O(true);
            }
        } else if (i == ds7.S0) {
            ArrayList arrayList2 = this.a2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(gw6.d0(this.a).j1);
                this.e2.O(true);
            }
        } else if (i == ds7.E0) {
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
        ds7 f = ds7.f(this.a);
        f.b(this, ds7.T2);
        f.b(this, ds7.E0);
        f.b(this, ds7.N);
        f.b(this, ds7.S0);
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
        ds7 f = ds7.f(this.a);
        f.n(this, ds7.T2);
        f.n(this, ds7.E0);
        f.n(this, ds7.N);
        f.n(this, ds7.S0);
    }
}
