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
public final class l81 extends e implements kv7 {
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
    public x71 N;
    public FrameLayout O;
    public View P;
    public int Q;
    public int R;
    public int S;
    public on0 T;
    public on0 U;
    public int[] V;
    public float[] W;
    public i81 X;
    public z71 Y;
    public d81 Z;
    public j81 a;
    public yh3 a0;
    public cv b;
    public long b0;
    public de c;
    public eua c0;
    public final boolean[] d;
    public c8 d0;
    public long e;
    public p81 e0;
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

    public l81() {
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

    public static yua a0(l81 l81Var) {
        return l81Var.simpleActionBar;
    }

    public static yua b0(l81 l81Var) {
        return l81Var.simpleActionBar;
    }

    public static yua c0(l81 l81Var) {
        return l81Var.simpleActionBar;
    }

    public static yua d0(l81 l81Var) {
        return l81Var.simpleActionBar;
    }

    public static void e0(qmc qmcVar) {
        Long l = k0;
        if (l != null) {
            qmcVar.a(l);
            if (System.currentTimeMillis() - j0 < 5000) {
                return;
            }
        }
        Utilities.f.b(new so0(qmcVar, (byte) 3));
    }

    public static void f0(java.lang.String r12, int r13, int[] r14, defpackage.u71 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l81.f0(java.lang.String, int, int[], u71):void");
    }

    public static int k0(int r12, java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l81.k0(int, java.lang.String):int");
    }

    public static String m0(float f) {
        if (f < 0.001f) {
            return String.format("<%.1f%%", Float.valueOf(0.1f));
        }
        float round = Math.round(f * 100.0f);
        if (round <= 0.0f) {
            return String.format("<%d%%", 1);
        }
        return String.format("%d%%", Integer.valueOf((int) round));
    }

    public static void n0(la2 la2Var) {
        Long l;
        Long l2 = l0;
        if (l2 != null && (l = m0) != null) {
            la2Var.a(l2, l);
        } else {
            Utilities.f.b(new ct0(la2Var, (byte) 15));
        }
    }

    public static long o0(File file, int i) {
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

    public static boolean u0(int i, String str) {
        if (str != null && uf4.k(i) != null) {
            return str.contains(uf4.k(i).getAbsolutePath());
        }
        return false;
    }

    public final void A0() {
        float f;
        View view = this.P;
        if (view == null) {
            return;
        }
        on0 on0Var = this.T;
        float f2 = 0.0f;
        if (on0Var == null) {
            f = 0.0f;
        } else {
            f = on0Var.e;
        }
        on0 on0Var2 = this.U;
        if (on0Var2 != null) {
            f2 = on0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * a.getCurrentActionBarHeight()) - ((1.0f - f2) * bm.M(44.0f)));
    }

    public final void B0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l81.B0(boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.C6));
        hashSet.add(Integer.valueOf(vxb.H6));
        hashSet.add(Integer.valueOf(vxb.G6));
        hashSet.add(Integer.valueOf(vxb.Ej));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setTitle(fi6.M0(2131744376, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 15));
        this.simpleActionBar.A().b(1, 0, fi6.M0(2131752624, null), null, 0, null).getTextView().setTextColor(vxb.v0(null, vxb.xi, false));
        c8 e = this.simpleActionBar.D().a(2, 2131231250).e(3, 2131232118, fi6.M0(2131752035, null));
        this.d0 = e;
        int i = vxb.j7;
        e.setIconColor(vxb.v0(null, i, false));
        this.d0.setTextColor(vxb.v0(null, vxb.k7, false));
        this.d0.i(0.12f, i);
        boolean z = o21.a;
        if (this.d0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) fi6.M0(2131752035, null));
            this.d0.setText(spannableStringBuilder);
        }
        this.a = new j81(this, context, (byte) 0);
        eua euaVar = new eua(context);
        this.c0 = euaVar;
        euaVar.setDebugLoggingEnabled(true);
        this.c0.setCommonInsetsManagedExternally(true);
        this.c0.setGeometry(new vv9(this, (byte) 14));
        eua euaVar2 = this.c0;
        this.fragmentView = euaVar2;
        xyb.h(vxb.U6, null, euaVar2);
        cv cvVar = new cv((byte) 3, context, this);
        this.b = cvVar;
        cvVar.y1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        cv cvVar2 = this.b;
        eua euaVar3 = this.c0;
        euaVar3.getClass();
        cvVar2.setLayoutManager(new wh2((Object) euaVar3, (byte) 5));
        this.c0.v(this.b, new r71(this, (byte) 2));
        this.b.setAdapter(this.a);
        w71 w71Var = new w71(this);
        w71Var.n(350L);
        f73 f73Var = f73.h;
        w71Var.o(f73Var);
        w71Var.C = false;
        w71Var.m = false;
        this.b.setItemAnimator(w71Var);
        this.b.setOnItemClickListener(new r71(this, (byte) 3));
        this.b.k(new y(this, (byte) 11));
        View view = new View(context);
        this.P = view;
        euaVar2.addView(view, x2f.e(-1, 0, 48));
        this.T = new on0(0, new r71(this, (byte) 4), f73Var, 380L, false);
        this.U = new on0(1, new r71(this, (byte) 5), f73Var, 380L, false);
        A0();
        getBaseSimpleGlass().j(euaVar2, this.b, this.simpleActionBar, this.resourceProvider);
        x71 x71Var = new x71(this, context, this, this.glassEngine, this.c0);
        this.N = x71Var;
        x71Var.E = true;
        FrameLayout frameLayout = x71Var.c;
        bm.E2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.O = frameLayout;
        rm0 c = getBaseSimpleGlass().c.c(this.O, null, false);
        c.q(g4e.l(this.resourceProvider));
        c.r(bm.M(9.66f));
        c.s(bm.M(18.0f));
        frameLayout.setBackground(c);
        eua euaVar4 = this.c0;
        x71 x71Var2 = this.N;
        vsc viewPager = x71Var2.getViewPager();
        x71 x71Var3 = this.N;
        Objects.requireNonNull(x71Var3);
        euaVar4.y(x71Var2, viewPager, new mh0(x71Var3, (byte) 22));
        this.c0.z(this.O);
        this.O.setLayoutParams(x2f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.O.bringToFront();
        this.N.setDelegate(new pv2(this));
        this.N.setCacheModel(this.e0);
        mh0 mh0Var = new mh0(euaVar2, (byte) 21);
        getBaseSimpleGlass().p = new nh0(this, mh0Var, (byte) 3);
        this.P.setBackground(getBaseSimpleGlass().b(this.P));
        this.simpleActionBar.setBackground(null);
        v0(this.Q, this.R);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.Q4) {
            try {
                de deVar = this.c;
                if (deVar != null) {
                    deVar.dismiss();
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = wl7.a0(this.currentAccount).S();
                if (this.d0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) fi6.M0(2131752035, null));
                    this.d0.setText(spannableStringBuilder);
                }
                B0(true);
            }
        }
    }

    public final void g0(f81 f81Var, m95[] m95VarArr, p81 p81Var) {
        g81 g81Var;
        HashSet hashSet;
        long j;
        char c;
        long j2;
        m95 m95Var;
        de deVar = new de(3, null, getParentActivity());
        deVar.j0 = false;
        deVar.r(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.H;
        int i = 0;
        while (i < 8) {
            if ((m95VarArr != null && ((m95Var = m95VarArr[i]) == null || !m95Var.b)) || (g81Var = (g81) f81Var.d.get(i)) == null) {
                hashSet = hashSet2;
            } else {
                hashSet2.addAll(g81Var.b);
                hashSet = hashSet2;
                long j4 = f81Var.c;
                long j5 = g81Var.a;
                f81Var.c = j4 - j5;
                this.H -= j5;
                this.J += j5;
                f81Var.d.delete(i);
                if (i == 0) {
                    this.y -= g81Var.a;
                } else if (i == 1) {
                    this.E -= g81Var.a;
                } else if (i == 2) {
                    this.r -= g81Var.a;
                } else if (i == 3) {
                    this.x -= g81Var.a;
                } else if (i == 4) {
                    this.s -= g81Var.a;
                } else if (i == 5) {
                    this.G -= g81Var.a;
                } else {
                    char c2 = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < g81Var.b.size()) {
                            o81 o81Var = (o81) g81Var.b.get(i2);
                            String absolutePath = ((o81) g81Var.b.get(i2)).a.getAbsolutePath();
                            if (u0(6, absolutePath)) {
                                c = c2;
                            } else if (u0(0, absolutePath) || u0(100, absolutePath)) {
                                c = 0;
                            } else if (u0(2, absolutePath) || u0(101, absolutePath)) {
                                c = 1;
                            } else {
                                c = 6;
                            }
                            int i3 = i2;
                            if (c == c2) {
                                j2 = j3;
                                this.w -= o81Var.c;
                            } else {
                                j2 = j3;
                                if (c == 0) {
                                    this.y -= o81Var.c;
                                } else if (c == 1) {
                                    this.E -= o81Var.c;
                                } else {
                                    this.f -= o81Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c2 = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= g81Var.a;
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
        if (f81Var.d.size() == 0) {
            this.e0.b.remove(f81Var);
        }
        B0(true);
        if (p81Var != null) {
            Iterator it = p81Var.j.iterator();
            while (it.hasNext()) {
                o81 o81Var2 = (o81) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(o81Var2)) {
                    long j7 = this.H;
                    long j8 = o81Var2.c;
                    this.H = j7 - j8;
                    this.J += j8;
                    hashSet4.add(o81Var2);
                    f81Var.b(o81Var2);
                    byte b = o81Var2.d;
                    if (b == 0) {
                        this.y -= o81Var2.c;
                    } else if (b == 1) {
                        this.E -= o81Var2.c;
                    } else if (b == 2) {
                        this.r -= o81Var2.c;
                    } else if (b == 3) {
                        this.x -= o81Var2.c;
                    } else if (b == 4) {
                        this.s -= o81Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            o81 o81Var3 = (o81) it2.next();
            p81 p81Var2 = this.e0;
            if (p81Var2.j.remove(o81Var3)) {
                p81Var2.k -= o81Var3.c;
            }
            ArrayList e = p81Var2.e(o81Var3.d);
            if (e != null) {
                e.remove(o81Var3);
            }
        }
        e41 Q = m41.b0(this).Q(2131624053, 36, fi6.a0(null, null, 2131752620, bm.j0(j6 - this.H, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        gg4 gg4Var = getFileLoader().d;
        gg4Var.getClass();
        gg4Var.i(new x24(gg4Var, arrayList, (byte) 22));
        getFileLoader().c();
        getFileLoader().getClass();
        uf4.K.b(new xw0(this, arrayList, deVar, (byte) 8));
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        b20 b20Var = new b20(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.b, 16, new Class[]{nwb.class, mwa.class, zeb.class, tl5.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        arrayList.add(new zyb(this.b, 0, new Class[]{zeb.class}, new String[]{"paintFill"}, (Drawable[]) null, (yyb) null, vxb.Cj));
        int i = vxb.s6;
        arrayList.add(new zyb(this.b, 0, new Class[]{zeb.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, vxb.b5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Qj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Rj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Sj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Tj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Uj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Vj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Wj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Xj));
        return arrayList;
    }

    public final void h0(defpackage.p r25, defpackage.b81 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l81.h0(p, b81):void");
    }

    public final void i0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fi6.M0(2131748489, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) fi6.M0(2131748491, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        a37.s("LocalDatabaseClearText2", null, 2131748490, new Object[]{bm.j0(this.e, false, false)}, spannableStringBuilder);
        deVar.U = spannableStringBuilder;
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        alertDialog$Builder.j(fi6.M0(2131752624, null), new c61((byte) 1, this, z));
        showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            xyb.X(textView, vxb.k7, null);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.h0) {
            return super.isLightStatusBar();
        }
        if (bm.B(vxb.v0(null, vxb.U6, false)) <= 0.721f) {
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
        eua euaVar;
        if (this.N == null || motionEvent == null || (euaVar = this.c0) == null || !euaVar.c() || this.c0.o(motionEvent.getX(), motionEvent.getY()) || this.N.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    public final void j0() {
        if (this.e0.j.size() != 0 && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fi6.M0(2131752057, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.M0(2131752054, null);
            alertDialog$Builder.j(fi6.M0(2131752060, null), new r71(this, (byte) 0));
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                xyb.X(textView, vxb.k7, null);
            }
        }
    }

    public final void l0(File file, int i, LongSparseArray longSparseArray, p81 p81Var) {
        File[] listFiles;
        int i2;
        if (file != null && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (!i0) {
                    if (file2.isDirectory()) {
                        l0(file2, i, longSparseArray, p81Var);
                    } else if (!file2.getName().equals(".nomedia")) {
                        fg4 f = getFileLoader().d.f(file2, null);
                        String lowerCase = file2.getName().toLowerCase();
                        if (!lowerCase.endsWith(".mp3") && !lowerCase.endsWith(".m4a")) {
                            i2 = i;
                        } else {
                            i2 = 3;
                        }
                        o81 o81Var = new o81(file2);
                        long length = file2.length();
                        o81Var.c = length;
                        byte b = i2;
                        if (f != null) {
                            o81Var.b = f.a;
                            o81Var.g = f.b;
                            int i3 = f.c;
                            o81Var.h = i3;
                            b = i2;
                            if (i3 == 23) {
                                b = i2;
                                if (length > 0) {
                                    b = 7;
                                }
                            }
                        }
                        o81Var.d = b;
                        long j = o81Var.b;
                        if (j != 0) {
                            f81 f81Var = (f81) longSparseArray.get(j, null);
                            f81 f81Var2 = f81Var;
                            if (f81Var == null) {
                                f81 f81Var3 = new f81(o81Var.b);
                                longSparseArray.put(o81Var.b, f81Var3);
                                f81Var2 = f81Var3;
                            }
                            f81Var2.a(o81Var, b);
                        }
                        if (b != 6) {
                            p81Var.e(b).add(o81Var);
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        p81 p81Var = this.e0;
        if (p81Var != null && !p81Var.j.isEmpty()) {
            if (z) {
                this.e0.d();
                x71 x71Var = this.N;
                if (x71Var != null) {
                    x71Var.f(false);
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
        getNotificationCenter().b(this, ov7.Q4);
        this.e = wl7.a0(this.currentAccount).S();
        Utilities.e.b(new q71(this, (byte) 2));
        this.b0 = System.currentTimeMillis();
        B0(false);
        z0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ov7.Q4);
        try {
            de deVar = this.c;
            if (deVar != null) {
                deVar.dismiss();
            }
        } catch (Exception unused) {
        }
        this.c = null;
        i0 = true;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        v0(i2, i4);
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        kc0 kc0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 30 && (kc0Var = FilesMigrationService.e) != null) {
                kc0Var.y0();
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
            c8 c8Var = this.d0;
            if (c8Var != null) {
                c8Var.setIconColor(vxb.v0(null, vxb.j7, false));
            }
            yh3 yh3Var = this.a0;
            if (yh3Var != null) {
                yh3Var.o0(vxb.v0(null, vxb.b5, false));
            }
            try {
                c8 c8Var2 = this.d0;
                if (c8Var2 != null) {
                    c8Var2.setTextColor(vxb.v0(null, vxb.k7, false));
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.h0) {
            this.h0 = true;
            ov7.e().k(ov7.w4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final boolean p0() {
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
            h81 h81Var = (h81) arrayList.get(i2);
            if (h81Var.a == 11 && !h81Var.i && (i = h81Var.f) >= 0) {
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

    public final void q0(de deVar) {
        uf4.H(this.currentAccount).j();
        try {
            deVar.dismiss();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void r0(boolean z, long j, b81 b81Var) {
        if (z) {
            pt5.z().f();
        }
        try {
            de deVar = this.c;
            if (deVar != null) {
                deVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        getMediaDataController().A0.b();
        bm.g3(new hu(this, j, (byte) 5), 150L);
        my6.d0(this.currentAccount).w(true);
        gg4 gg4Var = getFileLoader().d;
        gg4Var.d();
        gg4Var.a.b(new q71(this, (byte) 1));
        b81Var.run();
    }

    public final void s0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        de deVar = new de(3, null, getParentActivity());
        this.c = deVar;
        deVar.j0 = false;
        deVar.r(500L);
        ij7 s1 = ij7.s1(this.currentAccount);
        s1.I1.b();
        s1.E1.b();
        s1.F1.b();
        s1.G1.b();
        s1.H1.b();
        if (z) {
            wl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new uj7(messagesStorage, (byte) 18));
            return;
        }
        wl7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.a.b(new uj7(messagesStorage2, (byte) 22));
    }

    public final void t0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        A0();
        this.fragmentView.invalidate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, int i2) {
        this.Q = i;
        this.R = i2;
        cv cvVar = this.b;
        if (cvVar != null) {
            int z = o40.z(48.0f, i, -bm.M(8.0f));
            int z2 = o40.z(48.0f, i2, -bm.M(8.0f));
            bm.y3(cvVar, 0, z, 0, z2);
            cvVar.setPadding(0, ((a.getCurrentActionBarHeight() / 2) + i) - z, 0, i2 - z2);
            View view = this.P;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = bm.M(44.0f) + a.getCurrentActionBarHeight() + i;
                this.P.setLayoutParams(layoutParams);
                A0();
            }
            if (this.c0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.c0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                eua euaVar = this.c0;
                euaVar.C();
                euaVar.requestLayout();
                euaVar.invalidate();
            }
        }
    }

    public final long w0(int i) {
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

    public final void x0(View view) {
        int i;
        int i2;
        int i3;
        boolean p0 = p0();
        boolean[] zArr = this.d;
        ArrayList arrayList = this.g0;
        if (p0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                h81 h81Var = (h81) arrayList.get(i4);
                if (h81Var.a != 11 || h81Var.i || (i3 = h81Var.f) < 0 || !zArr[i3]) {
                }
            }
            gy0.APP_ERROR.a();
            if (view != null) {
                bm.D3(-3.0f, view, null);
                return;
            }
            return;
        }
        if (this.M) {
            int length = zArr.length;
            boolean[] zArr2 = new boolean[length];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                h81 h81Var2 = (h81) arrayList.get(i5);
                if (h81Var2.a == 11 && !h81Var2.i && (i2 = h81Var2.f) >= 0) {
                    zArr2[i2] = true;
                }
            }
            for (int i6 = 0; i6 < length; i6++) {
                if (!zArr2[i6]) {
                    zArr[i6] = !p0;
                }
            }
        } else {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                h81 h81Var3 = (h81) arrayList.get(i7);
                if (h81Var3.a == 11 && h81Var3.i && (i = h81Var3.f) >= 0) {
                    zArr[i] = !p0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof dj2) {
                this.b.getClass();
                int T = RecyclerView.T(childAt);
                if (T >= 0) {
                    h81 h81Var4 = (h81) arrayList.get(T);
                    if (h81Var4.a == 11) {
                        int i9 = h81Var4.f;
                        if (i9 < 0) {
                            ((dj2) childAt).c(!p0, true);
                        } else {
                            ((dj2) childAt).c(zArr[i9], true);
                        }
                    }
                }
            }
        }
        z0();
    }

    public final void y0() {
        String G;
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        int size = this.e0.j.size();
        x71 x71Var = this.N;
        boolean z4 = false;
        if (size > 0) {
            if (x71Var != null) {
                boolean isEmpty = this.e0.l.isEmpty();
                p81 p81Var = this.e0;
                if (!isEmpty) {
                    ArrayList arrayList = p81Var.b;
                    int size2 = arrayList.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        f81 f81Var = (f81) obj;
                        if (this.e0.l.contains(Long.valueOf(f81Var.a))) {
                            i += f81Var.b;
                        }
                    }
                    int size3 = this.e0.j.size() - i;
                    p81 p81Var2 = this.e0;
                    if (size3 > 0) {
                        G = go4.x(fi6.G(p81Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size())), ", ", fi6.G(size3, "Files", Integer.valueOf(size3)));
                    } else {
                        G = fi6.G(p81Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size()));
                    }
                } else {
                    G = fi6.G(p81Var.j.size(), "Files", Integer.valueOf(this.e0.j.size()));
                }
                String j02 = bm.j0(this.e0.k, false, false);
                yua yuaVar = this.simpleActionBar;
                boolean z5 = fi6.a0;
                yuaVar.A();
                jo joVar = yuaVar.f;
                if (!z5 && yuaVar.N() && yuaVar.O) {
                    z = true;
                } else {
                    z = false;
                }
                joVar.c(j02, z, true);
                yua yuaVar2 = this.simpleActionBar;
                boolean z6 = fi6.a0;
                yuaVar2.A();
                if (yuaVar2.h == null) {
                    if (!TextUtils.isEmpty(G)) {
                        jo joVar2 = new jo(yuaVar2.getContext(), true, true, true);
                        yuaVar2.h = joVar2;
                        joVar2.setTextSize(bm.M(14.0f));
                        yuaVar2.h.setTextColor(yuaVar2.q0);
                        yuaVar2.h.setGravity(19);
                        yuaVar2.h.setEllipsizeByGradient(true);
                        yuaVar2.h.b(0.35f, 320L, f73.h);
                        yuaVar2.addView(yuaVar2.h, yuaVar2.indexOfChild(yuaVar2.b), x2f.e(-1, 18, 51));
                        yuaVar2.r();
                    }
                    this.N.f(true);
                    return;
                }
                jo joVar3 = yuaVar2.h;
                if (joVar3 != null && joVar3.getTag() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                jo joVar4 = yuaVar2.h;
                if (!z6 && yuaVar2.N() && yuaVar2.O) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                joVar4.c(G, z3, true);
                jo joVar5 = yuaVar2.h;
                if (TextUtils.isEmpty(G)) {
                    num = null;
                } else {
                    num = 1;
                }
                joVar5.setTag(num);
                jo joVar6 = yuaVar2.h;
                if (joVar6 != null && joVar6.getTag() != null) {
                    z4 = true;
                }
                if (z2 != z4) {
                    yuaVar2.requestLayout();
                }
                this.N.f(true);
                return;
            }
            return;
        }
        x71Var.f(false);
    }

    public final void z0() {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        i81 i81Var = this.X;
        long j10 = 0;
        boolean z = false;
        if (i81Var != null) {
            if (!this.L) {
                if (this.H > 0) {
                    k71[] k71VarArr = new k71[11];
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.g0;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        h81 h81Var = (h81) arrayList.get(i);
                        if (h81Var.a == 11) {
                            int i2 = h81Var.f;
                            boolean[] zArr = this.d;
                            if (i2 < 0) {
                                if (this.M) {
                                    long j11 = h81Var.g;
                                    boolean z2 = zArr[10];
                                    ?? obj = new Object();
                                    obj.c = j11;
                                    obj.b = z2;
                                    k71VarArr[10] = obj;
                                }
                            } else {
                                long j12 = h81Var.g;
                                boolean z3 = zArr[i2];
                                ?? obj2 = new Object();
                                obj2.c = j12;
                                obj2.b = z3;
                                k71VarArr[i2] = obj2;
                            }
                        }
                        i++;
                    }
                    if (System.currentTimeMillis() - this.b0 < 80) {
                        this.X.n.e(true, 0.0f);
                    }
                    this.X.e(this.H, true, k71VarArr);
                } else {
                    i81Var.e(0L, true, new k71[0]);
                }
            } else {
                i81Var.e(-1L, true, new k71[0]);
            }
        }
        d81 d81Var = this.Z;
        if (d81Var != null && !this.L) {
            l81 l81Var = d81Var.d;
            boolean[] zArr2 = l81Var.d;
            if (zArr2[0]) {
                j = l81Var.y;
            } else {
                j = 0;
            }
            if (zArr2[1]) {
                j2 = l81Var.E;
            } else {
                j2 = 0;
            }
            long j13 = j + j2;
            if (zArr2[2]) {
                j3 = l81Var.r;
            } else {
                j3 = 0;
            }
            long j14 = j13 + j3;
            if (zArr2[3]) {
                j4 = l81Var.x;
            } else {
                j4 = 0;
            }
            long j15 = j14 + j4;
            if (zArr2[4]) {
                j5 = l81Var.s;
            } else {
                j5 = 0;
            }
            long j16 = j15 + j5;
            if (zArr2[5]) {
                j6 = l81Var.w;
            } else {
                j6 = 0;
            }
            long j17 = j16 + j6;
            if (zArr2[6]) {
                j7 = l81Var.G;
            } else {
                j7 = 0;
            }
            long j18 = j17 + j7;
            if (zArr2[7]) {
                j8 = l81Var.f;
            } else {
                j8 = 0;
            }
            long j19 = j18 + j8;
            if (zArr2[8]) {
                j9 = l81Var.n;
            } else {
                j9 = 0;
            }
            long j20 = j19 + j9;
            if (zArr2[9]) {
                j10 = l81Var.F;
            }
            long j21 = j20 + j10;
            ArrayList arrayList2 = l81Var.g0;
            int i3 = 0;
            while (true) {
                if (i3 < arrayList2.size()) {
                    h81 h81Var2 = (h81) arrayList2.get(i3);
                    if (h81Var2.a == 11) {
                        int i4 = h81Var2.f;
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
            d81Var.a(j21, z);
        }
    }
}
