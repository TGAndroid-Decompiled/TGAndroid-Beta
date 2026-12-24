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
public final class da1 extends e implements f38 {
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
    public o91 Q;
    public FrameLayout R;
    public View S;
    public int T;
    public int U;
    public int V;
    public fp0 W;
    public fp0 X;
    public int[] Y;
    public float[] Z;
    public ba1 a;
    public aa1 a0;
    public ew b;
    public q91 b0;
    public ef c;
    public u91 c0;
    public final boolean[] d;
    public rl3 d0;
    public long e;
    public long e0;
    public long f;
    public s3b f0;
    public c8 g0;
    public long h;
    public ha1 h0;
    public final ArrayList i0;
    public final ArrayList j0;
    public boolean k0;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;
    public long y;

    public da1() {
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
        if (str != null && ok4.k(i) != null) {
            return str.contains(ok4.k(i).getAbsolutePath());
        }
        return false;
    }

    public static v4b g0(da1 da1Var) {
        return da1Var.simpleActionBar;
    }

    public static v4b h0(da1 da1Var) {
        return da1Var.simpleActionBar;
    }

    public static v4b i0(da1 da1Var) {
        return da1Var.simpleActionBar;
    }

    public static v4b j0(da1 da1Var) {
        return da1Var.simpleActionBar;
    }

    public static void k0(kyc kycVar) {
        Long l = n0;
        if (l != null) {
            kycVar.a(l);
            if (System.currentTimeMillis() - m0 < 5000) {
                return;
            }
        }
        Utilities.f.b(new iq0(kycVar, (byte) 3));
    }

    public static void l0(java.lang.String r12, int r13, int[] r14, defpackage.l91 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da1.l0(java.lang.String, int, int[], l91):void");
    }

    public static int q0(int r12, java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da1.q0(int, java.lang.String):int");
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

    public static void t0(pc2 pc2Var) {
        Long l;
        Long l2 = o0;
        if (l2 != null && (l = p0) != null) {
            pc2Var.a(l2, l);
        } else {
            Utilities.f.b(new qu0(pc2Var, (byte) 16));
        }
    }

    public static long u0(File file, int i) {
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
                s3b s3bVar = this.f0;
                s3bVar.C();
                s3bVar.requestLayout();
                s3bVar.invalidate();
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
                y91 y91Var = (y91) arrayList.get(i4);
                if (y91Var.a != 11 || y91Var.i || (i3 = y91Var.f) < 0 || !zArr[i3]) {
                }
            }
            tz0.APP_ERROR.a();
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
                y91 y91Var2 = (y91) arrayList.get(i5);
                if (y91Var2.a == 11 && !y91Var2.i && (i2 = y91Var2.f) >= 0) {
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
                y91 y91Var3 = (y91) arrayList.get(i7);
                if (y91Var3.a == 11 && y91Var3.i && (i = y91Var3.f) >= 0) {
                    zArr[i] = !w0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof jl2) {
                this.b.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    y91 y91Var4 = (y91) arrayList.get(U);
                    if (y91Var4.a == 11) {
                        int i9 = y91Var4.f;
                        if (i9 < 0) {
                            ((jl2) childAt).c(!w0, true);
                        } else {
                            ((jl2) childAt).c(zArr[i9], true);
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
        o91 o91Var = this.Q;
        boolean z4 = false;
        if (size > 0) {
            if (o91Var != null) {
                boolean isEmpty = this.h0.l.isEmpty();
                ha1 ha1Var = this.h0;
                if (!isEmpty) {
                    ArrayList arrayList = ha1Var.b;
                    int size2 = arrayList.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        w91 w91Var = (w91) obj;
                        if (this.h0.l.contains(Long.valueOf(w91Var.a))) {
                            i += w91Var.b;
                        }
                    }
                    int size3 = this.h0.j.size() - i;
                    ha1 ha1Var2 = this.h0;
                    if (size3 > 0) {
                        G = yz6.m(xo6.G(ha1Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size())), ", ", xo6.G(size3, "Files", Integer.valueOf(size3)));
                    } else {
                        G = xo6.G(ha1Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size()));
                    }
                } else {
                    G = xo6.G(ha1Var.j.size(), "Files", Integer.valueOf(this.h0.j.size()));
                }
                String j0 = cn.j0(this.h0.k, false, false);
                v4b v4bVar = this.simpleActionBar;
                boolean z5 = xo6.a0;
                v4bVar.B();
                kp kpVar = v4bVar.f;
                if (!z5 && v4bVar.N() && v4bVar.R) {
                    z = true;
                } else {
                    z = false;
                }
                kpVar.c(j0, z, true);
                v4b v4bVar2 = this.simpleActionBar;
                boolean z6 = xo6.a0;
                v4bVar2.B();
                if (v4bVar2.h == null) {
                    if (!TextUtils.isEmpty(G)) {
                        kp kpVar2 = new kp(v4bVar2.getContext(), true, true, true);
                        v4bVar2.h = kpVar2;
                        kpVar2.setTextSize(cn.M(14.0f));
                        v4bVar2.h.setTextColor(v4bVar2.t0);
                        v4bVar2.h.setGravity(19);
                        v4bVar2.h.setEllipsizeByGradient(true);
                        v4bVar2.h.b(0.35f, 320L, m93.h);
                        v4bVar2.addView(v4bVar2.h, v4bVar2.indexOfChild(v4bVar2.b), mgf.e(-1, 18, 51));
                        v4bVar2.s();
                    }
                    this.Q.f(true);
                    return;
                }
                kp kpVar3 = v4bVar2.h;
                if (kpVar3 != null && kpVar3.getTag() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                kp kpVar4 = v4bVar2.h;
                if (!z6 && v4bVar2.N() && v4bVar2.R) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                kpVar4.c(G, z3, true);
                kp kpVar5 = v4bVar2.h;
                if (TextUtils.isEmpty(G)) {
                    num = null;
                } else {
                    num = 1;
                }
                kpVar5.setTag(num);
                kp kpVar6 = v4bVar2.h;
                if (kpVar6 != null && kpVar6.getTag() != null) {
                    z4 = true;
                }
                if (z2 != z4) {
                    v4bVar2.requestLayout();
                }
                this.Q.f(true);
                return;
            }
            return;
        }
        o91Var.f(false);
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
        aa1 aa1Var = this.a0;
        long j10 = 0;
        boolean z = false;
        if (aa1Var != null) {
            if (!this.O) {
                if (this.K > 0) {
                    b91[] b91VarArr = new b91[11];
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.j0;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        y91 y91Var = (y91) arrayList.get(i);
                        if (y91Var.a == 11) {
                            int i2 = y91Var.f;
                            boolean[] zArr = this.d;
                            if (i2 < 0) {
                                if (this.P) {
                                    long j11 = y91Var.g;
                                    boolean z2 = zArr[10];
                                    ?? obj = new Object();
                                    obj.c = j11;
                                    obj.b = z2;
                                    b91VarArr[10] = obj;
                                }
                            } else {
                                long j12 = y91Var.g;
                                boolean z3 = zArr[i2];
                                ?? obj2 = new Object();
                                obj2.c = j12;
                                obj2.b = z3;
                                b91VarArr[i2] = obj2;
                            }
                        }
                        i++;
                    }
                    if (System.currentTimeMillis() - this.e0 < 80) {
                        this.a0.n.f(true, 0.0f);
                    }
                    this.a0.e(this.K, true, b91VarArr);
                } else {
                    aa1Var.e(0L, true, new b91[0]);
                }
            } else {
                aa1Var.e(-1L, true, new b91[0]);
            }
        }
        u91 u91Var = this.c0;
        if (u91Var != null && !this.O) {
            da1 da1Var = u91Var.d;
            boolean[] zArr2 = da1Var.d;
            if (zArr2[0]) {
                j = da1Var.y;
            } else {
                j = 0;
            }
            if (zArr2[1]) {
                j2 = da1Var.H;
            } else {
                j2 = 0;
            }
            long j13 = j + j2;
            if (zArr2[2]) {
                j3 = da1Var.r;
            } else {
                j3 = 0;
            }
            long j14 = j13 + j3;
            if (zArr2[3]) {
                j4 = da1Var.x;
            } else {
                j4 = 0;
            }
            long j15 = j14 + j4;
            if (zArr2[4]) {
                j5 = da1Var.s;
            } else {
                j5 = 0;
            }
            long j16 = j15 + j5;
            if (zArr2[5]) {
                j6 = da1Var.w;
            } else {
                j6 = 0;
            }
            long j17 = j16 + j6;
            if (zArr2[6]) {
                j7 = da1Var.J;
            } else {
                j7 = 0;
            }
            long j18 = j17 + j7;
            if (zArr2[7]) {
                j8 = da1Var.f;
            } else {
                j8 = 0;
            }
            long j19 = j18 + j8;
            if (zArr2[8]) {
                j9 = da1Var.n;
            } else {
                j9 = 0;
            }
            long j20 = j19 + j9;
            if (zArr2[9]) {
                j10 = da1Var.I;
            }
            long j21 = j20 + j10;
            ArrayList arrayList2 = da1Var.j0;
            int i3 = 0;
            while (true) {
                if (i3 < arrayList2.size()) {
                    y91 y91Var2 = (y91) arrayList2.get(i3);
                    if (y91Var2.a == 11) {
                        int i4 = y91Var2.f;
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
            u91Var.a(j21, z);
        }
    }

    public final void H0() {
        float f;
        View view = this.S;
        if (view == null) {
            return;
        }
        fp0 fp0Var = this.W;
        float f2 = 0.0f;
        if (fp0Var == null) {
            f = 0.0f;
        } else {
            f = fp0Var.e;
        }
        fp0 fp0Var2 = this.X;
        if (fp0Var2 != null) {
            f2 = fp0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * a.getCurrentActionBarHeight()) - ((1.0f - f2) * cn.M(44.0f)));
    }

    public final void I0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da1.I0(boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.C6));
        hashSet.add(Integer.valueOf(l8c.H6));
        hashSet.add(Integer.valueOf(l8c.G6));
        hashSet.add(Integer.valueOf(l8c.Ej));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        this.simpleActionBar.setTitle(xo6.M0(2131744266, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 15));
        this.simpleActionBar.B().b(1, 0, xo6.M0(2131752592, null), null, 0, null).getTextView().setTextColor(l8c.v0(null, l8c.xi, false));
        c8 e = this.simpleActionBar.E().a(2, 2131231253).e(3, 2131232123, xo6.M0(2131751999, null));
        this.g0 = e;
        int i = l8c.j7;
        e.setIconColor(l8c.v0(null, i, false));
        this.g0.setTextColor(l8c.v0(null, l8c.k7, false));
        this.g0.i(0.12f, i);
        boolean z = g41.a;
        if (this.g0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) xo6.M0(2131751999, null));
            this.g0.setText(spannableStringBuilder);
        }
        this.a = new ba1(this, context, (byte) 0);
        s3b s3bVar = new s3b(context);
        this.f0 = s3bVar;
        s3bVar.setDebugLoggingEnabled(true);
        this.f0.setCommonInsetsManagedExternally(true);
        this.f0.setGeometry(new n4a(this, (byte) 14));
        s3b s3bVar2 = this.f0;
        this.fragmentView = s3bVar2;
        n9c.h(l8c.U6, null, s3bVar2);
        ew ewVar = new ew((byte) 3, context, this);
        this.b = ewVar;
        ewVar.z1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        ew ewVar2 = this.b;
        s3b s3bVar3 = this.f0;
        s3bVar3.getClass();
        ewVar2.setLayoutManager(new dk2((Object) s3bVar3, (byte) 5));
        this.f0.v(this.b, new i91(this, (byte) 2));
        this.b.setAdapter(this.a);
        n91 n91Var = new n91(this);
        n91Var.n(350L);
        m93 m93Var = m93.h;
        n91Var.o(m93Var);
        n91Var.C = false;
        n91Var.m = false;
        this.b.setItemAnimator(n91Var);
        this.b.setOnItemClickListener(new i91(this, (byte) 3));
        this.b.l(new x(this, (byte) 12));
        View view = new View(context);
        this.S = view;
        s3bVar2.addView(view, mgf.e(-1, 0, 48));
        this.W = new fp0(0, new i91(this, (byte) 4), m93Var, 380L, false);
        this.X = new fp0(1, new i91(this, (byte) 5), m93Var, 380L, false);
        H0();
        getBaseSimpleGlass().j(s3bVar2, this.b, this.simpleActionBar, this.resourceProvider);
        o91 o91Var = new o91(this, context, this, this.glassEngine, this.f0);
        this.Q = o91Var;
        o91Var.H = true;
        FrameLayout frameLayout = o91Var.c;
        cn.F2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.R = frameLayout;
        io0 c = getBaseSimpleGlass().c.c(this.R, null, false);
        c.q(fie.m(this.resourceProvider));
        c.r(cn.M(9.66f));
        c.s(cn.M(18.0f));
        frameLayout.setBackground(c);
        s3b s3bVar4 = this.f0;
        o91 o91Var2 = this.Q;
        z5d viewPager = o91Var2.getViewPager();
        o91 o91Var3 = this.Q;
        Objects.requireNonNull(o91Var3);
        s3bVar4.y(o91Var2, viewPager, new wg0(o91Var3, (byte) 24));
        this.f0.z(this.R);
        this.R.setLayoutParams(mgf.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.R.bringToFront();
        this.Q.setDelegate(new qb5(this));
        this.Q.setCacheModel(this.h0);
        wg0 wg0Var = new wg0(s3bVar2, (byte) 23);
        getBaseSimpleGlass().p = new yi0(this, wg0Var, (byte) 3);
        this.S.setBackground(getBaseSimpleGlass().b(this.S));
        this.simpleActionBar.setBackground(null);
        C0(this.T, this.U);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.U4) {
            try {
                ef efVar = this.c;
                if (efVar != null) {
                    efVar.dismiss();
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = et7.a0(this.currentAccount).S();
                if (this.g0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) xo6.M0(2131751999, null));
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
        arrayList.add(new p9c(this.b, 16, new Class[]{b7c.class, l6b.class, vob.class, xr5.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        arrayList.add(new p9c(this.b, 0, new Class[]{vob.class}, new String[]{"paintFill"}, (Drawable[]) null, (o9c) null, l8c.Cj));
        int i = l8c.s6;
        arrayList.add(new p9c(this.b, 0, new Class[]{vob.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, l8c.b5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Qj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Rj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Sj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Tj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Uj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Vj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Wj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Xj));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.k0) {
            return super.isLightStatusBar();
        }
        if (cn.B(l8c.v0(null, l8c.U6, false)) <= 0.721f) {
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
        s3b s3bVar;
        if (this.Q == null || motionEvent == null || (s3bVar = this.f0) == null || !s3bVar.c() || this.f0.o(motionEvent.getX(), motionEvent.getY()) || this.Q.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    public final void m0(w91 w91Var, of5[] of5VarArr, ha1 ha1Var) {
        x91 x91Var;
        HashSet hashSet;
        long j;
        char c;
        long j2;
        of5 of5Var;
        ef efVar = new ef(3, null, getParentActivity());
        efVar.m0 = false;
        efVar.r(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.K;
        int i = 0;
        while (i < 8) {
            if ((of5VarArr != null && ((of5Var = of5VarArr[i]) == null || !of5Var.b)) || (x91Var = (x91) w91Var.d.get(i)) == null) {
                hashSet = hashSet2;
            } else {
                hashSet2.addAll(x91Var.b);
                hashSet = hashSet2;
                long j4 = w91Var.c;
                long j5 = x91Var.a;
                w91Var.c = j4 - j5;
                this.K -= j5;
                this.M += j5;
                w91Var.d.delete(i);
                if (i == 0) {
                    this.y -= x91Var.a;
                } else if (i == 1) {
                    this.H -= x91Var.a;
                } else if (i == 2) {
                    this.r -= x91Var.a;
                } else if (i == 3) {
                    this.x -= x91Var.a;
                } else if (i == 4) {
                    this.s -= x91Var.a;
                } else if (i == 5) {
                    this.J -= x91Var.a;
                } else {
                    char c2 = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < x91Var.b.size()) {
                            ga1 ga1Var = (ga1) x91Var.b.get(i2);
                            String absolutePath = ((ga1) x91Var.b.get(i2)).a.getAbsolutePath();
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
                                this.w -= ga1Var.c;
                            } else {
                                j2 = j3;
                                if (c == 0) {
                                    this.y -= ga1Var.c;
                                } else if (c == 1) {
                                    this.H -= ga1Var.c;
                                } else {
                                    this.f -= ga1Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c2 = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= x91Var.a;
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
        if (w91Var.d.size() == 0) {
            this.h0.b.remove(w91Var);
        }
        I0(true);
        if (ha1Var != null) {
            Iterator it = ha1Var.j.iterator();
            while (it.hasNext()) {
                ga1 ga1Var2 = (ga1) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(ga1Var2)) {
                    long j7 = this.K;
                    long j8 = ga1Var2.c;
                    this.K = j7 - j8;
                    this.M += j8;
                    hashSet4.add(ga1Var2);
                    w91Var.b(ga1Var2);
                    byte b = ga1Var2.d;
                    if (b == 0) {
                        this.y -= ga1Var2.c;
                    } else if (b == 1) {
                        this.H -= ga1Var2.c;
                    } else if (b == 2) {
                        this.r -= ga1Var2.c;
                    } else if (b == 3) {
                        this.x -= ga1Var2.c;
                    } else if (b == 4) {
                        this.s -= ga1Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            ga1 ga1Var3 = (ga1) it2.next();
            ha1 ha1Var2 = this.h0;
            if (ha1Var2.j.remove(ga1Var3)) {
                ha1Var2.k -= ga1Var3.c;
            }
            ArrayList e = ha1Var2.e(ga1Var3.d);
            if (e != null) {
                e.remove(ga1Var3);
            }
        }
        w51 Q = d61.b0(this).Q(2131624068, 36, xo6.a0(null, null, 2131752588, cn.j0(j6 - this.K, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        bl4 bl4Var = getFileLoader().d;
        bl4Var.getClass();
        bl4Var.i(new j34(bl4Var, arrayList, (byte) 26));
        getFileLoader().c();
        getFileLoader().getClass();
        ok4.N.b(new ky0(this, arrayList, efVar, (byte) 8));
    }

    public final void n0(defpackage.o r25, defpackage.s91 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da1.n0(o, s91):void");
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xo6.M0(2131748407, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) xo6.M0(2131748409, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        yz6.t("LocalDatabaseClearText2", null, 2131748408, new Object[]{cn.j0(this.e, false, false)}, spannableStringBuilder);
        efVar.X = spannableStringBuilder;
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.j(xo6.M0(2131752592, null), new t71((byte) 1, this, z));
        showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            n9c.X(textView, l8c.k7, null);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        ha1 ha1Var = this.h0;
        if (ha1Var != null && !ha1Var.j.isEmpty()) {
            if (z) {
                this.h0.d();
                o91 o91Var = this.Q;
                if (o91Var != null) {
                    o91Var.f(false);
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
        getNotificationCenter().b(this, j38.U4);
        this.e = et7.a0(this.currentAccount).S();
        Utilities.e.b(new h91(this, (byte) 2));
        this.e0 = System.currentTimeMillis();
        I0(false);
        G0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, j38.U4);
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
                c8Var.setIconColor(l8c.v0(null, l8c.j7, false));
            }
            rl3 rl3Var = this.d0;
            if (rl3Var != null) {
                rl3Var.o0(l8c.v0(null, l8c.b5, false));
            }
            try {
                c8 c8Var2 = this.g0;
                if (c8Var2 != null) {
                    c8Var2.setTextColor(l8c.v0(null, l8c.k7, false));
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.k0) {
            this.k0 = true;
            j38.e().k(j38.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0() {
        if (this.h0.j.size() != 0 && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = xo6.M0(2131752021, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131752018, null);
            alertDialog$Builder.j(xo6.M0(2131752024, null), new i91(this, (byte) 0));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                n9c.X(textView, l8c.k7, null);
            }
        }
    }

    public final void r0(File file, int i, LongSparseArray longSparseArray, ha1 ha1Var) {
        File[] listFiles;
        int i2;
        if (file != null && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (!l0) {
                    if (file2.isDirectory()) {
                        r0(file2, i, longSparseArray, ha1Var);
                    } else if (!file2.getName().equals(".nomedia")) {
                        al4 f = getFileLoader().d.f(file2, null);
                        String lowerCase = file2.getName().toLowerCase();
                        if (!lowerCase.endsWith(".mp3") && !lowerCase.endsWith(".m4a")) {
                            i2 = i;
                        } else {
                            i2 = 3;
                        }
                        ga1 ga1Var = new ga1(file2);
                        long length = file2.length();
                        ga1Var.c = length;
                        byte b = i2;
                        if (f != null) {
                            ga1Var.b = f.a;
                            ga1Var.g = f.b;
                            int i3 = f.c;
                            ga1Var.h = i3;
                            b = i2;
                            if (i3 == 23) {
                                b = i2;
                                if (length > 0) {
                                    b = 7;
                                }
                            }
                        }
                        ga1Var.d = b;
                        long j = ga1Var.b;
                        if (j != 0) {
                            w91 w91Var = (w91) longSparseArray.get(j, null);
                            w91 w91Var2 = w91Var;
                            if (w91Var == null) {
                                w91 w91Var3 = new w91(ga1Var.b);
                                longSparseArray.put(ga1Var.b, w91Var3);
                                w91Var2 = w91Var3;
                            }
                            w91Var2.a(ga1Var, b);
                        }
                        if (b != 6) {
                            ha1Var.e(b).add(ga1Var);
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
            y91 y91Var = (y91) arrayList.get(i2);
            if (y91Var.a == 11 && !y91Var.i && (i = y91Var.f) >= 0) {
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
        ok4.I(this.currentAccount).j();
        try {
            efVar.dismiss();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void y0(boolean z, long j, s91 s91Var) {
        if (z) {
            wz5.z().f();
        }
        try {
            ef efVar = this.c;
            if (efVar != null) {
                efVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        getMediaDataController().D0.b();
        cn.h3(new jv(this, j, (byte) 5), 150L);
        x57.e0(this.currentAccount).x(true);
        bl4 bl4Var = getFileLoader().d;
        bl4Var.d();
        bl4Var.a.b(new h91(this, (byte) 1));
        s91Var.run();
    }

    public final void z0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        ef efVar = new ef(3, null, getParentActivity());
        this.c = efVar;
        efVar.m0 = false;
        efVar.r(500L);
        pq7 v1 = pq7.v1(this.currentAccount);
        v1.L1.b();
        v1.H1.b();
        v1.I1.b();
        v1.J1.b();
        v1.K1.b();
        if (z) {
            et7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new cr7(messagesStorage, (byte) 19));
            return;
        }
        et7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.a.b(new cr7(messagesStorage2, (byte) 23));
    }
}
