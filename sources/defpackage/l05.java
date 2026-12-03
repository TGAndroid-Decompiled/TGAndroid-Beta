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
public final class l05 extends mz0 implements as7 {
    public static l05 o2;
    public final boolean O1;
    public final mk0 P1;
    public final h05 Q1;
    public final j05 R1;
    public qo2 S1;
    public qo2 T1;
    public qo2 U1;
    public final LinkedHashMap V1;
    public final b61 W1;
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
    public final l25 m2;
    public final a05 n2;

    public l05(Context context, int i, boolean z, mk0 mk0Var, h05 h05Var, j05 j05Var, stb stbVar) {
        super(context, null, true, false, stbVar);
        mk0 mk0Var2;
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
        this.n2 = new a05(this, (byte) 0);
        this.a = i;
        this.O1 = z;
        if (h05Var != null) {
            mk0Var2 = null;
        } else {
            mk0Var2 = mk0Var;
        }
        this.P1 = mk0Var2;
        this.Q1 = h05Var;
        this.R1 = j05Var;
        this.q1 = 0.35f;
        int i2 = wtb.a7;
        p0(i2);
        I(i2);
        pl.D2(this.k1);
        this.r1 = false;
        dh0 dh0Var = new dh0(this.V0, new jw3(this, (byte) 28));
        mc9 mc9Var = this.j1;
        int i3 = this.s0;
        mc9Var.setPadding(i3, 0, i3, 0);
        this.j1.y1();
        zd3 zd3Var = new zd3();
        zd3Var.m = false;
        zd3Var.C = false;
        zd3Var.o(k63.h);
        zd3Var.n(350L);
        this.j1.setItemAnimator(zd3Var);
        this.j1.setOnScrollListener(new hq2(this, (byte) 14));
        this.j1.addOnLayoutChangeListener(new rl1(this, (byte) 4));
        this.j1.setOnItemClickListener(new vr(this, j05Var, h05Var, (byte) 1));
        bra braVar = new bra(context, stbVar);
        this.l2 = braVar;
        braVar.setBackButtonImage(2131231246);
        braVar.setTitle(E0());
        if (h05Var != null) {
            braVar.setSubtitle(null);
        }
        braVar.setActionBarMenuOnItemClick(new fp2(this, (byte) 19));
        ira a = braVar.C().a(2, 2131232506);
        a.setContentDescription(qf6.M0(2131745549, null));
        a.N();
        a.E0 = new p20(this, (byte) 11);
        braVar.setSearchFieldHint(qf6.M0(2131745549, null));
        dh0Var.j((FrameLayout) this.b, this.j1, braVar, stbVar);
        int i4 = this.s0;
        pl.x3(braVar, i4, 0, i4, 0);
        l25 b = dh0Var.b(braVar);
        this.m2 = b;
        braVar.setBackground(b);
        this.V0.i(this.b);
        if (h05Var != null) {
            int M = pl.M(72.0f);
            mc9 mc9Var2 = this.j1;
            int i5 = this.s0;
            mc9Var2.setPadding(i5, 0, i5, M);
            this.j1.setClipToPadding(false);
            l02 l02Var = new l02(context);
            l02Var.setupColorKey(i2);
            l02Var.setFadeZoneBottom(M);
            l02Var.setFadeHeightBottom(pl.M(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.s0;
            viewGroup.addView(l02Var, sye.f(72.0f, -1, 80, i6, 0, i6, 0));
            b61 i7 = zzb.i(24, stbVar, context, true);
            this.W1 = i7;
            i7.setShowZero(false);
            i7.i(h05Var.b, false, true);
            i7.setOnClickListener(new lj3(this, (byte) 25));
            this.b.addView(i7, sye.f(48.0f, -1, 80, pl.M(12.0f) + this.s0, 0, pl.M(12.0f) + this.s0, pl.M(12.0f)));
            i7.c(linkedHashMap.size(), false);
            i7.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(jx2.r(i).f0);
        hashMap.putAll(jx2.r(i).h0);
        arrayList2.addAll(jx2.r(i).i0);
        arrayList3.addAll(iw6.d0(i).j1);
        if (!z && h05Var == null && j05Var == null) {
            z2 = true;
            mo0.l(i, null, new b05(this, (byte) 1));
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

    public static l05 Z0(e eVar, boolean z, mk0 mk0Var, h05 h05Var) {
        if (eVar != null && eVar.getContext() != null) {
            l05 l05Var = o2;
            if (l05Var != null) {
                return l05Var;
            }
            l05 l05Var2 = new l05(eVar.getContext(), eVar.getCurrentAccount(), z, mk0Var, h05Var, null, eVar.getResourceProvider());
            if (!pl.Q1() && !pl.u1(eVar)) {
                l05Var2.U(eVar);
            }
            eVar.showDialog(l05Var2);
            o2 = l05Var2;
            return l05Var2;
        }
        return null;
    }

    public static l05 a1(boolean z, mk0 mk0Var) {
        return Z0(LaunchActivity.Q(), z, mk0Var, null);
    }

    public static void b1(mk0 mk0Var) {
        a1(true, mk0Var);
    }

    public static int d1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(cec.D(null));
            i = pl.M(12.0f);
        } else {
            i = 0;
        }
        if (str != null) {
            arrayList.add(cec.v(str));
            return pl.M(40.0f) + i;
        }
        return i;
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, false, new ax4(this, (byte) 2), this.H0);
        this.e2 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override
    public final void E() {
        super.E();
        o2 = null;
        pl.r(this.n2);
        if (this.h2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h2, true);
        }
        this.h2 = -1;
    }

    @Override
    public final CharSequence E0() {
        int i;
        h05 h05Var = this.Q1;
        if (h05Var != null) {
            return h05Var.a;
        }
        j05 j05Var = this.R1;
        if (j05Var != null) {
            return j05Var.a;
        }
        if (this.O1) {
            i = 2131749370;
        } else {
            i = 2131749364;
        }
        return qf6.M0(i, null);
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
        ah7 s1 = ah7.s1(this.a);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long n = vh3.n((TLRPC.Peer) obj);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i2 != 0 && hashSet.add(Long.valueOf(n))) {
                if (i2 < 0) {
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-n));
                    if (this.R1 != null && M0 != null && oe2.V(M0)) {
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
        h05 h05Var;
        jg3 jg3Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.User user = (TLRPC.User) obj;
            if (user != null && !user.bot && !mhc.C(user.id) && ((h05Var = this.Q1) == null || (!user.self && !mhc.z(user)))) {
                if (z) {
                    i2 += d1(str, arrayList);
                    z = false;
                }
                if (h05Var != null) {
                    boolean containsKey = this.V1.containsKey(Long.valueOf(user.id));
                    int i4 = g05.b;
                    cec L = cec.L(g05.class);
                    L.d = i;
                    L.y = user.id;
                    L.H = user;
                    L.e = containsKey;
                    arrayList.add(L);
                } else {
                    if (str2 == null && this.R1 == null) {
                        jg3Var = new jg3(this, user, (byte) 20);
                    } else {
                        jg3Var = null;
                    }
                    int i5 = k05.b;
                    cec L2 = cec.L(k05.class);
                    L2.d = i;
                    L2.y = user.id;
                    L2.H = user;
                    L2.n = str2;
                    L2.E = jg3Var;
                    arrayList.add(L2);
                }
                i2 += pl.M(56.0f);
            }
        }
        return i2;
    }

    public final qo2 V0(int i, int i2) {
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        qo2 qo2Var = new qo2(wtb.K(pl.M(40.0f), i2), mutate);
        int M = pl.M(24.0f);
        int M2 = pl.M(24.0f);
        qo2Var.e = M;
        qo2Var.f = M2;
        return qo2Var;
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
        a05 a05Var = this.n2;
        pl.r(a05Var);
        if (this.h2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h2, true);
        }
        this.h2 = -1;
        this.b2.clear();
        this.c2.clear();
        if (!TextUtils.isEmpty(this.g2)) {
            this.h2 = 0;
            pl.f3(a05Var, 350L);
        }
        this.e2.O(true);
    }

    public final void c1(long j) {
        pl.v1(this.l2);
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
                jx2 r = jx2.r(this.a);
                arrayList.addAll(r.f0);
                this.Y1.putAll(r.h0);
                this.Z1.addAll(r.i0);
                this.e2.O(true);
            }
        } else if (i == es7.S0) {
            ArrayList arrayList2 = this.a2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(iw6.d0(this.a).j1);
                this.e2.O(true);
            }
        } else if (i == es7.E0) {
            this.e2.O(true);
        }
    }

    @Override
    public final void dismiss() {
        pl.v1(this.l2);
        super.dismiss();
    }

    public final void e1() {
        float W0 = W0();
        if (W0 == Float.MAX_VALUE) {
            W0 = this.j1.getHeight();
        }
        float max = Math.max(0.0f, W0 - pl.m);
        this.l2.setTranslationY(max);
        this.m2.setAlpha((int) (Utilities.l(1.0f - (max / pl.M(24.0f))) * 255.0f));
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
        if (this.l2.R()) {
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
