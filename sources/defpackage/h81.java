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
public final class h81 extends e implements ss7 {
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
    public s71 Q;
    public FrameLayout R;
    public View S;
    public int T;
    public int U;
    public int V;
    public zn0 W;
    public zn0 X;
    public int[] Y;
    public float[] Z;
    public f81 a;
    public e81 a0;
    public pv b;
    public u71 b0;
    public bf c;
    public y71 c0;
    public final boolean[] d;
    public xg3 d0;
    public long e;
    public long e0;
    public long f;
    public ona f0;
    public c8 g0;
    public long h;
    public l81 h0;
    public final ArrayList i0;
    public final ArrayList j0;
    public boolean k0;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;
    public long y;

    public h81() {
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

    public static boolean A0(int i, String str) {
        if (str != null && le4.k(i) != null) {
            return str.contains(le4.k(i).getAbsolutePath());
        }
        return false;
    }

    public static poa e0(h81 h81Var) {
        return h81Var.simpleActionBar;
    }

    public static poa f0(h81 h81Var) {
        return h81Var.simpleActionBar;
    }

    public static poa i0(h81 h81Var) {
        return h81Var.simpleActionBar;
    }

    public static poa j0(h81 h81Var) {
        return h81Var.simpleActionBar;
    }

    public static void k0(yjf yjfVar) {
        Long l = n0;
        if (l != null) {
            yjfVar.a(l);
            if (System.currentTimeMillis() - m0 < 5000) {
                return;
            }
        }
        Utilities.f.b(new ap0(yjfVar, (byte) 3));
    }

    public static void l0(java.lang.String r12, int r13, int[] r14, defpackage.p71 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h81.l0(java.lang.String, int, int[], p71):void");
    }

    public static int q0(int r12, java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h81.q0(int, java.lang.String):int");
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

    public static void t0(z82 z82Var) {
        Long l;
        Long l2 = o0;
        if (l2 != null && (l = p0) != null) {
            z82Var.a(l2, l);
        } else {
            Utilities.f.b(new ct0(z82Var, (byte) 16));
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

    public final void B0(int i, int i2) {
        this.T = i;
        this.U = i2;
        pv pvVar = this.b;
        if (pvVar != null) {
            int z = c50.z(48.0f, i, -pm.M(8.0f));
            int z2 = c50.z(48.0f, i2, -pm.M(8.0f));
            pm.A3(pvVar, 0, z, 0, z2);
            pvVar.setPadding(0, ((a.getCurrentActionBarHeight() / 2) + i) - z, 0, i2 - z2);
            View view = this.S;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = pm.M(44.0f) + a.getCurrentActionBarHeight() + i;
                this.S.setLayoutParams(layoutParams);
                H0();
            }
            if (this.f0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.f0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                ona onaVar = this.f0;
                onaVar.C();
                onaVar.requestLayout();
                onaVar.invalidate();
            }
        }
    }

    public final long C0(int i) {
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

    public final void D0(View view) {
        int i;
        int i2;
        int i3;
        boolean v0 = v0();
        boolean[] zArr = this.d;
        ArrayList arrayList = this.j0;
        if (v0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                c81 c81Var = (c81) arrayList.get(i4);
                if (c81Var.a != 11 || c81Var.i || (i3 = c81Var.f) < 0 || !zArr[i3]) {
                }
            }
            dy0.APP_ERROR.a();
            if (view != null) {
                pm.F3(-3.0f, view, null);
                return;
            }
            return;
        }
        if (this.P) {
            int length = zArr.length;
            boolean[] zArr2 = new boolean[length];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                c81 c81Var2 = (c81) arrayList.get(i5);
                if (c81Var2.a == 11 && !c81Var2.i && (i2 = c81Var2.f) >= 0) {
                    zArr2[i2] = true;
                }
            }
            for (int i6 = 0; i6 < length; i6++) {
                if (!zArr2[i6]) {
                    zArr[i6] = !v0;
                }
            }
        } else {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                c81 c81Var3 = (c81) arrayList.get(i7);
                if (c81Var3.a == 11 && c81Var3.i && (i = c81Var3.f) >= 0) {
                    zArr[i] = !v0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof bh2) {
                this.b.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    c81 c81Var4 = (c81) arrayList.get(U);
                    if (c81Var4.a == 11) {
                        int i9 = c81Var4.f;
                        if (i9 < 0) {
                            ((bh2) childAt).c(!v0, true);
                        } else {
                            ((bh2) childAt).c(zArr[i9], true);
                        }
                    }
                }
            }
        }
        F0();
    }

    public final void E0() {
        String G;
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        int size = this.h0.j.size();
        s71 s71Var = this.Q;
        boolean z4 = false;
        if (size > 0) {
            if (s71Var != null) {
                boolean isEmpty = this.h0.l.isEmpty();
                l81 l81Var = this.h0;
                if (!isEmpty) {
                    ArrayList arrayList = l81Var.b;
                    int size2 = arrayList.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        a81 a81Var = (a81) obj;
                        if (this.h0.l.contains(Long.valueOf(a81Var.a))) {
                            i += a81Var.b;
                        }
                    }
                    int size3 = this.h0.j.size() - i;
                    l81 l81Var2 = this.h0;
                    if (size3 > 0) {
                        G = zo6.o(rf6.G(l81Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size())), ", ", rf6.G(size3, "Files", Integer.valueOf(size3)));
                    } else {
                        G = rf6.G(l81Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size()));
                    }
                } else {
                    G = rf6.G(l81Var.j.size(), "Files", Integer.valueOf(this.h0.j.size()));
                }
                String j0 = pm.j0(this.h0.k, false, false);
                poa poaVar = this.simpleActionBar;
                boolean z5 = rf6.a0;
                poaVar.B();
                xo xoVar = poaVar.f;
                if (!z5 && poaVar.N() && poaVar.R) {
                    z = true;
                } else {
                    z = false;
                }
                xoVar.c(j0, z, true);
                poa poaVar2 = this.simpleActionBar;
                boolean z6 = rf6.a0;
                poaVar2.B();
                if (poaVar2.h == null) {
                    if (!TextUtils.isEmpty(G)) {
                        xo xoVar2 = new xo(poaVar2.getContext(), true, true, true);
                        poaVar2.h = xoVar2;
                        xoVar2.setTextSize(pm.M(14.0f));
                        poaVar2.h.setTextColor(poaVar2.t0);
                        poaVar2.h.setGravity(19);
                        poaVar2.h.setEllipsizeByGradient(true);
                        poaVar2.h.b(0.35f, 320L, t43.h);
                        poaVar2.addView(poaVar2.h, poaVar2.indexOfChild(poaVar2.b), g2i.e(-1, 18, 51));
                        poaVar2.t();
                    }
                    this.Q.f(true);
                    return;
                }
                xo xoVar3 = poaVar2.h;
                if (xoVar3 != null && xoVar3.getTag() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xo xoVar4 = poaVar2.h;
                if (!z6 && poaVar2.N() && poaVar2.R) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                xoVar4.c(G, z3, true);
                xo xoVar5 = poaVar2.h;
                if (TextUtils.isEmpty(G)) {
                    num = null;
                } else {
                    num = 1;
                }
                xoVar5.setTag(num);
                xo xoVar6 = poaVar2.h;
                if (xoVar6 != null && xoVar6.getTag() != null) {
                    z4 = true;
                }
                if (z2 != z4) {
                    poaVar2.requestLayout();
                }
                this.Q.f(true);
                return;
            }
            return;
        }
        s71Var.f(false);
    }

    public final void F0() {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        e81 e81Var = this.a0;
        long j10 = 0;
        boolean z = false;
        if (e81Var != null) {
            if (!this.O) {
                if (this.K > 0) {
                    g71[] g71VarArr = new g71[11];
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.j0;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        c81 c81Var = (c81) arrayList.get(i);
                        if (c81Var.a == 11) {
                            int i2 = c81Var.f;
                            boolean[] zArr = this.d;
                            if (i2 < 0) {
                                if (this.P) {
                                    long j11 = c81Var.g;
                                    boolean z2 = zArr[10];
                                    ?? obj = new Object();
                                    obj.c = j11;
                                    obj.b = z2;
                                    g71VarArr[10] = obj;
                                }
                            } else {
                                long j12 = c81Var.g;
                                boolean z3 = zArr[i2];
                                ?? obj2 = new Object();
                                obj2.c = j12;
                                obj2.b = z3;
                                g71VarArr[i2] = obj2;
                            }
                        }
                        i++;
                    }
                    if (System.currentTimeMillis() - this.e0 < 80) {
                        this.a0.n.f(true, 0.0f);
                    }
                    this.a0.e(this.K, true, g71VarArr);
                } else {
                    e81Var.e(0L, true, new g71[0]);
                }
            } else {
                e81Var.e(-1L, true, new g71[0]);
            }
        }
        y71 y71Var = this.c0;
        if (y71Var != null && !this.O) {
            h81 h81Var = y71Var.d;
            boolean[] zArr2 = h81Var.d;
            if (zArr2[0]) {
                j = h81Var.y;
            } else {
                j = 0;
            }
            if (zArr2[1]) {
                j2 = h81Var.H;
            } else {
                j2 = 0;
            }
            long j13 = j + j2;
            if (zArr2[2]) {
                j3 = h81Var.r;
            } else {
                j3 = 0;
            }
            long j14 = j13 + j3;
            if (zArr2[3]) {
                j4 = h81Var.x;
            } else {
                j4 = 0;
            }
            long j15 = j14 + j4;
            if (zArr2[4]) {
                j5 = h81Var.s;
            } else {
                j5 = 0;
            }
            long j16 = j15 + j5;
            if (zArr2[5]) {
                j6 = h81Var.w;
            } else {
                j6 = 0;
            }
            long j17 = j16 + j6;
            if (zArr2[6]) {
                j7 = h81Var.J;
            } else {
                j7 = 0;
            }
            long j18 = j17 + j7;
            if (zArr2[7]) {
                j8 = h81Var.f;
            } else {
                j8 = 0;
            }
            long j19 = j18 + j8;
            if (zArr2[8]) {
                j9 = h81Var.n;
            } else {
                j9 = 0;
            }
            long j20 = j19 + j9;
            if (zArr2[9]) {
                j10 = h81Var.I;
            }
            long j21 = j20 + j10;
            ArrayList arrayList2 = h81Var.j0;
            int i3 = 0;
            while (true) {
                if (i3 < arrayList2.size()) {
                    c81 c81Var2 = (c81) arrayList2.get(i3);
                    if (c81Var2.a == 11) {
                        int i4 = c81Var2.f;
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
            y71Var.a(j21, z);
        }
    }

    public final void H0() {
        float f;
        View view = this.S;
        if (view == null) {
            return;
        }
        zn0 zn0Var = this.W;
        float f2 = 0.0f;
        if (zn0Var == null) {
            f = 0.0f;
        } else {
            f = zn0Var.e;
        }
        zn0 zn0Var2 = this.X;
        if (zn0Var2 != null) {
            f2 = zn0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * a.getCurrentActionBarHeight()) - ((1.0f - f2) * pm.M(44.0f)));
    }

    public final void I0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h81.I0(boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.H6));
        hashSet.add(Integer.valueOf(ave.G6));
        hashSet.add(Integer.valueOf(ave.Ej));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setBackButtonDrawable(new ze0(false));
        this.simpleActionBar.setTitle(rf6.M0(2131744234, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 15));
        this.simpleActionBar.B().b(1, 0, rf6.M0(2131752592, null), null, 0, null).getTextView().setTextColor(ave.v0(null, ave.xi, false));
        c8 e = this.simpleActionBar.E().a(2, 2131231253).e(3, 2131232123, rf6.M0(2131751999, null));
        this.g0 = e;
        int i = ave.j7;
        e.setIconColor(ave.v0(null, i, false));
        this.g0.setTextColor(ave.v0(null, ave.k7, false));
        this.g0.i(0.12f, i);
        boolean z = n21.a;
        if (this.g0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) rf6.M0(2131751999, null));
            this.g0.setText(spannableStringBuilder);
        }
        this.a = new f81(this, context, (byte) 0);
        ona onaVar = new ona(context);
        this.f0 = onaVar;
        onaVar.setDebugLoggingEnabled(true);
        this.f0.setCommonInsetsManagedExternally(true);
        this.f0.setGeometry(new tm6(this, (byte) 11));
        ona onaVar2 = this.f0;
        this.fragmentView = onaVar2;
        bwe.h(ave.U6, null, onaVar2);
        pv pvVar = new pv((byte) 3, context, this);
        this.b = pvVar;
        pvVar.z1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        pv pvVar2 = this.b;
        ona onaVar3 = this.f0;
        onaVar3.getClass();
        pvVar2.setLayoutManager(new wf2((Object) onaVar3, (byte) 5));
        this.f0.v(this.b, new m71(this, (byte) 2));
        this.b.setAdapter(this.a);
        r71 r71Var = new r71(this);
        r71Var.n(350L);
        t43 t43Var = t43.h;
        r71Var.o(t43Var);
        r71Var.C = false;
        r71Var.m = false;
        this.b.setItemAnimator(r71Var);
        this.b.setOnItemClickListener(new m71(this, (byte) 3));
        this.b.l(new x(this, (byte) 12));
        View view = new View(context);
        this.S = view;
        onaVar2.addView(view, g2i.e(-1, 0, 48));
        this.W = new zn0(0, new m71(this, (byte) 4), t43Var, 380L, false);
        this.X = new zn0(1, new m71(this, (byte) 5), t43Var, 380L, false);
        H0();
        getBaseSimpleGlass().j(onaVar2, this.b, this.simpleActionBar, this.resourceProvider);
        s71 s71Var = new s71(this, context, this, this.glassEngine, this.f0);
        this.Q = s71Var;
        s71Var.H = true;
        FrameLayout frameLayout = s71Var.c;
        pm.F2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.R = frameLayout;
        cn0 c = getBaseSimpleGlass().c.c(this.R, null, false);
        c.q(u3h.m(this.resourceProvider));
        c.r(pm.M(9.66f));
        c.s(pm.M(18.0f));
        frameLayout.setBackground(c);
        ona onaVar4 = this.f0;
        s71 s71Var2 = this.Q;
        urf viewPager = s71Var2.getViewPager();
        s71 s71Var3 = this.Q;
        Objects.requireNonNull(s71Var3);
        onaVar4.y(s71Var2, viewPager, new uf0(s71Var3, (byte) 24));
        this.f0.z(this.R);
        this.R.setLayoutParams(g2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.R.bringToFront();
        this.Q.setDelegate(new dig(this));
        this.Q.setCacheModel(this.h0);
        uf0 uf0Var = new uf0(onaVar2, (byte) 23);
        getBaseSimpleGlass().p = new wh0(this, uf0Var, (byte) 3);
        this.S.setBackground(getBaseSimpleGlass().b(this.S));
        this.simpleActionBar.setBackground(null);
        B0(this.T, this.U);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.U4) {
            try {
                bf bfVar = this.c;
                if (bfVar != null) {
                    bfVar.dismiss();
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = wi7.c0(this.currentAccount).U();
                if (this.g0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) rf6.M0(2131751999, null));
                    this.g0.setText(spannableStringBuilder);
                }
                I0(true);
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        q20 q20Var = new q20(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.b, 16, new Class[]{pte.class, fqa.class, v7b.class, xi5.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        arrayList.add(new dwe(this.b, 0, new Class[]{v7b.class}, new String[]{"paintFill"}, (Drawable[]) null, (cwe) null, ave.Cj));
        int i = ave.s6;
        arrayList.add(new dwe(this.b, 0, new Class[]{v7b.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, ave.b5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Qj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Rj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Sj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Tj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Uj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Vj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Wj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Xj));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.k0) {
            return super.isLightStatusBar();
        }
        if (pm.B(ave.v0(null, ave.U6, false)) <= 0.721f) {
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
        ona onaVar;
        if (this.Q == null || motionEvent == null || (onaVar = this.f0) == null || !onaVar.c() || this.f0.o(motionEvent.getX(), motionEvent.getY()) || this.Q.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    public final void m0(a81 a81Var, k85[] k85VarArr, l81 l81Var) {
        b81 b81Var;
        HashSet hashSet;
        long j;
        char c;
        long j2;
        k85 k85Var;
        bf bfVar = new bf(3, null, getParentActivity());
        bfVar.m0 = false;
        bfVar.r(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.K;
        int i = 0;
        while (i < 8) {
            if ((k85VarArr != null && ((k85Var = k85VarArr[i]) == null || !k85Var.b)) || (b81Var = (b81) a81Var.d.get(i)) == null) {
                hashSet = hashSet2;
            } else {
                hashSet2.addAll(b81Var.b);
                hashSet = hashSet2;
                long j4 = a81Var.c;
                long j5 = b81Var.a;
                a81Var.c = j4 - j5;
                this.K -= j5;
                this.M += j5;
                a81Var.d.delete(i);
                if (i == 0) {
                    this.y -= b81Var.a;
                } else if (i == 1) {
                    this.H -= b81Var.a;
                } else if (i == 2) {
                    this.r -= b81Var.a;
                } else if (i == 3) {
                    this.x -= b81Var.a;
                } else if (i == 4) {
                    this.s -= b81Var.a;
                } else if (i == 5) {
                    this.J -= b81Var.a;
                } else {
                    char c2 = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < b81Var.b.size()) {
                            k81 k81Var = (k81) b81Var.b.get(i2);
                            String absolutePath = ((k81) b81Var.b.get(i2)).a.getAbsolutePath();
                            if (A0(6, absolutePath)) {
                                c = c2;
                            } else if (A0(0, absolutePath) || A0(100, absolutePath)) {
                                c = 0;
                            } else if (A0(2, absolutePath) || A0(101, absolutePath)) {
                                c = 1;
                            } else {
                                c = 6;
                            }
                            int i3 = i2;
                            if (c == c2) {
                                j2 = j3;
                                this.w -= k81Var.c;
                            } else {
                                j2 = j3;
                                if (c == 0) {
                                    this.y -= k81Var.c;
                                } else if (c == 1) {
                                    this.H -= k81Var.c;
                                } else {
                                    this.f -= k81Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c2 = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= b81Var.a;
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
        if (a81Var.d.size() == 0) {
            this.h0.b.remove(a81Var);
        }
        I0(true);
        if (l81Var != null) {
            Iterator it = l81Var.j.iterator();
            while (it.hasNext()) {
                k81 k81Var2 = (k81) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(k81Var2)) {
                    long j7 = this.K;
                    long j8 = k81Var2.c;
                    this.K = j7 - j8;
                    this.M += j8;
                    hashSet4.add(k81Var2);
                    a81Var.b(k81Var2);
                    byte b = k81Var2.d;
                    if (b == 0) {
                        this.y -= k81Var2.c;
                    } else if (b == 1) {
                        this.H -= k81Var2.c;
                    } else if (b == 2) {
                        this.r -= k81Var2.c;
                    } else if (b == 3) {
                        this.x -= k81Var2.c;
                    } else if (b == 4) {
                        this.s -= k81Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            k81 k81Var3 = (k81) it2.next();
            l81 l81Var2 = this.h0;
            if (l81Var2.j.remove(k81Var3)) {
                l81Var2.k -= k81Var3.c;
            }
            ArrayList e = l81Var2.e(k81Var3.d);
            if (e != null) {
                e.remove(k81Var3);
            }
        }
        c41 Q = j41.b0(this).Q(2131624068, 36, rf6.a0(null, null, 2131752588, pm.j0(j6 - this.K, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        ye4 ye4Var = getFileLoader().d;
        ye4Var.getClass();
        ye4Var.i(new ly3(ye4Var, arrayList, (byte) 26));
        getFileLoader().c();
        getFileLoader().getClass();
        le4.N.b(new zv0(this, arrayList, bfVar, (byte) 9));
    }

    public final void n0(defpackage.p r25, defpackage.w71 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h81.n0(p, w71):void");
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131748407, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) rf6.M0(2131748409, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        zo6.v("LocalDatabaseClearText2", null, 2131748408, new Object[]{pm.j0(this.e, false, false)}, spannableStringBuilder);
        bfVar.X = spannableStringBuilder;
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.j(rf6.M0(2131752592, null), new y51(this, z, (byte) 1));
        showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            bwe.X(textView, ave.k7, null);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        l81 l81Var = this.h0;
        if (l81Var != null && !l81Var.j.isEmpty()) {
            if (z) {
                this.h0.d();
                s71 s71Var = this.Q;
                if (s71Var != null) {
                    s71Var.f(false);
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
        getNotificationCenter().b(this, ws7.U4);
        this.e = wi7.c0(this.currentAccount).U();
        Utilities.e.b(new l71(this, (byte) 2));
        this.e0 = System.currentTimeMillis();
        I0(false);
        F0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ws7.U4);
        try {
            bf bfVar = this.c;
            if (bfVar != null) {
                bfVar.dismiss();
            }
        } catch (Exception unused) {
        }
        this.c = null;
        l0 = true;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        B0(i2, i4);
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        yc0 yc0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 30 && (yc0Var = FilesMigrationService.e) != null) {
                yc0Var.y0();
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
                c8Var.setIconColor(ave.v0(null, ave.j7, false));
            }
            xg3 xg3Var = this.d0;
            if (xg3Var != null) {
                xg3Var.o0(ave.v0(null, ave.b5, false));
            }
            try {
                c8 c8Var2 = this.g0;
                if (c8Var2 != null) {
                    c8Var2.setTextColor(ave.v0(null, ave.k7, false));
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.k0) {
            this.k0 = true;
            ws7.e().k(ws7.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0() {
        if (this.h0.j.size() != 0 && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = rf6.M0(2131752021, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131752018, null);
            alertDialog$Builder.j(rf6.M0(2131752024, null), new m71(this, (byte) 0));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            showDialog(bfVar);
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                bwe.X(textView, ave.k7, null);
            }
        }
    }

    public final void r0(File file, int i, LongSparseArray longSparseArray, l81 l81Var) {
        File[] listFiles;
        int i2;
        if (file != null && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (!l0) {
                    if (file2.isDirectory()) {
                        r0(file2, i, longSparseArray, l81Var);
                    } else if (!file2.getName().equals(".nomedia")) {
                        xe4 f = getFileLoader().d.f(file2, null);
                        String lowerCase = file2.getName().toLowerCase();
                        if (!lowerCase.endsWith(".mp3") && !lowerCase.endsWith(".m4a")) {
                            i2 = i;
                        } else {
                            i2 = 3;
                        }
                        k81 k81Var = new k81(file2);
                        long length = file2.length();
                        k81Var.c = length;
                        byte b = i2;
                        if (f != null) {
                            k81Var.b = f.a;
                            k81Var.g = f.b;
                            int i3 = f.c;
                            k81Var.h = i3;
                            b = i2;
                            if (i3 == 23) {
                                b = i2;
                                if (length > 0) {
                                    b = 7;
                                }
                            }
                        }
                        k81Var.d = b;
                        long j = k81Var.b;
                        if (j != 0) {
                            a81 a81Var = (a81) longSparseArray.get(j, null);
                            a81 a81Var2 = a81Var;
                            if (a81Var == null) {
                                a81 a81Var3 = new a81(k81Var.b);
                                longSparseArray.put(k81Var.b, a81Var3);
                                a81Var2 = a81Var3;
                            }
                            a81Var2.a(k81Var, b);
                        }
                        if (b != 6) {
                            l81Var.e(b).add(k81Var);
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

    public final boolean v0() {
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
            c81 c81Var = (c81) arrayList.get(i2);
            if (c81Var.a == 11 && !c81Var.i && (i = c81Var.f) >= 0) {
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

    public final void w0(bf bfVar) {
        le4.I(this.currentAccount).j();
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void x0(boolean z, long j, w71 w71Var) {
        if (z) {
            sq5.z().f();
        }
        try {
            bf bfVar = this.c;
            if (bfVar != null) {
                bfVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        getMediaDataController().D0.b();
        pm.i3(new uu(this, j, (byte) 5), 150L);
        cw6.e0(this.currentAccount).x(true);
        ye4 ye4Var = getFileLoader().d;
        ye4Var.d();
        ye4Var.a.b(new l71(this, (byte) 1));
        w71Var.run();
    }

    public final void y0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        bf bfVar = new bf(3, null, getParentActivity());
        this.c = bfVar;
        bfVar.m0 = false;
        bfVar.r(500L);
        gg7 w1 = gg7.w1(this.currentAccount);
        w1.L1.b();
        w1.H1.b();
        w1.I1.b();
        w1.J1.b();
        w1.K1.b();
        if (z) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new sg7(messagesStorage, (byte) 19));
            return;
        }
        wi7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.a.b(new sg7(messagesStorage2, (byte) 23));
    }

    public final void z0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        H0();
        this.fragmentView.invalidate();
    }
}
