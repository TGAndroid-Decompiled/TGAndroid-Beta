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
public final class r25 extends wz0 implements kv7 {
    public static r25 o2;
    public final boolean O1;
    public final xk0 P1;
    public final n25 Q1;
    public final p25 R1;
    public lp2 S1;
    public lp2 T1;
    public lp2 U1;
    public final LinkedHashMap V1;
    public final o61 W1;
    public final ArrayList X1;
    public final HashMap Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public final ArrayList b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public kjc e2;
    public final boolean f2;
    public String g2;
    public int h2;
    public boolean i2;
    public int j2;
    public int k2;
    public final yua l2;
    public final p45 m2;
    public final g25 n2;

    public r25(Context context, int i, boolean z, xk0 xk0Var, n25 n25Var, p25 p25Var, rxb rxbVar) {
        super(context, null, true, false, rxbVar);
        xk0 xk0Var2;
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
        this.n2 = new g25(this, (byte) 0);
        this.a = i;
        this.O1 = z;
        if (n25Var != null) {
            xk0Var2 = null;
        } else {
            xk0Var2 = xk0Var;
        }
        this.P1 = xk0Var2;
        this.Q1 = n25Var;
        this.R1 = p25Var;
        this.q1 = 0.35f;
        int i2 = vxb.U6;
        p0(i2);
        I(i2);
        bm.E2(this.k1);
        this.r1 = false;
        oh0 oh0Var = new oh0(this.V0, new ex3(this, (byte) 28));
        ag9 ag9Var = this.j1;
        int i3 = this.s0;
        ag9Var.setPadding(i3, 0, i3, 0);
        this.j1.y1();
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        this.j1.setOnScrollListener(new br2(this, (byte) 15));
        this.j1.addOnLayoutChangeListener(new bm1(this, (byte) 4));
        this.j1.setOnItemClickListener(new is(this, p25Var, n25Var, (byte) 1));
        yua yuaVar = new yua(context, rxbVar);
        this.l2 = yuaVar;
        yuaVar.setBackButtonImage(2131231246);
        yuaVar.setTitle(E0());
        if (n25Var != null) {
            yuaVar.setSubtitle(null);
        }
        yuaVar.setActionBarMenuOnItemClick(new ui2(this, (byte) 20));
        fva a = yuaVar.D().a(2, 2131232512);
        a.setContentDescription(fi6.M0(2131745476, null));
        a.N();
        a.E0 = new y20(this, (byte) 11);
        yuaVar.setSearchFieldHint(fi6.M0(2131745476, null));
        oh0Var.j((FrameLayout) this.b, this.j1, yuaVar, rxbVar);
        int i4 = this.s0;
        bm.y3(yuaVar, i4, 0, i4, 0);
        p45 b = oh0Var.b(yuaVar);
        this.m2 = b;
        yuaVar.setBackground(b);
        this.V0.i(this.b);
        if (n25Var != null) {
            int M = bm.M(72.0f);
            ag9 ag9Var2 = this.j1;
            int i5 = this.s0;
            ag9Var2.setPadding(i5, 0, i5, M);
            this.j1.setClipToPadding(false);
            q02 q02Var = new q02(context);
            q02Var.setupColorKey(i2);
            q02Var.setFadeZoneBottom(M);
            q02Var.setFadeHeightBottom(bm.M(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.s0;
            viewGroup.addView(q02Var, x2f.f(72.0f, -1, 80, i6, 0, i6, 0));
            o61 i7 = c4c.i(24, rxbVar, context, true);
            this.W1 = i7;
            i7.setShowZero(false);
            i7.i(n25Var.b, false, true);
            i7.setOnClickListener(new vh3(this, (byte) 27));
            this.b.addView(i7, x2f.f(48.0f, -1, 80, bm.M(12.0f) + this.s0, 0, bm.M(12.0f) + this.s0, bm.M(12.0f)));
            i7.c(linkedHashMap.size(), false);
            i7.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(by2.r(i).f0);
        hashMap.putAll(by2.r(i).h0);
        arrayList2.addAll(by2.r(i).i0);
        arrayList3.addAll(my6.d0(i).j1);
        if (!z && n25Var == null && p25Var == null) {
            z2 = true;
            xo0.l(i, null, new h25(this, (byte) 1));
            z3 = false;
            a7b.v(i, false).U();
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

    public static r25 Z0(e eVar, boolean z, xk0 xk0Var, n25 n25Var) {
        if (eVar != null && eVar.getContext() != null) {
            r25 r25Var = o2;
            if (r25Var != null) {
                return r25Var;
            }
            r25 r25Var2 = new r25(eVar.getContext(), eVar.getCurrentAccount(), z, xk0Var, n25Var, null, eVar.getResourceProvider());
            if (!bm.R1() && !bm.v1(eVar)) {
                r25Var2.U(eVar);
            }
            eVar.showDialog(r25Var2);
            o2 = r25Var2;
            return r25Var2;
        }
        return null;
    }

    public static r25 a1(boolean z, xk0 xk0Var) {
        return Z0(LaunchActivity.Q(), z, xk0Var, null);
    }

    public static void b1(xk0 xk0Var) {
        a1(true, xk0Var);
    }

    public static int d1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(zhc.E(null));
            i = bm.M(12.0f);
        } else {
            i = 0;
        }
        if (str != null) {
            arrayList.add(zhc.v(str));
            return bm.M(40.0f) + i;
        }
        return i;
    }

    @Override
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(ag9Var, getContext(), this.a, 0, false, new ey4(this, (byte) 2), this.H0);
        this.e2 = kjcVar;
        kjcVar.r = false;
        return kjcVar;
    }

    @Override
    public final void E() {
        super.E();
        o2 = null;
        bm.r(this.n2);
        if (this.h2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h2, true);
        }
        this.h2 = -1;
    }

    @Override
    public final CharSequence E0() {
        int i;
        n25 n25Var = this.Q1;
        if (n25Var != null) {
            return n25Var.a;
        }
        p25 p25Var = this.R1;
        if (p25Var != null) {
            return p25Var.a;
        }
        if (this.O1) {
            i = 2131749345;
        } else {
            i = 2131749339;
        }
        return fi6.M0(i, null);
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
        ij7 s1 = ij7.s1(this.a);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long n = ri3.n((TLRPC.Peer) obj);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i2 != 0 && hashSet.add(Long.valueOf(n))) {
                if (i2 < 0) {
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-n));
                    if (this.R1 != null && M0 != null && bf2.V(M0)) {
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
        n25 n25Var;
        eh3 eh3Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.User user = (TLRPC.User) obj;
            if (user != null && !user.bot && !klc.C(user.id) && ((n25Var = this.Q1) == null || (!user.self && !klc.z(user)))) {
                if (z) {
                    i2 += d1(str, arrayList);
                    z = false;
                }
                if (n25Var != null) {
                    boolean containsKey = this.V1.containsKey(Long.valueOf(user.id));
                    int i4 = m25.b;
                    zhc M = zhc.M(m25.class);
                    M.d = i;
                    M.y = user.id;
                    M.H = user;
                    M.e = containsKey;
                    arrayList.add(M);
                } else {
                    if (str2 == null && this.R1 == null) {
                        eh3Var = new eh3(this, user, (byte) 23);
                    } else {
                        eh3Var = null;
                    }
                    int i5 = q25.b;
                    zhc M2 = zhc.M(q25.class);
                    M2.d = i;
                    M2.y = user.id;
                    M2.H = user;
                    M2.n = str2;
                    M2.E = eh3Var;
                    arrayList.add(M2);
                }
                i2 += bm.M(56.0f);
            }
        }
        return i2;
    }

    public final lp2 V0(int i, int i2) {
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        lp2 lp2Var = new lp2(vxb.H(bm.M(40.0f), i2), mutate);
        int M = bm.M(24.0f);
        int M2 = bm.M(24.0f);
        lp2Var.e = M;
        lp2Var.f = M2;
        return lp2Var;
    }

    @Override
    public final void W(Configuration configuration) {
        this.e2.O(false);
    }

    public final float W0() {
        float f = Float.MAX_VALUE;
        int i = 0;
        while (true) {
            ag9 ag9Var = this.j1;
            if (i < ag9Var.getChildCount()) {
                View childAt = ag9Var.getChildAt(i);
                int T = RecyclerView.T(childAt);
                if (T == 1) {
                    return ag9Var.getY() + childAt.getY();
                }
                if (T > 1) {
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
        g25 g25Var = this.n2;
        bm.r(g25Var);
        if (this.h2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h2, true);
        }
        this.h2 = -1;
        this.b2.clear();
        this.c2.clear();
        if (!TextUtils.isEmpty(this.g2)) {
            this.h2 = 0;
            bm.g3(g25Var, 350L);
        }
        this.e2.O(true);
    }

    public final void c1(long j) {
        bm.w1(this.l2);
        qmc qmcVar = this.R1.e;
        if (qmcVar != null) {
            qmcVar.a(Long.valueOf(j));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.V2) {
            dismiss();
        } else if (i == ov7.N) {
            ArrayList arrayList = this.X1;
            if (arrayList.isEmpty()) {
                by2 r = by2.r(this.a);
                arrayList.addAll(r.f0);
                this.Y1.putAll(r.h0);
                this.Z1.addAll(r.i0);
                this.e2.O(true);
            }
        } else if (i == ov7.U0) {
            ArrayList arrayList2 = this.a2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(my6.d0(this.a).j1);
                this.e2.O(true);
            }
        } else if (i == ov7.G0) {
            this.e2.O(true);
        }
    }

    @Override
    public final void dismiss() {
        bm.w1(this.l2);
        super.dismiss();
    }

    public final void e1() {
        float W0 = W0();
        if (W0 == Float.MAX_VALUE) {
            W0 = this.j1.getHeight();
        }
        float max = Math.max(0.0f, W0 - bm.m);
        this.l2.setTranslationY(max);
        this.m2.setAlpha((int) (Utilities.l(1.0f - (max / bm.M(24.0f))) * 255.0f));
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
        ov7 f = ov7.f(this.a);
        f.b(this, ov7.V2);
        f.b(this, ov7.G0);
        f.b(this, ov7.N);
        f.b(this, ov7.U0);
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
        ov7 f = ov7.f(this.a);
        f.n(this, ov7.V2);
        f.n(this, ov7.G0);
        f.n(this, ov7.N);
        f.n(this, ov7.U0);
    }
}
