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
public final class a71 extends e implements hq7 {
    public static volatile boolean i0 = false;
    public static long j0;
    public static Long k0;
    public static Long l0;
    public static Long m0;
    public long E;
    public long F;
    public long G;
    public long H;
    public long I;
    public long J;
    public final long K;
    public boolean L;
    public boolean M;
    public m61 N;
    public FrameLayout O;
    public View P;
    public int Q;
    public int R;
    public int S;
    public fm0 T;
    public fm0 U;
    public int[] V;
    public float[] W;
    public x61 X;
    public o61 Y;
    public s61 Z;
    public y61 a;
    public pf3 a0;
    public fu b;
    public long b0;
    public id c;
    public poa c0;
    public final boolean[] d;
    public a8 d0;
    public long e;
    public e71 e0;
    public long f;
    public final ArrayList f0;
    public final ArrayList g0;
    public long h;
    public boolean h0;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;
    public long y;

    public a71() {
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
        this.E = -1L;
        this.F = -1L;
        this.G = -1L;
        this.H = -1L;
        this.I = -1L;
        this.J = -1L;
        this.K = -1L;
        this.L = true;
        this.M = true;
        this.S = -1;
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
    }

    public static cpa Y(a71 a71Var) {
        return a71Var.simpleActionBar;
    }

    public static cpa Z(a71 a71Var) {
        return a71Var.simpleActionBar;
    }

    public static cpa a0(a71 a71Var) {
        return a71Var.simpleActionBar;
    }

    public static cpa b0(a71 a71Var) {
        return a71Var.simpleActionBar;
    }

    public static void c0(ngc ngcVar) {
        Long l = k0;
        if (l != null) {
            ngcVar.a(l);
            if (System.currentTimeMillis() - j0 < 5000) {
                return;
            }
        }
        Utilities.f.c(new jn0(ngcVar, (byte) 3));
    }

    public static void d0(java.lang.String r12, int r13, int[] r14, defpackage.j61 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a71.d0(java.lang.String, int, int[], j61):void");
    }

    public static int i0(int r12, java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a71.i0(int, java.lang.String):int");
    }

    public static String k0(float f) {
        if (f < 0.001f) {
            return String.format("<%.1f%%", Float.valueOf(0.1f));
        }
        float round = Math.round(f * 100.0f);
        if (round <= 0.0f) {
            return String.format("<%d%%", 1);
        }
        return String.format("%d%%", Integer.valueOf((int) round));
    }

    public static void l0(u82 u82Var) {
        Long l;
        Long l2 = l0;
        if (l2 != null && (l = m0) != null) {
            u82Var.a(l2, l);
        } else {
            Utilities.f.c(new fv0(u82Var, (byte) 12));
        }
    }

    public static long m0(File file, int i) {
        if (file != null && !i0) {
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

    public static boolean s0(int i, String str) {
        if (str != null && zc4.k(i) != null) {
            return str.contains(zc4.k(i).getAbsolutePath());
        }
        return false;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.I6));
        hashSet.add(Integer.valueOf(xrb.N6));
        hashSet.add(Integer.valueOf(xrb.M6));
        hashSet.add(Integer.valueOf(xrb.Mj));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        this.simpleActionBar.setTitle(xd6.M0(2131744465, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 14));
        this.simpleActionBar.r().b(1, 0, xd6.M0(2131752622, null), null, 0, null).getTextView().setTextColor(xrb.w0(null, xrb.Fi, false));
        a8 e = this.simpleActionBar.u().a(2, 2131231250).e(3, 2131232116, xd6.M0(2131752033, null));
        this.d0 = e;
        int i = xrb.p7;
        e.setIconColor(xrb.w0(null, i, false));
        this.d0.setTextColor(xrb.w0(null, xrb.q7, false));
        this.d0.h(0.12f, i);
        boolean z = g11.a;
        if (this.d0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) xd6.M0(2131752033, null));
            this.d0.setText(spannableStringBuilder);
        }
        this.a = new y61(this, context, (byte) 0);
        poa poaVar = new poa(context);
        this.c0 = poaVar;
        poaVar.setDebugLoggingEnabled(true);
        this.c0.setCommonInsetsManagedExternally(true);
        this.c0.setGeometry(new rq9(this, (byte) 13));
        poa poaVar2 = this.c0;
        this.fragmentView = poaVar2;
        vsb.h(xrb.a7, null, poaVar2);
        fu fuVar = new fu((byte) 3, context, this);
        this.b = fuVar;
        fuVar.u1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        fu fuVar2 = this.b;
        poa poaVar3 = this.c0;
        poaVar3.getClass();
        fuVar2.setLayoutManager(new yf2((Object) poaVar3, (byte) 5));
        this.c0.v(this.b, new g61(this, (byte) 2));
        this.b.setAdapter(this.a);
        l61 l61Var = new l61(this);
        l61Var.n(350L);
        v43 v43Var = v43.h;
        l61Var.o(v43Var);
        l61Var.C = false;
        l61Var.m = false;
        this.b.setItemAnimator(l61Var);
        this.b.setOnItemClickListener(new g61(this, (byte) 3));
        this.b.j(new y(this, (byte) 11));
        View view = new View(context);
        this.P = view;
        poaVar2.addView(view, rwe.e(-1, 0, 48));
        this.T = new fm0(0, new g61(this, (byte) 4), v43Var, 380L, false);
        this.U = new fm0(1, new g61(this, (byte) 5), v43Var, 380L, false);
        y0();
        getBaseSimpleGlass().h(poaVar2, this.b, this.simpleActionBar, this.resourceProvider);
        m61 m61Var = new m61(this, context, this, this.glassEngine, this.c0);
        this.N = m61Var;
        m61Var.E = true;
        FrameLayout frameLayout = m61Var.c;
        hl.C2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.O = frameLayout;
        jl0 c = getBaseSimpleGlass().c.c(this.O, null, false);
        c.q(cyd.l(this.resourceProvider));
        c.r(hl.M(9.66f));
        c.s(hl.M(18.0f));
        frameLayout.setBackground(c);
        poa poaVar4 = this.c0;
        m61 m61Var2 = this.N;
        umc viewPager = m61Var2.getViewPager();
        m61 m61Var3 = this.N;
        Objects.requireNonNull(m61Var3);
        poaVar4.y(m61Var2, viewPager, new tg0(m61Var3, (byte) 21));
        this.c0.z(this.O);
        this.O.setLayoutParams(rwe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.O.bringToFront();
        this.N.setDelegate(new o15(this));
        this.N.setCacheModel(this.e0);
        tg0 tg0Var = new tg0(poaVar2, (byte) 20);
        getBaseSimpleGlass().o = new dg0(this, tg0Var, (byte) 3);
        this.P.setBackground(getBaseSimpleGlass().a(this.P));
        this.simpleActionBar.setBackground(null);
        t0(this.Q, this.R);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.O4) {
            try {
                id idVar = this.c;
                if (idVar != null) {
                    idVar.dismiss();
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = uh7.a0(this.currentAccount).S();
                if (this.d0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) xd6.M0(2131752033, null));
                    this.d0.setText(spannableStringBuilder);
                }
                z0(true);
            }
        }
    }

    public final void e0(u61 u61Var, k55[] k55VarArr, e71 e71Var) {
        v61 v61Var;
        HashSet hashSet;
        long j;
        char c;
        long j2;
        k55 k55Var;
        id idVar = new id(3, null, getParentActivity());
        idVar.j0 = false;
        idVar.q(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.H;
        int i = 0;
        while (i < 8) {
            if ((k55VarArr != null && ((k55Var = k55VarArr[i]) == null || !k55Var.b)) || (v61Var = (v61) u61Var.d.get(i)) == null) {
                hashSet = hashSet2;
            } else {
                hashSet2.addAll(v61Var.b);
                hashSet = hashSet2;
                long j4 = u61Var.c;
                long j5 = v61Var.a;
                u61Var.c = j4 - j5;
                this.H -= j5;
                this.J += j5;
                u61Var.d.delete(i);
                if (i == 0) {
                    this.y -= v61Var.a;
                } else if (i == 1) {
                    this.E -= v61Var.a;
                } else if (i == 2) {
                    this.r -= v61Var.a;
                } else if (i == 3) {
                    this.x -= v61Var.a;
                } else if (i == 4) {
                    this.s -= v61Var.a;
                } else if (i == 5) {
                    this.G -= v61Var.a;
                } else {
                    char c2 = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < v61Var.b.size()) {
                            d71 d71Var = (d71) v61Var.b.get(i2);
                            String absolutePath = ((d71) v61Var.b.get(i2)).a.getAbsolutePath();
                            if (s0(6, absolutePath)) {
                                c = c2;
                            } else if (s0(0, absolutePath) || s0(100, absolutePath)) {
                                c = 0;
                            } else if (s0(2, absolutePath) || s0(101, absolutePath)) {
                                c = 1;
                            } else {
                                c = 6;
                            }
                            int i3 = i2;
                            if (c == c2) {
                                j2 = j3;
                                this.w -= d71Var.c;
                            } else {
                                j2 = j3;
                                if (c == 0) {
                                    this.y -= d71Var.c;
                                } else if (c == 1) {
                                    this.E -= d71Var.c;
                                } else {
                                    this.f -= d71Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c2 = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= v61Var.a;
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
        if (u61Var.d.size() == 0) {
            this.e0.b.remove(u61Var);
        }
        z0(true);
        if (e71Var != null) {
            Iterator it = e71Var.j.iterator();
            while (it.hasNext()) {
                d71 d71Var2 = (d71) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(d71Var2)) {
                    long j7 = this.H;
                    long j8 = d71Var2.c;
                    this.H = j7 - j8;
                    this.J += j8;
                    hashSet4.add(d71Var2);
                    u61Var.b(d71Var2);
                    byte b = d71Var2.d;
                    if (b == 0) {
                        this.y -= d71Var2.c;
                    } else if (b == 1) {
                        this.E -= d71Var2.c;
                    } else if (b == 2) {
                        this.r -= d71Var2.c;
                    } else if (b == 3) {
                        this.x -= d71Var2.c;
                    } else if (b == 4) {
                        this.s -= d71Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            d71 d71Var3 = (d71) it2.next();
            e71 e71Var2 = this.e0;
            if (e71Var2.j.remove(d71Var3)) {
                e71Var2.k -= d71Var3.c;
            }
            ArrayList e = e71Var2.e(d71Var3.d);
            if (e != null) {
                e.remove(d71Var3);
            }
        }
        w21 Q = e31.b0(this).Q(2131624052, 36, xd6.a0(null, null, 2131752618, hl.j0(j6 - this.H, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        kd4 kd4Var = getFileLoader().d;
        kd4Var.getClass();
        kd4Var.h(new hy3(kd4Var, arrayList, (byte) 22));
        getFileLoader().c();
        getFileLoader().getClass();
        zc4.K.c(new tu0(this, arrayList, idVar, (byte) 9));
    }

    public final void f0(defpackage.p r25, defpackage.q61 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a71.f0(p, q61):void");
    }

    public final void g0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xd6.M0(2131748517, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) xd6.M0(2131748519, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        uv6.t("LocalDatabaseClearText2", null, 2131748518, new Object[]{hl.j0(this.e, false, false)}, spannableStringBuilder);
        idVar.U = spannableStringBuilder;
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.j(xd6.M0(2131752622, null), new u41((byte) 1, this, z));
        showDialog(idVar);
        TextView textView = (TextView) idVar.c(-1);
        if (textView != null) {
            vsb.X(textView, xrb.q7, null);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        t00 t00Var = new t00(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.b, 16, new Class[]{oqb.class, uqa.class, b9b.class, oh5.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        arrayList.add(new xsb(this.b, 0, new Class[]{b9b.class}, new String[]{"paintFill"}, (Drawable[]) null, (wsb) null, xrb.Kj));
        int i = xrb.y6;
        arrayList.add(new xsb(this.b, 0, new Class[]{b9b.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, xrb.h5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Yj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Zj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.ak));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.bk));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.ck));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.dk));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.ek));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.fk));
        return arrayList;
    }

    public final void h0() {
        if (this.e0.j.size() != 0 && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = xd6.M0(2131752055, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(2131752052, null);
            alertDialog$Builder.j(xd6.M0(2131752058, null), new g61(this, (byte) 0));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            showDialog(idVar);
            TextView textView = (TextView) idVar.c(-1);
            if (textView != null) {
                vsb.X(textView, xrb.q7, null);
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.h0) {
            return super.isLightStatusBar();
        }
        if (hl.B(xrb.w0(null, xrb.a7, false)) <= 0.721f) {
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
        poa poaVar;
        if (this.N == null || motionEvent == null || (poaVar = this.c0) == null || !poaVar.c() || this.c0.o(motionEvent.getX(), motionEvent.getY()) || this.N.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    public final void j0(File file, int i, LongSparseArray longSparseArray, e71 e71Var) {
        File[] listFiles;
        int i2;
        if (file != null && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (!i0) {
                    if (file2.isDirectory()) {
                        j0(file2, i, longSparseArray, e71Var);
                    } else if (!file2.getName().equals(".nomedia")) {
                        jd4 e = getFileLoader().d.e(file2, null);
                        String lowerCase = file2.getName().toLowerCase();
                        if (!lowerCase.endsWith(".mp3") && !lowerCase.endsWith(".m4a")) {
                            i2 = i;
                        } else {
                            i2 = 3;
                        }
                        d71 d71Var = new d71(file2);
                        long length = file2.length();
                        d71Var.c = length;
                        byte b = i2;
                        if (e != null) {
                            d71Var.b = e.a;
                            d71Var.g = e.b;
                            int i3 = e.c;
                            d71Var.h = i3;
                            b = i2;
                            if (i3 == 23) {
                                b = i2;
                                if (length > 0) {
                                    b = 7;
                                }
                            }
                        }
                        d71Var.d = b;
                        long j = d71Var.b;
                        if (j != 0) {
                            u61 u61Var = (u61) longSparseArray.get(j, null);
                            u61 u61Var2 = u61Var;
                            if (u61Var == null) {
                                u61 u61Var3 = new u61(d71Var.b);
                                longSparseArray.put(d71Var.b, u61Var3);
                                u61Var2 = u61Var3;
                            }
                            u61Var2.a(d71Var, b);
                        }
                        if (b != 6) {
                            e71Var.e(b).add(d71Var);
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final boolean n0() {
        int i;
        boolean[] zArr = this.d;
        int length = zArr.length;
        boolean[] zArr2 = new boolean[length];
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.g0;
            if (i2 >= arrayList.size()) {
                break;
            }
            w61 w61Var = (w61) arrayList.get(i2);
            if (w61Var.a == 11 && !w61Var.i && (i = w61Var.f) >= 0) {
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

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(id idVar) {
        zc4.H(this.currentAccount).j();
        try {
            idVar.dismiss();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        e71 e71Var = this.e0;
        if (e71Var != null && !e71Var.j.isEmpty()) {
            if (z) {
                this.e0.d();
                m61 m61Var = this.N;
                if (m61Var != null) {
                    m61Var.f(false);
                    this.N.e();
                }
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        i0 = false;
        getNotificationCenter().b(this, lq7.O4);
        this.e = uh7.a0(this.currentAccount).S();
        Utilities.e.c(new f61(this, (byte) 2));
        this.b0 = System.currentTimeMillis();
        z0(false);
        x0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, lq7.O4);
        try {
            id idVar = this.c;
            if (idVar != null) {
                idVar.dismiss();
            }
        } catch (Exception unused) {
        }
        this.c = null;
        i0 = true;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        t0(i2, i4);
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        ab0 ab0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 30 && (ab0Var = FilesMigrationService.e) != null) {
                ab0Var.E0();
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
            a8 a8Var = this.d0;
            if (a8Var != null) {
                a8Var.setIconColor(xrb.w0(null, xrb.p7, false));
            }
            pf3 pf3Var = this.a0;
            if (pf3Var != null) {
                pf3Var.t0(xrb.w0(null, xrb.h5, false));
            }
            try {
                a8 a8Var2 = this.d0;
                if (a8Var2 != null) {
                    a8Var2.setTextColor(xrb.w0(null, xrb.q7, false));
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.h0) {
            this.h0 = true;
            lq7.e().k(lq7.u4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0(boolean z, long j, q61 q61Var) {
        if (z) {
            lp5.z().f();
        }
        try {
            id idVar = this.c;
            if (idVar != null) {
                idVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        getMediaDataController().A0.b();
        hl.e3(new jt(this, j, (byte) 5), 150L);
        qu6.d0(this.currentAccount).w(true);
        kd4 kd4Var = getFileLoader().d;
        kd4Var.d();
        kd4Var.a.c(new f61(this, (byte) 1));
        q61Var.run();
    }

    public final void q0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        id idVar = new id(3, null, getParentActivity());
        this.c = idVar;
        idVar.j0 = false;
        idVar.q(500L);
        ef7 s1 = ef7.s1(this.currentAccount);
        s1.G1.b();
        s1.C1.b();
        s1.D1.b();
        s1.E1.b();
        s1.F1.b();
        if (z) {
            uh7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new rf7(messagesStorage, (byte) 17));
            return;
        }
        uh7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.a.c(new rf7(messagesStorage2, (byte) 21));
    }

    public final void r0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        y0();
        this.fragmentView.invalidate();
    }

    public final void t0(int i, int i2) {
        this.Q = i;
        this.R = i2;
        fu fuVar = this.b;
        if (fuVar != null) {
            int y = b00.y(48.0f, i, -hl.M(8.0f));
            int y2 = b00.y(48.0f, i2, -hl.M(8.0f));
            hl.w3(fuVar, 0, y, 0, y2);
            fuVar.setPadding(0, ((a.getCurrentActionBarHeight() / 2) + i) - y, 0, i2 - y2);
            View view = this.P;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = hl.M(44.0f) + a.getCurrentActionBarHeight() + i;
                this.P.setLayoutParams(layoutParams);
                y0();
            }
            if (this.c0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.c0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                poa poaVar = this.c0;
                poaVar.C();
                poaVar.requestLayout();
                poaVar.invalidate();
            }
        }
    }

    public final long u0(int i) {
        switch (i) {
            case 0:
                return this.y;
            case 1:
                return this.E;
            case 2:
                return this.r;
            case 3:
                return this.x;
            case 4:
                return this.s;
            case 5:
                return this.w;
            case 6:
                return this.G;
            case 7:
                return this.f;
            case 8:
                return this.n;
            case 9:
                return this.F;
            default:
                return 0L;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(View view) {
        int i;
        int i2;
        int i3;
        boolean n0 = n0();
        boolean[] zArr = this.d;
        ArrayList arrayList = this.g0;
        if (n0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                w61 w61Var = (w61) arrayList.get(i4);
                if (w61Var.a != 11 || w61Var.i || (i3 = w61Var.f) < 0 || !zArr[i3]) {
                }
            }
            yw0.APP_ERROR.a();
            if (view != null) {
                hl.B3(-3.0f, view, null);
                return;
            }
            return;
        }
        if (this.M) {
            int length = zArr.length;
            boolean[] zArr2 = new boolean[length];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                w61 w61Var2 = (w61) arrayList.get(i5);
                if (w61Var2.a == 11 && !w61Var2.i && (i2 = w61Var2.f) >= 0) {
                    zArr2[i2] = true;
                }
            }
            for (int i6 = 0; i6 < length; i6++) {
                if (!zArr2[i6]) {
                    zArr[i6] = !n0;
                }
            }
        } else {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                w61 w61Var3 = (w61) arrayList.get(i7);
                if (w61Var3.a == 11 && w61Var3.i && (i = w61Var3.f) >= 0) {
                    zArr[i] = !n0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof ch2) {
                this.b.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0) {
                    w61 w61Var4 = (w61) arrayList.get(S);
                    if (w61Var4.a == 11) {
                        int i9 = w61Var4.f;
                        if (i9 < 0) {
                            ((ch2) childAt).c(!n0, true);
                        } else {
                            ((ch2) childAt).c(zArr[i9], true);
                        }
                    }
                }
            }
        }
        x0();
    }

    public final void w0() {
        String G;
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        int size = this.e0.j.size();
        m61 m61Var = this.N;
        boolean z4 = false;
        if (size > 0) {
            if (m61Var != null) {
                boolean isEmpty = this.e0.l.isEmpty();
                e71 e71Var = this.e0;
                if (!isEmpty) {
                    ArrayList arrayList = e71Var.b;
                    int size2 = arrayList.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        u61 u61Var = (u61) obj;
                        if (this.e0.l.contains(Long.valueOf(u61Var.a))) {
                            i += u61Var.b;
                        }
                    }
                    int size3 = this.e0.j.size() - i;
                    e71 e71Var2 = this.e0;
                    if (size3 > 0) {
                        G = uv6.o(xd6.G(e71Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size())), ", ", xd6.G(size3, "Files", Integer.valueOf(size3)));
                    } else {
                        G = xd6.G(e71Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size()));
                    }
                } else {
                    G = xd6.G(e71Var.j.size(), "Files", Integer.valueOf(this.e0.j.size()));
                }
                String j02 = hl.j0(this.e0.k, false, false);
                cpa cpaVar = this.simpleActionBar;
                boolean z5 = xd6.a0;
                cpaVar.r();
                in inVar = cpaVar.f;
                if (!z5 && cpaVar.z() && cpaVar.M) {
                    z = true;
                } else {
                    z = false;
                }
                inVar.c(j02, z, true);
                cpa cpaVar2 = this.simpleActionBar;
                boolean z6 = xd6.a0;
                cpaVar2.r();
                if (cpaVar2.h == null) {
                    if (!TextUtils.isEmpty(G)) {
                        in inVar2 = new in(cpaVar2.getContext(), true, true, true);
                        cpaVar2.h = inVar2;
                        inVar2.setTextSize(hl.M(14.0f));
                        cpaVar2.h.setTextColor(cpaVar2.l0);
                        cpaVar2.h.setGravity(19);
                        cpaVar2.h.setEllipsizeByGradient(true);
                        cpaVar2.h.b(0.35f, 320L, v43.h);
                        cpaVar2.addView(cpaVar2.h, cpaVar2.indexOfChild(cpaVar2.b), rwe.e(-1, 18, 51));
                        cpaVar2.l();
                    }
                    this.N.f(true);
                    return;
                }
                in inVar3 = cpaVar2.h;
                if (inVar3 != null && inVar3.getTag() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                in inVar4 = cpaVar2.h;
                if (!z6 && cpaVar2.z() && cpaVar2.M) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                inVar4.c(G, z3, true);
                in inVar5 = cpaVar2.h;
                if (TextUtils.isEmpty(G)) {
                    num = null;
                } else {
                    num = 1;
                }
                inVar5.setTag(num);
                in inVar6 = cpaVar2.h;
                if (inVar6 != null && inVar6.getTag() != null) {
                    z4 = true;
                }
                if (z2 != z4) {
                    cpaVar2.requestLayout();
                }
                this.N.f(true);
                return;
            }
            return;
        }
        m61Var.f(false);
    }

    public final void x0() {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        x61 x61Var = this.X;
        long j10 = 0;
        boolean z = false;
        if (x61Var != null) {
            if (!this.L) {
                if (this.H > 0) {
                    z51[] z51VarArr = new z51[11];
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.g0;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        w61 w61Var = (w61) arrayList.get(i);
                        if (w61Var.a == 11) {
                            int i2 = w61Var.f;
                            boolean[] zArr = this.d;
                            if (i2 < 0) {
                                if (this.M) {
                                    long j11 = w61Var.g;
                                    boolean z2 = zArr[10];
                                    ?? obj = new Object();
                                    obj.c = j11;
                                    obj.b = z2;
                                    z51VarArr[10] = obj;
                                }
                            } else {
                                long j12 = w61Var.g;
                                boolean z3 = zArr[i2];
                                ?? obj2 = new Object();
                                obj2.c = j12;
                                obj2.b = z3;
                                z51VarArr[i2] = obj2;
                            }
                        }
                        i++;
                    }
                    if (System.currentTimeMillis() - this.b0 < 80) {
                        this.X.n.e(true, 0.0f);
                    }
                    this.X.e(this.H, true, z51VarArr);
                } else {
                    x61Var.e(0L, true, new z51[0]);
                }
            } else {
                x61Var.e(-1L, true, new z51[0]);
            }
        }
        s61 s61Var = this.Z;
        if (s61Var != null && !this.L) {
            a71 a71Var = s61Var.d;
            boolean[] zArr2 = a71Var.d;
            if (zArr2[0]) {
                j = a71Var.y;
            } else {
                j = 0;
            }
            if (zArr2[1]) {
                j2 = a71Var.E;
            } else {
                j2 = 0;
            }
            long j13 = j + j2;
            if (zArr2[2]) {
                j3 = a71Var.r;
            } else {
                j3 = 0;
            }
            long j14 = j13 + j3;
            if (zArr2[3]) {
                j4 = a71Var.x;
            } else {
                j4 = 0;
            }
            long j15 = j14 + j4;
            if (zArr2[4]) {
                j5 = a71Var.s;
            } else {
                j5 = 0;
            }
            long j16 = j15 + j5;
            if (zArr2[5]) {
                j6 = a71Var.w;
            } else {
                j6 = 0;
            }
            long j17 = j16 + j6;
            if (zArr2[6]) {
                j7 = a71Var.G;
            } else {
                j7 = 0;
            }
            long j18 = j17 + j7;
            if (zArr2[7]) {
                j8 = a71Var.f;
            } else {
                j8 = 0;
            }
            long j19 = j18 + j8;
            if (zArr2[8]) {
                j9 = a71Var.n;
            } else {
                j9 = 0;
            }
            long j20 = j19 + j9;
            if (zArr2[9]) {
                j10 = a71Var.F;
            }
            long j21 = j20 + j10;
            ArrayList arrayList2 = a71Var.g0;
            int i3 = 0;
            while (true) {
                if (i3 < arrayList2.size()) {
                    w61 w61Var2 = (w61) arrayList2.get(i3);
                    if (w61Var2.a == 11) {
                        int i4 = w61Var2.f;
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
            s61Var.a(j21, z);
        }
    }

    public final void y0() {
        float f;
        View view = this.P;
        if (view == null) {
            return;
        }
        fm0 fm0Var = this.T;
        float f2 = 0.0f;
        if (fm0Var == null) {
            f = 0.0f;
        } else {
            f = fm0Var.e;
        }
        fm0 fm0Var2 = this.U;
        if (fm0Var2 != null) {
            f2 = fm0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * a.getCurrentActionBarHeight()) - ((1.0f - f2) * hl.M(44.0f)));
    }

    public final void z0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a71.z0(boolean):void");
    }
}
