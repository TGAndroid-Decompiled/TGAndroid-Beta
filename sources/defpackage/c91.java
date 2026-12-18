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
public final class c91 extends e implements r18 {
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
    public o81 Q;
    public FrameLayout R;
    public View S;
    public int T;
    public int U;
    public int V;
    public fo0 W;
    public fo0 X;
    public int[] Y;
    public float[] Z;
    public a91 a;
    public z81 a0;
    public ev b;
    public q81 b0;
    public ee c;
    public u81 c0;
    public final boolean[] d;
    public nk3 d0;
    public long e;
    public long e0;
    public long f;
    public e2b f0;
    public c8 g0;
    public long h;
    public g91 h0;
    public final ArrayList i0;
    public final ArrayList j0;
    public boolean k0;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;
    public long y;

    public c91() {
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
        if (str != null && kj4.k(i) != null) {
            return str.contains(kj4.k(i).getAbsolutePath());
        }
        return false;
    }

    public static z2b g0(c91 c91Var) {
        return c91Var.simpleActionBar;
    }

    public static z2b h0(c91 c91Var) {
        return c91Var.simpleActionBar;
    }

    public static z2b i0(c91 c91Var) {
        return c91Var.simpleActionBar;
    }

    public static z2b j0(c91 c91Var) {
        return c91Var.simpleActionBar;
    }

    public static void k0(yvc yvcVar) {
        Long l = n0;
        if (l != null) {
            yvcVar.a(l);
            if (System.currentTimeMillis() - m0 < 5000) {
                return;
            }
        }
        Utilities.f.b(new ip0(yvcVar, (byte) 3));
    }

    public static void l0(java.lang.String r12, int r13, int[] r14, defpackage.l81 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c91.l0(java.lang.String, int, int[], l81):void");
    }

    public static int q0(int r12, java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c91.q0(int, java.lang.String):int");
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

    public static void t0(ob2 ob2Var) {
        Long l;
        Long l2 = o0;
        if (l2 != null && (l = p0) != null) {
            ob2Var.a(l2, l);
        } else {
            Utilities.f.b(new rt0(ob2Var, (byte) 14));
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
        ev evVar = this.b;
        if (evVar != null) {
            int z = y40.z(48.0f, i, -cm.M(8.0f));
            int z2 = y40.z(48.0f, i2, -cm.M(8.0f));
            cm.y3(evVar, 0, z, 0, z2);
            evVar.setPadding(0, ((a.getCurrentActionBarHeight() / 2) + i) - z, 0, i2 - z2);
            View view = this.S;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = cm.M(44.0f) + a.getCurrentActionBarHeight() + i;
                this.S.setLayoutParams(layoutParams);
                H0();
            }
            if (this.f0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.f0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                e2b e2bVar = this.f0;
                e2bVar.C();
                e2bVar.requestLayout();
                e2bVar.invalidate();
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
        boolean v0 = v0();
        boolean[] zArr = this.d;
        ArrayList arrayList = this.j0;
        if (v0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                y81 y81Var = (y81) arrayList.get(i4);
                if (y81Var.a != 11 || y81Var.i || (i3 = y81Var.f) < 0 || !zArr[i3]) {
                }
            }
            uy0.APP_ERROR.a();
            if (view != null) {
                cm.D3(-3.0f, view, null);
                return;
            }
            return;
        }
        if (this.P) {
            int length = zArr.length;
            boolean[] zArr2 = new boolean[length];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                y81 y81Var2 = (y81) arrayList.get(i5);
                if (y81Var2.a == 11 && !y81Var2.i && (i2 = y81Var2.f) >= 0) {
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
                y81 y81Var3 = (y81) arrayList.get(i7);
                if (y81Var3.a == 11 && y81Var3.i && (i = y81Var3.f) >= 0) {
                    zArr[i] = !v0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof gk2) {
                this.b.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    y81 y81Var4 = (y81) arrayList.get(U);
                    if (y81Var4.a == 11) {
                        int i9 = y81Var4.f;
                        if (i9 < 0) {
                            ((gk2) childAt).c(!v0, true);
                        } else {
                            ((gk2) childAt).c(zArr[i9], true);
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
        o81 o81Var = this.Q;
        boolean z4 = false;
        if (size > 0) {
            if (o81Var != null) {
                boolean isEmpty = this.h0.l.isEmpty();
                g91 g91Var = this.h0;
                if (!isEmpty) {
                    ArrayList arrayList = g91Var.b;
                    int size2 = arrayList.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        w81 w81Var = (w81) obj;
                        if (this.h0.l.contains(Long.valueOf(w81Var.a))) {
                            i += w81Var.b;
                        }
                    }
                    int size3 = this.h0.j.size() - i;
                    g91 g91Var2 = this.h0;
                    if (size3 > 0) {
                        G = ny6.m(on6.G(g91Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size())), ", ", on6.G(size3, "Files", Integer.valueOf(size3)));
                    } else {
                        G = on6.G(g91Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size()));
                    }
                } else {
                    G = on6.G(g91Var.j.size(), "Files", Integer.valueOf(this.h0.j.size()));
                }
                String j0 = cm.j0(this.h0.k, false, false);
                z2b z2bVar = this.simpleActionBar;
                boolean z5 = on6.a0;
                z2bVar.z();
                ko koVar = z2bVar.f;
                if (!z5 && z2bVar.M() && z2bVar.R) {
                    z = true;
                } else {
                    z = false;
                }
                koVar.c(j0, z, true);
                z2b z2bVar2 = this.simpleActionBar;
                boolean z6 = on6.a0;
                z2bVar2.z();
                if (z2bVar2.h == null) {
                    if (!TextUtils.isEmpty(G)) {
                        ko koVar2 = new ko(z2bVar2.getContext(), true, true, true);
                        z2bVar2.h = koVar2;
                        koVar2.setTextSize(cm.M(14.0f));
                        z2bVar2.h.setTextColor(z2bVar2.t0);
                        z2bVar2.h.setGravity(19);
                        z2bVar2.h.setEllipsizeByGradient(true);
                        z2bVar2.h.b(0.35f, 320L, i83.h);
                        z2bVar2.addView(z2bVar2.h, z2bVar2.indexOfChild(z2bVar2.b), zdf.e(-1, 18, 51));
                        z2bVar2.r();
                    }
                    this.Q.f(true);
                    return;
                }
                ko koVar3 = z2bVar2.h;
                if (koVar3 != null && koVar3.getTag() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ko koVar4 = z2bVar2.h;
                if (!z6 && z2bVar2.M() && z2bVar2.R) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                koVar4.c(G, z3, true);
                ko koVar5 = z2bVar2.h;
                if (TextUtils.isEmpty(G)) {
                    num = null;
                } else {
                    num = 1;
                }
                koVar5.setTag(num);
                ko koVar6 = z2bVar2.h;
                if (koVar6 != null && koVar6.getTag() != null) {
                    z4 = true;
                }
                if (z2 != z4) {
                    z2bVar2.requestLayout();
                }
                this.Q.f(true);
                return;
            }
            return;
        }
        o81Var.f(false);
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
        z81 z81Var = this.a0;
        long j10 = 0;
        boolean z = false;
        if (z81Var != null) {
            if (!this.O) {
                if (this.K > 0) {
                    b81[] b81VarArr = new b81[11];
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.j0;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        y81 y81Var = (y81) arrayList.get(i);
                        if (y81Var.a == 11) {
                            int i2 = y81Var.f;
                            boolean[] zArr = this.d;
                            if (i2 < 0) {
                                if (this.P) {
                                    long j11 = y81Var.g;
                                    boolean z2 = zArr[10];
                                    ?? obj = new Object();
                                    obj.c = j11;
                                    obj.b = z2;
                                    b81VarArr[10] = obj;
                                }
                            } else {
                                long j12 = y81Var.g;
                                boolean z3 = zArr[i2];
                                ?? obj2 = new Object();
                                obj2.c = j12;
                                obj2.b = z3;
                                b81VarArr[i2] = obj2;
                            }
                        }
                        i++;
                    }
                    if (System.currentTimeMillis() - this.e0 < 80) {
                        this.a0.n.e(true, 0.0f);
                    }
                    this.a0.e(this.K, true, b81VarArr);
                } else {
                    z81Var.e(0L, true, new b81[0]);
                }
            } else {
                z81Var.e(-1L, true, new b81[0]);
            }
        }
        u81 u81Var = this.c0;
        if (u81Var != null && !this.O) {
            c91 c91Var = u81Var.d;
            boolean[] zArr2 = c91Var.d;
            if (zArr2[0]) {
                j = c91Var.y;
            } else {
                j = 0;
            }
            if (zArr2[1]) {
                j2 = c91Var.H;
            } else {
                j2 = 0;
            }
            long j13 = j + j2;
            if (zArr2[2]) {
                j3 = c91Var.r;
            } else {
                j3 = 0;
            }
            long j14 = j13 + j3;
            if (zArr2[3]) {
                j4 = c91Var.x;
            } else {
                j4 = 0;
            }
            long j15 = j14 + j4;
            if (zArr2[4]) {
                j5 = c91Var.s;
            } else {
                j5 = 0;
            }
            long j16 = j15 + j5;
            if (zArr2[5]) {
                j6 = c91Var.w;
            } else {
                j6 = 0;
            }
            long j17 = j16 + j6;
            if (zArr2[6]) {
                j7 = c91Var.J;
            } else {
                j7 = 0;
            }
            long j18 = j17 + j7;
            if (zArr2[7]) {
                j8 = c91Var.f;
            } else {
                j8 = 0;
            }
            long j19 = j18 + j8;
            if (zArr2[8]) {
                j9 = c91Var.n;
            } else {
                j9 = 0;
            }
            long j20 = j19 + j9;
            if (zArr2[9]) {
                j10 = c91Var.I;
            }
            long j21 = j20 + j10;
            ArrayList arrayList2 = c91Var.j0;
            int i3 = 0;
            while (true) {
                if (i3 < arrayList2.size()) {
                    y81 y81Var2 = (y81) arrayList2.get(i3);
                    if (y81Var2.a == 11) {
                        int i4 = y81Var2.f;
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
            u81Var.a(j21, z);
        }
    }

    public final void H0() {
        float f;
        View view = this.S;
        if (view == null) {
            return;
        }
        fo0 fo0Var = this.W;
        float f2 = 0.0f;
        if (fo0Var == null) {
            f = 0.0f;
        } else {
            f = fo0Var.e;
        }
        fo0 fo0Var2 = this.X;
        if (fo0Var2 != null) {
            f2 = fo0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * a.getCurrentActionBarHeight()) - ((1.0f - f2) * cm.M(44.0f)));
    }

    public final void I0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c91.I0(boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.H6));
        hashSet.add(Integer.valueOf(j6c.G6));
        hashSet.add(Integer.valueOf(j6c.Ej));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setBackButtonDrawable(new af0(false));
        this.simpleActionBar.setTitle(on6.M0(2131744340, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 15));
        this.simpleActionBar.z().b(1, 0, on6.M0(2131752624, null), null, 0, null).getTextView().setTextColor(j6c.v0(null, j6c.xi, false));
        c8 e = this.simpleActionBar.C().a(2, 2131231252).e(3, 2131232122, on6.M0(2131752035, null));
        this.g0 = e;
        int i = j6c.j7;
        e.setIconColor(j6c.v0(null, i, false));
        this.g0.setTextColor(j6c.v0(null, j6c.k7, false));
        this.g0.i(0.12f, i);
        boolean z = g31.a;
        if (this.g0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) on6.M0(2131752035, null));
            this.g0.setText(spannableStringBuilder);
        }
        this.a = new a91(this, context, (byte) 0);
        e2b e2bVar = new e2b(context);
        this.f0 = e2bVar;
        e2bVar.setDebugLoggingEnabled(true);
        this.f0.setCommonInsetsManagedExternally(true);
        this.f0.setGeometry(new y2a(this, (byte) 14));
        e2b e2bVar2 = this.f0;
        this.fragmentView = e2bVar2;
        m7c.h(j6c.U6, null, e2bVar2);
        ev evVar = new ev((byte) 3, context, this);
        this.b = evVar;
        evVar.y1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        ev evVar2 = this.b;
        e2b e2bVar3 = this.f0;
        e2bVar3.getClass();
        evVar2.setLayoutManager(new zi2((Object) e2bVar3, (byte) 5));
        this.f0.v(this.b, new i81(this, (byte) 2));
        this.b.setAdapter(this.a);
        n81 n81Var = new n81(this);
        n81Var.n(350L);
        i83 i83Var = i83.h;
        n81Var.o(i83Var);
        n81Var.C = false;
        n81Var.m = false;
        this.b.setItemAnimator(n81Var);
        this.b.setOnItemClickListener(new i81(this, (byte) 3));
        this.b.l(new x(this, (byte) 11));
        View view = new View(context);
        this.S = view;
        e2bVar2.addView(view, zdf.e(-1, 0, 48));
        this.W = new fo0(0, new i81(this, (byte) 4), i83Var, 380L, false);
        this.X = new fo0(1, new i81(this, (byte) 5), i83Var, 380L, false);
        H0();
        getBaseSimpleGlass().j(e2bVar2, this.b, this.simpleActionBar, this.resourceProvider);
        o81 o81Var = new o81(this, context, this, this.glassEngine, this.f0);
        this.Q = o81Var;
        o81Var.H = true;
        FrameLayout frameLayout = o81Var.c;
        cm.E2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.R = frameLayout;
        hn0 c = getBaseSimpleGlass().c.c(this.R, null, false);
        c.q(pfe.l(this.resourceProvider));
        c.r(cm.M(9.66f));
        c.s(cm.M(18.0f));
        frameLayout.setBackground(c);
        e2b e2bVar4 = this.f0;
        o81 o81Var2 = this.Q;
        p3d viewPager = o81Var2.getViewPager();
        o81 o81Var3 = this.Q;
        Objects.requireNonNull(o81Var3);
        e2bVar4.y(o81Var2, viewPager, new xh0(o81Var3, (byte) 22));
        this.f0.z(this.R);
        this.R.setLayoutParams(zdf.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.R.bringToFront();
        this.Q.setDelegate(new ha5(this));
        this.Q.setCacheModel(this.h0);
        xh0 xh0Var = new xh0(e2bVar2, (byte) 21);
        getBaseSimpleGlass().p = new yh0(this, xh0Var, (byte) 3);
        this.S.setBackground(getBaseSimpleGlass().b(this.S));
        this.simpleActionBar.setBackground(null);
        C0(this.T, this.U);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.Q4) {
            try {
                ee eeVar = this.c;
                if (eeVar != null) {
                    eeVar.dismiss();
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = sr7.a0(this.currentAccount).S();
                if (this.g0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) on6.M0(2131752035, null));
                    this.g0.setText(spannableStringBuilder);
                }
                I0(true);
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        l20 l20Var = new l20(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.b, 16, new Class[]{z4c.class, o4b.class, ymb.class, qq5.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        arrayList.add(new o7c(this.b, 0, new Class[]{ymb.class}, new String[]{"paintFill"}, (Drawable[]) null, (n7c) null, j6c.Cj));
        int i = j6c.s6;
        arrayList.add(new o7c(this.b, 0, new Class[]{ymb.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, j6c.b5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Qj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Rj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Sj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Tj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Uj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Vj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Wj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Xj));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.k0) {
            return super.isLightStatusBar();
        }
        if (cm.B(j6c.v0(null, j6c.U6, false)) <= 0.721f) {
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
        e2b e2bVar;
        if (this.Q == null || motionEvent == null || (e2bVar = this.f0) == null || !e2bVar.c() || this.f0.o(motionEvent.getX(), motionEvent.getY()) || this.Q.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    public final void m0(w81 w81Var, fe5[] fe5VarArr, g91 g91Var) {
        x81 x81Var;
        HashSet hashSet;
        long j;
        char c;
        long j2;
        fe5 fe5Var;
        ee eeVar = new ee(3, null, getParentActivity());
        eeVar.m0 = false;
        eeVar.r(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.K;
        int i = 0;
        while (i < 8) {
            if ((fe5VarArr != null && ((fe5Var = fe5VarArr[i]) == null || !fe5Var.b)) || (x81Var = (x81) w81Var.d.get(i)) == null) {
                hashSet = hashSet2;
            } else {
                hashSet2.addAll(x81Var.b);
                hashSet = hashSet2;
                long j4 = w81Var.c;
                long j5 = x81Var.a;
                w81Var.c = j4 - j5;
                this.K -= j5;
                this.M += j5;
                w81Var.d.delete(i);
                if (i == 0) {
                    this.y -= x81Var.a;
                } else if (i == 1) {
                    this.H -= x81Var.a;
                } else if (i == 2) {
                    this.r -= x81Var.a;
                } else if (i == 3) {
                    this.x -= x81Var.a;
                } else if (i == 4) {
                    this.s -= x81Var.a;
                } else if (i == 5) {
                    this.J -= x81Var.a;
                } else {
                    char c2 = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < x81Var.b.size()) {
                            f91 f91Var = (f91) x81Var.b.get(i2);
                            String absolutePath = ((f91) x81Var.b.get(i2)).a.getAbsolutePath();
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
                                this.w -= f91Var.c;
                            } else {
                                j2 = j3;
                                if (c == 0) {
                                    this.y -= f91Var.c;
                                } else if (c == 1) {
                                    this.H -= f91Var.c;
                                } else {
                                    this.f -= f91Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c2 = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= x81Var.a;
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
        if (w81Var.d.size() == 0) {
            this.h0.b.remove(w81Var);
        }
        I0(true);
        if (g91Var != null) {
            Iterator it = g91Var.j.iterator();
            while (it.hasNext()) {
                f91 f91Var2 = (f91) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(f91Var2)) {
                    long j7 = this.K;
                    long j8 = f91Var2.c;
                    this.K = j7 - j8;
                    this.M += j8;
                    hashSet4.add(f91Var2);
                    w81Var.b(f91Var2);
                    byte b = f91Var2.d;
                    if (b == 0) {
                        this.y -= f91Var2.c;
                    } else if (b == 1) {
                        this.H -= f91Var2.c;
                    } else if (b == 2) {
                        this.r -= f91Var2.c;
                    } else if (b == 3) {
                        this.x -= f91Var2.c;
                    } else if (b == 4) {
                        this.s -= f91Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            f91 f91Var3 = (f91) it2.next();
            g91 g91Var2 = this.h0;
            if (g91Var2.j.remove(f91Var3)) {
                g91Var2.k -= f91Var3.c;
            }
            ArrayList e = g91Var2.e(f91Var3.d);
            if (e != null) {
                e.remove(f91Var3);
            }
        }
        w41 Q = d51.b0(this).Q(2131624067, 36, on6.a0(null, null, 2131752620, cm.j0(j6 - this.K, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        xj4 xj4Var = getFileLoader().d;
        xj4Var.getClass();
        xj4Var.i(new s34(xj4Var, arrayList, (byte) 25));
        getFileLoader().c();
        getFileLoader().getClass();
        kj4.N.b(new lx0(this, arrayList, eeVar, (byte) 8));
    }

    public final void n0(defpackage.o r25, defpackage.s81 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c91.n0(o, s81):void");
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(2131748453, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) on6.M0(2131748455, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        ny6.t("LocalDatabaseClearText2", null, 2131748454, new Object[]{cm.j0(this.e, false, false)}, spannableStringBuilder);
        eeVar.X = spannableStringBuilder;
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.j(on6.M0(2131752624, null), new t61((byte) 1, this, z));
        showDialog(eeVar);
        TextView textView = (TextView) eeVar.d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, null);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        g91 g91Var = this.h0;
        if (g91Var != null && !g91Var.j.isEmpty()) {
            if (z) {
                this.h0.d();
                o81 o81Var = this.Q;
                if (o81Var != null) {
                    o81Var.f(false);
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
        getNotificationCenter().b(this, v18.Q4);
        this.e = sr7.a0(this.currentAccount).S();
        Utilities.e.b(new h81(this, (byte) 2));
        this.e0 = System.currentTimeMillis();
        I0(false);
        G0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v18.Q4);
        try {
            ee eeVar = this.c;
            if (eeVar != null) {
                eeVar.dismiss();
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
        vc0 vc0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 30 && (vc0Var = FilesMigrationService.e) != null) {
                vc0Var.x0();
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
                c8Var.setIconColor(j6c.v0(null, j6c.j7, false));
            }
            nk3 nk3Var = this.d0;
            if (nk3Var != null) {
                nk3Var.n0(j6c.v0(null, j6c.b5, false));
            }
            try {
                c8 c8Var2 = this.g0;
                if (c8Var2 != null) {
                    c8Var2.setTextColor(j6c.v0(null, j6c.k7, false));
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.k0) {
            this.k0 = true;
            v18.e().k(v18.w4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0() {
        if (this.h0.j.size() != 0 && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = on6.M0(2131752057, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131752054, null);
            alertDialog$Builder.j(on6.M0(2131752060, null), new i81(this, (byte) 0));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            showDialog(eeVar);
            TextView textView = (TextView) eeVar.d(-1);
            if (textView != null) {
                m7c.X(textView, j6c.k7, null);
            }
        }
    }

    public final void r0(File file, int i, LongSparseArray longSparseArray, g91 g91Var) {
        File[] listFiles;
        int i2;
        if (file != null && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (!l0) {
                    if (file2.isDirectory()) {
                        r0(file2, i, longSparseArray, g91Var);
                    } else if (!file2.getName().equals(".nomedia")) {
                        wj4 f = getFileLoader().d.f(file2, null);
                        String lowerCase = file2.getName().toLowerCase();
                        if (!lowerCase.endsWith(".mp3") && !lowerCase.endsWith(".m4a")) {
                            i2 = i;
                        } else {
                            i2 = 3;
                        }
                        f91 f91Var = new f91(file2);
                        long length = file2.length();
                        f91Var.c = length;
                        byte b = i2;
                        if (f != null) {
                            f91Var.b = f.a;
                            f91Var.g = f.b;
                            int i3 = f.c;
                            f91Var.h = i3;
                            b = i2;
                            if (i3 == 23) {
                                b = i2;
                                if (length > 0) {
                                    b = 7;
                                }
                            }
                        }
                        f91Var.d = b;
                        long j = f91Var.b;
                        if (j != 0) {
                            w81 w81Var = (w81) longSparseArray.get(j, null);
                            w81 w81Var2 = w81Var;
                            if (w81Var == null) {
                                w81 w81Var3 = new w81(f91Var.b);
                                longSparseArray.put(f91Var.b, w81Var3);
                                w81Var2 = w81Var3;
                            }
                            w81Var2.a(f91Var, b);
                        }
                        if (b != 6) {
                            g91Var.e(b).add(f91Var);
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
            y81 y81Var = (y81) arrayList.get(i2);
            if (y81Var.a == 11 && !y81Var.i && (i = y81Var.f) >= 0) {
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

    public final void w0(ee eeVar) {
        kj4.H(this.currentAccount).j();
        try {
            eeVar.dismiss();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void x0(boolean z, long j, s81 s81Var) {
        if (z) {
            py5.z().f();
        }
        try {
            ee eeVar = this.c;
            if (eeVar != null) {
                eeVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        getMediaDataController().D0.b();
        cm.g3(new ju(this, j, (byte) 5), 150L);
        l47.d0(this.currentAccount).w(true);
        xj4 xj4Var = getFileLoader().d;
        xj4Var.d();
        xj4Var.a.b(new h81(this, (byte) 1));
        s81Var.run();
    }

    public final void y0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        ee eeVar = new ee(3, null, getParentActivity());
        this.c = eeVar;
        eeVar.m0 = false;
        eeVar.r(500L);
        ep7 s1 = ep7.s1(this.currentAccount);
        s1.L1.b();
        s1.H1.b();
        s1.I1.b();
        s1.J1.b();
        s1.K1.b();
        if (z) {
            sr7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new qp7(messagesStorage, (byte) 19));
            return;
        }
        sr7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.a.b(new qp7(messagesStorage2, (byte) 23));
    }
}
