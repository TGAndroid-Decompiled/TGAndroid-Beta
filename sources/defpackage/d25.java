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
public final class d25 extends wz0 implements zu7 {
    public static d25 o2;
    public final boolean O1;
    public final wk0 P1;
    public final z15 Q1;
    public final b25 R1;
    public zo2 S1;
    public zo2 T1;
    public zo2 U1;
    public final LinkedHashMap V1;
    public final l61 W1;
    public final ArrayList X1;
    public final HashMap Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public final ArrayList b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public bic e2;
    public final boolean f2;
    public String g2;
    public int h2;
    public boolean i2;
    public int j2;
    public int k2;
    public final xta l2;
    public final e45 m2;
    public final s15 n2;

    public d25(Context context, int i, boolean z, wk0 wk0Var, z15 z15Var, b25 b25Var, iwb iwbVar) {
        super(context, null, true, false, iwbVar);
        wk0 wk0Var2;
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
        this.n2 = new s15(this, (byte) 0);
        this.a = i;
        this.O1 = z;
        if (z15Var != null) {
            wk0Var2 = null;
        } else {
            wk0Var2 = wk0Var;
        }
        this.P1 = wk0Var2;
        this.Q1 = z15Var;
        this.R1 = b25Var;
        this.q1 = 0.35f;
        int i2 = nwb.a7;
        p0(i2);
        I(i2);
        bm.E2(this.k1);
        this.r1 = false;
        nh0 nh0Var = new nh0(this.V0, new nw3(this, (byte) 29));
        hf9 hf9Var = this.j1;
        int i3 = this.s0;
        hf9Var.setPadding(i3, 0, i3, 0);
        this.j1.y1();
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63.h);
        je3Var.n(350L);
        this.j1.setItemAnimator(je3Var);
        this.j1.setOnScrollListener(new qq2(this, (byte) 15));
        this.j1.addOnLayoutChangeListener(new bm1(this, (byte) 4));
        this.j1.setOnItemClickListener(new hs(this, b25Var, z15Var, (byte) 1));
        xta xtaVar = new xta(context, iwbVar);
        this.l2 = xtaVar;
        xtaVar.setBackButtonImage(2131231246);
        xtaVar.setTitle(E0());
        if (z15Var != null) {
            xtaVar.setSubtitle(null);
        }
        xtaVar.setActionBarMenuOnItemClick(new op2(this, (byte) 19));
        eua a = xtaVar.E().a(2, 2131232512);
        a.setContentDescription(kh6.M0(2131745500, null));
        a.N();
        a.E0 = new z20(this, (byte) 11);
        xtaVar.setSearchFieldHint(kh6.M0(2131745500, null));
        nh0Var.j((FrameLayout) this.b, this.j1, xtaVar, iwbVar);
        int i4 = this.s0;
        bm.y3(xtaVar, i4, 0, i4, 0);
        e45 b = nh0Var.b(xtaVar);
        this.m2 = b;
        xtaVar.setBackground(b);
        this.V0.i(this.b);
        if (z15Var != null) {
            int M = bm.M(72.0f);
            hf9 hf9Var2 = this.j1;
            int i5 = this.s0;
            hf9Var2.setPadding(i5, 0, i5, M);
            this.j1.setClipToPadding(false);
            t02 t02Var = new t02(context);
            t02Var.setupColorKey(i2);
            t02Var.setFadeZoneBottom(M);
            t02Var.setFadeHeightBottom(bm.M(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.s0;
            viewGroup.addView(t02Var, k1f.f(72.0f, -1, 80, i6, 0, i6, 0));
            l61 i7 = kwb.i(24, iwbVar, context, true);
            this.W1 = i7;
            i7.setShowZero(false);
            i7.i(z15Var.b, false, true);
            i7.setOnClickListener(new kh3(this, (byte) 27));
            this.b.addView(i7, k1f.f(48.0f, -1, 80, bm.M(12.0f) + this.s0, 0, bm.M(12.0f) + this.s0, bm.M(12.0f)));
            i7.c(linkedHashMap.size(), false);
            i7.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(sx2.r(i).f0);
        hashMap.putAll(sx2.r(i).h0);
        arrayList2.addAll(sx2.r(i).i0);
        arrayList3.addAll(dy6.d0(i).j1);
        if (!z && z15Var == null && b25Var == null) {
            z2 = true;
            wo0.l(i, null, new t15(this, (byte) 1));
            z3 = false;
            s5b.v(i, false).U();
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

    public static d25 Z0(e eVar, boolean z, wk0 wk0Var, z15 z15Var) {
        if (eVar != null && eVar.getContext() != null) {
            d25 d25Var = o2;
            if (d25Var != null) {
                return d25Var;
            }
            d25 d25Var2 = new d25(eVar.getContext(), eVar.getCurrentAccount(), z, wk0Var, z15Var, null, eVar.getResourceProvider());
            if (!bm.R1() && !bm.v1(eVar)) {
                d25Var2.U(eVar);
            }
            eVar.showDialog(d25Var2);
            o2 = d25Var2;
            return d25Var2;
        }
        return null;
    }

    public static d25 a1(boolean z, wk0 wk0Var) {
        return Z0(LaunchActivity.Q(), z, wk0Var, null);
    }

    public static void b1(wk0 wk0Var) {
        a1(true, wk0Var);
    }

    public static int d1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(sgc.D(null));
            i = bm.M(12.0f);
        } else {
            i = 0;
        }
        if (str != null) {
            arrayList.add(sgc.v(str));
            return bm.M(40.0f) + i;
        }
        return i;
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.a, 0, false, new sx4(this, (byte) 2), this.H0);
        this.e2 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        z15 z15Var = this.Q1;
        if (z15Var != null) {
            return z15Var.a;
        }
        b25 b25Var = this.R1;
        if (b25Var != null) {
            return b25Var.a;
        }
        if (this.O1) {
            i = 2131749362;
        } else {
            i = 2131749356;
        }
        return kh6.M0(i, null);
    }

    @Override
    public final void F() {
        super.F();
        o2 = null;
        bm.r(this.n2);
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
        xi7 s1 = xi7.s1(this.a);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long n = gi3.n((TLRPC.Peer) obj);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i2 != 0 && hashSet.add(Long.valueOf(n))) {
                if (i2 < 0) {
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-n));
                    if (this.R1 != null && M0 != null && we2.V(M0)) {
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
        z15 z15Var;
        tg3 tg3Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.User user = (TLRPC.User) obj;
            if (user != null && !user.bot && !bkc.C(user.id) && ((z15Var = this.Q1) == null || (!user.self && !bkc.z(user)))) {
                if (z) {
                    i2 += d1(str, arrayList);
                    z = false;
                }
                if (z15Var != null) {
                    boolean containsKey = this.V1.containsKey(Long.valueOf(user.id));
                    int i4 = y15.b;
                    sgc L = sgc.L(y15.class);
                    L.d = i;
                    L.y = user.id;
                    L.H = user;
                    L.e = containsKey;
                    arrayList.add(L);
                } else {
                    if (str2 == null && this.R1 == null) {
                        tg3Var = new tg3(this, user, (byte) 23);
                    } else {
                        tg3Var = null;
                    }
                    int i5 = c25.b;
                    sgc L2 = sgc.L(c25.class);
                    L2.d = i;
                    L2.y = user.id;
                    L2.H = user;
                    L2.n = str2;
                    L2.E = tg3Var;
                    arrayList.add(L2);
                }
                i2 += bm.M(56.0f);
            }
        }
        return i2;
    }

    public final zo2 V0(int i, int i2) {
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        zo2 zo2Var = new zo2(nwb.K(bm.M(40.0f), i2), mutate);
        int M = bm.M(24.0f);
        int M2 = bm.M(24.0f);
        zo2Var.e = M;
        zo2Var.f = M2;
        return zo2Var;
    }

    @Override
    public final void W(Configuration configuration) {
        this.e2.O(false);
    }

    public final float W0() {
        float f = Float.MAX_VALUE;
        int i = 0;
        while (true) {
            hf9 hf9Var = this.j1;
            if (i < hf9Var.getChildCount()) {
                View childAt = hf9Var.getChildAt(i);
                int S = RecyclerView.S(childAt);
                if (S == 1) {
                    return hf9Var.getY() + childAt.getY();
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
        s15 s15Var = this.n2;
        bm.r(s15Var);
        if (this.h2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h2, true);
        }
        this.h2 = -1;
        this.b2.clear();
        this.c2.clear();
        if (!TextUtils.isEmpty(this.g2)) {
            this.h2 = 0;
            bm.g3(s15Var, 350L);
        }
        this.e2.O(true);
    }

    public final void c1(long j) {
        bm.w1(this.l2);
        glc glcVar = this.R1.e;
        if (glcVar != null) {
            glcVar.a(Long.valueOf(j));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.V2) {
            dismiss();
        } else if (i == dv7.N) {
            ArrayList arrayList = this.X1;
            if (arrayList.isEmpty()) {
                sx2 r = sx2.r(this.a);
                arrayList.addAll(r.f0);
                this.Y1.putAll(r.h0);
                this.Z1.addAll(r.i0);
                this.e2.O(true);
            }
        } else if (i == dv7.U0) {
            ArrayList arrayList2 = this.a2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(dy6.d0(this.a).j1);
                this.e2.O(true);
            }
        } else if (i == dv7.G0) {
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
        dv7 f = dv7.f(this.a);
        f.b(this, dv7.V2);
        f.b(this, dv7.G0);
        f.b(this, dv7.N);
        f.b(this, dv7.U0);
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
        dv7 f = dv7.f(this.a);
        f.n(this, dv7.V2);
        f.n(this, dv7.G0);
        f.n(this, dv7.N);
        f.n(this, dv7.U0);
    }
}
