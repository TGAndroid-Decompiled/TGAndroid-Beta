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
public final class a45 extends d01 implements ax7 {
    public static a45 r2;
    public final boolean R1;
    public final zzf S1;
    public final cl2 T1;
    public final y35 U1;
    public wo2 V1;
    public wo2 W1;
    public wo2 X1;
    public final LinkedHashMap Y1;
    public final w61 Z1;
    public final ArrayList a2;
    public final HashMap b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final ArrayList f2;
    public final ArrayList g2;
    public f8f h2;
    public final boolean i2;
    public String j2;
    public int k2;
    public boolean l2;
    public int m2;
    public int n2;
    public final gva o2;
    public final j65 p2;
    public final q35 q2;

    public a45(Context context, int i, boolean z, zzf zzfVar, cl2 cl2Var, y35 y35Var, ule uleVar) {
        super(context, (e) null, true, false, uleVar);
        zzf zzfVar2;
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
        this.q2 = new q35(this, (byte) 0);
        this.a = i;
        this.R1 = z;
        if (cl2Var != null) {
            zzfVar2 = null;
        } else {
            zzfVar2 = zzfVar;
        }
        this.S1 = zzfVar2;
        this.T1 = cl2Var;
        this.U1 = y35Var;
        this.t1 = 0.35f;
        int i2 = yle.U6;
        q0(i2);
        F(i2);
        nm.F2(this.n1);
        this.u1 = false;
        di0 di0Var = new di0(this.Y0, new t15(this, (byte) 2));
        ch9 ch9Var = this.m1;
        int i3 = this.v0;
        ch9Var.setPadding(i3, 0, i3, 0);
        this.m1.z1();
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.m1.setItemAnimator(re3Var);
        this.m1.setOnScrollListener(new fq2(this, (byte) 16));
        this.m1.addOnLayoutChangeListener(new fm1(this, (byte) 4));
        this.m1.setOnItemClickListener(new us(this, y35Var, cl2Var, (byte) 1));
        gva gvaVar = new gva(context, uleVar);
        this.o2 = gvaVar;
        gvaVar.setBackButtonImage(2131231249);
        gvaVar.setTitle(F0());
        if (cl2Var != null) {
            gvaVar.setSubtitle(null);
        }
        gvaVar.setActionBarMenuOnItemClick(new gi2(this, (byte) 20));
        nva a = gvaVar.E().a(2, 2131232517);
        a.setContentDescription(fj6.M0(2131745365, null));
        a.O();
        a.H0 = new s30(this, (byte) 11);
        gvaVar.setSearchFieldHint(fj6.M0(2131745365, null));
        di0Var.j((FrameLayout) this.b, this.m1, gvaVar, uleVar);
        int i4 = this.v0;
        nm.A3(gvaVar, i4, 0, i4, 0);
        j65 b = di0Var.b(gvaVar);
        this.p2 = b;
        gvaVar.setBackground(b);
        this.Y0.i(this.b);
        if (cl2Var != null) {
            int M = nm.M(72.0f);
            ch9 ch9Var2 = this.m1;
            int i5 = this.v0;
            ch9Var2.setPadding(i5, 0, i5, M);
            this.m1.setClipToPadding(false);
            o02 o02Var = new o02(context);
            o02Var.setupColorKey(i2);
            o02Var.setFadeZoneBottom(M);
            o02Var.setFadeHeightBottom(nm.M(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.v0;
            viewGroup.addView(o02Var, euh.f(72.0f, -1, 80, i6, 0, i6, 0));
            w61 h = mob.h(24, uleVar, context, true);
            this.Z1 = h;
            h.setShowZero(false);
            h.i((String) cl2Var.d, false, true);
            h.setOnClickListener(new t35(this, (byte) 0));
            this.b.addView(h, euh.f(48.0f, -1, 80, nm.M(12.0f) + this.v0, 0, nm.M(12.0f) + this.v0, nm.M(12.0f)));
            h.c(linkedHashMap.size(), false);
            h.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(jx2.r(i).i0);
        hashMap.putAll(jx2.r(i).k0);
        arrayList2.addAll(jx2.r(i).l0);
        arrayList3.addAll(zz6.e0(i).m1);
        if (!z && cl2Var == null && y35Var == null) {
            z2 = true;
            mp0.l(i, null, new r35(this, (byte) 1));
            z3 = false;
            h7b.v(i, false).U();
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
            spannableStringBuilder.setSpan(new u35(i, z), length2, spannableStringBuilder.length(), 33);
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

    public static a45 b1(e eVar, boolean z, zzf zzfVar, cl2 cl2Var) {
        if (eVar != null && eVar.getContext() != null) {
            a45 a45Var = r2;
            if (a45Var != null) {
                return a45Var;
            }
            a45 a45Var2 = new a45(eVar.getContext(), eVar.getCurrentAccount(), z, zzfVar, cl2Var, null, eVar.getResourceProvider());
            if (!nm.S1() && !nm.w1(eVar)) {
                a45Var2.U(eVar);
            }
            eVar.showDialog(a45Var2);
            r2 = a45Var2;
            return a45Var2;
        }
        return null;
    }

    public static a45 c1(boolean z, zzf zzfVar) {
        return b1(LaunchActivity.R(), z, zzfVar, null);
    }

    public static void d1(zzf zzfVar) {
        c1(true, zzfVar);
    }

    public static int f1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(v6f.E(null));
            i = nm.M(12.0f);
        } else {
            i = 0;
        }
        if (str != null) {
            arrayList.add(v6f.v(str));
            return nm.M(40.0f) + i;
        }
        return i;
    }

    @Override
    public final void C() {
        super.C();
        r2 = null;
        nm.r(this.q2);
        if (this.k2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k2, true);
        }
        this.k2 = -1;
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, false, new jz4(this, (byte) 2), this.K0);
        this.h2 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        cl2 cl2Var = this.T1;
        if (cl2Var != null) {
            return (String) cl2Var.c;
        }
        y35 y35Var = this.U1;
        if (y35Var != null) {
            return y35Var.a;
        }
        if (this.R1) {
            i = 2131749278;
        } else {
            i = 2131749272;
        }
        return fj6.M0(i, null);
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
        mk7 w1 = mk7.w1(this.a);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long n = gj3.n((ukc) obj);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i2 != 0 && hashSet.add(Long.valueOf(n))) {
                if (i2 < 0) {
                    bxb O0 = w1.O0(Long.valueOf(-n));
                    if (this.U1 != null && O0 != null && qe2.V(O0)) {
                        this.f2.add(O0);
                    }
                } else {
                    k2d b2 = w1.b2(Long.valueOf(n));
                    if (b2 != null) {
                        this.e2.add(b2);
                    }
                }
            }
        }
    }

    public final int V0(ArrayList arrayList, int i, String str, ArrayList arrayList2, String str2) {
        cl2 cl2Var;
        vh3 vh3Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            k2d k2dVar = (k2d) obj;
            if (k2dVar != null && !k2dVar.bot && !faf.C(k2dVar.id) && ((cl2Var = this.T1) == null || (!k2dVar.self && !faf.z(k2dVar)))) {
                if (z) {
                    i2 += f1(str, arrayList);
                    z = false;
                }
                if (cl2Var != null) {
                    boolean containsKey = this.Y1.containsKey(Long.valueOf(k2dVar.id));
                    int i4 = w35.b;
                    v6f M = v6f.M(w35.class);
                    M.d = i;
                    M.y = k2dVar.id;
                    M.H = k2dVar;
                    M.e = containsKey;
                    arrayList.add(M);
                } else {
                    if (str2 == null && this.U1 == null) {
                        vh3Var = new vh3(this, k2dVar, (byte) 23);
                    } else {
                        vh3Var = null;
                    }
                    int i5 = z35.b;
                    v6f M2 = v6f.M(z35.class);
                    M2.d = i;
                    M2.y = k2dVar.id;
                    M2.H = k2dVar;
                    M2.n = str2;
                    M2.E = vh3Var;
                    arrayList.add(M2);
                }
                i2 += nm.M(56.0f);
            }
        }
        return i2;
    }

    public final wo2 W0(int i, int i2) {
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        wo2 wo2Var = new wo2(yle.I(nm.M(40.0f), i2), mutate);
        int M = nm.M(24.0f);
        int M2 = nm.M(24.0f);
        wo2Var.e = M;
        wo2Var.f = M2;
        return wo2Var;
    }

    @Override
    public final void X(Configuration configuration) {
        this.h2.O(false);
    }

    public final float Y0() {
        float f = Float.MAX_VALUE;
        int i = 0;
        while (true) {
            ch9 ch9Var = this.m1;
            if (i < ch9Var.getChildCount()) {
                View childAt = ch9Var.getChildAt(i);
                int U = RecyclerView.U(childAt);
                if (U == 1) {
                    return ch9Var.getY() + childAt.getY();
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
        q35 q35Var = this.q2;
        nm.r(q35Var);
        if (this.k2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k2, true);
        }
        this.k2 = -1;
        this.e2.clear();
        this.f2.clear();
        if (!TextUtils.isEmpty(this.j2)) {
            this.k2 = 0;
            nm.i3(q35Var, 350L);
        }
        this.h2.O(true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.V2) {
            dismiss();
        } else if (i == ex7.N) {
            ArrayList arrayList = this.a2;
            if (arrayList.isEmpty()) {
                jx2 r = jx2.r(this.a);
                arrayList.addAll(r.i0);
                this.b2.putAll(r.k0);
                this.c2.addAll(r.l0);
                this.h2.O(true);
            }
        } else if (i == ex7.U0) {
            ArrayList arrayList2 = this.d2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(zz6.e0(this.a).m1);
                this.h2.O(true);
            }
        } else if (i == ex7.G0) {
            this.h2.O(true);
        }
    }

    @Override
    public final void dismiss() {
        nm.x1(this.o2);
        super.dismiss();
    }

    public final void e1(long j) {
        nm.x1(this.o2);
        ubf ubfVar = this.U1.e;
        if (ubfVar != null) {
            ubfVar.a(Long.valueOf(j));
        }
    }

    public final void g1() {
        float Y0 = Y0();
        if (Y0 == Float.MAX_VALUE) {
            Y0 = this.m1.getHeight();
        }
        float max = Math.max(0.0f, Y0 - nm.m);
        this.o2.setTranslationY(max);
        this.p2.setAlpha((int) (Utilities.l(1.0f - (max / nm.M(24.0f))) * 255.0f));
    }

    @Override
    public final void m0() {
        super.m0();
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
        ex7 f = ex7.f(this.a);
        f.b(this, ex7.V2);
        f.b(this, ex7.G0);
        f.b(this, ex7.N);
        f.b(this, ex7.U0);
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
        ex7 f = ex7.f(this.a);
        f.n(this, ex7.V2);
        f.n(this, ex7.G0);
        f.n(this, ex7.N);
        f.n(this, ex7.U0);
    }
}
