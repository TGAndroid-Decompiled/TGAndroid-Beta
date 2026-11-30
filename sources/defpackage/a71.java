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
public final class a71 extends e implements ap7 {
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
    public mf3 a0;
    public fu b;
    public long b0;
    public hd c;
    public ina c0;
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

    public static vna X(a71 a71Var) {
        return a71Var.simpleActionBar;
    }

    public static vna Y(a71 a71Var) {
        return a71Var.simpleActionBar;
    }

    public static vna Z(a71 a71Var) {
        return a71Var.simpleActionBar;
    }

    public static vna a0(a71 a71Var) {
        return a71Var.simpleActionBar;
    }

    public static void b0(gfc gfcVar) {
        Long l = k0;
        if (l != null) {
            gfcVar.a(l);
            if (System.currentTimeMillis() - j0 < 5000) {
                return;
            }
        }
        Utilities.f.c(new jn0(gfcVar, (byte) 3));
    }

    public static void c0(java.lang.String r12, int r13, int[] r14, defpackage.j61 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a71.c0(java.lang.String, int, int[], j61):void");
    }

    public static int h0(int r12, java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a71.h0(int, java.lang.String):int");
    }

    public static String j0(float f) {
        if (f < 0.001f) {
            return String.format("<%.1f%%", Float.valueOf(0.1f));
        }
        float round = Math.round(f * 100.0f);
        if (round <= 0.0f) {
            return String.format("<%d%%", 1);
        }
        return String.format("%d%%", Integer.valueOf((int) round));
    }

    public static void k0(t82 t82Var) {
        Long l;
        Long l2 = l0;
        if (l2 != null && (l = m0) != null) {
            t82Var.a(l2, l);
        } else {
            Utilities.f.c(new fv0(t82Var, (byte) 12));
        }
    }

    public static long l0(File file, int i) {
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

    public static boolean r0(int i, String str) {
        if (str != null && tc4.k(i) != null) {
            return str.contains(tc4.k(i).getAbsolutePath());
        }
        return false;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.N6));
        hashSet.add(Integer.valueOf(pqb.M6));
        hashSet.add(Integer.valueOf(pqb.Mj));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        this.simpleActionBar.setTitle(sc6.M0(2131744465, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 14));
        this.simpleActionBar.r().b(1, 0, sc6.M0(2131752622, null), null, 0, null).getTextView().setTextColor(pqb.w0(null, pqb.Fi, false));
        a8 e = this.simpleActionBar.v().a(2, 2131231250).e(3, 2131232116, sc6.M0(2131752033, null));
        this.d0 = e;
        int i = pqb.p7;
        e.setIconColor(pqb.w0(null, i, false));
        this.d0.setTextColor(pqb.w0(null, pqb.q7, false));
        this.d0.h(0.12f, i);
        boolean z = g11.a;
        if (this.d0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) sc6.M0(2131752033, null));
            this.d0.setText(spannableStringBuilder);
        }
        this.a = new y61(this, context, (byte) 0);
        ina inaVar = new ina(context);
        this.c0 = inaVar;
        inaVar.setDebugLoggingEnabled(true);
        this.c0.setCommonInsetsManagedExternally(true);
        this.c0.setGeometry(new kp9(this, (byte) 12));
        ina inaVar2 = this.c0;
        this.fragmentView = inaVar2;
        nrb.h(pqb.a7, null, inaVar2);
        fu fuVar = new fu((byte) 3, context, this);
        this.b = fuVar;
        fuVar.u1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        fu fuVar2 = this.b;
        ina inaVar3 = this.c0;
        inaVar3.getClass();
        fuVar2.setLayoutManager(new xf2((Object) inaVar3, (byte) 5));
        this.c0.v(this.b, new g61(this, (byte) 2));
        this.b.setAdapter(this.a);
        l61 l61Var = new l61(this);
        l61Var.n(350L);
        t43 t43Var = t43.h;
        l61Var.o(t43Var);
        l61Var.C = false;
        l61Var.m = false;
        this.b.setItemAnimator(l61Var);
        this.b.setOnItemClickListener(new g61(this, (byte) 3));
        this.b.j(new y(this, (byte) 11));
        View view = new View(context);
        this.P = view;
        inaVar2.addView(view, que.e(-1, 0, 48));
        this.T = new fm0(0, new g61(this, (byte) 4), t43Var, 380L, false);
        this.U = new fm0(1, new g61(this, (byte) 5), t43Var, 380L, false);
        y0();
        getBaseSimpleGlass().h(inaVar2, this.b, this.simpleActionBar, this.resourceProvider);
        m61 m61Var = new m61(this, context, this, this.glassEngine, this.c0);
        this.N = m61Var;
        m61Var.E = true;
        FrameLayout frameLayout = m61Var.c;
        gl.C2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.O = frameLayout;
        jl0 c = getBaseSimpleGlass().c.c(this.O, null, false);
        c.q(awd.l(this.resourceProvider));
        c.r(gl.M(9.66f));
        c.s(gl.M(18.0f));
        frameLayout.setBackground(c);
        ina inaVar4 = this.c0;
        m61 m61Var2 = this.N;
        mlc viewPager = m61Var2.getViewPager();
        m61 m61Var3 = this.N;
        Objects.requireNonNull(m61Var3);
        inaVar4.y(m61Var2, viewPager, new tg0(m61Var3, (byte) 21));
        this.c0.z(this.O);
        this.O.setLayoutParams(que.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.O.bringToFront();
        this.N.setDelegate(new t05(this));
        this.N.setCacheModel(this.e0);
        tg0 tg0Var = new tg0(inaVar2, (byte) 20);
        getBaseSimpleGlass().o = new dg0(this, tg0Var, (byte) 3);
        this.P.setBackground(getBaseSimpleGlass().a(this.P));
        this.simpleActionBar.setBackground(null);
        s0(this.Q, this.R);
        return this.fragmentView;
    }

    public final void d0(u61 u61Var, g45[] g45VarArr, e71 e71Var) {
        v61 v61Var;
        HashSet hashSet;
        long j;
        char c;
        long j2;
        g45 g45Var;
        hd hdVar = new hd(3, null, getParentActivity());
        hdVar.j0 = false;
        hdVar.q(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.H;
        int i = 0;
        while (i < 8) {
            if ((g45VarArr != null && ((g45Var = g45VarArr[i]) == null || !g45Var.b)) || (v61Var = (v61) u61Var.d.get(i)) == null) {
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
                            if (r0(6, absolutePath)) {
                                c = c2;
                            } else if (r0(0, absolutePath) || r0(100, absolutePath)) {
                                c = 0;
                            } else if (r0(2, absolutePath) || r0(101, absolutePath)) {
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
        w21 Q = e31.b0(this).Q(2131624052, 36, sc6.a0(null, null, 2131752618, gl.j0(j6 - this.H, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        ed4 ed4Var = getFileLoader().d;
        ed4Var.getClass();
        ed4Var.h(new ey3(ed4Var, arrayList, (byte) 22));
        getFileLoader().c();
        getFileLoader().getClass();
        tc4.K.c(new tu0(this, arrayList, hdVar, (byte) 9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.O4) {
            try {
                hd hdVar = this.c;
                if (hdVar != null) {
                    hdVar.dismiss();
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = rg7.a0(this.currentAccount).S();
                if (this.d0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) sc6.M0(2131752033, null));
                    this.d0.setText(spannableStringBuilder);
                }
                z0(true);
            }
        }
    }

    public final void e0(defpackage.p r25, defpackage.q61 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a71.e0(p, q61):void");
    }

    public final void f0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = sc6.M0(2131748517, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) sc6.M0(2131748519, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        uv6.s("LocalDatabaseClearText2", null, 2131748518, new Object[]{gl.j0(this.e, false, false)}, spannableStringBuilder);
        hdVar.U = spannableStringBuilder;
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.j(sc6.M0(2131752622, null), new u41((byte) 1, this, z));
        showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            nrb.X(textView, pqb.q7, null);
        }
    }

    public final void g0() {
        if (this.e0.j.size() != 0 && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = sc6.M0(2131752055, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(2131752052, null);
            alertDialog$Builder.j(sc6.M0(2131752058, null), new g61(this, (byte) 0));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                nrb.X(textView, pqb.q7, null);
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        t00 t00Var = new t00(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.b, 16, new Class[]{gpb.class, mpa.class, u7b.class, kg5.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        arrayList.add(new prb(this.b, 0, new Class[]{u7b.class}, new String[]{"paintFill"}, (Drawable[]) null, (orb) null, pqb.Kj));
        int i = pqb.y6;
        arrayList.add(new prb(this.b, 0, new Class[]{u7b.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, pqb.h5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Yj));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Zj));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.ak));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.bk));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.ck));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.dk));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.ek));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.fk));
        return arrayList;
    }

    public final void i0(File file, int i, LongSparseArray longSparseArray, e71 e71Var) {
        File[] listFiles;
        int i2;
        if (file != null && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (!i0) {
                    if (file2.isDirectory()) {
                        i0(file2, i, longSparseArray, e71Var);
                    } else if (!file2.getName().equals(".nomedia")) {
                        dd4 e = getFileLoader().d.e(file2, null);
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

    @Override
    public final boolean isLightStatusBar() {
        if (!this.h0) {
            return super.isLightStatusBar();
        }
        if (gl.B(pqb.w0(null, pqb.a7, false)) <= 0.721f) {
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
        ina inaVar;
        if (this.N == null || motionEvent == null || (inaVar = this.c0) == null || !inaVar.c() || this.c0.o(motionEvent.getX(), motionEvent.getY()) || this.N.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    public final boolean m0() {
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

    public final void n0(hd hdVar) {
        tc4.H(this.currentAccount).j();
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(boolean z, long j, q61 q61Var) {
        if (z) {
            ho5.z().f();
        }
        try {
            hd hdVar = this.c;
            if (hdVar != null) {
                hdVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        getMediaDataController().A0.b();
        gl.e3(new jt(this, j, (byte) 5), 150L);
        ot6.d0(this.currentAccount).w(true);
        ed4 ed4Var = getFileLoader().d;
        ed4Var.d();
        ed4Var.a.c(new f61(this, (byte) 1));
        q61Var.run();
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
        getNotificationCenter().b(this, ep7.O4);
        this.e = rg7.a0(this.currentAccount).S();
        Utilities.e.c(new f61(this, (byte) 2));
        this.b0 = System.currentTimeMillis();
        z0(false);
        x0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ep7.O4);
        try {
            hd hdVar = this.c;
            if (hdVar != null) {
                hdVar.dismiss();
            }
        } catch (Exception unused) {
        }
        this.c = null;
        i0 = true;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        s0(i2, i4);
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
                a8Var.setIconColor(pqb.w0(null, pqb.p7, false));
            }
            mf3 mf3Var = this.a0;
            if (mf3Var != null) {
                mf3Var.s0(pqb.w0(null, pqb.h5, false));
            }
            try {
                a8 a8Var2 = this.d0;
                if (a8Var2 != null) {
                    a8Var2.setTextColor(pqb.w0(null, pqb.q7, false));
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.h0) {
            this.h0 = true;
            ep7.e().k(ep7.u4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        hd hdVar = new hd(3, null, getParentActivity());
        this.c = hdVar;
        hdVar.j0 = false;
        hdVar.q(500L);
        ce7 s1 = ce7.s1(this.currentAccount);
        s1.G1.b();
        s1.C1.b();
        s1.D1.b();
        s1.E1.b();
        s1.F1.b();
        if (z) {
            rg7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new pe7(messagesStorage, (byte) 17));
            return;
        }
        rg7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.a.c(new pe7(messagesStorage2, (byte) 21));
    }

    public final void q0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        y0();
        this.fragmentView.invalidate();
    }

    public final void s0(int i, int i2) {
        this.Q = i;
        this.R = i2;
        fu fuVar = this.b;
        if (fuVar != null) {
            int y = b00.y(48.0f, i, -gl.M(8.0f));
            int y2 = b00.y(48.0f, i2, -gl.M(8.0f));
            gl.w3(fuVar, 0, y, 0, y2);
            fuVar.setPadding(0, ((a.getCurrentActionBarHeight() / 2) + i) - y, 0, i2 - y2);
            View view = this.P;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = gl.M(44.0f) + a.getCurrentActionBarHeight() + i;
                this.P.setLayoutParams(layoutParams);
                y0();
            }
            if (this.c0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.c0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                ina inaVar = this.c0;
                inaVar.C();
                inaVar.requestLayout();
                inaVar.invalidate();
            }
        }
    }

    public final long t0(int i) {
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

    public final void u0(View view) {
        int i;
        int i2;
        int i3;
        boolean m02 = m0();
        boolean[] zArr = this.d;
        ArrayList arrayList = this.g0;
        if (m02) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                w61 w61Var = (w61) arrayList.get(i4);
                if (w61Var.a != 11 || w61Var.i || (i3 = w61Var.f) < 0 || !zArr[i3]) {
                }
            }
            yw0.APP_ERROR.a();
            if (view != null) {
                gl.B3(-3.0f, view, null);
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
                    zArr[i6] = !m02;
                }
            }
        } else {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                w61 w61Var3 = (w61) arrayList.get(i7);
                if (w61Var3.a == 11 && w61Var3.i && (i = w61Var3.f) >= 0) {
                    zArr[i] = !m02;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof bh2) {
                this.b.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0) {
                    w61 w61Var4 = (w61) arrayList.get(S);
                    if (w61Var4.a == 11) {
                        int i9 = w61Var4.f;
                        if (i9 < 0) {
                            ((bh2) childAt).c(!m02, true);
                        } else {
                            ((bh2) childAt).c(zArr[i9], true);
                        }
                    }
                }
            }
        }
        x0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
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
                        G = me4.y(sc6.G(e71Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size())), ", ", sc6.G(size3, "Files", Integer.valueOf(size3)));
                    } else {
                        G = sc6.G(e71Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size()));
                    }
                } else {
                    G = sc6.G(e71Var.j.size(), "Files", Integer.valueOf(this.e0.j.size()));
                }
                String j02 = gl.j0(this.e0.k, false, false);
                vna vnaVar = this.simpleActionBar;
                boolean z5 = sc6.a0;
                vnaVar.r();
                hn hnVar = vnaVar.f;
                if (!z5 && vnaVar.A() && vnaVar.M) {
                    z = true;
                } else {
                    z = false;
                }
                hnVar.c(j02, z, true);
                vna vnaVar2 = this.simpleActionBar;
                boolean z6 = sc6.a0;
                vnaVar2.r();
                if (vnaVar2.h == null) {
                    if (!TextUtils.isEmpty(G)) {
                        hn hnVar2 = new hn(vnaVar2.getContext(), true, true, true);
                        vnaVar2.h = hnVar2;
                        hnVar2.setTextSize(gl.M(14.0f));
                        vnaVar2.h.setTextColor(vnaVar2.l0);
                        vnaVar2.h.setGravity(19);
                        vnaVar2.h.setEllipsizeByGradient(true);
                        vnaVar2.h.b(0.35f, 320L, t43.h);
                        vnaVar2.addView(vnaVar2.h, vnaVar2.indexOfChild(vnaVar2.b), que.e(-1, 18, 51));
                        vnaVar2.l();
                    }
                    this.N.f(true);
                    return;
                }
                hn hnVar3 = vnaVar2.h;
                if (hnVar3 != null && hnVar3.getTag() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                hn hnVar4 = vnaVar2.h;
                if (!z6 && vnaVar2.A() && vnaVar2.M) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                hnVar4.c(G, z3, true);
                hn hnVar5 = vnaVar2.h;
                if (TextUtils.isEmpty(G)) {
                    num = null;
                } else {
                    num = 1;
                }
                hnVar5.setTag(num);
                hn hnVar6 = vnaVar2.h;
                if (hnVar6 != null && hnVar6.getTag() != null) {
                    z4 = true;
                }
                if (z2 != z4) {
                    vnaVar2.requestLayout();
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
        view.setTranslationY(((-(1.0f - f)) * a.getCurrentActionBarHeight()) - ((1.0f - f2) * gl.M(44.0f)));
    }

    public final void z0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a71.z0(boolean):void");
    }
}
