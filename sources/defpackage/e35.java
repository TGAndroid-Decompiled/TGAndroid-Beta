package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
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
public final class e35 extends sz0 implements tw7 {
    public static e35 o2;
    public final boolean O1;
    public final wk0 P1;
    public final a35 Q1;
    public final c35 R1;
    public jp2 S1;
    public jp2 T1;
    public jp2 U1;
    public final LinkedHashMap V1;
    public final l61 W1;
    public final ArrayList X1;
    public final HashMap Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public final ArrayList b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public jmc e2;
    public final boolean f2;
    public String g2;
    public int h2;
    public boolean i2;
    public int j2;
    public int k2;
    public final dxa l2;
    public final d55 m2;
    public final u25 n2;

    public e35(Context context, int i, boolean z, wk0 wk0Var, a35 a35Var, c35 c35Var, k0c k0cVar) {
        super(context, (e) null, true, false, k0cVar);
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
        this.n2 = new u25(this, (byte) 0);
        this.a = i;
        this.O1 = z;
        if (a35Var != null) {
            wk0Var2 = null;
        } else {
            wk0Var2 = wk0Var;
        }
        this.P1 = wk0Var2;
        this.Q1 = a35Var;
        this.R1 = c35Var;
        this.q1 = 0.35f;
        int i2 = p0c.U6;
        q0(i2);
        H(i2);
        bm.F2(this.k1);
        this.r1 = false;
        oh0 oh0Var = new oh0(this.V0, new dx3(this, (byte) 29));
        bi9 bi9Var = this.j1;
        int i3 = this.s0;
        bi9Var.setPadding(i3, 0, i3, 0);
        this.j1.z1();
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73.h);
        qe3Var.n(350L);
        this.j1.setItemAnimator(qe3Var);
        this.j1.setOnScrollListener(new zq2(this, (byte) 15));
        this.j1.addOnLayoutChangeListener(new yl1(this, (byte) 4));
        this.j1.setOnItemClickListener(new is(this, c35Var, a35Var, (byte) 1));
        dxa dxaVar = new dxa(context, k0cVar);
        this.l2 = dxaVar;
        dxaVar.setBackButtonImage(2131231248);
        dxaVar.setTitle(F0());
        if (a35Var != null) {
            dxaVar.setSubtitle(null);
        }
        dxaVar.setActionBarMenuOnItemClick(new ui2(this, (byte) 20));
        kxa a = dxaVar.D().a(2, 2131232516);
        a.setContentDescription(wi6.M0(2131745426, null));
        a.N();
        a.E0 = new y20(this, (byte) 11);
        dxaVar.setSearchFieldHint(wi6.M0(2131745426, null));
        oh0Var.j((FrameLayout) this.b, this.j1, dxaVar, k0cVar);
        int i4 = this.s0;
        bm.z3(dxaVar, i4, 0, i4, 0);
        d55 b = oh0Var.b(dxaVar);
        this.m2 = b;
        dxaVar.setBackground(b);
        this.V0.i(this.b);
        if (a35Var != null) {
            int M = bm.M(72.0f);
            bi9 bi9Var2 = this.j1;
            int i5 = this.s0;
            bi9Var2.setPadding(i5, 0, i5, M);
            this.j1.setClipToPadding(false);
            j02 j02Var = new j02(context);
            j02Var.setupColorKey(i2);
            j02Var.setFadeZoneBottom(M);
            j02Var.setFadeHeightBottom(bm.M(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.s0;
            viewGroup.addView(j02Var, n6f.f(72.0f, -1, 80, i6, 0, i6, 0));
            l61 i7 = m0c.i(24, k0cVar, context, true);
            this.W1 = i7;
            i7.setShowZero(false);
            i7.i(a35Var.b, false, true);
            i7.setOnClickListener(new th3(this, (byte) 28));
            this.b.addView(i7, n6f.f(48.0f, -1, 80, bm.M(12.0f) + this.s0, 0, bm.M(12.0f) + this.s0, bm.M(12.0f)));
            i7.c(linkedHashMap.size(), false);
            i7.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(yx2.r(i).f0);
        hashMap.putAll(yx2.r(i).h0);
        arrayList2.addAll(yx2.r(i).i0);
        arrayList3.addAll(uz6.e0(i).j1);
        if (!z && a35Var == null && c35Var == null) {
            z2 = true;
            vo0.l(i, null, new v25(this, (byte) 1));
            z3 = false;
            a9b.v(i, false).U();
        } else {
            z2 = true;
            z3 = false;
        }
        this.f2 = z2;
        this.e2.O(z3);
    }

    public static SpannableStringBuilder X0(int i, String str) {
        boolean z;
        int length = str.length();
        int i2 = length - 8;
        int i3 = length - 4;
        String[] strArr = {str.substring(0, 4), str.substring(4, 8), str.substring(8, 10).concat(str.substring(length - 10, i2)), str.substring(i2, i3), str.substring(i3, length)};
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i4 = 0; i4 < 5; i4++) {
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) strArr[i4]);
            if (i4 == 2) {
                z = true;
            } else {
                z = false;
            }
            spannableStringBuilder.setSpan(new x25(i, z), length2, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static boolean Z0(Intent intent) {
        String lowerCase;
        String path;
        Uri data = intent.getData();
        if (data != null && data.getScheme() != null) {
            String scheme = data.getScheme();
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    if (uri.startsWith("tg:premium_multigift") || uri.startsWith("tg://premium_multigift")) {
                        c1(false, null);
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
                    c1(false, null);
                    return true;
                }
            }
        }
        return false;
    }

    public static e35 b1(e eVar, boolean z, wk0 wk0Var, a35 a35Var) {
        if (eVar != null && eVar.getContext() != null) {
            e35 e35Var = o2;
            if (e35Var != null) {
                return e35Var;
            }
            e35 e35Var2 = new e35(eVar.getContext(), eVar.getCurrentAccount(), z, wk0Var, a35Var, null, eVar.getResourceProvider());
            if (!bm.S1() && !bm.w1(eVar)) {
                e35Var2.U(eVar);
            }
            eVar.showDialog(e35Var2);
            o2 = e35Var2;
            return e35Var2;
        }
        return null;
    }

    public static e35 c1(boolean z, wk0 wk0Var) {
        return b1(LaunchActivity.R(), z, wk0Var, null);
    }

    public static void d1(wk0 wk0Var) {
        c1(true, wk0Var);
    }

    public static int f1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(ykc.E(null));
            i = bm.M(12.0f);
        } else {
            i = 0;
        }
        if (str != null) {
            arrayList.add(ykc.v(str));
            return bm.M(40.0f) + i;
        }
        return i;
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, false, new ny4(this, (byte) 2), this.H0);
        this.e2 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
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
    public final CharSequence F0() {
        int i;
        a35 a35Var = this.Q1;
        if (a35Var != null) {
            return a35Var.a;
        }
        c35 c35Var = this.R1;
        if (c35Var != null) {
            return c35Var.a;
        }
        if (this.O1) {
            i = 2131749308;
        } else {
            i = 2131749302;
        }
        return wi6.M0(i, null);
    }

    @Override
    public final void J0(int i, int i2) {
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
    public final void N0(Canvas canvas, View view) {
        g1();
        super.N0(canvas, view);
    }

    public final void U0(ArrayList arrayList, HashSet hashSet) {
        pk7 u1 = pk7.u1(this.a);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long n = qi3.n((TLRPC.Peer) obj);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i2 != 0 && hashSet.add(Long.valueOf(n))) {
                if (i2 < 0) {
                    TLRPC.Chat M0 = u1.M0(Long.valueOf(-n));
                    if (this.R1 != null && M0 != null && bf2.V(M0)) {
                        this.c2.add(M0);
                    }
                } else {
                    TLRPC.User Z1 = u1.Z1(Long.valueOf(n));
                    if (Z1 != null) {
                        this.b2.add(Z1);
                    }
                }
            }
        }
    }

    public final int V0(ArrayList arrayList, int i, String str, ArrayList arrayList2, String str2) {
        a35 a35Var;
        bh3 bh3Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.User user = (TLRPC.User) obj;
            if (user != null && !user.bot && !moc.C(user.id) && ((a35Var = this.Q1) == null || (!user.self && !moc.z(user)))) {
                if (z) {
                    i2 += f1(str, arrayList);
                    z = false;
                }
                if (a35Var != null) {
                    boolean containsKey = this.V1.containsKey(Long.valueOf(user.id));
                    int i4 = z25.b;
                    ykc M = ykc.M(z25.class);
                    M.d = i;
                    M.y = user.id;
                    M.H = user;
                    M.e = containsKey;
                    arrayList.add(M);
                } else {
                    if (str2 == null && this.R1 == null) {
                        bh3Var = new bh3(this, user, (byte) 23);
                    } else {
                        bh3Var = null;
                    }
                    int i5 = d35.b;
                    ykc M2 = ykc.M(d35.class);
                    M2.d = i;
                    M2.y = user.id;
                    M2.H = user;
                    M2.n = str2;
                    M2.E = bh3Var;
                    arrayList.add(M2);
                }
                i2 += bm.M(56.0f);
            }
        }
        return i2;
    }

    @Override
    public final void W(Configuration configuration) {
        this.e2.O(false);
    }

    public final jp2 W0(int i, int i2) {
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        jp2 jp2Var = new jp2(p0c.I(bm.M(40.0f), i2), mutate);
        int M = bm.M(24.0f);
        int M2 = bm.M(24.0f);
        jp2Var.e = M;
        jp2Var.f = M2;
        return jp2Var;
    }

    public final float Y0() {
        float f = Float.MAX_VALUE;
        int i = 0;
        while (true) {
            bi9 bi9Var = this.j1;
            if (i < bi9Var.getChildCount()) {
                View childAt = bi9Var.getChildAt(i);
                int U = RecyclerView.U(childAt);
                if (U == 1) {
                    return bi9Var.getY() + childAt.getY();
                }
                if (U > 1) {
                    f = -3.4028235E38f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public final void a1(String str) {
        if (TextUtils.equals(this.g2, str)) {
            return;
        }
        this.g2 = str;
        u25 u25Var = this.n2;
        bm.r(u25Var);
        if (this.h2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h2, true);
        }
        this.h2 = -1;
        this.b2.clear();
        this.c2.clear();
        if (!TextUtils.isEmpty(this.g2)) {
            this.h2 = 0;
            bm.h3(u25Var, 350L);
        }
        this.e2.O(true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.V2) {
            dismiss();
        } else if (i == xw7.N) {
            ArrayList arrayList = this.X1;
            if (arrayList.isEmpty()) {
                yx2 r = yx2.r(this.a);
                arrayList.addAll(r.f0);
                this.Y1.putAll(r.h0);
                this.Z1.addAll(r.i0);
                this.e2.O(true);
            }
        } else if (i == xw7.U0) {
            ArrayList arrayList2 = this.a2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(uz6.e0(this.a).j1);
                this.e2.O(true);
            }
        } else if (i == xw7.G0) {
            this.e2.O(true);
        }
    }

    @Override
    public final void dismiss() {
        bm.x1(this.l2);
        super.dismiss();
    }

    public final void e1(long j) {
        bm.x1(this.l2);
        cqc cqcVar = this.R1.e;
        if (cqcVar != null) {
            cqcVar.a(Long.valueOf(j));
        }
    }

    public final void g1() {
        float Y0 = Y0();
        if (Y0 == Float.MAX_VALUE) {
            Y0 = this.j1.getHeight();
        }
        float max = Math.max(0.0f, Y0 - bm.m);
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
        xw7 f = xw7.f(this.a);
        f.b(this, xw7.V2);
        f.b(this, xw7.G0);
        f.b(this, xw7.N);
        f.b(this, xw7.U0);
    }

    @Override
    public final void onBackPressed() {
        if (this.l2.Q()) {
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7 f = xw7.f(this.a);
        f.n(this, xw7.V2);
        f.n(this, xw7.G0);
        f.n(this, xw7.N);
        f.n(this, xw7.U0);
    }
}
