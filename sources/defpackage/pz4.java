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
public final class pz4 extends zy0 implements kr7 {
    public static pz4 o2;
    public final boolean O1;
    public final yj0 P1;
    public final lz4 Q1;
    public final nz4 R1;
    public co2 S1;
    public co2 T1;
    public co2 U1;
    public final LinkedHashMap V1;
    public final o51 W1;
    public final ArrayList X1;
    public final HashMap Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public final ArrayList b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public qec e2;
    public final boolean f2;
    public String g2;
    public int h2;
    public boolean i2;
    public int j2;
    public int k2;
    public final lqa l2;
    public final p15 m2;
    public final ez4 n2;

    public pz4(Context context, int i, boolean z, yj0 yj0Var, lz4 lz4Var, nz4 nz4Var, atb atbVar) {
        super(context, null, true, false, atbVar);
        yj0 yj0Var2;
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
        this.n2 = new ez4(this, (byte) 0);
        this.a = i;
        this.O1 = z;
        if (lz4Var != null) {
            yj0Var2 = null;
        } else {
            yj0Var2 = yj0Var;
        }
        this.P1 = yj0Var2;
        this.Q1 = lz4Var;
        this.R1 = nz4Var;
        this.q1 = 0.35f;
        int i2 = etb.a7;
        p0(i2);
        I(i2);
        gl.C2(this.k1);
        this.r1 = false;
        pg0 pg0Var = new pg0(this.V0, new ov3(this, (byte) 28));
        ub9 ub9Var = this.j1;
        int i3 = this.s0;
        ub9Var.setPadding(i3, 0, i3, 0);
        this.j1.x1();
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        this.j1.setOnScrollListener(new tp2(this, (byte) 14));
        this.j1.addOnLayoutChangeListener(new dl1(this, (byte) 3));
        this.j1.setOnItemClickListener(new hr(this, nz4Var, lz4Var, (byte) 1));
        lqa lqaVar = new lqa(context, atbVar);
        this.l2 = lqaVar;
        lqaVar.setBackButtonImage(2131231246);
        lqaVar.setTitle(E0());
        if (lz4Var != null) {
            lqaVar.setSubtitle(null);
        }
        lqaVar.setActionBarMenuOnItemClick(new ro2(this, (byte) 19));
        sqa a = lqaVar.F().a(2, 2131232506);
        a.setContentDescription(ue6.M0(2131745551, null));
        a.N();
        a.E0 = new b20(this, (byte) 11);
        lqaVar.setSearchFieldHint(ue6.M0(2131745551, null));
        pg0Var.j((FrameLayout) this.b, this.j1, lqaVar, atbVar);
        int i4 = this.s0;
        gl.w3(lqaVar, i4, 0, i4, 0);
        p15 b = pg0Var.b(lqaVar);
        this.m2 = b;
        lqaVar.setBackground(b);
        this.V0.i(this.b);
        if (lz4Var != null) {
            int M = gl.M(72.0f);
            ub9 ub9Var2 = this.j1;
            int i5 = this.s0;
            ub9Var2.setPadding(i5, 0, i5, M);
            this.j1.setClipToPadding(false);
            xz1 xz1Var = new xz1(context);
            xz1Var.setupColorKey(i2);
            xz1Var.setFadeZoneBottom(M);
            xz1Var.setFadeHeightBottom(gl.M(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.s0;
            viewGroup.addView(xz1Var, vxe.f(72.0f, -1, 80, i6, 0, i6, 0));
            o51 i7 = psb.i(24, atbVar, context, true);
            this.W1 = i7;
            i7.setShowZero(false);
            i7.i(lz4Var.b, false, true);
            i7.setOnClickListener(new ri3(this, (byte) 25));
            this.b.addView(i7, vxe.f(48.0f, -1, 80, gl.M(12.0f) + this.s0, 0, gl.M(12.0f) + this.s0, gl.M(12.0f)));
            i7.c(linkedHashMap.size(), false);
            i7.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(pw2.r(i).f0);
        hashMap.putAll(pw2.r(i).h0);
        arrayList2.addAll(pw2.r(i).i0);
        arrayList3.addAll(nv6.d0(i).j1);
        if (!z && lz4Var == null && nz4Var == null) {
            z2 = true;
            zn0.l(i, null, new fz4(this, (byte) 1));
            z3 = false;
            j2b.v(i, false).U();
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

    public static pz4 Z0(e eVar, boolean z, yj0 yj0Var, lz4 lz4Var) {
        if (eVar != null && eVar.getContext() != null) {
            pz4 pz4Var = o2;
            if (pz4Var != null) {
                return pz4Var;
            }
            pz4 pz4Var2 = new pz4(eVar.getContext(), eVar.getCurrentAccount(), z, yj0Var, lz4Var, null, eVar.getResourceProvider());
            if (!gl.P1() && !gl.t1(eVar)) {
                pz4Var2.U(eVar);
            }
            eVar.showDialog(pz4Var2);
            o2 = pz4Var2;
            return pz4Var2;
        }
        return null;
    }

    public static pz4 a1(boolean z, yj0 yj0Var) {
        return Z0(LaunchActivity.Q(), z, yj0Var, null);
    }

    public static void b1(yj0 yj0Var) {
        a1(true, yj0Var);
    }

    public static int d1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(hdc.D(null));
            i = gl.M(12.0f);
        } else {
            i = 0;
        }
        if (str != null) {
            arrayList.add(hdc.v(str));
            return gl.M(40.0f) + i;
        }
        return i;
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(ub9Var, getContext(), this.a, 0, false, new ew4(this, (byte) 2), this.H0);
        this.e2 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        lz4 lz4Var = this.Q1;
        if (lz4Var != null) {
            return lz4Var.a;
        }
        nz4 nz4Var = this.R1;
        if (nz4Var != null) {
            return nz4Var.a;
        }
        if (this.O1) {
            i = 2131749370;
        } else {
            i = 2131749364;
        }
        return ue6.M0(i, null);
    }

    @Override
    public final void F() {
        super.F();
        o2 = null;
        gl.r(this.n2);
        if (this.h2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h2, true);
        }
        this.h2 = -1;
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
        fg7 s1 = fg7.s1(this.a);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long n = bh3.n((TLRPC.Peer) obj);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i2 != 0 && hashSet.add(Long.valueOf(n))) {
                if (i2 < 0) {
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-n));
                    if (this.R1 != null && M0 != null && ae2.V(M0)) {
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
        lz4 lz4Var;
        pf3 pf3Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.User user = (TLRPC.User) obj;
            if (user != null && !user.bot && !rgc.C(user.id) && ((lz4Var = this.Q1) == null || (!user.self && !rgc.z(user)))) {
                if (z) {
                    i2 += d1(str, arrayList);
                    z = false;
                }
                if (lz4Var != null) {
                    boolean containsKey = this.V1.containsKey(Long.valueOf(user.id));
                    int i4 = kz4.b;
                    hdc L = hdc.L(kz4.class);
                    L.d = i;
                    L.y = user.id;
                    L.H = user;
                    L.e = containsKey;
                    arrayList.add(L);
                } else {
                    if (str2 == null && this.R1 == null) {
                        pf3Var = new pf3(this, user, (byte) 20);
                    } else {
                        pf3Var = null;
                    }
                    int i5 = oz4.b;
                    hdc L2 = hdc.L(oz4.class);
                    L2.d = i;
                    L2.y = user.id;
                    L2.H = user;
                    L2.n = str2;
                    L2.E = pf3Var;
                    arrayList.add(L2);
                }
                i2 += gl.M(56.0f);
            }
        }
        return i2;
    }

    public final co2 V0(int i, int i2) {
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        co2 co2Var = new co2(etb.K(gl.M(40.0f), i2), mutate);
        int M = gl.M(24.0f);
        int M2 = gl.M(24.0f);
        co2Var.e = M;
        co2Var.f = M2;
        return co2Var;
    }

    @Override
    public final void W(Configuration configuration) {
        this.e2.O(false);
    }

    public final float W0() {
        float f = Float.MAX_VALUE;
        int i = 0;
        while (true) {
            ub9 ub9Var = this.j1;
            if (i < ub9Var.getChildCount()) {
                View childAt = ub9Var.getChildAt(i);
                int S = RecyclerView.S(childAt);
                if (S == 1) {
                    return ub9Var.getY() + childAt.getY();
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
        ez4 ez4Var = this.n2;
        gl.r(ez4Var);
        if (this.h2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h2, true);
        }
        this.h2 = -1;
        this.b2.clear();
        this.c2.clear();
        if (!TextUtils.isEmpty(this.g2)) {
            this.h2 = 0;
            gl.e3(ez4Var, 350L);
        }
        this.e2.O(true);
    }

    public final void c1(long j) {
        gl.u1(this.l2);
        vhc vhcVar = this.R1.e;
        if (vhcVar != null) {
            vhcVar.a(Long.valueOf(j));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.T2) {
            dismiss();
        } else if (i == or7.N) {
            ArrayList arrayList = this.X1;
            if (arrayList.isEmpty()) {
                pw2 r = pw2.r(this.a);
                arrayList.addAll(r.f0);
                this.Y1.putAll(r.h0);
                this.Z1.addAll(r.i0);
                this.e2.O(true);
            }
        } else if (i == or7.S0) {
            ArrayList arrayList2 = this.a2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(nv6.d0(this.a).j1);
                this.e2.O(true);
            }
        } else if (i == or7.E0) {
            this.e2.O(true);
        }
    }

    @Override
    public final void dismiss() {
        gl.u1(this.l2);
        super.dismiss();
    }

    public final void e1() {
        float W0 = W0();
        if (W0 == Float.MAX_VALUE) {
            W0 = this.j1.getHeight();
        }
        float max = Math.max(0.0f, W0 - gl.m);
        this.l2.setTranslationY(max);
        this.m2.setAlpha((int) (Utilities.l(1.0f - (max / gl.M(24.0f))) * 255.0f));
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
        or7 f = or7.f(this.a);
        f.b(this, or7.T2);
        f.b(this, or7.E0);
        f.b(this, or7.N);
        f.b(this, or7.S0);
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
        or7 f = or7.f(this.a);
        f.n(this, or7.T2);
        f.n(this, or7.E0);
        f.n(this, or7.N);
        f.n(this, or7.S0);
    }
}
