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
public final class l71 extends e implements kr7 {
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
    public x61 N;
    public FrameLayout O;
    public View P;
    public int Q;
    public int R;
    public int S;
    public qm0 T;
    public qm0 U;
    public int[] V;
    public float[] W;
    public i71 X;
    public z61 Y;
    public d71 Z;
    public j71 a;
    public ig3 a0;
    public eu b;
    public long b0;
    public hd c;
    public xpa c0;
    public final boolean[] d;
    public a8 d0;
    public long e;
    public p71 e0;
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

    public l71() {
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

    public static lqa Z(l71 l71Var) {
        return l71Var.simpleActionBar;
    }

    public static lqa a0(l71 l71Var) {
        return l71Var.simpleActionBar;
    }

    public static lqa b0(l71 l71Var) {
        return l71Var.simpleActionBar;
    }

    public static lqa c0(l71 l71Var) {
        return l71Var.simpleActionBar;
    }

    public static void d0(vhc vhcVar) {
        Long l = k0;
        if (l != null) {
            vhcVar.a(l);
            if (System.currentTimeMillis() - j0 < 5000) {
                return;
            }
        }
        Utilities.f.c(new un0(vhcVar, (byte) 3));
    }

    public static void e0(java.lang.String r12, int r13, int[] r14, defpackage.u61 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l71.e0(java.lang.String, int, int[], u61):void");
    }

    public static int j0(int r12, java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l71.j0(int, java.lang.String):int");
    }

    public static String l0(float f) {
        if (f < 0.001f) {
            return String.format("<%.1f%%", Float.valueOf(0.1f));
        }
        float round = Math.round(f * 100.0f);
        if (round <= 0.0f) {
            return String.format("<%d%%", 1);
        }
        return String.format("%d%%", Integer.valueOf((int) round));
    }

    public static void m0(o92 o92Var) {
        Long l;
        Long l2 = l0;
        if (l2 != null && (l = m0) != null) {
            o92Var.a(l2, l);
        } else {
            Utilities.f.c(new gs0(o92Var, (byte) 14));
        }
    }

    public static long n0(File file, int i) {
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

    public static boolean t0(int i, String str) {
        if (str != null && ud4.k(i) != null) {
            return str.contains(ud4.k(i).getAbsolutePath());
        }
        return false;
    }

    public final void A0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l71.A0(boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.I6));
        hashSet.add(Integer.valueOf(etb.N6));
        hashSet.add(Integer.valueOf(etb.M6));
        hashSet.add(Integer.valueOf(etb.Mj));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackground(null);
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setTitle(ue6.M0(2131744460, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 14));
        this.simpleActionBar.A().b(1, 0, ue6.M0(2131752622, null), null, 0, null).getTextView().setTextColor(etb.w0(null, etb.Fi, false));
        a8 e = this.simpleActionBar.F().a(2, 2131231250).e(3, 2131232116, ue6.M0(2131752033, null));
        this.d0 = e;
        int i = etb.p7;
        e.setIconColor(etb.w0(null, i, false));
        this.d0.setTextColor(etb.w0(null, etb.q7, false));
        this.d0.h(0.12f, i);
        boolean z = r11.a;
        if (this.d0 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) ue6.M0(2131752033, null));
            this.d0.setText(spannableStringBuilder);
        }
        this.a = new j71(this, context, (byte) 0);
        xpa xpaVar = new xpa(context);
        this.c0 = xpaVar;
        xpaVar.setDebugLoggingEnabled(true);
        this.c0.setCommonInsetsManagedExternally(true);
        this.c0.setGeometry(new vr9(this, (byte) 12));
        xpa xpaVar2 = this.c0;
        this.fragmentView = xpaVar2;
        cub.h(etb.a7, null, xpaVar2);
        eu euVar = new eu((byte) 3, context, this);
        this.b = euVar;
        euVar.x1();
        this.b.setClipToPadding(false);
        this.b.setVerticalScrollBarEnabled(false);
        eu euVar2 = this.b;
        xpa xpaVar3 = this.c0;
        xpaVar3.getClass();
        euVar2.setLayoutManager(new rg2((Object) xpaVar3, (byte) 5));
        this.c0.v(this.b, new r61(this, (byte) 2));
        this.b.setAdapter(this.a);
        w61 w61Var = new w61(this);
        w61Var.n(350L);
        q53 q53Var = q53.h;
        w61Var.o(q53Var);
        w61Var.C = false;
        w61Var.m = false;
        this.b.setItemAnimator(w61Var);
        this.b.setOnItemClickListener(new r61(this, (byte) 3));
        this.b.j(new y(this, (byte) 11));
        View view = new View(context);
        this.P = view;
        xpaVar2.addView(view, vxe.e(-1, 0, 48));
        this.T = new qm0(0, new r61(this, (byte) 4), q53Var, 380L, false);
        this.U = new qm0(1, new r61(this, (byte) 5), q53Var, 380L, false);
        z0();
        getBaseSimpleGlass().j(xpaVar2, this.b, this.simpleActionBar, this.resourceProvider);
        x61 x61Var = new x61(this, context, this, this.glassEngine, this.c0);
        this.N = x61Var;
        x61Var.E = true;
        FrameLayout frameLayout = x61Var.c;
        gl.C2(frameLayout);
        frameLayout.setTranslationY(0.0f);
        this.O = frameLayout;
        ul0 c = getBaseSimpleGlass().c.c(this.O, null, false);
        c.q(izd.l(this.resourceProvider));
        c.r(gl.M(9.66f));
        c.s(gl.M(18.0f));
        frameLayout.setBackground(c);
        xpa xpaVar4 = this.c0;
        x61 x61Var2 = this.N;
        boc viewPager = x61Var2.getViewPager();
        x61 x61Var3 = this.N;
        Objects.requireNonNull(x61Var3);
        xpaVar4.y(x61Var2, viewPager, new ng0(x61Var3, (byte) 22));
        this.c0.z(this.O);
        this.O.setLayoutParams(vxe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.simpleActionBar.bringToFront();
        this.O.bringToFront();
        this.N.setDelegate(new l25(this));
        this.N.setCacheModel(this.e0);
        ng0 ng0Var = new ng0(xpaVar2, (byte) 21);
        getBaseSimpleGlass().o = new og0(this, ng0Var, (byte) 3);
        this.P.setBackground(getBaseSimpleGlass().b(this.P));
        this.simpleActionBar.setBackground(null);
        u0(this.Q, this.R);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.O4) {
            try {
                hd hdVar = this.c;
                if (hdVar != null) {
                    hdVar.dismiss();
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
            this.c = null;
            if (this.a != null) {
                this.e = vi7.a0(this.currentAccount).S();
                if (this.d0 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ue6.M0(2131752033, null));
                    this.d0.setText(spannableStringBuilder);
                }
                A0(true);
            }
        }
    }

    public final void f0(f71 f71Var, h65[] h65VarArr, p71 p71Var) {
        g71 g71Var;
        HashSet hashSet;
        long j;
        char c;
        long j2;
        h65 h65Var;
        hd hdVar = new hd(3, null, getParentActivity());
        hdVar.j0 = false;
        hdVar.q(500L);
        HashSet hashSet2 = new HashSet();
        long j3 = this.H;
        int i = 0;
        while (i < 8) {
            if ((h65VarArr != null && ((h65Var = h65VarArr[i]) == null || !h65Var.b)) || (g71Var = (g71) f71Var.d.get(i)) == null) {
                hashSet = hashSet2;
            } else {
                hashSet2.addAll(g71Var.b);
                hashSet = hashSet2;
                long j4 = f71Var.c;
                long j5 = g71Var.a;
                f71Var.c = j4 - j5;
                this.H -= j5;
                this.J += j5;
                f71Var.d.delete(i);
                if (i == 0) {
                    this.y -= g71Var.a;
                } else if (i == 1) {
                    this.E -= g71Var.a;
                } else if (i == 2) {
                    this.r -= g71Var.a;
                } else if (i == 3) {
                    this.x -= g71Var.a;
                } else if (i == 4) {
                    this.s -= g71Var.a;
                } else if (i == 5) {
                    this.G -= g71Var.a;
                } else {
                    char c2 = 7;
                    if (i == 7) {
                        int i2 = 0;
                        while (i2 < g71Var.b.size()) {
                            o71 o71Var = (o71) g71Var.b.get(i2);
                            String absolutePath = ((o71) g71Var.b.get(i2)).a.getAbsolutePath();
                            if (t0(6, absolutePath)) {
                                c = c2;
                            } else if (t0(0, absolutePath) || t0(100, absolutePath)) {
                                c = 0;
                            } else if (t0(2, absolutePath) || t0(101, absolutePath)) {
                                c = 1;
                            } else {
                                c = 6;
                            }
                            int i3 = i2;
                            if (c == c2) {
                                j2 = j3;
                                this.w -= o71Var.c;
                            } else {
                                j2 = j3;
                                if (c == 0) {
                                    this.y -= o71Var.c;
                                } else if (c == 1) {
                                    this.E -= o71Var.c;
                                } else {
                                    this.f -= o71Var.c;
                                }
                            }
                            i2 = i3 + 1;
                            j3 = j2;
                            c2 = 7;
                        }
                    } else {
                        j = j3;
                        this.f -= g71Var.a;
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
        if (f71Var.d.size() == 0) {
            this.e0.b.remove(f71Var);
        }
        A0(true);
        if (p71Var != null) {
            Iterator it = p71Var.j.iterator();
            while (it.hasNext()) {
                o71 o71Var2 = (o71) it.next();
                HashSet hashSet4 = hashSet3;
                if (!hashSet4.contains(o71Var2)) {
                    long j7 = this.H;
                    long j8 = o71Var2.c;
                    this.H = j7 - j8;
                    this.J += j8;
                    hashSet4.add(o71Var2);
                    f71Var.b(o71Var2);
                    byte b = o71Var2.d;
                    if (b == 0) {
                        this.y -= o71Var2.c;
                    } else if (b == 1) {
                        this.E -= o71Var2.c;
                    } else if (b == 2) {
                        this.r -= o71Var2.c;
                    } else if (b == 3) {
                        this.x -= o71Var2.c;
                    } else if (b == 4) {
                        this.s -= o71Var2.c;
                    }
                }
                hashSet3 = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet3;
        Iterator it2 = hashSet5.iterator();
        while (it2.hasNext()) {
            o71 o71Var3 = (o71) it2.next();
            p71 p71Var2 = this.e0;
            if (p71Var2.j.remove(o71Var3)) {
                p71Var2.k -= o71Var3.c;
            }
            ArrayList e = p71Var2.e(o71Var3.d);
            if (e != null) {
                e.remove(o71Var3);
            }
        }
        h31 Q = p31.b0(this).Q(2131624052, 36, ue6.a0(null, null, 2131752618, gl.j0(j6 - this.H, false, false)));
        Q.s = false;
        Q.j();
        ArrayList arrayList = new ArrayList(hashSet5);
        fe4 fe4Var = getFileLoader().d;
        fe4Var.getClass();
        fe4Var.h(new h14(fe4Var, arrayList, (byte) 21));
        getFileLoader().c();
        getFileLoader().getClass();
        ud4.K.c(new fv0(this, arrayList, hdVar, (byte) 9));
    }

    public final void g0(defpackage.p r25, defpackage.b71 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l71.g0(p, b71):void");
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        e10 e10Var = new e10(this, (byte) 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.b, 16, new Class[]{vrb.class, zra.class, gab.class, li5.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
        arrayList.add(new eub(this.b, 0, new Class[]{gab.class}, new String[]{"paintFill"}, (Drawable[]) null, (dub) null, etb.Kj));
        int i = etb.y6;
        arrayList.add(new eub(this.b, 0, new Class[]{gab.class}, new String[]{"calculationgTextView"}, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, etb.h5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Yj));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Zj));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.ak));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.bk));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.ck));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.dk));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.ek));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.fk));
        return arrayList;
    }

    public final void h0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ue6.M0(2131748514, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) ue6.M0(2131748516, null));
        spannableStringBuilder.append((CharSequence) "\n\n");
        rw6.t("LocalDatabaseClearText2", null, 2131748515, new Object[]{gl.j0(this.e, false, false)}, spannableStringBuilder);
        hdVar.U = spannableStringBuilder;
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.j(ue6.M0(2131752622, null), new f51((byte) 1, this, z));
        showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            cub.X(textView, etb.q7, null);
        }
    }

    public final void i0() {
        if (this.e0.j.size() != 0 && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ue6.M0(2131752055, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131752052, null);
            alertDialog$Builder.j(ue6.M0(2131752058, null), new r61(this, (byte) 0));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                cub.X(textView, etb.q7, null);
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.h0) {
            return super.isLightStatusBar();
        }
        if (gl.B(etb.w0(null, etb.a7, false)) <= 0.721f) {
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
        xpa xpaVar;
        if (this.N == null || motionEvent == null || (xpaVar = this.c0) == null || !xpaVar.c() || this.c0.o(motionEvent.getX(), motionEvent.getY()) || this.N.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    public final void k0(File file, int i, LongSparseArray longSparseArray, p71 p71Var) {
        File[] listFiles;
        int i2;
        if (file != null && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (!i0) {
                    if (file2.isDirectory()) {
                        k0(file2, i, longSparseArray, p71Var);
                    } else if (!file2.getName().equals(".nomedia")) {
                        ee4 e = getFileLoader().d.e(file2, null);
                        String lowerCase = file2.getName().toLowerCase();
                        if (!lowerCase.endsWith(".mp3") && !lowerCase.endsWith(".m4a")) {
                            i2 = i;
                        } else {
                            i2 = 3;
                        }
                        o71 o71Var = new o71(file2);
                        long length = file2.length();
                        o71Var.c = length;
                        byte b = i2;
                        if (e != null) {
                            o71Var.b = e.a;
                            o71Var.g = e.b;
                            int i3 = e.c;
                            o71Var.h = i3;
                            b = i2;
                            if (i3 == 23) {
                                b = i2;
                                if (length > 0) {
                                    b = 7;
                                }
                            }
                        }
                        o71Var.d = b;
                        long j = o71Var.b;
                        if (j != 0) {
                            f71 f71Var = (f71) longSparseArray.get(j, null);
                            f71 f71Var2 = f71Var;
                            if (f71Var == null) {
                                f71 f71Var3 = new f71(o71Var.b);
                                longSparseArray.put(o71Var.b, f71Var3);
                                f71Var2 = f71Var3;
                            }
                            f71Var2.a(o71Var, b);
                        }
                        if (b != 6) {
                            p71Var.e(b).add(o71Var);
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

    public final boolean o0() {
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
            h71 h71Var = (h71) arrayList.get(i2);
            if (h71Var.a == 11 && !h71Var.i && (i = h71Var.f) >= 0) {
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
    public final boolean onBackPressed(boolean z) {
        p71 p71Var = this.e0;
        if (p71Var != null && !p71Var.j.isEmpty()) {
            if (z) {
                this.e0.d();
                x61 x61Var = this.N;
                if (x61Var != null) {
                    x61Var.f(false);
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
        getNotificationCenter().b(this, or7.O4);
        this.e = vi7.a0(this.currentAccount).S();
        Utilities.e.c(new q61(this, (byte) 2));
        this.b0 = System.currentTimeMillis();
        A0(false);
        y0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, or7.O4);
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
        u0(i2, i4);
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        kb0 kb0Var;
        if (i == 4) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 30 && (kb0Var = FilesMigrationService.e) != null) {
                kb0Var.y0();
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
                a8Var.setIconColor(etb.w0(null, etb.p7, false));
            }
            ig3 ig3Var = this.a0;
            if (ig3Var != null) {
                ig3Var.o0(etb.w0(null, etb.h5, false));
            }
            try {
                a8 a8Var2 = this.d0;
                if (a8Var2 != null) {
                    a8Var2.setTextColor(etb.w0(null, etb.q7, false));
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.h0) {
            this.h0 = true;
            or7.e().k(or7.u4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    public final void p0(hd hdVar) {
        ud4.H(this.currentAccount).j();
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void q0(boolean z, long j, b71 b71Var) {
        if (z) {
            hq5.z().f();
        }
        try {
            hd hdVar = this.c;
            if (hdVar != null) {
                hdVar.dismiss();
                this.c = null;
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        getMediaDataController().A0.b();
        gl.e3(new ht(this, j, (byte) 5), 150L);
        nv6.d0(this.currentAccount).w(true);
        fe4 fe4Var = getFileLoader().d;
        fe4Var.d();
        fe4Var.a.c(new q61(this, (byte) 1));
        b71Var.run();
    }

    public final void r0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        hd hdVar = new hd(3, null, getParentActivity());
        this.c = hdVar;
        hdVar.j0 = false;
        hdVar.q(500L);
        fg7 s1 = fg7.s1(this.currentAccount);
        s1.G1.b();
        s1.C1.b();
        s1.D1.b();
        s1.E1.b();
        s1.F1.b();
        if (z) {
            vi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new rg7(messagesStorage, (byte) 17));
            return;
        }
        vi7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.a.c(new rg7(messagesStorage2, (byte) 21));
    }

    public final void s0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        z0();
        this.fragmentView.invalidate();
    }

    public final void u0(int i, int i2) {
        this.Q = i;
        this.R = i2;
        eu euVar = this.b;
        if (euVar != null) {
            int y = m00.y(48.0f, i, -gl.M(8.0f));
            int y2 = m00.y(48.0f, i2, -gl.M(8.0f));
            gl.w3(euVar, 0, y, 0, y2);
            euVar.setPadding(0, ((a.getCurrentActionBarHeight() / 2) + i) - y, 0, i2 - y2);
            View view = this.P;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = gl.M(44.0f) + a.getCurrentActionBarHeight() + i;
                this.P.setLayoutParams(layoutParams);
                z0();
            }
            if (this.c0 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                this.c0.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                xpa xpaVar = this.c0;
                xpaVar.C();
                xpaVar.requestLayout();
                xpaVar.invalidate();
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final long v0(int i) {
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

    public final void w0(View view) {
        int i;
        int i2;
        int i3;
        boolean o0 = o0();
        boolean[] zArr = this.d;
        ArrayList arrayList = this.g0;
        if (o0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                h71 h71Var = (h71) arrayList.get(i4);
                if (h71Var.a != 11 || h71Var.i || (i3 = h71Var.f) < 0 || !zArr[i3]) {
                }
            }
            jx0.APP_ERROR.a();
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
                h71 h71Var2 = (h71) arrayList.get(i5);
                if (h71Var2.a == 11 && !h71Var2.i && (i2 = h71Var2.f) >= 0) {
                    zArr2[i2] = true;
                }
            }
            for (int i6 = 0; i6 < length; i6++) {
                if (!zArr2[i6]) {
                    zArr[i6] = !o0;
                }
            }
        } else {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                h71 h71Var3 = (h71) arrayList.get(i7);
                if (h71Var3.a == 11 && h71Var3.i && (i = h71Var3.f) >= 0) {
                    zArr[i] = !o0;
                }
            }
        }
        for (int i8 = 0; i8 < this.b.getChildCount(); i8++) {
            View childAt = this.b.getChildAt(i8);
            if (childAt instanceof vh2) {
                this.b.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0) {
                    h71 h71Var4 = (h71) arrayList.get(S);
                    if (h71Var4.a == 11) {
                        int i9 = h71Var4.f;
                        if (i9 < 0) {
                            ((vh2) childAt).c(!o0, true);
                        } else {
                            ((vh2) childAt).c(zArr[i9], true);
                        }
                    }
                }
            }
        }
        y0();
    }

    public final void x0() {
        String G;
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        int size = this.e0.j.size();
        x61 x61Var = this.N;
        boolean z4 = false;
        if (size > 0) {
            if (x61Var != null) {
                boolean isEmpty = this.e0.l.isEmpty();
                p71 p71Var = this.e0;
                if (!isEmpty) {
                    ArrayList arrayList = p71Var.b;
                    int size2 = arrayList.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        f71 f71Var = (f71) obj;
                        if (this.e0.l.contains(Long.valueOf(f71Var.a))) {
                            i += f71Var.b;
                        }
                    }
                    int size3 = this.e0.j.size() - i;
                    p71 p71Var2 = this.e0;
                    if (size3 > 0) {
                        G = rw6.o(ue6.G(p71Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size())), ", ", ue6.G(size3, "Files", Integer.valueOf(size3)));
                    } else {
                        G = ue6.G(p71Var2.l.size(), "Chats", Integer.valueOf(this.e0.l.size()));
                    }
                } else {
                    G = ue6.G(p71Var.j.size(), "Files", Integer.valueOf(this.e0.j.size()));
                }
                String j02 = gl.j0(this.e0.k, false, false);
                lqa lqaVar = this.simpleActionBar;
                boolean z5 = ue6.a0;
                lqaVar.A();
                hn hnVar = lqaVar.f;
                if (!z5 && lqaVar.O() && lqaVar.O) {
                    z = true;
                } else {
                    z = false;
                }
                hnVar.c(j02, z, true);
                lqa lqaVar2 = this.simpleActionBar;
                boolean z6 = ue6.a0;
                lqaVar2.A();
                if (lqaVar2.h == null) {
                    if (!TextUtils.isEmpty(G)) {
                        hn hnVar2 = new hn(lqaVar2.getContext(), true, true, true);
                        lqaVar2.h = hnVar2;
                        hnVar2.setTextSize(gl.M(14.0f));
                        lqaVar2.h.setTextColor(lqaVar2.q0);
                        lqaVar2.h.setGravity(19);
                        lqaVar2.h.setEllipsizeByGradient(true);
                        lqaVar2.h.b(0.35f, 320L, q53.h);
                        lqaVar2.addView(lqaVar2.h, lqaVar2.indexOfChild(lqaVar2.b), vxe.e(-1, 18, 51));
                        lqaVar2.r();
                    }
                    this.N.f(true);
                    return;
                }
                hn hnVar3 = lqaVar2.h;
                if (hnVar3 != null && hnVar3.getTag() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                hn hnVar4 = lqaVar2.h;
                if (!z6 && lqaVar2.O() && lqaVar2.O) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                hnVar4.c(G, z3, true);
                hn hnVar5 = lqaVar2.h;
                if (TextUtils.isEmpty(G)) {
                    num = null;
                } else {
                    num = 1;
                }
                hnVar5.setTag(num);
                hn hnVar6 = lqaVar2.h;
                if (hnVar6 != null && hnVar6.getTag() != null) {
                    z4 = true;
                }
                if (z2 != z4) {
                    lqaVar2.requestLayout();
                }
                this.N.f(true);
                return;
            }
            return;
        }
        x61Var.f(false);
    }

    public final void y0() {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        i71 i71Var = this.X;
        long j10 = 0;
        boolean z = false;
        if (i71Var != null) {
            if (!this.L) {
                if (this.H > 0) {
                    k61[] k61VarArr = new k61[11];
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.g0;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        h71 h71Var = (h71) arrayList.get(i);
                        if (h71Var.a == 11) {
                            int i2 = h71Var.f;
                            boolean[] zArr = this.d;
                            if (i2 < 0) {
                                if (this.M) {
                                    long j11 = h71Var.g;
                                    boolean z2 = zArr[10];
                                    ?? obj = new Object();
                                    obj.c = j11;
                                    obj.b = z2;
                                    k61VarArr[10] = obj;
                                }
                            } else {
                                long j12 = h71Var.g;
                                boolean z3 = zArr[i2];
                                ?? obj2 = new Object();
                                obj2.c = j12;
                                obj2.b = z3;
                                k61VarArr[i2] = obj2;
                            }
                        }
                        i++;
                    }
                    if (System.currentTimeMillis() - this.b0 < 80) {
                        this.X.n.e(true, 0.0f);
                    }
                    this.X.e(this.H, true, k61VarArr);
                } else {
                    i71Var.e(0L, true, new k61[0]);
                }
            } else {
                i71Var.e(-1L, true, new k61[0]);
            }
        }
        d71 d71Var = this.Z;
        if (d71Var != null && !this.L) {
            l71 l71Var = d71Var.d;
            boolean[] zArr2 = l71Var.d;
            if (zArr2[0]) {
                j = l71Var.y;
            } else {
                j = 0;
            }
            if (zArr2[1]) {
                j2 = l71Var.E;
            } else {
                j2 = 0;
            }
            long j13 = j + j2;
            if (zArr2[2]) {
                j3 = l71Var.r;
            } else {
                j3 = 0;
            }
            long j14 = j13 + j3;
            if (zArr2[3]) {
                j4 = l71Var.x;
            } else {
                j4 = 0;
            }
            long j15 = j14 + j4;
            if (zArr2[4]) {
                j5 = l71Var.s;
            } else {
                j5 = 0;
            }
            long j16 = j15 + j5;
            if (zArr2[5]) {
                j6 = l71Var.w;
            } else {
                j6 = 0;
            }
            long j17 = j16 + j6;
            if (zArr2[6]) {
                j7 = l71Var.G;
            } else {
                j7 = 0;
            }
            long j18 = j17 + j7;
            if (zArr2[7]) {
                j8 = l71Var.f;
            } else {
                j8 = 0;
            }
            long j19 = j18 + j8;
            if (zArr2[8]) {
                j9 = l71Var.n;
            } else {
                j9 = 0;
            }
            long j20 = j19 + j9;
            if (zArr2[9]) {
                j10 = l71Var.F;
            }
            long j21 = j20 + j10;
            ArrayList arrayList2 = l71Var.g0;
            int i3 = 0;
            while (true) {
                if (i3 < arrayList2.size()) {
                    h71 h71Var2 = (h71) arrayList2.get(i3);
                    if (h71Var2.a == 11) {
                        int i4 = h71Var2.f;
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
            d71Var.a(j21, z);
        }
    }

    public final void z0() {
        float f;
        View view = this.P;
        if (view == null) {
            return;
        }
        qm0 qm0Var = this.T;
        float f2 = 0.0f;
        if (qm0Var == null) {
            f = 0.0f;
        } else {
            f = qm0Var.e;
        }
        qm0 qm0Var2 = this.U;
        if (qm0Var2 != null) {
            f2 = qm0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * a.getCurrentActionBarHeight()) - ((1.0f - f2) * gl.M(44.0f)));
    }
}
