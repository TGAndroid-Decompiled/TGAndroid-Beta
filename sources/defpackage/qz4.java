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
public final class qz4 extends zy0 implements jr7 {
    public static qz4 o2;
    public final boolean O1;
    public final yj0 P1;
    public final mz4 Q1;
    public final oz4 R1;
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
    public oec e2;
    public final boolean f2;
    public String g2;
    public int h2;
    public boolean i2;
    public int j2;
    public int k2;
    public final kqa l2;
    public final q15 m2;
    public final fz4 n2;

    public qz4(Context context, int i, boolean z, yj0 yj0Var, mz4 mz4Var, oz4 oz4Var, ysb ysbVar) {
        super(context, null, true, false, ysbVar);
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
        this.n2 = new fz4(this, (byte) 0);
        this.a = i;
        this.O1 = z;
        if (mz4Var != null) {
            yj0Var2 = null;
        } else {
            yj0Var2 = yj0Var;
        }
        this.P1 = yj0Var2;
        this.Q1 = mz4Var;
        this.R1 = oz4Var;
        this.q1 = 0.35f;
        int i2 = ctb.a7;
        p0(i2);
        I(i2);
        gl.C2(this.k1);
        this.r1 = false;
        pg0 pg0Var = new pg0(this.V0, new pv3(this, (byte) 28));
        tb9 tb9Var = this.j1;
        int i3 = this.s0;
        tb9Var.setPadding(i3, 0, i3, 0);
        this.j1.x1();
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        this.j1.setOnScrollListener(new tp2(this, (byte) 14));
        this.j1.addOnLayoutChangeListener(new dl1(this, (byte) 3));
        this.j1.setOnItemClickListener(new hr(this, oz4Var, mz4Var, (byte) 1));
        kqa kqaVar = new kqa(context, ysbVar);
        this.l2 = kqaVar;
        kqaVar.setBackButtonImage(2131231246);
        kqaVar.setTitle(E0());
        if (mz4Var != null) {
            kqaVar.setSubtitle(null);
        }
        kqaVar.setActionBarMenuOnItemClick(new ro2(this, (byte) 19));
        rqa a = kqaVar.F().a(2, 2131232505);
        a.setContentDescription(ve6.M0(2131745556, null));
        a.N();
        a.E0 = new b20(this, (byte) 11);
        kqaVar.setSearchFieldHint(ve6.M0(2131745556, null));
        pg0Var.j((FrameLayout) this.b, this.j1, kqaVar, ysbVar);
        int i4 = this.s0;
        gl.w3(kqaVar, i4, 0, i4, 0);
        q15 b = pg0Var.b(kqaVar);
        this.m2 = b;
        kqaVar.setBackground(b);
        this.V0.i(this.b);
        if (mz4Var != null) {
            int M = gl.M(72.0f);
            tb9 tb9Var2 = this.j1;
            int i5 = this.s0;
            tb9Var2.setPadding(i5, 0, i5, M);
            this.j1.setClipToPadding(false);
            xz1 xz1Var = new xz1(context);
            xz1Var.setupColorKey(i2);
            xz1Var.setFadeZoneBottom(M);
            xz1Var.setFadeHeightBottom(gl.M(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.s0;
            viewGroup.addView(xz1Var, uxe.f(72.0f, -1, 80, i6, 0, i6, 0));
            o51 i7 = nsb.i(24, ysbVar, context, true);
            this.W1 = i7;
            i7.setShowZero(false);
            i7.i(mz4Var.b, false, true);
            i7.setOnClickListener(new ri3(this, (byte) 25));
            this.b.addView(i7, uxe.f(48.0f, -1, 80, gl.M(12.0f) + this.s0, 0, gl.M(12.0f) + this.s0, gl.M(12.0f)));
            i7.c(linkedHashMap.size(), false);
            i7.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(pw2.r(i).f0);
        hashMap.putAll(pw2.r(i).h0);
        arrayList2.addAll(pw2.r(i).i0);
        arrayList3.addAll(ov6.d0(i).j1);
        if (!z && mz4Var == null && oz4Var == null) {
            z2 = true;
            zn0.l(i, null, new gz4(this, (byte) 1));
            z3 = false;
            i2b.v(i, false).U();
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

    public static qz4 Z0(e eVar, boolean z, yj0 yj0Var, mz4 mz4Var) {
        if (eVar != null && eVar.getContext() != null) {
            qz4 qz4Var = o2;
            if (qz4Var != null) {
                return qz4Var;
            }
            qz4 qz4Var2 = new qz4(eVar.getContext(), eVar.getCurrentAccount(), z, yj0Var, mz4Var, null, eVar.getResourceProvider());
            if (!gl.P1() && !gl.t1(eVar)) {
                qz4Var2.U(eVar);
            }
            eVar.showDialog(qz4Var2);
            o2 = qz4Var2;
            return qz4Var2;
        }
        return null;
    }

    public static qz4 a1(boolean z, yj0 yj0Var) {
        return Z0(LaunchActivity.Q(), z, yj0Var, null);
    }

    public static void b1(yj0 yj0Var) {
        a1(true, yj0Var);
    }

    public static int d1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(fdc.D(null));
            i = gl.M(12.0f);
        } else {
            i = 0;
        }
        if (str != null) {
            arrayList.add(fdc.v(str));
            return gl.M(40.0f) + i;
        }
        return i;
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(tb9Var, getContext(), this.a, 0, false, new fw4(this, (byte) 2), this.H0);
        this.e2 = oecVar;
        oecVar.r = false;
        return oecVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        mz4 mz4Var = this.Q1;
        if (mz4Var != null) {
            return mz4Var.a;
        }
        oz4 oz4Var = this.R1;
        if (oz4Var != null) {
            return oz4Var.a;
        }
        if (this.O1) {
            i = 2131749370;
        } else {
            i = 2131749364;
        }
        return ve6.M0(i, null);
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
        mz4 mz4Var;
        pf3 pf3Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.User user = (TLRPC.User) obj;
            if (user != null && !user.bot && !ogc.C(user.id) && ((mz4Var = this.Q1) == null || (!user.self && !ogc.z(user)))) {
                if (z) {
                    i2 += d1(str, arrayList);
                    z = false;
                }
                if (mz4Var != null) {
                    boolean containsKey = this.V1.containsKey(Long.valueOf(user.id));
                    int i4 = lz4.b;
                    fdc L = fdc.L(lz4.class);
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
                    int i5 = pz4.b;
                    fdc L2 = fdc.L(pz4.class);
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
        co2 co2Var = new co2(ctb.K(gl.M(40.0f), i2), mutate);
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
            tb9 tb9Var = this.j1;
            if (i < tb9Var.getChildCount()) {
                View childAt = tb9Var.getChildAt(i);
                int S = RecyclerView.S(childAt);
                if (S == 1) {
                    return tb9Var.getY() + childAt.getY();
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
        fz4 fz4Var = this.n2;
        gl.r(fz4Var);
        if (this.h2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h2, true);
        }
        this.h2 = -1;
        this.b2.clear();
        this.c2.clear();
        if (!TextUtils.isEmpty(this.g2)) {
            this.h2 = 0;
            gl.e3(fz4Var, 350L);
        }
        this.e2.O(true);
    }

    public final void c1(long j) {
        gl.u1(this.l2);
        shc shcVar = this.R1.e;
        if (shcVar != null) {
            shcVar.a(Long.valueOf(j));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.T2) {
            dismiss();
        } else if (i == nr7.N) {
            ArrayList arrayList = this.X1;
            if (arrayList.isEmpty()) {
                pw2 r = pw2.r(this.a);
                arrayList.addAll(r.f0);
                this.Y1.putAll(r.h0);
                this.Z1.addAll(r.i0);
                this.e2.O(true);
            }
        } else if (i == nr7.S0) {
            ArrayList arrayList2 = this.a2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(ov6.d0(this.a).j1);
                this.e2.O(true);
            }
        } else if (i == nr7.E0) {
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
        nr7 f = nr7.f(this.a);
        f.b(this, nr7.T2);
        f.b(this, nr7.E0);
        f.b(this, nr7.N);
        f.b(this, nr7.S0);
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
        nr7 f = nr7.f(this.a);
        f.n(this, nr7.T2);
        f.n(this, nr7.E0);
        f.n(this, nr7.N);
        f.n(this, nr7.S0);
    }
}
