package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ba1 extends e implements r28 {
    public static volatile boolean l0 = false;
    public static long m0;
    public static Long n0;
    public static Long o0;
    public static Long p0;
    public long H;
    public long I;
    public long J;
    public long K;
    public long L;
    public long M;
    public final long N;
    public boolean O;
    public boolean P;
    public m91 Q;
    public FrameLayout R;
    public View S;
    public int T;
    public int U;
    public int V;
    public ep0 W;
    public ep0 X;
    public int[] Y;
    public float[] Z;
    public z91 a;
    public y91 a0;
    public ew b;
    public o91 b0;
    public ef c;
    public s91 c0;
    public final boolean[] d;
    public pl3 d0;
    public long e;
    public long e0;
    public long f;
    public s2b f0;
    public c8 g0;
    public long h;
    public fa1 h0;
    public final ArrayList i0;
    public final ArrayList j0;
    public boolean k0;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;
    public long y;

    public ba1() {
        super(null);
        this.d = new boolean[]{true, true, true, true, true, true, true, true, true, true, true};
        this.e = -1L;
        this.f = -1L;
        this.h = -1L;
        this.n = -1L;
        this.r = -1L;
        this.s = -1L;
        this.w = -1L;
        this.x = -1L;
        this.y = -1L;
        this.H = -1L;
        this.I = -1L;
        this.J = -1L;
        this.K = -1L;
        this.L = -1L;
        this.M = -1L;
        this.N = -1L;
        this.O = true;
        this.P = true;
        this.V = -1;
        this.i0 = new ArrayList();
        this.j0 = new ArrayList();
    }

    public static boolean B0(int i, String str) {
        if (str != null && mk4.k(i) != null) {
            return str.contains(mk4.k(i).getAbsolutePath());
        }
        return false;
    }

    public static v3b g0(ba1 ba1Var) {
        return ba1Var.simpleActionBar;
    }

    public static v3b h0(ba1 ba1Var) {
        return ba1Var.simpleActionBar;
    }

    public static v3b i0(ba1 ba1Var) {
        return ba1Var.simpleActionBar;
    }

    public static v3b j0(ba1 ba1Var) {
        return ba1Var.simpleActionBar;
    }

    public static void k0(cxc cxcVar) {
        Long l = n0;
        if (l != null) {
            cxcVar.a(l);
            if (System.currentTimeMillis() - m0 < 5000) {
                return;
            }
        }
        Utilities.f.b(new hq0(cxcVar, (byte) 3));
    }

    public static void l0(java.lang.String r12, int r13, int[] r14, defpackage.j91 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba1.l0(java.lang.String, int, int[], j91):void");
    }

    public static int q0(int r12, java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba1.q0(int, java.lang.String):int");
    }

    public static String s0(float f) {
        if (f < 0.001f) {
            return String.format("<%.1f%%", Float.valueOf(0.1f));
        }
        float round = Math.round(f * 100.0f);
        if (round <= 0.0f) {
            return String.format("<%d%%", 1);
        }
        return String.format("%d%%", Integer.valueOf((int) round));
    }

    public static void t0(nc2 nc2Var) {
        Long l;
        Long l2 = o0;
        if (l2 != null && (l = p0) != null) {
            nc2Var.a(l2, l);
        } else {
            Utilities.f.b(new pu0(nc2Var, (byte) 16));
        }
    }

    public static long v0(File file, int i) {
        if (file != null && !l0) {
            if (file.isDirectory()) {
                return Utilities.getDirSize(file.getAbsolutePath(), i, false);
            }
            if (file.isFile()) {
                return file.length();
            }
            return 0L;
        }
        return 0L;
    }

    public final void A0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        H0();
        this.fragmentView.invalidate();
    }

    public final void C0(int i, int i2) {
        this.T = i;
        this.U = i2;
        ew ewVar = this.b;
        if (ewVar != null) {
            int z = y50.z(48.0f, i, -cn.M(8.0f));
            int z2 = y50.z(48.0f, i2, -cn.M(8.0f));
            cn.z3(ewVar, 0, z, 0, z2);
            ewVar.setPadding(0, ((a.getCurrentActionBarHeight() / 2) + i) - z, 0, i2 - z2);
            View view = this.S;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = cn.M(44.0f) + a.getCurrentActionBarHeight() + i;
                this.S.setLayoutParams(layoutParams);
                H0();
            }
            if (this.f0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.f0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                s2b s2bVar = this.f0;
                s2bVar.C();
                s2bVar.requestLayout();
                s2bVar.invalidate();
            }
        }
    }

    public final long D0(int i) {
        switch (i) {
            case 0:
                return this.y;
            case 1:
                return this.H;
            case 2:
                return this.r;
            case 3:
                return this.x;
            case 4:
                return this.s;
            case 5:
                return this.w;
            case 6:
                return this.J;
            case 7:
                return this.f;
            case 8:
                return this.n;
            case 9:
                return this.I;
            default:
                return 0L;
        }
    }

    public final void E0(View view) {
        int i;
        int i2;
        int i3;
        boolean w0 = w0();
        boolean[] zArr = this.d;
        ArrayList arrayList = this.j0;
        if (w0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                w91 w91Var = (w91) arrayList.get(i4);
                if (w91Var.a != 11 || w91Var.i || (i3 = w91Var.f) < 0 || !zArr[i3]) {
                }
            }
            sz0.APP_ERROR.a();
            if (view != null) {
                cn.E3(-3.0f, view, null);
                return;
            }
            return;
        }
        if (this.P) {
            int length = zArr.length;
            boolean[] zArr2 = new boolean[length];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                w91 w91Var2 = (w91) arrayList.get(i5);
                if (w91Var2.a == 11 && !w91Var2.i && (i2 = w91Var2.f) >= 0) {
                    zArr2[i2] = true;
                }
            }
            for (int i6 = 0; i6 < length; i6++) {
                if (!zArr2[i6]) {
                    zArr[i6] = !w0;
                }
            }
        } else {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                w91 w91Var3 = (w91) arrayList.get(i7);
                if (w91Var3.a == 11 && w91Var3.i && (i = w91Var3.f) >= 0) {
                    zArr[i] = !w0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof hl2) {
                this.b.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    w91 w91Var4 = (w91) arrayList.get(U);
                    if (w91Var4.a == 11) {
                        int i9 = w91Var4.f;
                        if (i9 < 0) {
                            ((hl2) childAt).c(!w0, true);
                        } else {
                            ((hl2) childAt).c(zArr[i9], true);
                        }
                    }
                }
            }
        }
        G0();
    }

    public final void F0() {
        String G;
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        int size = this.h0.j.size();
        m91 m91Var = this.Q;
        boolean z4 = false;
        if (size > 0) {
            if (m91Var != null) {
                boolean isEmpty = this.h0.l.isEmpty();
                fa1 fa1Var = this.h0;
                if (!isEmpty) {
                    ArrayList arrayList = fa1Var.b;
                    int size2 = arrayList.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        u91 u91Var = (u91) obj;
                        if (this.h0.l.contains(Long.valueOf(u91Var.a))) {
                            i += u91Var.b;
                        }
                    }
                    int size3 = this.h0.j.size() - i;
                    fa1 fa1Var2 = this.h0;
                    if (size3 > 0) {
                        G = jz6.n(uo6.G(fa1Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size())), ", ", uo6.G(size3, "Files", Integer.valueOf(size3)));
                    } else {
                        G = uo6.G(fa1Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size()));
                    }
                } else {
                    G = uo6.G(fa1Var.j.size(), "Files", Integer.valueOf(this.h0.j.size()));
                }
                String j0 = cn.j0(this.h0.k, false, false);
                v3b v3bVar = this.simpleActionBar;
                boolean z5 = uo6.a0;
                v3bVar.C();
                kp kpVar = v3bVar.f;
                if (!z5 && v3bVar.O() && v3bVar.R) {
                    z = true;
                } else {
                    z = false;
                }
                kpVar.c(j0, z, true);
                v3b v3bVar2 = this.simpleActionBar;
                boolean z6 = uo6.a0;
                v3bVar2.C();
                if (v3bVar2.h == null) {
                    if (!TextUtils.isEmpty(G)) {
                        kp kpVar2 = new kp(v3bVar2.getContext(), true, true, true);
                        v3bVar2.h = kpVar2;
                        kpVar2.setTextSize(cn.M(14.0f));
                        v3bVar2.h.setTextColor(v3bVar2.t0);
                        v3bVar2.h.setGravity(19);
                        v3bVar2.h.setEllipsizeByGradient(true);
                        v3bVar2.h.b(0.35f, 320L, k93.h);
                        v3bVar2.addView(v3bVar2.h, v3bVar2.indexOfChild(v3bVar2.b), eff.e(-1, 18, 51));
                        v3bVar2.t();
                    }
                    this.Q.f(true);
                    return;
                }
                kp kpVar3 = v3bVar2.h;
                if (kpVar3 != null && kpVar3.getTag() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                kp kpVar4 = v3bVar2.h;
                if (!z6 && v3bVar2.O() && v3bVar2.R) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                kpVar4.c(G, z3, true);
                kp kpVar5 = v3bVar2.h;
                if (TextUtils.isEmpty(G)) {
                    num = null;
                } else {
                    num = 1;
                }
                kpVar5.setTag(num);
                kp kpVar6 = v3bVar2.h;
                if (kpVar6 != null && kpVar6.getTag() != null) {
                    z4 = true;
                }
                if (z2 != z4) {
                    v3bVar2.requestLayout();
                }
                this.Q.f(true);
                return;
            }
            return;
        }
        m91Var.f(false);
    }

    public final void G0() {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        y91 y91Var = this.a0;
        long j10 = 0;
        boolean z = false;
        if (y91Var != null) {
            if (!this.O) {
                if (this.K > 0) {
                    z81[] z81VarArr = new z81[11];
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.j0;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        w91 w91Var = (w91) arrayList.get(i);
                        if (w91Var.a == 11) {
                            int i2 = w91Var.f;
                            boolean[] zArr = this.d;
                            if (i2 < 0) {
                                if (this.P) {
                                    long j11 = w91Var.g;
                                    boolean z2 = zArr[10];
                                    ?? obj = new Object();
                                    obj.c = j11;
                                    obj.b = z2;
                                    z81VarArr[10] = obj;
                                }
                            } else {
                                long j12 = w91Var.g;
                                boolean z3 = zArr[i2];
                                ?? obj2 = new Object();
                                obj2.c = j12;
                                obj2.b = z3;
                                z81VarArr[i2] = obj2;
                            }
                        }
                        i++;
                    }
                    if (System.currentTimeMillis() - this.e0 < 80) {
                        this.a0.n.f(true, 0.0f);
                    }
                    this.a0.e(this.K, true, z81VarArr);
                } else {
                    y91Var.e(0L, true, new z81[0]);
                }
            } else {
                y91Var.e(-1L, true, new z81[0]);
            }
        }
        s91 s91Var = this.c0;
        if (s91Var != null && !this.O) {
            ba1 ba1Var = s91Var.d;
            boolean[] zArr2 = ba1Var.d;
            if (zArr2[0]) {
                j = ba1Var.y;
            } else {
                j = 0;
            }
            if (zArr2[1]) {
                j2 = ba1Var.H;
            } else {
                j2 = 0;
            }
            long j13 = j + j2;
            if (zArr2[2]) {
                j3 = ba1Var.r;
            } else {
                j3 = 0;
            }
            long j14 = j13 + j3;
            if (zArr2[3]) {
                j4 = ba1Var.x;
            } else {
                j4 = 0;
            }
            long j15 = j14 + j4;
            if (zArr2[4]) {
                j5 = ba1Var.s;
            } else {
                j5 = 0;
            }
            long j16 = j15 + j5;
            if (zArr2[5]) {
                j6 = ba1Var.w;
            } else {
                j6 = 0;
            }
            long j17 = j16 + j6;
            if (zArr2[6]) {
                j7 = ba1Var.J;
            } else {
                j7 = 0;
            }
            long j18 = j17 + j7;
            if (zArr2[7]) {
                j8 = ba1Var.f;
            } else {
                j8 = 0;
            }
            long j19 = j18 + j8;
            if (zArr2[8]) {
                j9 = ba1Var.n;
            } else {
                j9 = 0;
            }
            long j20 = j19 + j9;
            if (zArr2[9]) {
                j10 = ba1Var.I;
            }
            long j21 = j20 + j10;
            ArrayList arrayList2 = ba1Var.j0;
            int i3 = 0;
            while (true) {
                if (i3 < arrayList2.size()) {
                    w91 w91Var2 = (w91) arrayList2.get(i3);
                    if (w91Var2.a == 11) {
                        int i4 = w91Var2.f;
                        if (i4 < 0) {
                            i4 = zArr2.length - 1;
                        }
                        if (!zArr2[i4]) {
                            break;
                        }
                    }
                    i3++;
                } else {
                    z = true;
                    break;
                }
            }
            s91Var.a(j21, z);
        }
    }

    public final void H0() {
        float f;
        View view = this.S;
        if (view == null) {
            return;
        }
        ep0 ep0Var = this.W;
        float f2 = 0.0f;
        if (ep0Var == null) {
            f = 0.0f;
        } else {
            f = ep0Var.e;
        }
        ep0 ep0Var2 = this.X;
        if (ep0Var2 != null) {
            f2 = ep0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * a.getCurrentActionBarHeight()) - ((1.0f - f2) * cn.M(44.0f)));
    }

    public final void I0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba1.I0(boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.H6));
        hashSet.add(Integer.valueOf(d7c.G6));
        hashSet.add(Integer.valueOf(d7c.Ej));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        this.simpleActionBar.setTitle(uo6.M0(2131744269, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 15));
        this.simpleActionBar.C().b(1, 0, uo6.M0(2131752592, null), null, 0, null).getTextView().setTextColor(d7c.v0(null, d7c.xi, false));
        c8 e = this.simpleActionBar.F().a(2, 2131231253).e(3, 2131232123, uo6.M0(2131751999, null));
        this.g0 = e;
        int i = d7c.j7;
        e.setIconColor(d7c.v0(null, i, false));
        this.g0.setTextColor(d7c.v0(null, d7c.k7, false));
        this.g0.i(0.12f, i);
        boolean z = e41.a;
        if (this.g0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) uo6.M0(2131751999, null));
            this.g0.setText(spannableStringBuilder);
        }
        this.a = new z91(this, context, (byte) 0);
        s2b s2bVar = new s2b(context);
        this.f0 = s2bVar;
        s2bVar.setDebugLoggingEnabled(true);
        this.f0.setCommonInsetsManagedExternally(true);
        this.f0.setGeometry(new m3a(this, (byte) 14));
        s2b s2bVar2 = this.f0;
        this.fragmentView = s2bVar2;
        f8c.h(d7c.U6, null, s2bVar2);
        ew ewVar = new ew((byte) 3, context, this);
        this.b = ewVar;
        ewVar.z1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        ew ewVar2 = this.b;
        s2b s2bVar3 = this.f0;
        s2bVar3.getClass();
        ewVar2.setLayoutManager(new bk2((Object) s2bVar3, (byte) 5));
        this.f0.v(this.b, new g91(this, (byte) 2));
        this.b.setAdapter(this.a);
        l91 l91Var = new l91(this);
        l91Var.n(350L);
        k93 k93Var = k93.h;
        l91Var.o(k93Var);
        l91Var.C = false;
        l91Var.m = false;
        this.b.setItemAnimator(l91Var);
        this.b.setOnItemClickListener(new g91(this, (byte) 3));
        this.b.l(new x(this, (byte) 12));
        View view = new View(context);
        this.S = view;
        s2bVar2.addView(view, eff.e(-1, 0, 48));
        this.W = new ep0(0, new g91(this, (byte) 4), k93Var, 380L, false);
        this.X = new ep0(1, new g91(this, (byte) 5), k93Var, 380L, false);
        H0();
        getBaseSimpleGlass().j(s2bVar2, this.b, this.simpleActionBar, this.resourceProvider);
        m91 m91Var = new m91(this, context, this, this.glassEngine, this.f0);
        this.Q = m91Var;
        m91Var.H = true;
        FrameLayout frameLayout = m91Var.c;
        cn.F2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.R = frameLayout;
        ho0 c = getBaseSimpleGlass().c.c(this.R, null, false);
        c.q(che.m(this.resourceProvider));
        c.r(cn.M(9.66f));
        c.s(cn.M(18.0f));
        frameLayout.setBackground(c);
        s2b s2bVar4 = this.f0;
        m91 m91Var2 = this.Q;
        o4d viewPager = m91Var2.getViewPager();
        m91 m91Var3 = this.Q;
        Objects.requireNonNull(m91Var3);
        s2bVar4.y(m91Var2, viewPager, new wg0(m91Var3, (byte) 24));
        this.f0.z(this.R);
        this.R.setLayoutParams(eff.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.R.bringToFront();
        this.Q.setDelegate(new ob5(this));
        this.Q.setCacheModel(this.h0);
        wg0 wg0Var = new wg0(s2bVar2, (byte) 23);
        getBaseSimpleGlass().p = new yi0(this, wg0Var, (byte) 3);
        this.S.setBackground(getBaseSimpleGlass().b(this.S));
        this.simpleActionBar.setBackground(null);
        C0(this.T, this.U);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.U4) {
            try {
                ef efVar = this.c;
                if (efVar != null) {
                    efVar.dismiss();
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = qs7.a0(this.currentAccount).S();
                if (this.g0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) uo6.M0(2131751999, null));
                    this.g0.setText(spannableStringBuilder);
                }
                I0(true);
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        m30 m30Var = new m30(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.b, 16, new Class[]{u5c.class, m5b.class, wnb.class, tr5.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        arrayList.add(new h8c(this.b, 0, new Class[]{wnb.class}, new String[]{"paintFill"}, (Drawable[]) null, (g8c) null, d7c.Cj));
        int i = d7c.s6;
        arrayList.add(new h8c(this.b, 0, new Class[]{wnb.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, d7c.b5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Qj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Rj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Sj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Tj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Uj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Vj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Wj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Xj));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.k0) {
            return super.isLightStatusBar();
        }
        if (cn.B(d7c.v0(null, d7c.U6, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        s2b s2bVar;
        if (this.Q == null || motionEvent == null || (s2bVar = this.f0) == null || !s2bVar.c() || this.f0.o(motionEvent.getX(), motionEvent.getY()) || this.Q.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    public final void m0(u91 u91Var, kf5[] kf5VarArr, fa1 fa1Var) {
        v91 v91Var;
        HashSet hashSet;
        long j;
        char c;
        long j2;
        kf5 kf5Var;
        ef efVar = new ef(3, null, getParentActivity());
        efVar.m0 = false;
        efVar.r(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.K;
        int i = 0;
        while (i < 8) {
            if ((kf5VarArr != null && ((kf5Var = kf5VarArr[i]) == null || !kf5Var.b)) || (v91Var = (v91) u91Var.d.get(i)) == null) {
                hashSet = hashSet2;
            } else {
                hashSet2.addAll(v91Var.b);
                hashSet = hashSet2;
                long j4 = u91Var.c;
                long j5 = v91Var.a;
                u91Var.c = j4 - j5;
                this.K -= j5;
                this.M += j5;
                u91Var.d.delete(i);
                if (i == 0) {
                    this.y -= v91Var.a;
                } else if (i == 1) {
                    this.H -= v91Var.a;
                } else if (i == 2) {
                    this.r -= v91Var.a;
                } else if (i == 3) {
                    this.x -= v91Var.a;
                } else if (i == 4) {
                    this.s -= v91Var.a;
                } else if (i == 5) {
                    this.J -= v91Var.a;
                } else {
                    char c2 = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < v91Var.b.size()) {
                            ea1 ea1Var = (ea1) v91Var.b.get(i2);
                            String absolutePath = ((ea1) v91Var.b.get(i2)).a.getAbsolutePath();
                            if (B0(6, absolutePath)) {
                                c = c2;
                            } else if (B0(0, absolutePath) || B0(100, absolutePath)) {
                                c = 0;
                            } else if (B0(2, absolutePath) || B0(101, absolutePath)) {
                                c = 1;
                            } else {
                                c = 6;
                            }
                            int i3 = i2;
                            if (c == c2) {
                                j2 = j3;
                                this.w -= ea1Var.c;
                            } else {
                                j2 = j3;
                                if (c == 0) {
                                    this.y -= ea1Var.c;
                                } else if (c == 1) {
                                    this.H -= ea1Var.c;
                                } else {
                                    this.f -= ea1Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c2 = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= v91Var.a;
                        i++;
                        hashSet2 = hashSet;
                        j3 = j;
                    }
                }
            }
            j = j3;
            i++;
            hashSet2 = hashSet;
            j3 = j;
        }
        HashSet hashSet3 = hashSet2;
        long j6 = j3;
        if (u91Var.d.size() == 0) {
            this.h0.b.remove(u91Var);
        }
        I0(true);
        if (fa1Var != null) {
            Iterator it = fa1Var.j.iterator();
            while (it.hasNext()) {
                ea1 ea1Var2 = (ea1) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(ea1Var2)) {
                    long j7 = this.K;
                    long j8 = ea1Var2.c;
                    this.K = j7 - j8;
                    this.M += j8;
                    hashSet4.add(ea1Var2);
                    u91Var.b(ea1Var2);
                    byte b = ea1Var2.d;
                    if (b == 0) {
                        this.y -= ea1Var2.c;
                    } else if (b == 1) {
                        this.H -= ea1Var2.c;
                    } else if (b == 2) {
                        this.r -= ea1Var2.c;
                    } else if (b == 3) {
                        this.x -= ea1Var2.c;
                    } else if (b == 4) {
                        this.s -= ea1Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            ea1 ea1Var3 = (ea1) it2.next();
            fa1 fa1Var2 = this.h0;
            if (fa1Var2.j.remove(ea1Var3)) {
                fa1Var2.k -= ea1Var3.c;
            }
            ArrayList e = fa1Var2.e(ea1Var3.d);
            if (e != null) {
                e.remove(ea1Var3);
            }
        }
        u51 Q = b61.b0(this).Q(2131624068, 36, uo6.a0(null, null, 2131752588, cn.j0(j6 - this.K, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        zk4 zk4Var = getFileLoader().d;
        zk4Var.getClass();
        zk4Var.i(new h34(zk4Var, arrayList, (byte) 26));
        getFileLoader().c();
        getFileLoader().getClass();
        mk4.N.b(new jy0(this, arrayList, efVar, (byte) 8));
    }

    public final void n0(defpackage.o r25, defpackage.q91 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba1.n0(o, q91):void");
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = uo6.M0(2131748410, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) uo6.M0(2131748412, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        jz6.u("LocalDatabaseClearText2", null, 2131748411, new Object[]{cn.j0(this.e, false, false)}, spannableStringBuilder);
        efVar.X = spannableStringBuilder;
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.j(uo6.M0(2131752592, null), new r71((byte) 1, this, z));
        showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            f8c.X(textView, d7c.k7, null);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        fa1 fa1Var = this.h0;
        if (fa1Var != null && !fa1Var.j.isEmpty()) {
            if (z) {
                this.h0.d();
                m91 m91Var = this.Q;
                if (m91Var != null) {
                    m91Var.f(false);
                    this.Q.e();
                }
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        l0 = false;
        getNotificationCenter().b(this, v28.U4);
        this.e = qs7.a0(this.currentAccount).S();
        Utilities.e.b(new f91(this, (byte) 2));
        this.e0 = System.currentTimeMillis();
        I0(false);
        G0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v28.U4);
        try {
            ef efVar = this.c;
            if (efVar != null) {
                efVar.dismiss();
            }
        } catch (Exception unused) {
        }
        this.c = null;
        l0 = true;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        C0(i2, i4);
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        vd0 vd0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 30 && (vd0Var = FilesMigrationService.e) != null) {
                vd0Var.z0();
            }
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.a.f();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            c8 c8Var = this.g0;
            if (c8Var != null) {
                c8Var.setIconColor(d7c.v0(null, d7c.j7, false));
            }
            pl3 pl3Var = this.d0;
            if (pl3Var != null) {
                pl3Var.o0(d7c.v0(null, d7c.b5, false));
            }
            try {
                c8 c8Var2 = this.g0;
                if (c8Var2 != null) {
                    c8Var2.setTextColor(d7c.v0(null, d7c.k7, false));
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.k0) {
            this.k0 = true;
            v28.e().k(v28.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0() {
        if (this.h0.j.size() != 0 && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = uo6.M0(2131752021, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131752018, null);
            alertDialog$Builder.j(uo6.M0(2131752024, null), new g91(this, (byte) 0));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                f8c.X(textView, d7c.k7, null);
            }
        }
    }

    public final void r0(File file, int i, LongSparseArray longSparseArray, fa1 fa1Var) {
        File[] listFiles;
        int i2;
        if (file != null && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (!l0) {
                    if (file2.isDirectory()) {
                        r0(file2, i, longSparseArray, fa1Var);
                    } else if (!file2.getName().equals(".nomedia")) {
                        yk4 f = getFileLoader().d.f(file2, null);
                        String lowerCase = file2.getName().toLowerCase();
                        if (!lowerCase.endsWith(".mp3") && !lowerCase.endsWith(".m4a")) {
                            i2 = i;
                        } else {
                            i2 = 3;
                        }
                        ea1 ea1Var = new ea1(file2);
                        long length = file2.length();
                        ea1Var.c = length;
                        byte b = i2;
                        if (f != null) {
                            ea1Var.b = f.a;
                            ea1Var.g = f.b;
                            int i3 = f.c;
                            ea1Var.h = i3;
                            b = i2;
                            if (i3 == 23) {
                                b = i2;
                                if (length > 0) {
                                    b = 7;
                                }
                            }
                        }
                        ea1Var.d = b;
                        long j = ea1Var.b;
                        if (j != 0) {
                            u91 u91Var = (u91) longSparseArray.get(j, null);
                            u91 u91Var2 = u91Var;
                            if (u91Var == null) {
                                u91 u91Var3 = new u91(ea1Var.b);
                                longSparseArray.put(ea1Var.b, u91Var3);
                                u91Var2 = u91Var3;
                            }
                            u91Var2.a(ea1Var, b);
                        }
                        if (b != 6) {
                            fa1Var.e(b).add(ea1Var);
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final boolean w0() {
        int i;
        boolean[] zArr = this.d;
        int length = zArr.length;
        boolean[] zArr2 = new boolean[length];
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.j0;
            if (i2 >= arrayList.size()) {
                break;
            }
            w91 w91Var = (w91) arrayList.get(i2);
            if (w91Var.a == 11 && !w91Var.i && (i = w91Var.f) >= 0) {
                zArr2[i] = true;
            }
            i2++;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (!zArr2[i3] && !zArr[i3]) {
                return false;
            }
        }
        return true;
    }

    public final void x0(ef efVar) {
        mk4.I(this.currentAccount).j();
        try {
            efVar.dismiss();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void y0(boolean z, long j, q91 q91Var) {
        if (z) {
            sz5.z().f();
        }
        try {
            ef efVar = this.c;
            if (efVar != null) {
                efVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        getMediaDataController().D0.b();
        cn.h3(new jv(this, j, (byte) 5), 150L);
        i57.e0(this.currentAccount).x(true);
        zk4 zk4Var = getFileLoader().d;
        zk4Var.d();
        zk4Var.a.b(new f91(this, (byte) 1));
        q91Var.run();
    }

    public final void z0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        ef efVar = new ef(3, null, getParentActivity());
        this.c = efVar;
        efVar.m0 = false;
        efVar.r(500L);
        cq7 w1 = cq7.w1(this.currentAccount);
        w1.L1.b();
        w1.H1.b();
        w1.I1.b();
        w1.J1.b();
        w1.K1.b();
        if (z) {
            qs7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new oq7(messagesStorage, (byte) 19));
            return;
        }
        qs7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.a.b(new oq7(messagesStorage2, (byte) 23));
    }
}
