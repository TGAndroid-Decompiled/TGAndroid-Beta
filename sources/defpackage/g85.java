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
public final class g85 extends k11 implements f38 {
    public static g85 r2;
    public final boolean R1;
    public final im0 S1;
    public final c85 T1;
    public final e85 U1;
    public sr2 V1;
    public sr2 W1;
    public sr2 X1;
    public final LinkedHashMap Y1;
    public final f81 Z1;
    public final ArrayList a2;
    public final HashMap b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final ArrayList f2;
    public final ArrayList g2;
    public suc h2;
    public final boolean i2;
    public String j2;
    public int k2;
    public boolean l2;
    public int m2;
    public int n2;
    public final v4b o2;
    public final qa5 p2;
    public final w75 q2;

    public g85(Context context, int i, boolean z, im0 im0Var, c85 c85Var, e85 e85Var, h8c h8cVar) {
        super(context, (e) null, true, false, h8cVar);
        im0 im0Var2;
        boolean z2;
        boolean z3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.Y1 = linkedHashMap;
        ArrayList arrayList = new ArrayList();
        this.a2 = arrayList;
        HashMap hashMap = new HashMap();
        this.b2 = hashMap;
        ArrayList arrayList2 = new ArrayList();
        this.c2 = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.d2 = arrayList3;
        this.e2 = new ArrayList();
        this.f2 = new ArrayList();
        this.g2 = new ArrayList();
        this.k2 = -1;
        this.q2 = new w75(this, (byte) 0);
        this.a = i;
        this.R1 = z;
        if (c85Var != null) {
            im0Var2 = null;
        } else {
            im0Var2 = im0Var;
        }
        this.S1 = im0Var2;
        this.T1 = c85Var;
        this.U1 = e85Var;
        this.t1 = 0.35f;
        int i2 = l8c.U6;
        p0(i2);
        H(i2);
        cn.F2(this.n1);
        this.u1 = false;
        zi0 zi0Var = new zi0(this.Y0, new g75(this, (byte) 1));
        uo9 uo9Var = this.m1;
        int i3 = this.v0;
        uo9Var.setPadding(i3, 0, i3, 0);
        this.m1.z1();
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93.h);
        th3Var.n(350L);
        this.m1.setItemAnimator(th3Var);
        this.m1.setOnScrollListener(new bt2(this, (byte) 16));
        this.m1.addOnLayoutChangeListener(new vn1(this, (byte) 4));
        this.m1.setOnItemClickListener(new kt(this, e85Var, c85Var, (byte) 1));
        v4b v4bVar = new v4b(context, h8cVar);
        this.o2 = v4bVar;
        v4bVar.setBackButtonImage(2131231249);
        v4bVar.setTitle(F0());
        if (c85Var != null) {
            v4bVar.setSubtitle(null);
        }
        v4bVar.setActionBarMenuOnItemClick(new bl2(this, (byte) 20));
        c5b a = v4bVar.E().a(2, 2131232517);
        a.setContentDescription(xo6.M0(2131745395, null));
        a.N();
        a.H0 = new j40(this, (byte) 11);
        v4bVar.setSearchFieldHint(xo6.M0(2131745395, null));
        zi0Var.j((FrameLayout) this.b, this.m1, v4bVar, h8cVar);
        int i4 = this.v0;
        cn.z3(v4bVar, i4, 0, i4, 0);
        qa5 b = zi0Var.b(v4bVar);
        this.p2 = b;
        v4bVar.setBackground(b);
        this.Y0.i(this.b);
        if (c85Var != null) {
            int M = cn.M(72.0f);
            uo9 uo9Var2 = this.m1;
            int i5 = this.v0;
            uo9Var2.setPadding(i5, 0, i5, M);
            this.m1.setClipToPadding(false);
            p22 p22Var = new p22(context);
            p22Var.setupColorKey(i2);
            p22Var.setFadeZoneBottom(M);
            p22Var.setFadeHeightBottom(cn.M(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.v0;
            viewGroup.addView(p22Var, mgf.f(72.0f, -1, 80, i6, 0, i6, 0));
            f81 g = xyb.g(24, h8cVar, context, true);
            this.Z1 = g;
            g.setShowZero(false);
            g.i(c85Var.b, false, true);
            g.setOnClickListener(new xk3(this, (byte) 29));
            this.b.addView(g, mgf.f(48.0f, -1, 80, cn.M(12.0f) + this.v0, 0, cn.M(12.0f) + this.v0, cn.M(12.0f)));
            g.c(linkedHashMap.size(), false);
            g.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(j03.r(i).i0);
        hashMap.putAll(j03.r(i).k0);
        arrayList2.addAll(j03.r(i).l0);
        arrayList3.addAll(x57.e0(i).m1);
        if (!z && c85Var == null && e85Var == null) {
            z2 = true;
            nq0.l(i, null, new x75(this, (byte) 1));
            z3 = false;
            ygb.v(i, false).U();
        } else {
            z2 = true;
            z3 = false;
        }
        this.i2 = z2;
        this.h2.O(z3);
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
            spannableStringBuilder.setSpan(new z75(i, z), length2, spannableStringBuilder.length(), 33);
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

    public static g85 b1(e eVar, boolean z, im0 im0Var, c85 c85Var) {
        if (eVar != null && eVar.getContext() != null) {
            g85 g85Var = r2;
            if (g85Var != null) {
                return g85Var;
            }
            g85 g85Var2 = new g85(eVar.getContext(), eVar.getCurrentAccount(), z, im0Var, c85Var, null, eVar.getResourceProvider());
            if (!cn.S1() && !cn.w1(eVar)) {
                g85Var2.U(eVar);
            }
            eVar.showDialog(g85Var2);
            r2 = g85Var2;
            return g85Var2;
        }
        return null;
    }

    public static g85 c1(boolean z, im0 im0Var) {
        return b1(LaunchActivity.R(), z, im0Var, null);
    }

    public static void d1(im0 im0Var) {
        c1(true, im0Var);
    }

    public static int f1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(htc.E(null));
            i = cn.M(12.0f);
        } else {
            i = 0;
        }
        if (str != null) {
            arrayList.add(htc.v(str));
            return cn.M(40.0f) + i;
        }
        return i;
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, 0, false, new o35(this, (byte) 2), this.K0);
        this.h2 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final void D() {
        super.D();
        r2 = null;
        cn.r(this.q2);
        if (this.k2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k2, true);
        }
        this.k2 = -1;
    }

    @Override
    public final CharSequence F0() {
        int i;
        c85 c85Var = this.T1;
        if (c85Var != null) {
            return c85Var.a;
        }
        e85 e85Var = this.U1;
        if (e85Var != null) {
            return e85Var.a;
        }
        if (this.R1) {
            i = 2131749275;
        } else {
            i = 2131749269;
        }
        return xo6.M0(i, null);
    }

    @Override
    public final void J0(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size != this.m2) {
            this.m2 = size;
            this.n2 = 0;
        }
        int max = Math.max(this.n2, this.p1);
        this.n2 = max;
        this.p1 = max;
    }

    @Override
    public final void N0(Canvas canvas, View view) {
        g1();
        super.N0(canvas, view);
    }

    public final void U0(ArrayList arrayList, HashSet hashSet) {
        pq7 v1 = pq7.v1(this.a);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long n = km3.n((TLRPC.Peer) obj);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i2 != 0 && hashSet.add(Long.valueOf(n))) {
                if (i2 < 0) {
                    TLRPC.Chat N0 = v1.N0(Long.valueOf(-n));
                    if (this.U1 != null && N0 != null && hh2.V(N0)) {
                        this.f2.add(N0);
                    }
                } else {
                    TLRPC.User a2 = v1.a2(Long.valueOf(n));
                    if (a2 != null) {
                        this.e2.add(a2);
                    }
                }
            }
        }
    }

    public final int V0(ArrayList arrayList, int i, String str, ArrayList arrayList2, String str2) {
        c85 c85Var;
        yk3 yk3Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.User user = (TLRPC.User) obj;
            if (user != null && !user.bot && !uwc.C(user.id) && ((c85Var = this.T1) == null || (!user.self && !uwc.z(user)))) {
                if (z) {
                    i2 += f1(str, arrayList);
                    z = false;
                }
                if (c85Var != null) {
                    boolean containsKey = this.Y1.containsKey(Long.valueOf(user.id));
                    int i4 = b85.b;
                    htc M = htc.M(b85.class);
                    M.d = i;
                    M.y = user.id;
                    M.H = user;
                    M.e = containsKey;
                    arrayList.add(M);
                } else {
                    if (str2 == null && this.U1 == null) {
                        yk3Var = new yk3(this, user, (byte) 23);
                    } else {
                        yk3Var = null;
                    }
                    int i5 = f85.b;
                    htc M2 = htc.M(f85.class);
                    M2.d = i;
                    M2.y = user.id;
                    M2.H = user;
                    M2.n = str2;
                    M2.E = yk3Var;
                    arrayList.add(M2);
                }
                i2 += cn.M(56.0f);
            }
        }
        return i2;
    }

    @Override
    public final void W(Configuration configuration) {
        this.h2.O(false);
    }

    public final sr2 W0(int i, int i2) {
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        sr2 sr2Var = new sr2(l8c.I(cn.M(40.0f), i2), mutate);
        int M = cn.M(24.0f);
        int M2 = cn.M(24.0f);
        sr2Var.e = M;
        sr2Var.f = M2;
        return sr2Var;
    }

    public final float Y0() {
        float f = Float.MAX_VALUE;
        int i = 0;
        while (true) {
            uo9 uo9Var = this.m1;
            if (i < uo9Var.getChildCount()) {
                View childAt = uo9Var.getChildAt(i);
                int U = RecyclerView.U(childAt);
                if (U == 1) {
                    return uo9Var.getY() + childAt.getY();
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
        if (TextUtils.equals(this.j2, str)) {
            return;
        }
        this.j2 = str;
        w75 w75Var = this.q2;
        cn.r(w75Var);
        if (this.k2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k2, true);
        }
        this.k2 = -1;
        this.e2.clear();
        this.f2.clear();
        if (!TextUtils.isEmpty(this.j2)) {
            this.k2 = 0;
            cn.h3(w75Var, 350L);
        }
        this.h2.O(true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.V2) {
            dismiss();
        } else if (i == j38.N) {
            ArrayList arrayList = this.a2;
            if (arrayList.isEmpty()) {
                j03 r = j03.r(this.a);
                arrayList.addAll(r.i0);
                this.b2.putAll(r.k0);
                this.c2.addAll(r.l0);
                this.h2.O(true);
            }
        } else if (i == j38.U0) {
            ArrayList arrayList2 = this.d2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(x57.e0(this.a).m1);
                this.h2.O(true);
            }
        } else if (i == j38.G0) {
            this.h2.O(true);
        }
    }

    @Override
    public final void dismiss() {
        cn.x1(this.o2);
        super.dismiss();
    }

    public final void e1(long j) {
        cn.x1(this.o2);
        kyc kycVar = this.U1.e;
        if (kycVar != null) {
            kycVar.a(Long.valueOf(j));
        }
    }

    public final void g1() {
        float Y0 = Y0();
        if (Y0 == Float.MAX_VALUE) {
            Y0 = this.m1.getHeight();
        }
        float max = Math.max(0.0f, Y0 - cn.m);
        this.o2.setTranslationY(max);
        this.p2.setAlpha((int) (Utilities.l(1.0f - (max / cn.M(24.0f))) * 255.0f));
    }

    @Override
    public final void l0() {
        super.l0();
        if (this.V1 == null && this.W1 == null && this.X1 == null) {
            return;
        }
        this.X1 = null;
        this.W1 = null;
        this.V1 = null;
        this.h2.O(false);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38 f = j38.f(this.a);
        f.b(this, j38.V2);
        f.b(this, j38.G0);
        f.b(this, j38.N);
        f.b(this, j38.U0);
    }

    @Override
    public final void onBackPressed() {
        if (this.o2.R()) {
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38 f = j38.f(this.a);
        f.n(this, j38.V2);
        f.n(this, j38.G0);
        f.n(this, j38.N);
        f.n(this, j38.U0);
    }
}
