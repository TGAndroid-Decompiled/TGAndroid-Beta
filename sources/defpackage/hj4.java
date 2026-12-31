package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class hj4 extends FrameLayout implements tue, ss7, ka4 {
    public static final SpannableStringBuilder[] w0 = new SpannableStringBuilder[3];
    public yj4 H;
    public long I;
    public long J;
    public long K;
    public long L;
    public String M;
    public boolean N;
    public final Activity O;
    public final e P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public int V;
    public final bj4 W;
    public final zn0 a;
    public final xc a0;
    public final pv b;
    public final st b0;
    public final r5b c;
    public final dj4 c0;
    public qb9 d;
    public final fj4 d0;
    public ti4 e;
    public final dj4 e0;
    public final ArrayList f;
    public final dj4 f0;
    public final ArrayList g0;
    public final SparseArray h;
    public final ArrayList h0;
    public boolean i0;
    public final bt3 j0;
    public final wi4 k0;
    public zi4 l0;
    public h1a m0;
    public final ArrayList n;
    public final l86 n0;
    public final xi4 o0;
    public final ep p0;
    public final aj4 q0;
    public final HashMap r;
    public final xx3 r0;
    public byte s;
    public gj4 s0;
    public boolean t0;
    public int u0;
    public boolean v0;
    public int w;
    public String x;
    public String y;

    public hj4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new zn0(0, this, t43.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.W = new bj4(0, 0L);
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        this.j0 = new bt3(this, (byte) 7);
        this.k0 = new wi4(this);
        this.p0 = new ep((int[]) null);
        this.r0 = new xx3(this, (byte) 28);
        this.P = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.O = parentActivity;
        bwe.h(ave.X5, null, this);
        pv pvVar = new pv((byte) 19, parentActivity, this);
        this.b = pvVar;
        pvVar.setOnItemClickListener(new si4(this, (byte) 0));
        pvVar.setOnItemLongClickListener(new b93(this));
        l86 l86Var = new l86();
        this.n0 = l86Var;
        pvVar.setLayoutManager(l86Var);
        xi4 xi4Var = new xi4((byte) 0, parentActivity, this);
        this.o0 = xi4Var;
        addView(xi4Var);
        addView(pvVar);
        pvVar.setSectionsType(2);
        pvVar.setSkipDrawSection(true);
        pvVar.setOnScrollListener(new qo2(this, (byte) 14));
        aj4 aj4Var = new aj4(parentActivity);
        this.q0 = aj4Var;
        String u = rf6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(aj4Var.c, u)) {
            aj4Var.c = u;
            aj4Var.a.t(u, true, true);
        }
        addView(aj4Var, g2i.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.a0 = new xc(this, (byte) 8);
        this.b0 = new st((byte) 7, getContext(), this);
        this.c0 = new dj4(this, getContext(), 1);
        this.d0 = new fj4(this, getContext());
        this.e0 = new dj4(this, getContext(), 4);
        this.f0 = new dj4(this, getContext(), 2);
        r5b r5bVar = new r5b(parentActivity, xi4Var, 1, null);
        this.c = r5bVar;
        addView(r5bVar);
        pvVar.setEmptyView(r5bVar);
        r5bVar.setVisibility(8);
        a();
    }

    public static CharSequence b(z77 z77Var, boolean z) {
        return c(z77Var, z, 0, null);
    }

    public static CharSequence c(z77 z77Var, boolean z, int i, TextPaint textPaint) {
        fac facVar;
        s8d s8dVar;
        iqb iqbVar;
        iqb iqbVar2;
        s8d s8dVar2;
        Paint.FontMetricsInt fontMetricsInt;
        fyb g;
        Paint.FontMetricsInt fontMetricsInt2;
        Paint.FontMetricsInt fontMetricsInt3;
        Paint.FontMetricsInt fontMetricsInt4;
        fyb g2;
        int i2;
        int i3;
        if (z77Var != null && (facVar = z77Var.k) != null) {
            if (z77.o4(facVar)) {
                b69 c = c69.f(z77Var.K1).c(z77.N1(z77Var.k));
                if (c != null) {
                    return c.b;
                }
                return "";
            }
            CharSequence charSequence = null;
            if (z77Var.E4()) {
                if (z77Var.b1) {
                    return rf6.M0(2131744676, null);
                }
                if (z77Var.U0) {
                    return rf6.M0(2131744677, null);
                }
                return rf6.M0(2131744678, null);
            }
            SpannableStringBuilder[] spannableStringBuilderArr = w0;
            if (spannableStringBuilderArr[i] == null) {
                spannableStringBuilderArr[i] = new SpannableStringBuilder(">");
                if (i == 0) {
                    i2 = 2131230879;
                } else if (i == 1) {
                    i2 = 2131232244;
                } else if (i == 2) {
                    i2 = 2131232243;
                } else {
                    return "";
                }
                Drawable mutate = a.b.getDrawable(i2).mutate();
                if (i == 0) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                fn2 fn2Var = new fn2(i3, mutate);
                if (i == 1 || i == 2) {
                    fn2Var.L = 0.85f;
                }
                SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
                spannableStringBuilder.setSpan(fn2Var, 0, spannableStringBuilder.length(), 0);
            }
            fac facVar2 = z77Var.k;
            if (facVar2.saved_peer_id != null) {
                if (z77Var.X1() >= 0) {
                    s8dVar2 = gg7.w1(zhf.w0).b2(Long.valueOf(z77Var.X1()));
                    iqbVar = null;
                } else if (z77Var.X1() < 0) {
                    iqbVar = gg7.w1(zhf.w0).O0(Long.valueOf(-z77Var.X1()));
                    s8dVar2 = null;
                    iqbVar2 = null;
                } else {
                    s8dVar2 = null;
                    iqbVar = null;
                }
                iqbVar2 = iqbVar;
            } else {
                if (facVar2.from_id.user_id != 0) {
                    s8dVar = gg7.w1(zhf.w0).b2(Long.valueOf(z77Var.k.from_id.user_id));
                } else {
                    s8dVar = null;
                }
                if (z77Var.k.from_id.chat_id != 0) {
                    iqbVar = gg7.w1(zhf.w0).O0(Long.valueOf(z77Var.k.peer_id.chat_id));
                } else {
                    iqbVar = null;
                }
                if (iqbVar == null) {
                    if (z77Var.k.from_id.channel_id != 0) {
                        iqbVar = gg7.w1(zhf.w0).O0(Long.valueOf(z77Var.k.peer_id.channel_id));
                    } else {
                        iqbVar = null;
                    }
                }
                if (z77Var.k.peer_id.channel_id != 0) {
                    iqbVar2 = gg7.w1(zhf.w0).O0(Long.valueOf(z77Var.k.peer_id.channel_id));
                } else {
                    iqbVar2 = null;
                }
                if (iqbVar2 == null) {
                    if (z77Var.k.peer_id.chat_id != 0) {
                        iqbVar2 = gg7.w1(zhf.w0).O0(Long.valueOf(z77Var.k.peer_id.chat_id));
                    } else {
                        iqbVar2 = null;
                    }
                }
                if (!gd2.V(iqbVar2) && !z) {
                    iqbVar2 = null;
                }
                s8dVar2 = s8dVar;
            }
            if (s8dVar2 != null) {
                if (iqbVar2 != null) {
                    CharSequence charSequence2 = iqbVar2.title;
                    if (gd2.c0(iqbVar2) && (g2 = gg7.w1(zhf.w0).m4.g(iqbVar2.id, z77.j2(z77Var.K1, z77Var.k, true, false))) != null) {
                        charSequence2 = xq4.j(g2, null, null);
                    }
                    if (textPaint == null) {
                        fontMetricsInt3 = null;
                    } else {
                        fontMetricsInt3 = textPaint.getFontMetricsInt();
                    }
                    CharSequence m = wx3.m(charSequence2, fontMetricsInt3, false, null, 0);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String k = iif.k(s8dVar2, true);
                    if (textPaint == null) {
                        fontMetricsInt4 = null;
                    } else {
                        fontMetricsInt4 = textPaint.getFontMetricsInt();
                    }
                    spannableStringBuilder2.append(wx3.m(k, fontMetricsInt4, false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                    charSequence = spannableStringBuilder2;
                } else {
                    String r = iif.r(s8dVar2);
                    if (textPaint == null) {
                        fontMetricsInt2 = null;
                    } else {
                        fontMetricsInt2 = textPaint.getFontMetricsInt();
                    }
                    charSequence = wx3.m(r, fontMetricsInt2, false, null, 0);
                }
            } else if (iqbVar != null) {
                CharSequence charSequence3 = iqbVar.title;
                if (gd2.c0(iqbVar) && (g = gg7.w1(zhf.w0).m4.g(iqbVar.id, z77.j2(z77Var.K1, z77Var.k, true, false))) != null) {
                    charSequence3 = xq4.j(g, null, null);
                }
                if (textPaint == null) {
                    fontMetricsInt = null;
                } else {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                charSequence = wx3.m(charSequence3, fontMetricsInt, false, null, 0);
            }
            if (charSequence != null) {
                return charSequence;
            }
            return "";
        }
        return "";
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        int i;
        float f = this.a.e;
        aj4 aj4Var = this.q0;
        aj4Var.setTranslationY((1.0f - f) * (-pm.M(24.0f)));
        aj4Var.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        aj4Var.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.Y6));
        hashSet.add(Integer.valueOf(ave.Z6));
        hashSet.add(Integer.valueOf(ave.e7));
        hashSet.add(Integer.valueOf(ave.N8));
        hashSet.add(Integer.valueOf(ave.W8));
        hashSet.add(Integer.valueOf(ave.X8));
        hashSet.add(Integer.valueOf(ave.w9));
        hashSet.add(Integer.valueOf(ave.v9));
        hashSet.add(Integer.valueOf(ave.t9));
        hashSet.add(Integer.valueOf(ave.u9));
        hashSet.add(Integer.valueOf(ave.s9));
        hashSet.add(Integer.valueOf(ave.r9));
        hashSet.add(Integer.valueOf(ave.q9));
        hashSet.add(Integer.valueOf(ave.p9));
        hashSet.add(Integer.valueOf(ave.o9));
        hashSet.add(Integer.valueOf(ave.n9));
        hashSet.add(Integer.valueOf(ave.m9));
        hashSet.add(Integer.valueOf(ave.k9));
        hashSet.add(Integer.valueOf(ave.j9));
        hashSet.add(Integer.valueOf(ave.d9));
        hashSet.add(Integer.valueOf(ave.g9));
        hashSet.add(Integer.valueOf(ave.a9));
        hashSet.add(Integer.valueOf(ave.c9));
        hashSet.add(Integer.valueOf(ave.T8));
        hashSet.add(Integer.valueOf(ave.R8));
        hashSet.add(Integer.valueOf(ave.V8));
        hashSet.add(Integer.valueOf(ave.U8));
        hashSet.add(Integer.valueOf(ave.Q8));
        hashSet.add(Integer.valueOf(ave.P8));
        hashSet.add(Integer.valueOf(ave.O8));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.si));
        hashSet.add(Integer.valueOf(ave.ti));
        hashSet.add(Integer.valueOf(ave.E6));
        hashSet.add(Integer.valueOf(ave.D6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.kj));
        hashSet.add(Integer.valueOf(ave.ri));
        hashSet.add(Integer.valueOf(ave.u6));
    }

    public final void d(java.util.ArrayList r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj4.d(java.util.ArrayList, long):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.r4) {
            pv pvVar = this.b;
            int childCount = pvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (pvVar.getChildAt(i3) instanceof hh3) {
                    ((hh3) pvVar.getChildAt(i3)).h0(0, true);
                }
                pvVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, z77 z77Var, int i2) {
        tcd tcdVar;
        String str;
        if (z77Var != null) {
            if (this.s0.R()) {
                this.s0.m(z77Var, view, i2);
            } else if (view instanceof hh3) {
                this.s0.H(z77Var);
            } else {
                byte b = this.H.d;
                wi4 wi4Var = this.k0;
                ArrayList arrayList = this.f;
                String str2 = null;
                e eVar = this.P;
                if (b == 0) {
                    PhotoViewer.q0().U1(null, eVar, null);
                    PhotoViewer.q0().o1(arrayList, i, 0L, 0L, 0L, wi4Var);
                    this.V = PhotoViewer.q0().c;
                } else if (b != 3 && b != 5) {
                    if (b == 1) {
                        if (view instanceof qia) {
                            qia qiaVar = (qia) view;
                            TLRPC.Document I0 = z77Var.I0();
                            if (qiaVar.K) {
                                if (z77Var.x()) {
                                    PhotoViewer.q0().U1(null, eVar, null);
                                    int indexOf = arrayList.indexOf(z77Var);
                                    if (indexOf < 0) {
                                        ArrayList t = zo6.t(z77Var);
                                        PhotoViewer.q0().U1(null, eVar, null);
                                        PhotoViewer.q0().o1(t, 0, 0L, 0L, 0L, wi4Var);
                                        this.V = PhotoViewer.q0().c;
                                        return;
                                    }
                                    PhotoViewer.q0().U1(null, eVar, null);
                                    PhotoViewer.q0().o1(arrayList, indexOf, 0L, 0L, 0L, wi4Var);
                                    this.V = PhotoViewer.q0().c;
                                    return;
                                }
                                pm.u2(z77Var, this.O, eVar);
                            } else if (!qiaVar.J) {
                                z77 message = qiaVar.getMessage();
                                message.P = true;
                                le4.I(l5.a(zhf.w0).a).a0(I0, message, 0, 0);
                                qiaVar.f(true);
                            } else {
                                le4.I(l5.a(zhf.w0).a).g(I0);
                                qiaVar.f(true);
                            }
                        }
                    } else if (b == 2) {
                        try {
                            mfc mfcVar = z77Var.k.media;
                            if (mfcVar != null) {
                                tcdVar = mfcVar.webpage;
                            } else {
                                tcdVar = null;
                            }
                            if (tcdVar != null && !(tcdVar instanceof fdd)) {
                                if (tcdVar.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(z77Var) == null) {
                                        eVar.createArticleViewer(false).L(z77Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str3 = tcdVar.embed_url;
                                if (str3 != null && str3.length() != 0) {
                                    px3.D0(this.P, z77Var, this.k0, tcdVar.site_name, tcdVar.description, tcdVar.url, tcdVar.embed_url, tcdVar.embed_width, tcdVar.embed_height, -1, false);
                                    return;
                                }
                                str = tcdVar.url;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                ArrayList arrayList2 = ((tia) view).I;
                                if (arrayList2.size() > 0) {
                                    str2 = ((CharSequence) arrayList2.get(0)).toString();
                                }
                                str = str2;
                            }
                            if (str != null) {
                                g(str);
                            }
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                    }
                } else if (view instanceof mia) {
                    ((mia) view).a();
                }
            }
        }
    }

    public final void f(z77 z77Var, View view, int i) {
        if (!this.s0.R()) {
            this.s0.j();
        }
        if (this.s0.R()) {
            this.s0.m(z77Var, view, i);
        }
    }

    public final void g(String str) {
        if (pm.I3(str)) {
            sk.n0(this.P, str, true, true);
        } else {
            j4h.u(this.O, str);
        }
    }

    public ArrayList<dwe> getThemeDescriptions() {
        ArrayList<dwe> arrayList = new ArrayList<>();
        arrayList.add(new dwe(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b5));
        arrayList.add(new dwe(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.U6));
        int i = ave.c7;
        pv pvVar = this.b;
        arrayList.add(new dwe(pvVar, 8192, new Class[]{qia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i));
        int i2 = ave.e7;
        arrayList.add(new dwe(pvVar, 16384, new Class[]{qia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(pvVar, 8, new Class[]{qia.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (cwe) null, ave.ij));
        arrayList.add(new dwe(pvVar, 0, new Class[]{fe6.class}, new String[]{"progressBar"}, (Drawable[]) null, (cwe) null, ave.b6));
        arrayList.add(new dwe(pvVar, 8192, new Class[]{mia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(pvVar, 16384, new Class[]{mia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(pvVar, 8192, new Class[]{tia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(pvVar, 16384, new Class[]{tia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        r5b r5bVar = this.c;
        arrayList.add(new dwe(r5bVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A6));
        arrayList.add(new dwe(r5bVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.s6));
        return arrayList;
    }

    public final void h(final long j, final long j2, final long j3, final long j4, final yj4 yj4Var, final boolean z, String str, boolean z2) {
        final String str2;
        byte b;
        boolean z3;
        boolean z4;
        ArrayList arrayList;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        Locale locale = Locale.ENGLISH;
        if (yj4Var == null) {
            b = -1;
        } else {
            b = yj4Var.d;
        }
        final String str3 = j + j2 + j3 + j4 + ((int) b) + str2 + z;
        String str4 = this.y;
        if (str4 != null && str4.equals(str3)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3 && z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.H = yj4Var;
        this.I = j;
        this.J = j2;
        this.L = j3;
        this.K = j4;
        this.M = str2;
        this.N = z;
        ti4 ti4Var = this.e;
        if (ti4Var != null) {
            pm.r(ti4Var);
        }
        bt3 bt3Var = this.j0;
        pm.r(bt3Var);
        if (!z3 || !z2) {
            ArrayList arrayList2 = this.h0;
            final boolean z5 = z3;
            ArrayList arrayList3 = this.g0;
            r5b r5bVar = this.c;
            ArrayList arrayList4 = this.f;
            long j5 = 0;
            if (!z4 && (yj4Var != null || j2 != 0 || j != 0 || j3 != 0 || j4 != 0)) {
                if (!z2 || arrayList4.isEmpty()) {
                    arrayList = arrayList4;
                } else {
                    return;
                }
            } else {
                arrayList4.clear();
                this.n.clear();
                this.r.clear();
                this.Q = true;
                r5bVar.setVisibility(0);
                qb9 qb9Var = this.d;
                if (qb9Var != null) {
                    qb9Var.f();
                }
                this.T++;
                pv pvVar = this.b;
                if (pvVar.getPinnedHeader() != null) {
                    arrayList = arrayList4;
                    pvVar.getPinnedHeader().setAlpha(0.0f);
                } else {
                    arrayList = arrayList4;
                }
                arrayList3.clear();
                arrayList2.clear();
                if (!z4) {
                    return;
                }
            }
            this.Q = true;
            qb9 qb9Var2 = this.d;
            if (qb9Var2 != null) {
                qb9Var2.f();
            }
            if (!z5) {
                bt3Var.run();
                r5bVar.e(true, !z2);
            }
            if (TextUtils.isEmpty(str2)) {
                arrayList2.clear();
                arrayList3.clear();
                zi4 zi4Var = this.l0;
                if (zi4Var != null) {
                    ((ri3) zi4Var).i(false, null, null, false);
                }
            }
            final int i = this.T + 1;
            this.T = i;
            final int i2 = zhf.w0;
            ?? r0 = new Runnable() {
                @Override
                public final void run() {
                    long j6;
                    final yj4 yj4Var2;
                    long j7;
                    int i3;
                    int i4;
                    int i5;
                    qic qicVar;
                    lee leeVar;
                    qic qicVar2;
                    final hj4 hj4Var = hj4.this;
                    ArrayList arrayList5 = hj4Var.f;
                    long j8 = j;
                    int i6 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                    long j9 = j2;
                    final String str5 = str2;
                    yj4 yj4Var3 = yj4Var;
                    int i7 = i2;
                    long j10 = j3;
                    long j11 = j4;
                    final boolean z6 = z5;
                    ArrayList arrayList6 = null;
                    if (i6 != 0 && j9 == 0) {
                        lee leeVar2 = new lee();
                        leeVar2.q = str5;
                        leeVar2.limit = 20;
                        if (yj4Var3 == null) {
                            qicVar2 = new ric((byte) 2);
                        } else {
                            qicVar2 = yj4Var3.e;
                        }
                        leeVar2.filter = qicVar2;
                        leeVar2.peer = gg7.w1(l5.a(i7).a).n1(j8);
                        j6 = j8;
                        if (j10 > 0) {
                            leeVar2.min_date = (int) (j10 / 1000);
                        }
                        if (j11 > 0) {
                            leeVar2.max_date = (int) (j11 / 1000);
                        }
                        if (z6 && str5.equals(hj4Var.x) && !arrayList5.isEmpty()) {
                            leeVar2.offset_id = ((z77) c50.g(1, arrayList5)).j1();
                        } else {
                            leeVar2.offset_id = 0;
                        }
                        yj4Var2 = yj4Var3;
                        j7 = j10;
                        i3 = i7;
                        leeVar = leeVar2;
                    } else {
                        j6 = j8;
                        boolean isEmpty = TextUtils.isEmpty(str5);
                        boolean z7 = z;
                        if (!isEmpty) {
                            ArrayList arrayList7 = new ArrayList();
                            j7 = j10;
                            yj4Var2 = yj4Var3;
                            i3 = i7;
                            i5 = 20;
                            wi7.c0(i7).R0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                            i4 = z7 ? 1 : 0;
                            arrayList6 = arrayList7;
                        } else {
                            yj4Var2 = yj4Var3;
                            j7 = j10;
                            i3 = i7;
                            i4 = z7 ? 1 : 0;
                            i5 = 20;
                        }
                        ?? tLMethod = new TLMethod();
                        tLMethod.limit = i5;
                        tLMethod.q = str5;
                        if (yj4Var2 == null) {
                            qicVar = new ric((byte) 2);
                        } else {
                            qicVar = yj4Var2.e;
                        }
                        tLMethod.filter = qicVar;
                        tLMethod.community = gg7.w1(i3).j1(j9);
                        if (j7 > 0) {
                            tLMethod.min_date = (int) (j7 / 1000);
                        }
                        if (j11 > 0) {
                            tLMethod.max_date = (int) (j11 / 1000);
                        }
                        if (z6 && str5.equals(hj4Var.x) && !arrayList5.isEmpty()) {
                            z77 z77Var = (z77) c50.g(1, arrayList5);
                            tLMethod.offset_id = z77Var.j1();
                            tLMethod.offset_rate = hj4Var.w;
                            tLMethod.offset_peer = gg7.w1(i3).n1(z77.G1(z77Var.k.peer_id));
                        } else {
                            tLMethod.offset_rate = 0;
                            tLMethod.offset_id = 0;
                            tLMethod.offset_peer = new TLObject();
                        }
                        tLMethod.flags |= 1;
                        tLMethod.folder_id = i4;
                        leeVar = tLMethod;
                    }
                    final ArrayList arrayList8 = arrayList6;
                    hj4Var.x = str5;
                    hj4Var.y = str3;
                    final ArrayList arrayList9 = new ArrayList();
                    ak4.K1(hj4Var.x, arrayList9);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final int i8 = i;
                    final long j12 = j6;
                    final long j13 = j7;
                    final int i9 = i3;
                    connectionsManager.sendRequestTyped(leeVar, new rjf() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            final pnd pndVar = (pnd) obj;
                            final jxb jxbVar = (jxb) obj2;
                            final ArrayList arrayList10 = new ArrayList();
                            final int i10 = i9;
                            final String str6 = str5;
                            if (jxbVar == null) {
                                int size = pndVar.messages.size();
                                for (int i11 = 0; i11 < size; i11++) {
                                    z77 z77Var2 = new z77(i10, pndVar.messages.get(i11), false, true);
                                    z77Var2.a6(str6, true);
                                    arrayList10.add(z77Var2);
                                }
                            }
                            final hj4 hj4Var2 = hj4.this;
                            final int i12 = i8;
                            final boolean z8 = z6;
                            final yj4 yj4Var4 = yj4Var2;
                            final long j14 = j12;
                            final long j15 = j13;
                            final ArrayList arrayList11 = arrayList8;
                            final ArrayList arrayList12 = arrayList9;
                            pm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.vi4.run():void");
                                }
                            });
                        }
                    });
                }
            };
            this.e = r0;
            pm.i3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 350L);
            xi4 xi4Var = this.o0;
            if (yj4Var == null) {
                xi4Var.setViewType(1);
                return;
            }
            byte b2 = yj4Var.d;
            if (b2 == 0) {
                if (!TextUtils.isEmpty(this.M)) {
                    xi4Var.setViewType(1);
                } else {
                    xi4Var.setViewType(2);
                }
            } else if (b2 == 1) {
                xi4Var.setViewType(3);
            } else if (b2 != 3 && b2 != 5) {
                if (b2 == 2) {
                    xi4Var.setViewType(5);
                }
            } else {
                xi4Var.setViewType(4);
            }
        }
    }

    public final void i(zi4 zi4Var, boolean z) {
        this.l0 = zi4Var;
        if (z && zi4Var != null) {
            ArrayList arrayList = this.g0;
            if (!arrayList.isEmpty()) {
                ((ri3) zi4Var).i(false, arrayList, this.h0, this.i0);
            }
        }
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.v0 = z;
        setPadding(0, i, 0, i2);
        pv pvVar = this.b;
        if (z) {
            pvVar.y1(0, i, 0, i2);
        } else {
            pvVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pvVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.v0 = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = zhf.w0;
        this.u0 = i;
        ws7.f(i).b(this, ws7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.u0).n(this, ws7.r4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        qb9 qb9Var;
        byte b = this.s;
        byte b2 = 3;
        if (pm.S1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (qb9Var = this.d) == this.b0) {
            this.v0 = true;
            qb9Var.f();
            this.v0 = false;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.v0) {
            return;
        }
        super.requestLayout();
    }

    public void setBlurredBackgroundDrawableFactory(en0 en0Var) {
        hn0 hn0Var = new hn0(null);
        hn0Var.e = new fz((byte) 20);
        hn0Var.f(385875968, 402653183);
        hn0Var.e(385875968, 402653183);
        hn0Var.d(0, 0);
        hn0Var.f = 1.0f;
        hn0Var.h = 1.0f;
        aj4 aj4Var = this.q0;
        cn0 c = en0Var.c(aj4Var, hn0Var, false);
        aj4Var.b = c;
        c.s(pm.M(11.5f));
        aj4Var.b.r(pm.M(5.0f));
    }

    public void setChatPreviewDelegate(h1a h1aVar) {
        this.m0 = h1aVar;
    }

    public void setUiCallback(gj4 gj4Var) {
        this.s0 = gj4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.t0 = z;
    }

    @Override
    public final void updateColors() {
        try {
            aj4 aj4Var = this.q0;
            if (aj4Var != null) {
                aj4Var.updateColors();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void G0(float f, int i) {
    }
}
