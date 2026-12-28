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
public final class s81 extends e implements uv7 {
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
    public d81 Q;
    public FrameLayout R;
    public View S;
    public int T;
    public int U;
    public int V;
    public fo0 W;
    public fo0 X;
    public int[] Y;
    public float[] Z;
    public q81 a;
    public p81 a0;
    public ov b;
    public f81 b0;
    public ze c;
    public j81 c0;
    public final boolean[] d;
    public ni3 d0;
    public long e;
    public long e0;
    public long f;
    public msa f0;
    public a8 g0;
    public long h;
    public w81 h0;
    public final ArrayList i0;
    public final ArrayList j0;
    public boolean k0;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;
    public long y;

    public s81() {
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
        if (str != null && og4.k(i) != null) {
            return str.contains(og4.k(i).getAbsolutePath());
        }
        return false;
    }

    public static mta h0(s81 s81Var) {
        return s81Var.simpleActionBar;
    }

    public static mta i0(s81 s81Var) {
        return s81Var.simpleActionBar;
    }

    public static mta j0(s81 s81Var) {
        return s81Var.simpleActionBar;
    }

    public static mta k0(s81 s81Var) {
        return s81Var.simpleActionBar;
    }

    public static void l0(d8f d8fVar) {
        Long l = n0;
        if (l != null) {
            d8fVar.a(l);
            if (System.currentTimeMillis() - m0 < 5000) {
                return;
            }
        }
        Utilities.f.b(new gp0(d8fVar, (byte) 3));
    }

    public static void m0(java.lang.String r12, int r13, int[] r14, defpackage.a81 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s81.m0(java.lang.String, int, int[], a81):void");
    }

    public static int r0(int r12, java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s81.r0(int, java.lang.String):int");
    }

    public static String t0(float f) {
        if (f < 0.001f) {
            return String.format("<%.1f%%", Float.valueOf(0.1f));
        }
        float round = Math.round(f * 100.0f);
        if (round <= 0.0f) {
            return String.format("<%d%%", 1);
        }
        return String.format("%d%%", Integer.valueOf((int) round));
    }

    public static void u0(fa2 fa2Var) {
        Long l;
        Long l2 = o0;
        if (l2 != null && (l = p0) != null) {
            fa2Var.a(l2, l);
        } else {
            Utilities.f.b(new nt0(fa2Var, (byte) 16));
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
        ov ovVar = this.b;
        if (ovVar != null) {
            int z = h50.z(48.0f, i, -nm.M(8.0f));
            int z2 = h50.z(48.0f, i2, -nm.M(8.0f));
            nm.A3(ovVar, 0, z, 0, z2);
            ovVar.setPadding(0, ((a.getCurrentActionBarHeight() / 2) + i) - z, 0, i2 - z2);
            View view = this.S;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = nm.M(44.0f) + a.getCurrentActionBarHeight() + i;
                this.S.setLayoutParams(layoutParams);
                H0();
            }
            if (this.f0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.f0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                msa msaVar = this.f0;
                msaVar.C();
                msaVar.requestLayout();
                msaVar.invalidate();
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
                n81 n81Var = (n81) arrayList.get(i4);
                if (n81Var.a != 11 || n81Var.i || (i3 = n81Var.f) < 0 || !zArr[i3]) {
                }
            }
            oy0.APP_ERROR.a();
            if (view != null) {
                nm.F3(-3.0f, view, null);
                return;
            }
            return;
        }
        if (this.P) {
            int length = zArr.length;
            boolean[] zArr2 = new boolean[length];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                n81 n81Var2 = (n81) arrayList.get(i5);
                if (n81Var2.a == 11 && !n81Var2.i && (i2 = n81Var2.f) >= 0) {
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
                n81 n81Var3 = (n81) arrayList.get(i7);
                if (n81Var3.a == 11 && n81Var3.i && (i = n81Var3.f) >= 0) {
                    zArr[i] = !w0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof ni2) {
                this.b.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    n81 n81Var4 = (n81) arrayList.get(U);
                    if (n81Var4.a == 11) {
                        int i9 = n81Var4.f;
                        if (i9 < 0) {
                            ((ni2) childAt).c(!w0, true);
                        } else {
                            ((ni2) childAt).c(zArr[i9], true);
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
        d81 d81Var = this.Q;
        boolean z4 = false;
        if (size > 0) {
            if (d81Var != null) {
                boolean isEmpty = this.h0.l.isEmpty();
                w81 w81Var = this.h0;
                if (!isEmpty) {
                    ArrayList arrayList = w81Var.b;
                    int size2 = arrayList.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        l81 l81Var = (l81) obj;
                        if (this.h0.l.contains(Long.valueOf(l81Var.a))) {
                            i += l81Var.b;
                        }
                    }
                    int size3 = this.h0.j.size() - i;
                    w81 w81Var2 = this.h0;
                    if (size3 > 0) {
                        G = ss6.o(ki6.G(w81Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size())), ", ", ki6.G(size3, "Files", Integer.valueOf(size3)));
                    } else {
                        G = ki6.G(w81Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size()));
                    }
                } else {
                    G = ki6.G(w81Var.j.size(), "Files", Integer.valueOf(this.h0.j.size()));
                }
                String j0 = nm.j0(this.h0.k, false, false);
                mta mtaVar = this.simpleActionBar;
                boolean z5 = ki6.a0;
                mtaVar.B();
                vo voVar = mtaVar.f;
                if (!z5 && mtaVar.O() && mtaVar.R) {
                    z = true;
                } else {
                    z = false;
                }
                voVar.c(j0, z, true);
                mta mtaVar2 = this.simpleActionBar;
                boolean z6 = ki6.a0;
                mtaVar2.B();
                if (mtaVar2.h == null) {
                    if (!TextUtils.isEmpty(G)) {
                        vo voVar2 = new vo(mtaVar2.getContext(), true, true, true);
                        mtaVar2.h = voVar2;
                        voVar2.setTextSize(nm.M(14.0f));
                        mtaVar2.h.setTextColor(mtaVar2.t0);
                        mtaVar2.h.setGravity(19);
                        mtaVar2.h.setEllipsizeByGradient(true);
                        mtaVar2.h.b(0.35f, 320L, h63.h);
                        mtaVar2.addView(mtaVar2.h, mtaVar2.indexOfChild(mtaVar2.b), nqh.e(-1, 18, 51));
                        mtaVar2.t();
                    }
                    this.Q.f(true);
                    return;
                }
                vo voVar3 = mtaVar2.h;
                if (voVar3 != null && voVar3.getTag() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                vo voVar4 = mtaVar2.h;
                if (!z6 && mtaVar2.O() && mtaVar2.R) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                voVar4.c(G, z3, true);
                vo voVar5 = mtaVar2.h;
                if (TextUtils.isEmpty(G)) {
                    num = null;
                } else {
                    num = 1;
                }
                voVar5.setTag(num);
                vo voVar6 = mtaVar2.h;
                if (voVar6 != null && voVar6.getTag() != null) {
                    z4 = true;
                }
                if (z2 != z4) {
                    mtaVar2.requestLayout();
                }
                this.Q.f(true);
                return;
            }
            return;
        }
        d81Var.f(false);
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
        p81 p81Var = this.a0;
        long j10 = 0;
        boolean z = false;
        if (p81Var != null) {
            if (!this.O) {
                if (this.K > 0) {
                    r71[] r71VarArr = new r71[11];
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.j0;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        n81 n81Var = (n81) arrayList.get(i);
                        if (n81Var.a == 11) {
                            int i2 = n81Var.f;
                            boolean[] zArr = this.d;
                            if (i2 < 0) {
                                if (this.P) {
                                    long j11 = n81Var.g;
                                    boolean z2 = zArr[10];
                                    ?? obj = new Object();
                                    obj.c = j11;
                                    obj.b = z2;
                                    r71VarArr[10] = obj;
                                }
                            } else {
                                long j12 = n81Var.g;
                                boolean z3 = zArr[i2];
                                ?? obj2 = new Object();
                                obj2.c = j12;
                                obj2.b = z3;
                                r71VarArr[i2] = obj2;
                            }
                        }
                        i++;
                    }
                    if (System.currentTimeMillis() - this.e0 < 80) {
                        this.a0.n.f(true, 0.0f);
                    }
                    this.a0.e(this.K, true, r71VarArr);
                } else {
                    p81Var.e(0L, true, new r71[0]);
                }
            } else {
                p81Var.e(-1L, true, new r71[0]);
            }
        }
        j81 j81Var = this.c0;
        if (j81Var != null && !this.O) {
            s81 s81Var = j81Var.d;
            boolean[] zArr2 = s81Var.d;
            if (zArr2[0]) {
                j = s81Var.y;
            } else {
                j = 0;
            }
            if (zArr2[1]) {
                j2 = s81Var.H;
            } else {
                j2 = 0;
            }
            long j13 = j + j2;
            if (zArr2[2]) {
                j3 = s81Var.r;
            } else {
                j3 = 0;
            }
            long j14 = j13 + j3;
            if (zArr2[3]) {
                j4 = s81Var.x;
            } else {
                j4 = 0;
            }
            long j15 = j14 + j4;
            if (zArr2[4]) {
                j5 = s81Var.s;
            } else {
                j5 = 0;
            }
            long j16 = j15 + j5;
            if (zArr2[5]) {
                j6 = s81Var.w;
            } else {
                j6 = 0;
            }
            long j17 = j16 + j6;
            if (zArr2[6]) {
                j7 = s81Var.J;
            } else {
                j7 = 0;
            }
            long j18 = j17 + j7;
            if (zArr2[7]) {
                j8 = s81Var.f;
            } else {
                j8 = 0;
            }
            long j19 = j18 + j8;
            if (zArr2[8]) {
                j9 = s81Var.n;
            } else {
                j9 = 0;
            }
            long j20 = j19 + j9;
            if (zArr2[9]) {
                j10 = s81Var.I;
            }
            long j21 = j20 + j10;
            ArrayList arrayList2 = s81Var.j0;
            int i3 = 0;
            while (true) {
                if (i3 < arrayList2.size()) {
                    n81 n81Var2 = (n81) arrayList2.get(i3);
                    if (n81Var2.a == 11) {
                        int i4 = n81Var2.f;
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
            j81Var.a(j21, z);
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
        view.setTranslationY(((-(1.0f - f)) * a.getCurrentActionBarHeight()) - ((1.0f - f2) * nm.M(44.0f)));
    }

    public final void I0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s81.I0(boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.H6));
        hashSet.add(Integer.valueOf(aje.G6));
        hashSet.add(Integer.valueOf(aje.Ej));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setTitle(ki6.M0(2131744269, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 15));
        this.simpleActionBar.B().b(1, 0, ki6.M0(2131752592, null), null, 0, null).getTextView().setTextColor(aje.v0(null, aje.xi, false));
        a8 e = this.simpleActionBar.E().a(2, 2131231253).e(3, 2131232123, ki6.M0(2131751999, null));
        this.g0 = e;
        int i = aje.j7;
        e.setIconColor(aje.v0(null, i, false));
        this.g0.setTextColor(aje.v0(null, aje.k7, false));
        this.g0.i(0.12f, i);
        boolean z = y21.a;
        if (this.g0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) ki6.M0(2131751999, null));
            this.g0.setText(spannableStringBuilder);
        }
        this.a = new q81(this, context, (byte) 0);
        msa msaVar = new msa(context);
        this.f0 = msaVar;
        msaVar.setDebugLoggingEnabled(true);
        this.f0.setCommonInsetsManagedExternally(true);
        this.f0.setGeometry(new pp6(this, (byte) 11));
        msa msaVar2 = this.f0;
        this.fragmentView = msaVar2;
        cke.h(aje.U6, null, msaVar2);
        ov ovVar = new ov((byte) 3, context, this);
        this.b = ovVar;
        ovVar.z1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        ov ovVar2 = this.b;
        msa msaVar3 = this.f0;
        msaVar3.getClass();
        ovVar2.setLayoutManager(new ih2((Object) msaVar3, (byte) 5));
        this.f0.v(this.b, new x71(this, (byte) 2));
        this.b.setAdapter(this.a);
        c81 c81Var = new c81(this);
        c81Var.n(350L);
        h63 h63Var = h63.h;
        c81Var.o(h63Var);
        c81Var.C = false;
        c81Var.m = false;
        this.b.setItemAnimator(c81Var);
        this.b.setOnItemClickListener(new x71(this, (byte) 3));
        this.b.l(new x(this, (byte) 12));
        View view = new View(context);
        this.S = view;
        msaVar2.addView(view, nqh.e(-1, 0, 48));
        this.W = new fo0(0, new x71(this, (byte) 4), h63Var, 380L, false);
        this.X = new fo0(1, new x71(this, (byte) 5), h63Var, 380L, false);
        H0();
        getBaseSimpleGlass().j(msaVar2, this.b, this.simpleActionBar, this.resourceProvider);
        d81 d81Var = new d81(this, context, this, this.glassEngine, this.f0);
        this.Q = d81Var;
        d81Var.H = true;
        FrameLayout frameLayout = d81Var.c;
        nm.F2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.R = frameLayout;
        in0 c = getBaseSimpleGlass().c.c(this.R, null, false);
        c.q(ksg.m(this.resourceProvider));
        c.r(nm.M(9.66f));
        c.s(nm.M(18.0f));
        frameLayout.setBackground(c);
        msa msaVar4 = this.f0;
        d81 d81Var2 = this.Q;
        tff viewPager = d81Var2.getViewPager();
        d81 d81Var3 = this.Q;
        Objects.requireNonNull(d81Var3);
        msaVar4.y(d81Var2, viewPager, new ag0(d81Var3, (byte) 24));
        this.f0.z(this.R);
        this.R.setLayoutParams(nqh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.R.bringToFront();
        this.Q.setDelegate(new u6g(this));
        this.Q.setCacheModel(this.h0);
        ag0 ag0Var = new ag0(msaVar2, (byte) 23);
        getBaseSimpleGlass().p = new ci0(this, ag0Var, (byte) 3);
        this.S.setBackground(getBaseSimpleGlass().b(this.S));
        this.simpleActionBar.setBackground(null);
        C0(this.T, this.U);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.U4) {
            try {
                ze zeVar = this.c;
                if (zeVar != null) {
                    zeVar.dismiss();
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = xl7.b0(this.currentAccount).T();
                if (this.g0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ki6.M0(2131751999, null));
                    this.g0.setText(spannableStringBuilder);
                }
                I0(true);
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        v20 v20Var = new v20(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.b, 16, new Class[]{rhe.class, cva.class, fdb.class, zl5.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        arrayList.add(new eke(this.b, 0, new Class[]{fdb.class}, new String[]{"paintFill"}, (Drawable[]) null, (dke) null, aje.Cj));
        int i = aje.s6;
        arrayList.add(new eke(this.b, 0, new Class[]{fdb.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, aje.b5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Qj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Rj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Sj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Tj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Uj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Vj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Wj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Xj));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.k0) {
            return super.isLightStatusBar();
        }
        if (nm.B(aje.v0(null, aje.U6, false)) <= 0.721f) {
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
        msa msaVar;
        if (this.Q == null || motionEvent == null || (msaVar = this.f0) == null || !msaVar.c() || this.f0.o(motionEvent.getX(), motionEvent.getY()) || this.Q.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    public final void n0(l81 l81Var, cb5[] cb5VarArr, w81 w81Var) {
        m81 m81Var;
        HashSet hashSet;
        long j;
        char c;
        long j2;
        cb5 cb5Var;
        ze zeVar = new ze(3, null, getParentActivity());
        zeVar.m0 = false;
        zeVar.r(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.K;
        int i = 0;
        while (i < 8) {
            if ((cb5VarArr != null && ((cb5Var = cb5VarArr[i]) == null || !cb5Var.b)) || (m81Var = (m81) l81Var.d.get(i)) == null) {
                hashSet = hashSet2;
            } else {
                hashSet2.addAll(m81Var.b);
                hashSet = hashSet2;
                long j4 = l81Var.c;
                long j5 = m81Var.a;
                l81Var.c = j4 - j5;
                this.K -= j5;
                this.M += j5;
                l81Var.d.delete(i);
                if (i == 0) {
                    this.y -= m81Var.a;
                } else if (i == 1) {
                    this.H -= m81Var.a;
                } else if (i == 2) {
                    this.r -= m81Var.a;
                } else if (i == 3) {
                    this.x -= m81Var.a;
                } else if (i == 4) {
                    this.s -= m81Var.a;
                } else if (i == 5) {
                    this.J -= m81Var.a;
                } else {
                    char c2 = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < m81Var.b.size()) {
                            v81 v81Var = (v81) m81Var.b.get(i2);
                            String absolutePath = ((v81) m81Var.b.get(i2)).a.getAbsolutePath();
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
                                this.w -= v81Var.c;
                            } else {
                                j2 = j3;
                                if (c == 0) {
                                    this.y -= v81Var.c;
                                } else if (c == 1) {
                                    this.H -= v81Var.c;
                                } else {
                                    this.f -= v81Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c2 = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= m81Var.a;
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
        if (l81Var.d.size() == 0) {
            this.h0.b.remove(l81Var);
        }
        I0(true);
        if (w81Var != null) {
            Iterator it = w81Var.j.iterator();
            while (it.hasNext()) {
                v81 v81Var2 = (v81) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(v81Var2)) {
                    long j7 = this.K;
                    long j8 = v81Var2.c;
                    this.K = j7 - j8;
                    this.M += j8;
                    hashSet4.add(v81Var2);
                    l81Var.b(v81Var2);
                    byte b = v81Var2.d;
                    if (b == 0) {
                        this.y -= v81Var2.c;
                    } else if (b == 1) {
                        this.H -= v81Var2.c;
                    } else if (b == 2) {
                        this.r -= v81Var2.c;
                    } else if (b == 3) {
                        this.x -= v81Var2.c;
                    } else if (b == 4) {
                        this.s -= v81Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            v81 v81Var3 = (v81) it2.next();
            w81 w81Var2 = this.h0;
            if (w81Var2.j.remove(v81Var3)) {
                w81Var2.k -= v81Var3.c;
            }
            ArrayList e = w81Var2.e(v81Var3.d);
            if (e != null) {
                e.remove(v81Var3);
            }
        }
        n41 Q = u41.b0(this).Q(2131624068, 36, ki6.a0(null, null, 2131752588, nm.j0(j6 - this.K, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        bh4 bh4Var = getFileLoader().d;
        bh4Var.getClass();
        bh4Var.i(new b04(bh4Var, arrayList, (byte) 26));
        getFileLoader().c();
        getFileLoader().getClass();
        og4.N.b(new fx0(this, arrayList, zeVar, (byte) 8));
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(defpackage.p r25, defpackage.h81 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s81.o0(p, h81):void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        w81 w81Var = this.h0;
        if (w81Var != null && !w81Var.j.isEmpty()) {
            if (z) {
                this.h0.d();
                d81 d81Var = this.Q;
                if (d81Var != null) {
                    d81Var.f(false);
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
        getNotificationCenter().b(this, yv7.U4);
        this.e = xl7.b0(this.currentAccount).T();
        Utilities.e.b(new w71(this, (byte) 2));
        this.e0 = System.currentTimeMillis();
        I0(false);
        G0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yv7.U4);
        try {
            ze zeVar = this.c;
            if (zeVar != null) {
                zeVar.dismiss();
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
        dd0 dd0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 30 && (dd0Var = FilesMigrationService.e) != null) {
                dd0Var.z0();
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
            a8 a8Var = this.g0;
            if (a8Var != null) {
                a8Var.setIconColor(aje.v0(null, aje.j7, false));
            }
            ni3 ni3Var = this.d0;
            if (ni3Var != null) {
                ni3Var.p0(aje.v0(null, aje.b5, false));
            }
            try {
                a8 a8Var2 = this.g0;
                if (a8Var2 != null) {
                    a8Var2.setTextColor(aje.v0(null, aje.k7, false));
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.k0) {
            this.k0 = true;
            yv7.e().k(yv7.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131748410, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) ki6.M0(2131748412, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        ss6.v("LocalDatabaseClearText2", null, 2131748411, new Object[]{nm.j0(this.e, false, false)}, spannableStringBuilder);
        zeVar.X = spannableStringBuilder;
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.j(ki6.M0(2131752592, null), new j61(this, z, (byte) 1));
        showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, null);
        }
    }

    public final void q0() {
        if (this.h0.j.size() != 0 && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ki6.M0(2131752021, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131752018, null);
            alertDialog$Builder.j(ki6.M0(2131752024, null), new x71(this, (byte) 0));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                cke.X(textView, aje.k7, null);
            }
        }
    }

    public final void s0(File file, int i, LongSparseArray longSparseArray, w81 w81Var) {
        File[] listFiles;
        int i2;
        if (file != null && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (!l0) {
                    if (file2.isDirectory()) {
                        s0(file2, i, longSparseArray, w81Var);
                    } else if (!file2.getName().equals(".nomedia")) {
                        ah4 f = getFileLoader().d.f(file2, null);
                        String lowerCase = file2.getName().toLowerCase();
                        if (!lowerCase.endsWith(".mp3") && !lowerCase.endsWith(".m4a")) {
                            i2 = i;
                        } else {
                            i2 = 3;
                        }
                        v81 v81Var = new v81(file2);
                        long length = file2.length();
                        v81Var.c = length;
                        byte b = i2;
                        if (f != null) {
                            v81Var.b = f.a;
                            v81Var.g = f.b;
                            int i3 = f.c;
                            v81Var.h = i3;
                            b = i2;
                            if (i3 == 23) {
                                b = i2;
                                if (length > 0) {
                                    b = 7;
                                }
                            }
                        }
                        v81Var.d = b;
                        long j = v81Var.b;
                        if (j != 0) {
                            l81 l81Var = (l81) longSparseArray.get(j, null);
                            l81 l81Var2 = l81Var;
                            if (l81Var == null) {
                                l81 l81Var3 = new l81(v81Var.b);
                                longSparseArray.put(v81Var.b, l81Var3);
                                l81Var2 = l81Var3;
                            }
                            l81Var2.a(v81Var, b);
                        }
                        if (b != 6) {
                            w81Var.e(b).add(v81Var);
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
            n81 n81Var = (n81) arrayList.get(i2);
            if (n81Var.a == 11 && !n81Var.i && (i = n81Var.f) >= 0) {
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

    public final void x0(ze zeVar) {
        og4.I(this.currentAccount).j();
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void y0(boolean z, long j, h81 h81Var) {
        if (z) {
            xt5.z().f();
        }
        try {
            ze zeVar = this.c;
            if (zeVar != null) {
                zeVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        getMediaDataController().D0.b();
        nm.i3(new tu(this, j, (byte) 5), 150L);
        sy6.e0(this.currentAccount).x(true);
        bh4 bh4Var = getFileLoader().d;
        bh4Var.d();
        bh4Var.a.b(new w71(this, (byte) 1));
        h81Var.run();
    }

    public final void z0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        ze zeVar = new ze(3, null, getParentActivity());
        this.c = zeVar;
        zeVar.m0 = false;
        zeVar.r(500L);
        gj7 w1 = gj7.w1(this.currentAccount);
        w1.L1.b();
        w1.H1.b();
        w1.I1.b();
        w1.J1.b();
        w1.K1.b();
        if (z) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new lj7(messagesStorage, (byte) 19));
            return;
        }
        xl7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.a.b(new lj7(messagesStorage2, (byte) 23));
    }
}
