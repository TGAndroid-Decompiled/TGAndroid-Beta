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
public final class i81 extends e implements nu7 {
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
    public u71 N;
    public FrameLayout O;
    public View P;
    public int Q;
    public int R;
    public int S;
    public on0 T;
    public on0 U;
    public int[] V;
    public float[] W;
    public f81 X;
    public w71 Y;
    public a81 Z;
    public g81 a;
    public mh3 a0;
    public bv b;
    public long b0;
    public ce c;
    public vsa c0;
    public final boolean[] d;
    public c8 d0;
    public long e;
    public m81 e0;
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

    public i81() {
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

    public static qta a0(i81 i81Var) {
        return i81Var.simpleActionBar;
    }

    public static qta b0(i81 i81Var) {
        return i81Var.simpleActionBar;
    }

    public static qta c0(i81 i81Var) {
        return i81Var.simpleActionBar;
    }

    public static qta d0(i81 i81Var) {
        return i81Var.simpleActionBar;
    }

    public static void e0(xkc xkcVar) {
        Long l = k0;
        if (l != null) {
            xkcVar.a(l);
            if (System.currentTimeMillis() - j0 < 5000) {
                return;
            }
        }
        Utilities.f.b(new so0(xkcVar, (byte) 3));
    }

    public static void f0(java.lang.String r12, int r13, int[] r14, defpackage.r71 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i81.f0(java.lang.String, int, int[], r71):void");
    }

    public static int k0(int r12, java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i81.k0(int, java.lang.String):int");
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

    public static void n0(ia2 ia2Var) {
        Long l;
        Long l2 = l0;
        if (l2 != null && (l = m0) != null) {
            ia2Var.a(l2, l);
        } else {
            Utilities.f.b(new ct0(ia2Var, (byte) 15));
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
        if (str != null && gf4.k(i) != null) {
            return str.contains(gf4.k(i).getAbsolutePath());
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
        view.setTranslationY(((-(1.0f - f)) * a.getCurrentActionBarHeight()) - ((1.0f - f2) * am.M(44.0f)));
    }

    public final void B0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i81.B0(boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.N6));
        hashSet.add(Integer.valueOf(jwb.M6));
        hashSet.add(Integer.valueOf(jwb.Kj));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        this.simpleActionBar.setTitle(jh6.M0(2131744392, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 15));
        this.simpleActionBar.A().b(1, 0, jh6.M0(2131752624, null), null, 0, null).getTextView().setTextColor(jwb.x0(null, jwb.Di, false));
        c8 e = this.simpleActionBar.D().a(2, 2131231250).e(3, 2131232118, jh6.M0(2131752035, null));
        this.d0 = e;
        int i = jwb.p7;
        e.setIconColor(jwb.x0(null, i, false));
        this.d0.setTextColor(jwb.x0(null, jwb.q7, false));
        this.d0.i(0.12f, i);
        boolean z = o21.a;
        if (this.d0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) jh6.M0(2131752035, null));
            this.d0.setText(spannableStringBuilder);
        }
        this.a = new g81(this, context, (byte) 0);
        vsa vsaVar = new vsa(context);
        this.c0 = vsaVar;
        vsaVar.setDebugLoggingEnabled(true);
        this.c0.setCommonInsetsManagedExternally(true);
        this.c0.setGeometry(new ou9(this, (byte) 15));
        vsa vsaVar2 = this.c0;
        this.fragmentView = vsaVar2;
        hxb.h(jwb.a7, null, vsaVar2);
        bv bvVar = new bv((byte) 3, context, this);
        this.b = bvVar;
        bvVar.y1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        bv bvVar2 = this.b;
        vsa vsaVar3 = this.c0;
        vsaVar3.getClass();
        bvVar2.setLayoutManager(new mh2((Object) vsaVar3, (byte) 5));
        this.c0.v(this.b, new o71(this, (byte) 2));
        this.b.setAdapter(this.a);
        t71 t71Var = new t71(this);
        t71Var.n(350L);
        r63 r63Var = r63.h;
        t71Var.o(r63Var);
        t71Var.C = false;
        t71Var.m = false;
        this.b.setItemAnimator(t71Var);
        this.b.setOnItemClickListener(new o71(this, (byte) 3));
        this.b.j(new y(this, (byte) 11));
        View view = new View(context);
        this.P = view;
        vsaVar2.addView(view, b1f.e(-1, 0, 48));
        this.T = new on0(0, new o71(this, (byte) 4), r63Var, 380L, false);
        this.U = new on0(1, new o71(this, (byte) 5), r63Var, 380L, false);
        A0();
        getBaseSimpleGlass().j(vsaVar2, this.b, this.simpleActionBar, this.resourceProvider);
        u71 u71Var = new u71(this, context, this, this.glassEngine, this.c0);
        this.N = u71Var;
        u71Var.E = true;
        FrameLayout frameLayout = u71Var.c;
        am.E2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.O = frameLayout;
        rm0 c = getBaseSimpleGlass().c.c(this.O, null, false);
        c.q(o2e.l(this.resourceProvider));
        c.r(am.M(9.66f));
        c.s(am.M(18.0f));
        frameLayout.setBackground(c);
        vsa vsaVar4 = this.c0;
        u71 u71Var2 = this.N;
        crc viewPager = u71Var2.getViewPager();
        u71 u71Var3 = this.N;
        Objects.requireNonNull(u71Var3);
        vsaVar4.y(u71Var2, viewPager, new mh0(u71Var3, (byte) 22));
        this.c0.z(this.O);
        this.O.setLayoutParams(b1f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.O.bringToFront();
        this.N.setDelegate(new a55(this));
        this.N.setCacheModel(this.e0);
        mh0 mh0Var = new mh0(vsaVar2, (byte) 21);
        getBaseSimpleGlass().p = new nh0(this, mh0Var, (byte) 3);
        this.P.setBackground(getBaseSimpleGlass().b(this.P));
        this.simpleActionBar.setBackground(null);
        v0(this.Q, this.R);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.Q4) {
            try {
                ce ceVar = this.c;
                if (ceVar != null) {
                    ceVar.dismiss();
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = zk7.a0(this.currentAccount).S();
                if (this.d0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) jh6.M0(2131752035, null));
                    this.d0.setText(spannableStringBuilder);
                }
                B0(true);
            }
        }
    }

    public final void g0(c81 c81Var, v85[] v85VarArr, m81 m81Var) {
        d81 d81Var;
        HashSet hashSet;
        long j;
        char c;
        long j2;
        v85 v85Var;
        ce ceVar = new ce(3, null, getParentActivity());
        ceVar.j0 = false;
        ceVar.r(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.H;
        int i = 0;
        while (i < 8) {
            if ((v85VarArr != null && ((v85Var = v85VarArr[i]) == null || !v85Var.b)) || (d81Var = (d81) c81Var.d.get(i)) == null) {
                hashSet = hashSet2;
            } else {
                hashSet2.addAll(d81Var.b);
                hashSet = hashSet2;
                long j4 = c81Var.c;
                long j5 = d81Var.a;
                c81Var.c = j4 - j5;
                this.H -= j5;
                this.J += j5;
                c81Var.d.delete(i);
                if (i == 0) {
                    this.y -= d81Var.a;
                } else if (i == 1) {
                    this.E -= d81Var.a;
                } else if (i == 2) {
                    this.r -= d81Var.a;
                } else if (i == 3) {
                    this.x -= d81Var.a;
                } else if (i == 4) {
                    this.s -= d81Var.a;
                } else if (i == 5) {
                    this.G -= d81Var.a;
                } else {
                    char c2 = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < d81Var.b.size()) {
                            l81 l81Var = (l81) d81Var.b.get(i2);
                            String absolutePath = ((l81) d81Var.b.get(i2)).a.getAbsolutePath();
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
                                this.w -= l81Var.c;
                            } else {
                                j2 = j3;
                                if (c == 0) {
                                    this.y -= l81Var.c;
                                } else if (c == 1) {
                                    this.E -= l81Var.c;
                                } else {
                                    this.f -= l81Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c2 = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= d81Var.a;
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
        if (c81Var.d.size() == 0) {
            this.e0.b.remove(c81Var);
        }
        B0(true);
        if (m81Var != null) {
            Iterator it = m81Var.j.iterator();
            while (it.hasNext()) {
                l81 l81Var2 = (l81) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(l81Var2)) {
                    long j7 = this.H;
                    long j8 = l81Var2.c;
                    this.H = j7 - j8;
                    this.J += j8;
                    hashSet4.add(l81Var2);
                    c81Var.b(l81Var2);
                    byte b = l81Var2.d;
                    if (b == 0) {
                        this.y -= l81Var2.c;
                    } else if (b == 1) {
                        this.E -= l81Var2.c;
                    } else if (b == 2) {
                        this.r -= l81Var2.c;
                    } else if (b == 3) {
                        this.x -= l81Var2.c;
                    } else if (b == 4) {
                        this.s -= l81Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            l81 l81Var3 = (l81) it2.next();
            m81 m81Var2 = this.e0;
            if (m81Var2.j.remove(l81Var3)) {
                m81Var2.k -= l81Var3.c;
            }
            ArrayList e = m81Var2.e(l81Var3.d);
            if (e != null) {
                e.remove(l81Var3);
            }
        }
        e41 Q = m41.b0(this).Q(2131624053, 36, jh6.a0(null, null, 2131752620, am.j0(j6 - this.H, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        sf4 sf4Var = getFileLoader().d;
        sf4Var.getClass();
        sf4Var.i(new g04(sf4Var, arrayList, (byte) 24));
        getFileLoader().c();
        getFileLoader().getClass();
        gf4.K.b(new xw0(this, arrayList, ceVar, (byte) 8));
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        b20 b20Var = new b20(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.b, 16, new Class[]{avb.class, eva.class, ndb.class, yk5.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ndb.class}, new String[]{"paintFill"}, (Drawable[]) null, (ixb) null, jwb.Ij));
        int i = jwb.y6;
        arrayList.add(new jxb(this.b, 0, new Class[]{ndb.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, jwb.h5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Wj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Xj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Yj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Zj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ak));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.bk));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ck));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.dk));
        return arrayList;
    }

    public final void h0(defpackage.p r25, defpackage.y71 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i81.h0(p, y71):void");
    }

    public final void i0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = jh6.M0(2131748498, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) jh6.M0(2131748500, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        xz6.s("LocalDatabaseClearText2", null, 2131748499, new Object[]{am.j0(this.e, false, false)}, spannableStringBuilder);
        ceVar.U = spannableStringBuilder;
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.j(jh6.M0(2131752624, null), new c61((byte) 1, this, z));
        showDialog(ceVar);
        TextView textView = (TextView) ceVar.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, null);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.h0) {
            return super.isLightStatusBar();
        }
        if (am.B(jwb.x0(null, jwb.a7, false)) <= 0.721f) {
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
        vsa vsaVar;
        if (this.N == null || motionEvent == null || (vsaVar = this.c0) == null || !vsaVar.c() || this.c0.o(motionEvent.getX(), motionEvent.getY()) || this.N.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    public final void j0() {
        if (this.e0.j.size() != 0 && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = jh6.M0(2131752057, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131752054, null);
            alertDialog$Builder.j(jh6.M0(2131752060, null), new o71(this, (byte) 0));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            showDialog(ceVar);
            TextView textView = (TextView) ceVar.d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.q7, null);
            }
        }
    }

    public final void l0(File file, int i, LongSparseArray longSparseArray, m81 m81Var) {
        File[] listFiles;
        int i2;
        if (file != null && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (!i0) {
                    if (file2.isDirectory()) {
                        l0(file2, i, longSparseArray, m81Var);
                    } else if (!file2.getName().equals(".nomedia")) {
                        rf4 f = getFileLoader().d.f(file2, null);
                        String lowerCase = file2.getName().toLowerCase();
                        if (!lowerCase.endsWith(".mp3") && !lowerCase.endsWith(".m4a")) {
                            i2 = i;
                        } else {
                            i2 = 3;
                        }
                        l81 l81Var = new l81(file2);
                        long length = file2.length();
                        l81Var.c = length;
                        byte b = i2;
                        if (f != null) {
                            l81Var.b = f.a;
                            l81Var.g = f.b;
                            int i3 = f.c;
                            l81Var.h = i3;
                            b = i2;
                            if (i3 == 23) {
                                b = i2;
                                if (length > 0) {
                                    b = 7;
                                }
                            }
                        }
                        l81Var.d = b;
                        long j = l81Var.b;
                        if (j != 0) {
                            c81 c81Var = (c81) longSparseArray.get(j, null);
                            c81 c81Var2 = c81Var;
                            if (c81Var == null) {
                                c81 c81Var3 = new c81(l81Var.b);
                                longSparseArray.put(l81Var.b, c81Var3);
                                c81Var2 = c81Var3;
                            }
                            c81Var2.a(l81Var, b);
                        }
                        if (b != 6) {
                            m81Var.e(b).add(l81Var);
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
        m81 m81Var = this.e0;
        if (m81Var != null && !m81Var.j.isEmpty()) {
            if (z) {
                this.e0.d();
                u71 u71Var = this.N;
                if (u71Var != null) {
                    u71Var.f(false);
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
        getNotificationCenter().b(this, ru7.Q4);
        this.e = zk7.a0(this.currentAccount).S();
        Utilities.e.b(new n71(this, (byte) 2));
        this.b0 = System.currentTimeMillis();
        B0(false);
        z0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ru7.Q4);
        try {
            ce ceVar = this.c;
            if (ceVar != null) {
                ceVar.dismiss();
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
        jc0 jc0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 30 && (jc0Var = FilesMigrationService.e) != null) {
                jc0Var.y0();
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
                c8Var.setIconColor(jwb.x0(null, jwb.p7, false));
            }
            mh3 mh3Var = this.a0;
            if (mh3Var != null) {
                mh3Var.o0(jwb.x0(null, jwb.h5, false));
            }
            try {
                c8 c8Var2 = this.d0;
                if (c8Var2 != null) {
                    c8Var2.setTextColor(jwb.x0(null, jwb.q7, false));
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.h0) {
            this.h0 = true;
            ru7.e().k(ru7.w4, new Object[0]);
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
            e81 e81Var = (e81) arrayList.get(i2);
            if (e81Var.a == 11 && !e81Var.i && (i = e81Var.f) >= 0) {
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

    public final void q0(ce ceVar) {
        gf4.H(this.currentAccount).j();
        try {
            ceVar.dismiss();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void r0(boolean z, long j, y71 y71Var) {
        if (z) {
            us5.z().f();
        }
        try {
            ce ceVar = this.c;
            if (ceVar != null) {
                ceVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        getMediaDataController().A0.b();
        am.g3(new gu(this, j, (byte) 5), 150L);
        rx6.d0(this.currentAccount).w(true);
        sf4 sf4Var = getFileLoader().d;
        sf4Var.d();
        sf4Var.a.b(new n71(this, (byte) 1));
        y71Var.run();
    }

    public final void s0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        ce ceVar = new ce(3, null, getParentActivity());
        this.c = ceVar;
        ceVar.j0 = false;
        ceVar.r(500L);
        li7 s1 = li7.s1(this.currentAccount);
        s1.I1.b();
        s1.E1.b();
        s1.F1.b();
        s1.G1.b();
        s1.H1.b();
        if (z) {
            zk7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new xi7(messagesStorage, (byte) 18));
            return;
        }
        zk7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.a.b(new xi7(messagesStorage2, (byte) 22));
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
        bv bvVar = this.b;
        if (bvVar != null) {
            int y = j10.y(48.0f, i, -am.M(8.0f));
            int y2 = j10.y(48.0f, i2, -am.M(8.0f));
            am.y3(bvVar, 0, y, 0, y2);
            bvVar.setPadding(0, ((a.getCurrentActionBarHeight() / 2) + i) - y, 0, i2 - y2);
            View view = this.P;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = am.M(44.0f) + a.getCurrentActionBarHeight() + i;
                this.P.setLayoutParams(layoutParams);
                A0();
            }
            if (this.c0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.c0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                vsa vsaVar = this.c0;
                vsaVar.C();
                vsaVar.requestLayout();
                vsaVar.invalidate();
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
                e81 e81Var = (e81) arrayList.get(i4);
                if (e81Var.a != 11 || e81Var.i || (i3 = e81Var.f) < 0 || !zArr[i3]) {
                }
            }
            gy0.APP_ERROR.a();
            if (view != null) {
                am.D3(-3.0f, view, null);
                return;
            }
            return;
        }
        if (this.M) {
            int length = zArr.length;
            boolean[] zArr2 = new boolean[length];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                e81 e81Var2 = (e81) arrayList.get(i5);
                if (e81Var2.a == 11 && !e81Var2.i && (i2 = e81Var2.f) >= 0) {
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
                e81 e81Var3 = (e81) arrayList.get(i7);
                if (e81Var3.a == 11 && e81Var3.i && (i = e81Var3.f) >= 0) {
                    zArr[i] = !p0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof ri2) {
                this.b.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0) {
                    e81 e81Var4 = (e81) arrayList.get(S);
                    if (e81Var4.a == 11) {
                        int i9 = e81Var4.f;
                        if (i9 < 0) {
                            ((ri2) childAt).c(!p0, true);
                        } else {
                            ((ri2) childAt).c(zArr[i9], true);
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
        u71 u71Var = this.N;
        boolean z4 = false;
        if (size > 0) {
            if (u71Var != null) {
                boolean isEmpty = this.e0.l.isEmpty();
                m81 m81Var = this.e0;
                if (!isEmpty) {
                    ArrayList arrayList = m81Var.b;
                    int size2 = arrayList.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        c81 c81Var = (c81) obj;
                        if (this.e0.l.contains(Long.valueOf(c81Var.a))) {
                            i += c81Var.b;
                        }
                    }
                    int size3 = this.e0.j.size() - i;
                    m81 m81Var2 = this.e0;
                    if (size3 > 0) {
                        G = ah4.y(jh6.G(m81Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size())), ", ", jh6.G(size3, "Files", Integer.valueOf(size3)));
                    } else {
                        G = jh6.G(m81Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size()));
                    }
                } else {
                    G = jh6.G(m81Var.j.size(), "Files", Integer.valueOf(this.e0.j.size()));
                }
                String j02 = am.j0(this.e0.k, false, false);
                qta qtaVar = this.simpleActionBar;
                boolean z5 = jh6.a0;
                qtaVar.A();
                io ioVar = qtaVar.f;
                if (!z5 && qtaVar.N() && qtaVar.O) {
                    z = true;
                } else {
                    z = false;
                }
                ioVar.c(j02, z, true);
                qta qtaVar2 = this.simpleActionBar;
                boolean z6 = jh6.a0;
                qtaVar2.A();
                if (qtaVar2.h == null) {
                    if (!TextUtils.isEmpty(G)) {
                        io ioVar2 = new io(qtaVar2.getContext(), true, true, true);
                        qtaVar2.h = ioVar2;
                        ioVar2.setTextSize(am.M(14.0f));
                        qtaVar2.h.setTextColor(qtaVar2.q0);
                        qtaVar2.h.setGravity(19);
                        qtaVar2.h.setEllipsizeByGradient(true);
                        qtaVar2.h.b(0.35f, 320L, r63.h);
                        qtaVar2.addView(qtaVar2.h, qtaVar2.indexOfChild(qtaVar2.b), b1f.e(-1, 18, 51));
                        qtaVar2.s();
                    }
                    this.N.f(true);
                    return;
                }
                io ioVar3 = qtaVar2.h;
                if (ioVar3 != null && ioVar3.getTag() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                io ioVar4 = qtaVar2.h;
                if (!z6 && qtaVar2.N() && qtaVar2.O) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ioVar4.c(G, z3, true);
                io ioVar5 = qtaVar2.h;
                if (TextUtils.isEmpty(G)) {
                    num = null;
                } else {
                    num = 1;
                }
                ioVar5.setTag(num);
                io ioVar6 = qtaVar2.h;
                if (ioVar6 != null && ioVar6.getTag() != null) {
                    z4 = true;
                }
                if (z2 != z4) {
                    qtaVar2.requestLayout();
                }
                this.N.f(true);
                return;
            }
            return;
        }
        u71Var.f(false);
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
        f81 f81Var = this.X;
        long j10 = 0;
        boolean z = false;
        if (f81Var != null) {
            if (!this.L) {
                if (this.H > 0) {
                    h71[] h71VarArr = new h71[11];
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.g0;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        e81 e81Var = (e81) arrayList.get(i);
                        if (e81Var.a == 11) {
                            int i2 = e81Var.f;
                            boolean[] zArr = this.d;
                            if (i2 < 0) {
                                if (this.M) {
                                    long j11 = e81Var.g;
                                    boolean z2 = zArr[10];
                                    ?? obj = new Object();
                                    obj.c = j11;
                                    obj.b = z2;
                                    h71VarArr[10] = obj;
                                }
                            } else {
                                long j12 = e81Var.g;
                                boolean z3 = zArr[i2];
                                ?? obj2 = new Object();
                                obj2.c = j12;
                                obj2.b = z3;
                                h71VarArr[i2] = obj2;
                            }
                        }
                        i++;
                    }
                    if (System.currentTimeMillis() - this.b0 < 80) {
                        this.X.n.e(true, 0.0f);
                    }
                    this.X.e(this.H, true, h71VarArr);
                } else {
                    f81Var.e(0L, true, new h71[0]);
                }
            } else {
                f81Var.e(-1L, true, new h71[0]);
            }
        }
        a81 a81Var = this.Z;
        if (a81Var != null && !this.L) {
            i81 i81Var = a81Var.d;
            boolean[] zArr2 = i81Var.d;
            if (zArr2[0]) {
                j = i81Var.y;
            } else {
                j = 0;
            }
            if (zArr2[1]) {
                j2 = i81Var.E;
            } else {
                j2 = 0;
            }
            long j13 = j + j2;
            if (zArr2[2]) {
                j3 = i81Var.r;
            } else {
                j3 = 0;
            }
            long j14 = j13 + j3;
            if (zArr2[3]) {
                j4 = i81Var.x;
            } else {
                j4 = 0;
            }
            long j15 = j14 + j4;
            if (zArr2[4]) {
                j5 = i81Var.s;
            } else {
                j5 = 0;
            }
            long j16 = j15 + j5;
            if (zArr2[5]) {
                j6 = i81Var.w;
            } else {
                j6 = 0;
            }
            long j17 = j16 + j6;
            if (zArr2[6]) {
                j7 = i81Var.G;
            } else {
                j7 = 0;
            }
            long j18 = j17 + j7;
            if (zArr2[7]) {
                j8 = i81Var.f;
            } else {
                j8 = 0;
            }
            long j19 = j18 + j8;
            if (zArr2[8]) {
                j9 = i81Var.n;
            } else {
                j9 = 0;
            }
            long j20 = j19 + j9;
            if (zArr2[9]) {
                j10 = i81Var.F;
            }
            long j21 = j20 + j10;
            ArrayList arrayList2 = i81Var.g0;
            int i3 = 0;
            while (true) {
                if (i3 < arrayList2.size()) {
                    e81 e81Var2 = (e81) arrayList2.get(i3);
                    if (e81Var2.a == 11) {
                        int i4 = e81Var2.f;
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
            a81Var.a(j21, z);
        }
    }
}
