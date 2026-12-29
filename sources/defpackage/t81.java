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
public final class t81 extends e implements ax7 {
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
    public e81 Q;
    public FrameLayout R;
    public View S;
    public int T;
    public int U;
    public int V;
    public fo0 W;
    public fo0 X;
    public int[] Y;
    public float[] Z;
    public r81 a;
    public q81 a0;
    public ov b;
    public g81 b0;
    public ze c;
    public k81 c0;
    public final boolean[] d;
    public oi3 d0;
    public long e;
    public long e0;
    public long f;
    public fua f0;
    public a8 g0;
    public long h;
    public x81 h0;
    public final ArrayList i0;
    public final ArrayList j0;
    public boolean k0;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;
    public long y;

    public t81() {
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
        if (str != null && pg4.k(i) != null) {
            return str.contains(pg4.k(i).getAbsolutePath());
        }
        return false;
    }

    public static gva h0(t81 t81Var) {
        return t81Var.simpleActionBar;
    }

    public static gva i0(t81 t81Var) {
        return t81Var.simpleActionBar;
    }

    public static gva j0(t81 t81Var) {
        return t81Var.simpleActionBar;
    }

    public static gva k0(t81 t81Var) {
        return t81Var.simpleActionBar;
    }

    public static void l0(ubf ubfVar) {
        Long l = n0;
        if (l != null) {
            ubfVar.a(l);
            if (System.currentTimeMillis() - m0 < 5000) {
                return;
            }
        }
        Utilities.f.b(new gp0(ubfVar, (byte) 3));
    }

    public static void m0(java.lang.String r12, int r13, int[] r14, defpackage.b81 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t81.m0(java.lang.String, int, int[], b81):void");
    }

    public static int r0(int r12, java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t81.r0(int, java.lang.String):int");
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

    public static void u0(ga2 ga2Var) {
        Long l;
        Long l2 = o0;
        if (l2 != null && (l = p0) != null) {
            ga2Var.a(l2, l);
        } else {
            Utilities.f.b(new nt0(ga2Var, (byte) 16));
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
                fua fuaVar = this.f0;
                fuaVar.C();
                fuaVar.requestLayout();
                fuaVar.invalidate();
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
                o81 o81Var = (o81) arrayList.get(i4);
                if (o81Var.a != 11 || o81Var.i || (i3 = o81Var.f) < 0 || !zArr[i3]) {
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
                o81 o81Var2 = (o81) arrayList.get(i5);
                if (o81Var2.a == 11 && !o81Var2.i && (i2 = o81Var2.f) >= 0) {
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
                o81 o81Var3 = (o81) arrayList.get(i7);
                if (o81Var3.a == 11 && o81Var3.i && (i = o81Var3.f) >= 0) {
                    zArr[i] = !w0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof oi2) {
                this.b.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    o81 o81Var4 = (o81) arrayList.get(U);
                    if (o81Var4.a == 11) {
                        int i9 = o81Var4.f;
                        if (i9 < 0) {
                            ((oi2) childAt).c(!w0, true);
                        } else {
                            ((oi2) childAt).c(zArr[i9], true);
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
        e81 e81Var = this.Q;
        boolean z4 = false;
        if (size > 0) {
            if (e81Var != null) {
                boolean isEmpty = this.h0.l.isEmpty();
                x81 x81Var = this.h0;
                if (!isEmpty) {
                    ArrayList arrayList = x81Var.b;
                    int size2 = arrayList.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        m81 m81Var = (m81) obj;
                        if (this.h0.l.contains(Long.valueOf(m81Var.a))) {
                            i += m81Var.b;
                        }
                    }
                    int size3 = this.h0.j.size() - i;
                    x81 x81Var2 = this.h0;
                    if (size3 > 0) {
                        G = zt6.o(fj6.G(x81Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size())), ", ", fj6.G(size3, "Files", Integer.valueOf(size3)));
                    } else {
                        G = fj6.G(x81Var2.l.size(), "Chats", Integer.valueOf(this.h0.l.size()));
                    }
                } else {
                    G = fj6.G(x81Var.j.size(), "Files", Integer.valueOf(this.h0.j.size()));
                }
                String j0 = nm.j0(this.h0.k, false, false);
                gva gvaVar = this.simpleActionBar;
                boolean z5 = fj6.a0;
                gvaVar.B();
                vo voVar = gvaVar.f;
                if (!z5 && gvaVar.O() && gvaVar.R) {
                    z = true;
                } else {
                    z = false;
                }
                voVar.c(j0, z, true);
                gva gvaVar2 = this.simpleActionBar;
                boolean z6 = fj6.a0;
                gvaVar2.B();
                if (gvaVar2.h == null) {
                    if (!TextUtils.isEmpty(G)) {
                        vo voVar2 = new vo(gvaVar2.getContext(), true, true, true);
                        gvaVar2.h = voVar2;
                        voVar2.setTextSize(nm.M(14.0f));
                        gvaVar2.h.setTextColor(gvaVar2.t0);
                        gvaVar2.h.setGravity(19);
                        gvaVar2.h.setEllipsizeByGradient(true);
                        gvaVar2.h.b(0.35f, 320L, i63.h);
                        gvaVar2.addView(gvaVar2.h, gvaVar2.indexOfChild(gvaVar2.b), euh.e(-1, 18, 51));
                        gvaVar2.t();
                    }
                    this.Q.f(true);
                    return;
                }
                vo voVar3 = gvaVar2.h;
                if (voVar3 != null && voVar3.getTag() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                vo voVar4 = gvaVar2.h;
                if (!z6 && gvaVar2.O() && gvaVar2.R) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                voVar4.c(G, z3, true);
                vo voVar5 = gvaVar2.h;
                if (TextUtils.isEmpty(G)) {
                    num = null;
                } else {
                    num = 1;
                }
                voVar5.setTag(num);
                vo voVar6 = gvaVar2.h;
                if (voVar6 != null && voVar6.getTag() != null) {
                    z4 = true;
                }
                if (z2 != z4) {
                    gvaVar2.requestLayout();
                }
                this.Q.f(true);
                return;
            }
            return;
        }
        e81Var.f(false);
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
        q81 q81Var = this.a0;
        long j10 = 0;
        boolean z = false;
        if (q81Var != null) {
            if (!this.O) {
                if (this.K > 0) {
                    s71[] s71VarArr = new s71[11];
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.j0;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        o81 o81Var = (o81) arrayList.get(i);
                        if (o81Var.a == 11) {
                            int i2 = o81Var.f;
                            boolean[] zArr = this.d;
                            if (i2 < 0) {
                                if (this.P) {
                                    long j11 = o81Var.g;
                                    boolean z2 = zArr[10];
                                    ?? obj = new Object();
                                    obj.c = j11;
                                    obj.b = z2;
                                    s71VarArr[10] = obj;
                                }
                            } else {
                                long j12 = o81Var.g;
                                boolean z3 = zArr[i2];
                                ?? obj2 = new Object();
                                obj2.c = j12;
                                obj2.b = z3;
                                s71VarArr[i2] = obj2;
                            }
                        }
                        i++;
                    }
                    if (System.currentTimeMillis() - this.e0 < 80) {
                        this.a0.n.f(true, 0.0f);
                    }
                    this.a0.e(this.K, true, s71VarArr);
                } else {
                    q81Var.e(0L, true, new s71[0]);
                }
            } else {
                q81Var.e(-1L, true, new s71[0]);
            }
        }
        k81 k81Var = this.c0;
        if (k81Var != null && !this.O) {
            t81 t81Var = k81Var.d;
            boolean[] zArr2 = t81Var.d;
            if (zArr2[0]) {
                j = t81Var.y;
            } else {
                j = 0;
            }
            if (zArr2[1]) {
                j2 = t81Var.H;
            } else {
                j2 = 0;
            }
            long j13 = j + j2;
            if (zArr2[2]) {
                j3 = t81Var.r;
            } else {
                j3 = 0;
            }
            long j14 = j13 + j3;
            if (zArr2[3]) {
                j4 = t81Var.x;
            } else {
                j4 = 0;
            }
            long j15 = j14 + j4;
            if (zArr2[4]) {
                j5 = t81Var.s;
            } else {
                j5 = 0;
            }
            long j16 = j15 + j5;
            if (zArr2[5]) {
                j6 = t81Var.w;
            } else {
                j6 = 0;
            }
            long j17 = j16 + j6;
            if (zArr2[6]) {
                j7 = t81Var.J;
            } else {
                j7 = 0;
            }
            long j18 = j17 + j7;
            if (zArr2[7]) {
                j8 = t81Var.f;
            } else {
                j8 = 0;
            }
            long j19 = j18 + j8;
            if (zArr2[8]) {
                j9 = t81Var.n;
            } else {
                j9 = 0;
            }
            long j20 = j19 + j9;
            if (zArr2[9]) {
                j10 = t81Var.I;
            }
            long j21 = j20 + j10;
            ArrayList arrayList2 = t81Var.j0;
            int i3 = 0;
            while (true) {
                if (i3 < arrayList2.size()) {
                    o81 o81Var2 = (o81) arrayList2.get(i3);
                    if (o81Var2.a == 11) {
                        int i4 = o81Var2.f;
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
            k81Var.a(j21, z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t81.I0(boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.H6));
        hashSet.add(Integer.valueOf(yle.G6));
        hashSet.add(Integer.valueOf(yle.Ej));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setTitle(fj6.M0(2131744236, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 15));
        this.simpleActionBar.B().b(1, 0, fj6.M0(2131752592, null), null, 0, null).getTextView().setTextColor(yle.v0(null, yle.xi, false));
        a8 e = this.simpleActionBar.E().a(2, 2131231253).e(3, 2131232123, fj6.M0(2131751999, null));
        this.g0 = e;
        int i = yle.j7;
        e.setIconColor(yle.v0(null, i, false));
        this.g0.setTextColor(yle.v0(null, yle.k7, false));
        this.g0.i(0.12f, i);
        boolean z = z21.a;
        if (this.g0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) fj6.M0(2131751999, null));
            this.g0.setText(spannableStringBuilder);
        }
        this.a = new r81(this, context, (byte) 0);
        fua fuaVar = new fua(context);
        this.f0 = fuaVar;
        fuaVar.setDebugLoggingEnabled(true);
        this.f0.setCommonInsetsManagedExternally(true);
        this.f0.setGeometry(new kq6(this, (byte) 11));
        fua fuaVar2 = this.f0;
        this.fragmentView = fuaVar2;
        ane.h(yle.U6, null, fuaVar2);
        ov ovVar = new ov((byte) 3, context, this);
        this.b = ovVar;
        ovVar.z1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        ov ovVar2 = this.b;
        fua fuaVar3 = this.f0;
        fuaVar3.getClass();
        ovVar2.setLayoutManager(new jh2((Object) fuaVar3, (byte) 5));
        this.f0.v(this.b, new y71(this, (byte) 2));
        this.b.setAdapter(this.a);
        d81 d81Var = new d81(this);
        d81Var.n(350L);
        i63 i63Var = i63.h;
        d81Var.o(i63Var);
        d81Var.C = false;
        d81Var.m = false;
        this.b.setItemAnimator(d81Var);
        this.b.setOnItemClickListener(new y71(this, (byte) 3));
        this.b.l(new x(this, (byte) 12));
        View view = new View(context);
        this.S = view;
        fuaVar2.addView(view, euh.e(-1, 0, 48));
        this.W = new fo0(0, new y71(this, (byte) 4), i63Var, 380L, false);
        this.X = new fo0(1, new y71(this, (byte) 5), i63Var, 380L, false);
        H0();
        getBaseSimpleGlass().j(fuaVar2, this.b, this.simpleActionBar, this.resourceProvider);
        e81 e81Var = new e81(this, context, this, this.glassEngine, this.f0);
        this.Q = e81Var;
        e81Var.H = true;
        FrameLayout frameLayout = e81Var.c;
        nm.F2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.R = frameLayout;
        in0 c = getBaseSimpleGlass().c.c(this.R, null, false);
        c.q(awg.m(this.resourceProvider));
        c.r(nm.M(9.66f));
        c.s(nm.M(18.0f));
        frameLayout.setBackground(c);
        fua fuaVar4 = this.f0;
        e81 e81Var2 = this.Q;
        qjf viewPager = e81Var2.getViewPager();
        e81 e81Var3 = this.Q;
        Objects.requireNonNull(e81Var3);
        fuaVar4.y(e81Var2, viewPager, new ag0(e81Var3, (byte) 24));
        this.f0.z(this.R);
        this.R.setLayoutParams(euh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.R.bringToFront();
        this.Q.setDelegate(new oag(this));
        this.Q.setCacheModel(this.h0);
        ag0 ag0Var = new ag0(fuaVar2, (byte) 23);
        getBaseSimpleGlass().p = new ci0(this, ag0Var, (byte) 3);
        this.S.setBackground(getBaseSimpleGlass().b(this.S));
        this.simpleActionBar.setBackground(null);
        C0(this.T, this.U);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.U4) {
            try {
                ze zeVar = this.c;
                if (zeVar != null) {
                    zeVar.dismiss();
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = cn7.c0(this.currentAccount).U();
                if (this.g0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) fj6.M0(2131751999, null));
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
        arrayList.add(new cne(this.b, 16, new Class[]{nke.class, xwa.class, yeb.class, bm5.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.b, 0, new Class[]{yeb.class}, new String[]{"paintFill"}, (Drawable[]) null, (bne) null, yle.Cj));
        int i = yle.s6;
        arrayList.add(new cne(this.b, 0, new Class[]{yeb.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, yle.b5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Qj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Rj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Sj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Tj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Uj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Vj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Wj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Xj));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.k0) {
            return super.isLightStatusBar();
        }
        if (nm.B(yle.v0(null, yle.U6, false)) <= 0.721f) {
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
        fua fuaVar;
        if (this.Q == null || motionEvent == null || (fuaVar = this.f0) == null || !fuaVar.c() || this.f0.o(motionEvent.getX(), motionEvent.getY()) || this.Q.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    public final void n0(m81 m81Var, eb5[] eb5VarArr, x81 x81Var) {
        n81 n81Var;
        HashSet hashSet;
        long j;
        char c;
        long j2;
        eb5 eb5Var;
        ze zeVar = new ze(3, null, getParentActivity());
        zeVar.m0 = false;
        zeVar.r(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.K;
        int i = 0;
        while (i < 8) {
            if ((eb5VarArr != null && ((eb5Var = eb5VarArr[i]) == null || !eb5Var.b)) || (n81Var = (n81) m81Var.d.get(i)) == null) {
                hashSet = hashSet2;
            } else {
                hashSet2.addAll(n81Var.b);
                hashSet = hashSet2;
                long j4 = m81Var.c;
                long j5 = n81Var.a;
                m81Var.c = j4 - j5;
                this.K -= j5;
                this.M += j5;
                m81Var.d.delete(i);
                if (i == 0) {
                    this.y -= n81Var.a;
                } else if (i == 1) {
                    this.H -= n81Var.a;
                } else if (i == 2) {
                    this.r -= n81Var.a;
                } else if (i == 3) {
                    this.x -= n81Var.a;
                } else if (i == 4) {
                    this.s -= n81Var.a;
                } else if (i == 5) {
                    this.J -= n81Var.a;
                } else {
                    char c2 = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < n81Var.b.size()) {
                            w81 w81Var = (w81) n81Var.b.get(i2);
                            String absolutePath = ((w81) n81Var.b.get(i2)).a.getAbsolutePath();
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
                                this.w -= w81Var.c;
                            } else {
                                j2 = j3;
                                if (c == 0) {
                                    this.y -= w81Var.c;
                                } else if (c == 1) {
                                    this.H -= w81Var.c;
                                } else {
                                    this.f -= w81Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c2 = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= n81Var.a;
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
        if (m81Var.d.size() == 0) {
            this.h0.b.remove(m81Var);
        }
        I0(true);
        if (x81Var != null) {
            Iterator it = x81Var.j.iterator();
            while (it.hasNext()) {
                w81 w81Var2 = (w81) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(w81Var2)) {
                    long j7 = this.K;
                    long j8 = w81Var2.c;
                    this.K = j7 - j8;
                    this.M += j8;
                    hashSet4.add(w81Var2);
                    m81Var.b(w81Var2);
                    byte b = w81Var2.d;
                    if (b == 0) {
                        this.y -= w81Var2.c;
                    } else if (b == 1) {
                        this.H -= w81Var2.c;
                    } else if (b == 2) {
                        this.r -= w81Var2.c;
                    } else if (b == 3) {
                        this.x -= w81Var2.c;
                    } else if (b == 4) {
                        this.s -= w81Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            w81 w81Var3 = (w81) it2.next();
            x81 x81Var2 = this.h0;
            if (x81Var2.j.remove(w81Var3)) {
                x81Var2.k -= w81Var3.c;
            }
            ArrayList e = x81Var2.e(w81Var3.d);
            if (e != null) {
                e.remove(w81Var3);
            }
        }
        o41 Q = v41.b0(this).Q(2131624068, 36, fj6.a0(null, null, 2131752588, nm.j0(j6 - this.K, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        ch4 ch4Var = getFileLoader().d;
        ch4Var.getClass();
        ch4Var.i(new c04(ch4Var, arrayList, (byte) 26));
        getFileLoader().c();
        getFileLoader().getClass();
        pg4.N.b(new kw0(this, arrayList, zeVar, (byte) 9));
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(defpackage.p r25, defpackage.i81 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t81.o0(p, i81):void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        x81 x81Var = this.h0;
        if (x81Var != null && !x81Var.j.isEmpty()) {
            if (z) {
                this.h0.d();
                e81 e81Var = this.Q;
                if (e81Var != null) {
                    e81Var.f(false);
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
        getNotificationCenter().b(this, ex7.U4);
        this.e = cn7.c0(this.currentAccount).U();
        Utilities.e.b(new x71(this, (byte) 2));
        this.e0 = System.currentTimeMillis();
        I0(false);
        G0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.U4);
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
                a8Var.setIconColor(yle.v0(null, yle.j7, false));
            }
            oi3 oi3Var = this.d0;
            if (oi3Var != null) {
                oi3Var.p0(yle.v0(null, yle.b5, false));
            }
            try {
                a8 a8Var2 = this.g0;
                if (a8Var2 != null) {
                    a8Var2.setTextColor(yle.v0(null, yle.k7, false));
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.k0) {
            this.k0 = true;
            ex7.e().k(ex7.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fj6.M0(2131748407, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) fj6.M0(2131748409, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        zt6.v("LocalDatabaseClearText2", null, 2131748408, new Object[]{nm.j0(this.e, false, false)}, spannableStringBuilder);
        zeVar.X = spannableStringBuilder;
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.j(fj6.M0(2131752592, null), new k61(this, z, (byte) 1));
        showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            ane.X(textView, yle.k7, null);
        }
    }

    public final void q0() {
        if (this.h0.j.size() != 0 && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fj6.M0(2131752021, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131752018, null);
            alertDialog$Builder.j(fj6.M0(2131752024, null), new y71(this, (byte) 0));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                ane.X(textView, yle.k7, null);
            }
        }
    }

    public final void s0(File file, int i, LongSparseArray longSparseArray, x81 x81Var) {
        File[] listFiles;
        int i2;
        if (file != null && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (!l0) {
                    if (file2.isDirectory()) {
                        s0(file2, i, longSparseArray, x81Var);
                    } else if (!file2.getName().equals(".nomedia")) {
                        bh4 f = getFileLoader().d.f(file2, null);
                        String lowerCase = file2.getName().toLowerCase();
                        if (!lowerCase.endsWith(".mp3") && !lowerCase.endsWith(".m4a")) {
                            i2 = i;
                        } else {
                            i2 = 3;
                        }
                        w81 w81Var = new w81(file2);
                        long length = file2.length();
                        w81Var.c = length;
                        byte b = i2;
                        if (f != null) {
                            w81Var.b = f.a;
                            w81Var.g = f.b;
                            int i3 = f.c;
                            w81Var.h = i3;
                            b = i2;
                            if (i3 == 23) {
                                b = i2;
                                if (length > 0) {
                                    b = 7;
                                }
                            }
                        }
                        w81Var.d = b;
                        long j = w81Var.b;
                        if (j != 0) {
                            m81 m81Var = (m81) longSparseArray.get(j, null);
                            m81 m81Var2 = m81Var;
                            if (m81Var == null) {
                                m81 m81Var3 = new m81(w81Var.b);
                                longSparseArray.put(w81Var.b, m81Var3);
                                m81Var2 = m81Var3;
                            }
                            m81Var2.a(w81Var, b);
                        }
                        if (b != 6) {
                            x81Var.e(b).add(w81Var);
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
            o81 o81Var = (o81) arrayList.get(i2);
            if (o81Var.a == 11 && !o81Var.i && (i = o81Var.f) >= 0) {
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
        pg4.I(this.currentAccount).j();
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void y0(boolean z, long j, i81 i81Var) {
        if (z) {
            zt5.z().f();
        }
        try {
            ze zeVar = this.c;
            if (zeVar != null) {
                zeVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        getMediaDataController().D0.b();
        nm.i3(new tu(this, j, (byte) 5), 150L);
        zz6.e0(this.currentAccount).x(true);
        ch4 ch4Var = getFileLoader().d;
        ch4Var.d();
        ch4Var.a.b(new x71(this, (byte) 1));
        i81Var.run();
    }

    public final void z0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        ze zeVar = new ze(3, null, getParentActivity());
        this.c = zeVar;
        zeVar.m0 = false;
        zeVar.r(500L);
        mk7 w1 = mk7.w1(this.currentAccount);
        w1.L1.b();
        w1.H1.b();
        w1.I1.b();
        w1.J1.b();
        w1.K1.b();
        if (z) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new rk7(messagesStorage, (byte) 19));
            return;
        }
        cn7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.a.b(new rk7(messagesStorage2, (byte) 23));
    }
}
