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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class i15 extends sz0 implements ss7 {
    public static i15 r2;
    public final boolean R1;
    public final r7g S1;
    public final oh2 T1;
    public final p39 U1;
    public in2 V1;
    public in2 W1;
    public in2 X1;
    public final LinkedHashMap Y1;
    public final k61 Z1;
    public final ArrayList a2;
    public final HashMap b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final ArrayList f2;
    public final ArrayList g2;
    public kgf h2;
    public final boolean i2;
    public String j2;
    public int k2;
    public boolean l2;
    public int m2;
    public int n2;
    public final poa o2;
    public final p35 p2;
    public final z05 q2;

    public i15(Context context, int i, boolean z, r7g r7gVar, oh2 oh2Var, p39 p39Var, wue wueVar) {
        super(context, (e) null, true, false, wueVar);
        r7g r7gVar2;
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
        this.q2 = new z05(this, (byte) 0);
        this.a = i;
        this.R1 = z;
        if (oh2Var != null) {
            r7gVar2 = null;
        } else {
            r7gVar2 = r7gVar;
        }
        this.S1 = r7gVar2;
        this.T1 = oh2Var;
        this.U1 = p39Var;
        this.t1 = 0.35f;
        int i2 = ave.U6;
        p0(i2);
        F(i2);
        pm.F2(this.n1);
        this.u1 = false;
        xh0 xh0Var = new xh0(this.Y0, new dz4(this, (byte) 2));
        rb9 rb9Var = this.m1;
        int i3 = this.v0;
        rb9Var.setPadding(i3, 0, i3, 0);
        this.m1.z1();
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.m1.setItemAnimator(ad3Var);
        this.m1.setOnScrollListener(new qo2(this, (byte) 17));
        this.m1.addOnLayoutChangeListener(new ml1(this, (byte) 4));
        this.m1.setOnItemClickListener(new ws(this, p39Var, oh2Var, (byte) 1));
        poa poaVar = new poa(context, wueVar);
        this.o2 = poaVar;
        poaVar.setBackButtonImage(2131231249);
        poaVar.setTitle(E0());
        if (oh2Var != null) {
            poaVar.setSubtitle(null);
        }
        poaVar.setActionBarMenuOnItemClick(new tg2(this, (byte) 20));
        woa a = poaVar.E().a(2, 2131232517);
        a.setContentDescription(rf6.M0(2131745365, null));
        a.O();
        a.H0 = new n30(this, (byte) 11);
        poaVar.setSearchFieldHint(rf6.M0(2131745365, null));
        xh0Var.j((FrameLayout) this.b, this.m1, poaVar, wueVar);
        int i4 = this.v0;
        pm.A3(poaVar, i4, 0, i4, 0);
        p35 b = xh0Var.b(poaVar);
        this.p2 = b;
        poaVar.setBackground(b);
        this.Y0.i(this.b);
        if (oh2Var != null) {
            int M = pm.M(72.0f);
            rb9 rb9Var2 = this.m1;
            int i5 = this.v0;
            rb9Var2.setPadding(i5, 0, i5, M);
            this.m1.setClipToPadding(false);
            kz1 kz1Var = new kz1(context);
            kz1Var.setupColorKey(i2);
            kz1Var.setFadeZoneBottom(M);
            kz1Var.setFadeHeightBottom(pm.M(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.v0;
            viewGroup.addView(kz1Var, g2i.f(72.0f, -1, 80, i6, 0, i6, 0));
            k61 i7 = loa.i(24, wueVar, context, true);
            this.Z1 = i7;
            i7.setShowZero(false);
            i7.i((String) oh2Var.c, false, true);
            i7.setOnClickListener(new c15(this, (byte) 0));
            this.b.addView(i7, g2i.f(48.0f, -1, 80, pm.M(12.0f) + this.v0, 0, pm.M(12.0f) + this.v0, pm.M(12.0f)));
            i7.c(linkedHashMap.size(), false);
            i7.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(uv2.r(i).i0);
        hashMap.putAll(uv2.r(i).k0);
        arrayList2.addAll(uv2.r(i).l0);
        arrayList3.addAll(cw6.e0(i).m1);
        if (!z && oh2Var == null && p39Var == null) {
            z2 = true;
            fp0.l(i, null, new a15(this, (byte) 1));
            z3 = false;
            l0b.v(i, false).U();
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
            spannableStringBuilder.setSpan(new d15(i, z), length2, spannableStringBuilder.length(), 33);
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

    public static i15 b1(e eVar, boolean z, r7g r7gVar, oh2 oh2Var) {
        if (eVar != null && eVar.getContext() != null) {
            i15 i15Var = r2;
            if (i15Var != null) {
                return i15Var;
            }
            i15 i15Var2 = new i15(eVar.getContext(), eVar.getCurrentAccount(), z, r7gVar, oh2Var, null, eVar.getResourceProvider());
            if (!pm.S1() && !pm.w1(eVar)) {
                i15Var2.U(eVar);
            }
            eVar.showDialog(i15Var2);
            r2 = i15Var2;
            return i15Var2;
        }
        return null;
    }

    public static i15 c1(boolean z, r7g r7gVar) {
        return b1(LaunchActivity.R(), z, r7gVar, null);
    }

    public static void d1(r7g r7gVar) {
        c1(true, r7gVar);
    }

    public static int f1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(aff.E(null));
            i = pm.M(12.0f);
        } else {
            i = 0;
        }
        if (str != null) {
            arrayList.add(aff.v(str));
            return pm.M(40.0f) + i;
        }
        return i;
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, false, new tw4(this, (byte) 2), this.K0);
        this.h2 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final void C() {
        super.C();
        r2 = null;
        pm.r(this.q2);
        if (this.k2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k2, true);
        }
        this.k2 = -1;
    }

    @Override
    public final CharSequence E0() {
        int i;
        oh2 oh2Var = this.T1;
        if (oh2Var != null) {
            return (String) oh2Var.b;
        }
        p39 p39Var = this.U1;
        if (p39Var != null) {
            return (String) p39Var.d;
        }
        if (this.R1) {
            i = 2131749278;
        } else {
            i = 2131749272;
        }
        return rf6.M0(i, null);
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
        gg7 w1 = gg7.w1(this.a);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long n = nth.n((bnc) obj);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i2 != 0 && hashSet.add(Long.valueOf(n))) {
                if (i2 < 0) {
                    iqb O0 = w1.O0(Long.valueOf(-n));
                    if (this.U1 != null && O0 != null && gd2.V(O0)) {
                        this.f2.add(O0);
                    }
                } else {
                    s8d b2 = w1.b2(Long.valueOf(n));
                    if (b2 != null) {
                        this.e2.add(b2);
                    }
                }
            }
        }
    }

    public final int V0(ArrayList arrayList, int i, String str, ArrayList arrayList2, String str2) {
        oh2 oh2Var;
        ug3 ug3Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            s8d s8dVar = (s8d) obj;
            if (s8dVar != null && !s8dVar.bot && !iif.C(s8dVar.id) && ((oh2Var = this.T1) == null || (!s8dVar.self && !iif.z(s8dVar)))) {
                if (z) {
                    i2 += f1(str, arrayList);
                    z = false;
                }
                if (oh2Var != null) {
                    boolean containsKey = this.Y1.containsKey(Long.valueOf(s8dVar.id));
                    int i4 = f15.b;
                    aff M = aff.M(f15.class);
                    M.d = i;
                    M.y = s8dVar.id;
                    M.H = s8dVar;
                    M.e = containsKey;
                    arrayList.add(M);
                } else {
                    if (str2 == null && this.U1 == null) {
                        ug3Var = new ug3(this, s8dVar, (byte) 22);
                    } else {
                        ug3Var = null;
                    }
                    int i5 = h15.b;
                    aff M2 = aff.M(h15.class);
                    M2.d = i;
                    M2.y = s8dVar.id;
                    M2.H = s8dVar;
                    M2.n = str2;
                    M2.E = ug3Var;
                    arrayList.add(M2);
                }
                i2 += pm.M(56.0f);
            }
        }
        return i2;
    }

    @Override
    public final void W(Configuration configuration) {
        this.h2.O(false);
    }

    public final in2 W0(int i, int i2) {
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        in2 in2Var = new in2(ave.I(pm.M(40.0f), i2), mutate);
        int M = pm.M(24.0f);
        int M2 = pm.M(24.0f);
        in2Var.e = M;
        in2Var.f = M2;
        return in2Var;
    }

    public final float Y0() {
        float f = Float.MAX_VALUE;
        int i = 0;
        while (true) {
            rb9 rb9Var = this.m1;
            if (i < rb9Var.getChildCount()) {
                View childAt = rb9Var.getChildAt(i);
                int U = RecyclerView.U(childAt);
                if (U == 1) {
                    return rb9Var.getY() + childAt.getY();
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
        z05 z05Var = this.q2;
        pm.r(z05Var);
        if (this.k2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k2, true);
        }
        this.k2 = -1;
        this.e2.clear();
        this.f2.clear();
        if (!TextUtils.isEmpty(this.j2)) {
            this.k2 = 0;
            pm.i3(z05Var, 350L);
        }
        this.h2.O(true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.V2) {
            dismiss();
        } else if (i == ws7.N) {
            ArrayList arrayList = this.a2;
            if (arrayList.isEmpty()) {
                uv2 r = uv2.r(this.a);
                arrayList.addAll(r.i0);
                this.b2.putAll(r.k0);
                this.c2.addAll(r.l0);
                this.h2.O(true);
            }
        } else if (i == ws7.U0) {
            ArrayList arrayList2 = this.d2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(cw6.e0(this.a).m1);
                this.h2.O(true);
            }
        } else if (i == ws7.G0) {
            this.h2.O(true);
        }
    }

    @Override
    public final void dismiss() {
        pm.x1(this.o2);
        super.dismiss();
    }

    public final void e1(long j) {
        pm.x1(this.o2);
        yjf yjfVar = (yjf) this.U1.e;
        if (yjfVar != null) {
            yjfVar.a(Long.valueOf(j));
        }
    }

    public final void g1() {
        float Y0 = Y0();
        if (Y0 == Float.MAX_VALUE) {
            Y0 = this.m1.getHeight();
        }
        float max = Math.max(0.0f, Y0 - pm.m);
        this.o2.setTranslationY(max);
        this.p2.setAlpha((int) (Utilities.l(1.0f - (max / pm.M(24.0f))) * 255.0f));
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
        ws7 f = ws7.f(this.a);
        f.b(this, ws7.V2);
        f.b(this, ws7.G0);
        f.b(this, ws7.N);
        f.b(this, ws7.U0);
    }

    @Override
    public final void onBackPressed() {
        if (this.o2.S()) {
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7 f = ws7.f(this.a);
        f.n(this, ws7.V2);
        f.n(this, ws7.G0);
        f.n(this, ws7.N);
        f.n(this, ws7.U0);
    }
}
