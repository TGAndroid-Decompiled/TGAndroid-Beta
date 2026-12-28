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
public final class ul4 extends FrameLayout implements tie, uv7, kc4 {
    public static final SpannableStringBuilder[] w0 = new SpannableStringBuilder[3];
    public km4 H;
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
    public final nl4 W;
    public final fo0 a;
    public final ol4 a0;
    public final ov b;
    public final sl4 b0;
    public final zab c;
    public final ql4 c0;
    public jf9 d;
    public final rl4 d0;
    public el4 e;
    public final ql4 e0;
    public final ArrayList f;
    public final ql4 f0;
    public final ArrayList g0;
    public final SparseArray h;
    public final ArrayList h0;
    public boolean i0;
    public final qu3 j0;
    public final hl4 k0;
    public ll4 l0;
    public l5a m0;
    public final ArrayList n;
    public final tb6 n0;
    public final il4 o0;
    public final cp p0;
    public final ml4 q0;
    public final HashMap r;
    public final zk4 r0;
    public byte s;
    public tl4 s0;
    public boolean t0;
    public int u0;
    public boolean v0;
    public int w;
    public String x;
    public String y;

    public ul4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new fo0(0, this, h63.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.W = new nl4(0, 0L);
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        this.j0 = new qu3(this, (byte) 7);
        this.k0 = new hl4(this);
        this.p0 = new cp((int[]) null);
        this.r0 = new zk4(this, (byte) 1);
        this.P = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.O = parentActivity;
        cke.h(aje.X5, null, this);
        ov ovVar = new ov((byte) 19, parentActivity, this);
        this.b = ovVar;
        ovVar.setOnItemClickListener(new dl4(this, (byte) 0));
        ovVar.setOnItemLongClickListener(new yd3(this, (byte) 6));
        tb6 tb6Var = new tb6();
        this.n0 = tb6Var;
        ovVar.setLayoutManager(tb6Var);
        il4 il4Var = new il4((byte) 0, parentActivity, this);
        this.o0 = il4Var;
        addView(il4Var);
        addView(ovVar);
        ovVar.setSectionsType(2);
        ovVar.setSkipDrawSection(true);
        ovVar.setOnScrollListener(new jl4(this));
        ml4 ml4Var = new ml4(parentActivity);
        this.q0 = ml4Var;
        String u = ki6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(ml4Var.c, u)) {
            ml4Var.c = u;
            ml4Var.a.t(u, true, true);
        }
        addView(ml4Var, nqh.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.a0 = new ol4(this);
        this.b0 = new sl4(this, getContext());
        this.c0 = new ql4(this, getContext(), 1);
        this.d0 = new rl4(this, getContext());
        this.e0 = new ql4(this, getContext(), 4);
        this.f0 = new ql4(this, getContext(), 2);
        zab zabVar = new zab(parentActivity, il4Var, 1, null);
        this.c = zabVar;
        addView(zabVar);
        ovVar.setEmptyView(zabVar);
        zabVar.setVisibility(8);
        a();
    }

    public static CharSequence b(xa7 xa7Var, boolean z) {
        return c(xa7Var, z, 0, null);
    }

    public static CharSequence c(xa7 xa7Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        qzc qzcVar;
        tub tubVar;
        tub tubVar2;
        qzc qzcVar2;
        Paint.FontMetricsInt fontMetricsInt;
        TLRPC.TL_forumTopic g;
        Paint.FontMetricsInt fontMetricsInt2;
        Paint.FontMetricsInt fontMetricsInt3;
        Paint.FontMetricsInt fontMetricsInt4;
        TLRPC.TL_forumTopic g2;
        int i2;
        int i3;
        if (xa7Var != null && (message = xa7Var.k) != null) {
            if (xa7.n4(message)) {
                p99 c = q99.f(xa7Var.K1).c(xa7.N1(xa7Var.k));
                if (c != null) {
                    return c.b;
                }
                return "";
            }
            CharSequence charSequence = null;
            if (xa7Var.D4()) {
                if (xa7Var.b1) {
                    return ki6.M0(2131744711, null);
                }
                if (xa7Var.U0) {
                    return ki6.M0(2131744712, null);
                }
                return ki6.M0(2131744713, null);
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
                so2 so2Var = new so2(i3, mutate);
                if (i == 1 || i == 2) {
                    so2Var.L = 0.85f;
                }
                SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
                spannableStringBuilder.setSpan(so2Var, 0, spannableStringBuilder.length(), 0);
            }
            TLRPC.Message message2 = xa7Var.k;
            if (message2.saved_peer_id != null) {
                if (xa7Var.X1() >= 0) {
                    qzcVar2 = gj7.w1(b6f.w0).b2(Long.valueOf(xa7Var.X1()));
                    tubVar = null;
                } else if (xa7Var.X1() < 0) {
                    tubVar = gj7.w1(b6f.w0).O0(Long.valueOf(-xa7Var.X1()));
                    qzcVar2 = null;
                    tubVar2 = null;
                } else {
                    qzcVar2 = null;
                    tubVar = null;
                }
                tubVar2 = tubVar;
            } else {
                if (message2.from_id.user_id != 0) {
                    qzcVar = gj7.w1(b6f.w0).b2(Long.valueOf(xa7Var.k.from_id.user_id));
                } else {
                    qzcVar = null;
                }
                if (xa7Var.k.from_id.chat_id != 0) {
                    tubVar = gj7.w1(b6f.w0).O0(Long.valueOf(xa7Var.k.peer_id.chat_id));
                } else {
                    tubVar = null;
                }
                if (tubVar == null) {
                    if (xa7Var.k.from_id.channel_id != 0) {
                        tubVar = gj7.w1(b6f.w0).O0(Long.valueOf(xa7Var.k.peer_id.channel_id));
                    } else {
                        tubVar = null;
                    }
                }
                if (xa7Var.k.peer_id.channel_id != 0) {
                    tubVar2 = gj7.w1(b6f.w0).O0(Long.valueOf(xa7Var.k.peer_id.channel_id));
                } else {
                    tubVar2 = null;
                }
                if (tubVar2 == null) {
                    if (xa7Var.k.peer_id.chat_id != 0) {
                        tubVar2 = gj7.w1(b6f.w0).O0(Long.valueOf(xa7Var.k.peer_id.chat_id));
                    } else {
                        tubVar2 = null;
                    }
                }
                if (!pe2.V(tubVar2) && !z) {
                    tubVar2 = null;
                }
                qzcVar2 = qzcVar;
            }
            if (qzcVar2 != null) {
                if (tubVar2 != null) {
                    CharSequence charSequence2 = tubVar2.title;
                    if (pe2.c0(tubVar2) && (g2 = gj7.w1(b6f.w0).m4.g(tubVar2.id, xa7.j2(xa7Var.K1, xa7Var.k, true, false))) != null) {
                        charSequence2 = kt4.j(g2, null, null);
                    }
                    if (textPaint == null) {
                        fontMetricsInt3 = null;
                    } else {
                        fontMetricsInt3 = textPaint.getFontMetricsInt();
                    }
                    CharSequence m = nz3.m(charSequence2, fontMetricsInt3, false, null, 0);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String k = n6f.k(qzcVar2, true);
                    if (textPaint == null) {
                        fontMetricsInt4 = null;
                    } else {
                        fontMetricsInt4 = textPaint.getFontMetricsInt();
                    }
                    spannableStringBuilder2.append(nz3.m(k, fontMetricsInt4, false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                    charSequence = spannableStringBuilder2;
                } else {
                    String r = n6f.r(qzcVar2);
                    if (textPaint == null) {
                        fontMetricsInt2 = null;
                    } else {
                        fontMetricsInt2 = textPaint.getFontMetricsInt();
                    }
                    charSequence = nz3.m(r, fontMetricsInt2, false, null, 0);
                }
            } else if (tubVar != null) {
                CharSequence charSequence3 = tubVar.title;
                if (pe2.c0(tubVar) && (g = gj7.w1(b6f.w0).m4.g(tubVar.id, xa7.j2(xa7Var.K1, xa7Var.k, true, false))) != null) {
                    charSequence3 = kt4.j(g, null, null);
                }
                if (textPaint == null) {
                    fontMetricsInt = null;
                } else {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                charSequence = nz3.m(charSequence3, fontMetricsInt, false, null, 0);
            }
            if (charSequence != null) {
                return charSequence;
            }
            return "";
        }
        return "";
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        int i;
        float f = this.a.e;
        ml4 ml4Var = this.q0;
        ml4Var.setTranslationY((1.0f - f) * (-nm.M(24.0f)));
        ml4Var.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        ml4Var.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.Y6));
        hashSet.add(Integer.valueOf(aje.Z6));
        hashSet.add(Integer.valueOf(aje.e7));
        hashSet.add(Integer.valueOf(aje.N8));
        hashSet.add(Integer.valueOf(aje.W8));
        hashSet.add(Integer.valueOf(aje.X8));
        hashSet.add(Integer.valueOf(aje.w9));
        hashSet.add(Integer.valueOf(aje.v9));
        hashSet.add(Integer.valueOf(aje.t9));
        hashSet.add(Integer.valueOf(aje.u9));
        hashSet.add(Integer.valueOf(aje.s9));
        hashSet.add(Integer.valueOf(aje.r9));
        hashSet.add(Integer.valueOf(aje.q9));
        hashSet.add(Integer.valueOf(aje.p9));
        hashSet.add(Integer.valueOf(aje.o9));
        hashSet.add(Integer.valueOf(aje.n9));
        hashSet.add(Integer.valueOf(aje.m9));
        hashSet.add(Integer.valueOf(aje.k9));
        hashSet.add(Integer.valueOf(aje.j9));
        hashSet.add(Integer.valueOf(aje.d9));
        hashSet.add(Integer.valueOf(aje.g9));
        hashSet.add(Integer.valueOf(aje.a9));
        hashSet.add(Integer.valueOf(aje.c9));
        hashSet.add(Integer.valueOf(aje.T8));
        hashSet.add(Integer.valueOf(aje.R8));
        hashSet.add(Integer.valueOf(aje.V8));
        hashSet.add(Integer.valueOf(aje.U8));
        hashSet.add(Integer.valueOf(aje.Q8));
        hashSet.add(Integer.valueOf(aje.P8));
        hashSet.add(Integer.valueOf(aje.O8));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.si));
        hashSet.add(Integer.valueOf(aje.ti));
        hashSet.add(Integer.valueOf(aje.E6));
        hashSet.add(Integer.valueOf(aje.D6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.kj));
        hashSet.add(Integer.valueOf(aje.ri));
        hashSet.add(Integer.valueOf(aje.u6));
    }

    public final void d(java.util.ArrayList r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul4.d(java.util.ArrayList, long):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r4) {
            ov ovVar = this.b;
            int childCount = ovVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (ovVar.getChildAt(i3) instanceof xi3) {
                    ((xi3) ovVar.getChildAt(i3)).j0(0, true);
                }
                ovVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, xa7 xa7Var, int i2) {
        j2d j2dVar;
        String str;
        if (xa7Var != null) {
            if (this.s0.q()) {
                this.s0.i(xa7Var, view, i2);
            } else if (view instanceof xi3) {
                this.s0.m(xa7Var);
            } else {
                byte b = this.H.d;
                hl4 hl4Var = this.k0;
                ArrayList arrayList = this.f;
                String str2 = null;
                e eVar = this.P;
                if (b == 0) {
                    PhotoViewer.s0().U1(null, eVar, null);
                    PhotoViewer.s0().o1(arrayList, i, 0L, 0L, 0L, hl4Var);
                    this.V = PhotoViewer.s0().c;
                } else if (b != 3 && b != 5) {
                    if (b == 1) {
                        if (view instanceof hna) {
                            hna hnaVar = (hna) view;
                            TLRPC.Document I0 = xa7Var.I0();
                            if (hnaVar.K) {
                                if (xa7Var.x()) {
                                    PhotoViewer.s0().U1(null, eVar, null);
                                    int indexOf = arrayList.indexOf(xa7Var);
                                    if (indexOf < 0) {
                                        ArrayList t = ss6.t(xa7Var);
                                        PhotoViewer.s0().U1(null, eVar, null);
                                        PhotoViewer.s0().o1(t, 0, 0L, 0L, 0L, hl4Var);
                                        this.V = PhotoViewer.s0().c;
                                        return;
                                    }
                                    PhotoViewer.s0().U1(null, eVar, null);
                                    PhotoViewer.s0().o1(arrayList, indexOf, 0L, 0L, 0L, hl4Var);
                                    this.V = PhotoViewer.s0().c;
                                    return;
                                }
                                nm.u2(xa7Var, this.O, eVar);
                            } else if (!hnaVar.J) {
                                xa7 message = hnaVar.getMessage();
                                message.P = true;
                                og4.I(j5.a(b6f.w0).a).a0(I0, message, 0, 0);
                                hnaVar.f(true);
                            } else {
                                og4.I(j5.a(b6f.w0).a).g(I0);
                                hnaVar.f(true);
                            }
                        }
                    } else if (b == 2) {
                        try {
                            TLRPC.MessageMedia messageMedia = xa7Var.k.media;
                            if (messageMedia != null) {
                                j2dVar = messageMedia.webpage;
                            } else {
                                j2dVar = null;
                            }
                            if (j2dVar != null && !(j2dVar instanceof l2d)) {
                                if (j2dVar.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(xa7Var) == null) {
                                        eVar.createArticleViewer(false).L(xa7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str3 = j2dVar.embed_url;
                                if (str3 != null && str3.length() != 0) {
                                    gz3.E0(this.P, xa7Var, this.k0, j2dVar.site_name, j2dVar.description, j2dVar.url, j2dVar.embed_url, j2dVar.embed_width, j2dVar.embed_height, -1, false);
                                    return;
                                }
                                str = j2dVar.url;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                ArrayList arrayList2 = ((kna) view).I;
                                if (arrayList2.size() > 0) {
                                    str2 = ((CharSequence) arrayList2.get(0)).toString();
                                }
                                str = str2;
                            }
                            if (str != null) {
                                g(str);
                            }
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                    }
                } else if (view instanceof dna) {
                    ((dna) view).a();
                }
            }
        }
    }

    public final void f(xa7 xa7Var, View view, int i) {
        if (!this.s0.q()) {
            this.s0.g();
        }
        if (this.s0.q()) {
            this.s0.i(xa7Var, view, i);
        }
    }

    public final void g(String str) {
        if (nm.I3(str)) {
            qk.n0(this.P, str, true, true);
        } else {
            e21.u(this.O, str);
        }
    }

    public ArrayList<eke> getThemeDescriptions() {
        ArrayList<eke> arrayList = new ArrayList<>();
        arrayList.add(new eke(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b5));
        arrayList.add(new eke(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.U6));
        int i = aje.c7;
        ov ovVar = this.b;
        arrayList.add(new eke(ovVar, 8192, new Class[]{hna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i));
        int i2 = aje.e7;
        arrayList.add(new eke(ovVar, 16384, new Class[]{hna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(ovVar, 8, new Class[]{hna.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (dke) null, aje.ij));
        arrayList.add(new eke(ovVar, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dke) null, aje.b6));
        arrayList.add(new eke(ovVar, 8192, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(ovVar, 16384, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(ovVar, 8192, new Class[]{kna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(ovVar, 16384, new Class[]{kna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i2));
        zab zabVar = this.c;
        arrayList.add(new eke(zabVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A6));
        arrayList.add(new eke(zabVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.s6));
        return arrayList;
    }

    public final void h(final long j, final long j2, final long j3, final long j4, final km4 km4Var, final boolean z, String str, boolean z2) {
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
        if (km4Var == null) {
            b = -1;
        } else {
            b = km4Var.d;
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
        this.H = km4Var;
        this.I = j;
        this.J = j2;
        this.L = j3;
        this.K = j4;
        this.M = str2;
        this.N = z;
        el4 el4Var = this.e;
        if (el4Var != null) {
            nm.r(el4Var);
        }
        qu3 qu3Var = this.j0;
        nm.r(qu3Var);
        if (!z3 || !z2) {
            ArrayList arrayList2 = this.h0;
            final boolean z5 = z3;
            ArrayList arrayList3 = this.g0;
            zab zabVar = this.c;
            ArrayList arrayList4 = this.f;
            long j5 = 0;
            if (!z4 && (km4Var != null || j2 != 0 || j != 0 || j3 != 0 || j4 != 0)) {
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
                zabVar.setVisibility(0);
                jf9 jf9Var = this.d;
                if (jf9Var != null) {
                    jf9Var.f();
                }
                this.T++;
                ov ovVar = this.b;
                if (ovVar.getPinnedHeader() != null) {
                    arrayList = arrayList4;
                    ovVar.getPinnedHeader().setAlpha(0.0f);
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
            jf9 jf9Var2 = this.d;
            if (jf9Var2 != null) {
                jf9Var2.f();
            }
            if (!z5) {
                qu3Var.run();
                zabVar.e(true, !z2);
            }
            if (TextUtils.isEmpty(str2)) {
                arrayList2.clear();
                arrayList3.clear();
                ll4 ll4Var = this.l0;
                if (ll4Var != null) {
                    ((hk3) ll4Var).h(false, null, null, false);
                }
            }
            final int i = this.T + 1;
            this.T = i;
            final int i2 = b6f.w0;
            ?? r0 = new Runnable() {
                @Override
                public final void run() {
                    long j6;
                    final km4 km4Var2;
                    long j7;
                    int i3;
                    int i4;
                    int i5;
                    agc agcVar;
                    n2e n2eVar;
                    agc agcVar2;
                    final ul4 ul4Var = ul4.this;
                    ArrayList arrayList5 = ul4Var.f;
                    long j8 = j;
                    int i6 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                    long j9 = j2;
                    final String str5 = str2;
                    km4 km4Var3 = km4Var;
                    int i7 = i2;
                    long j10 = j3;
                    long j11 = j4;
                    final boolean z6 = z5;
                    ArrayList arrayList6 = null;
                    if (i6 != 0 && j9 == 0) {
                        n2e n2eVar2 = new n2e();
                        n2eVar2.q = str5;
                        n2eVar2.limit = 20;
                        if (km4Var3 == null) {
                            agcVar2 = new bgc((byte) 2);
                        } else {
                            agcVar2 = km4Var3.e;
                        }
                        n2eVar2.filter = agcVar2;
                        n2eVar2.peer = gj7.w1(j5.a(i7).a).n1(j8);
                        j6 = j8;
                        if (j10 > 0) {
                            n2eVar2.min_date = (int) (j10 / 1000);
                        }
                        if (j11 > 0) {
                            n2eVar2.max_date = (int) (j11 / 1000);
                        }
                        if (z6 && str5.equals(ul4Var.x) && !arrayList5.isEmpty()) {
                            n2eVar2.offset_id = ((xa7) h50.g(1, arrayList5)).j1();
                        } else {
                            n2eVar2.offset_id = 0;
                        }
                        km4Var2 = km4Var3;
                        j7 = j10;
                        i3 = i7;
                        n2eVar = n2eVar2;
                    } else {
                        j6 = j8;
                        boolean isEmpty = TextUtils.isEmpty(str5);
                        boolean z7 = z;
                        if (!isEmpty) {
                            ArrayList arrayList7 = new ArrayList();
                            j7 = j10;
                            km4Var2 = km4Var3;
                            i3 = i7;
                            i5 = 20;
                            xl7.b0(i7).Q0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                            i4 = z7 ? 1 : 0;
                            arrayList6 = arrayList7;
                        } else {
                            km4Var2 = km4Var3;
                            j7 = j10;
                            i3 = i7;
                            i4 = z7 ? 1 : 0;
                            i5 = 20;
                        }
                        ?? tLMethod = new TLMethod();
                        tLMethod.limit = i5;
                        tLMethod.q = str5;
                        if (km4Var2 == null) {
                            agcVar = new bgc((byte) 2);
                        } else {
                            agcVar = km4Var2.e;
                        }
                        tLMethod.filter = agcVar;
                        tLMethod.community = gj7.w1(i3).j1(j9);
                        if (j7 > 0) {
                            tLMethod.min_date = (int) (j7 / 1000);
                        }
                        if (j11 > 0) {
                            tLMethod.max_date = (int) (j11 / 1000);
                        }
                        if (z6 && str5.equals(ul4Var.x) && !arrayList5.isEmpty()) {
                            xa7 xa7Var = (xa7) h50.g(1, arrayList5);
                            tLMethod.offset_id = xa7Var.j1();
                            tLMethod.offset_rate = ul4Var.w;
                            tLMethod.offset_peer = gj7.w1(i3).n1(xa7.G1(xa7Var.k.peer_id));
                        } else {
                            tLMethod.offset_rate = 0;
                            tLMethod.offset_id = 0;
                            tLMethod.offset_peer = new TLObject();
                        }
                        tLMethod.flags |= 1;
                        tLMethod.folder_id = i4;
                        n2eVar = tLMethod;
                    }
                    final ArrayList arrayList8 = arrayList6;
                    ul4Var.x = str5;
                    ul4Var.y = str3;
                    final ArrayList arrayList9 = new ArrayList();
                    mm4.K1(ul4Var.x, arrayList9);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final int i8 = i;
                    final long j12 = j6;
                    final long j13 = j7;
                    final int i9 = i3;
                    connectionsManager.sendRequestTyped(n2eVar, new w7f() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            final pcd pcdVar = (pcd) obj;
                            final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            final ArrayList arrayList10 = new ArrayList();
                            final int i10 = i9;
                            final String str6 = str5;
                            if (tL_error == null) {
                                int size = pcdVar.messages.size();
                                for (int i11 = 0; i11 < size; i11++) {
                                    xa7 xa7Var2 = new xa7(i10, pcdVar.messages.get(i11), false, true);
                                    xa7Var2.Z5(str6, true);
                                    arrayList10.add(xa7Var2);
                                }
                            }
                            final ul4 ul4Var2 = ul4.this;
                            final int i12 = i8;
                            final boolean z8 = z6;
                            final km4 km4Var4 = km4Var2;
                            final long j14 = j12;
                            final long j15 = j13;
                            final ArrayList arrayList11 = arrayList8;
                            final ArrayList arrayList12 = arrayList9;
                            nm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.gl4.run():void");
                                }
                            });
                        }
                    });
                }
            };
            this.e = r0;
            nm.i3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 350L);
            il4 il4Var = this.o0;
            if (km4Var == null) {
                il4Var.setViewType(1);
                return;
            }
            byte b2 = km4Var.d;
            if (b2 == 0) {
                if (!TextUtils.isEmpty(this.M)) {
                    il4Var.setViewType(1);
                } else {
                    il4Var.setViewType(2);
                }
            } else if (b2 == 1) {
                il4Var.setViewType(3);
            } else if (b2 != 3 && b2 != 5) {
                if (b2 == 2) {
                    il4Var.setViewType(5);
                }
            } else {
                il4Var.setViewType(4);
            }
        }
    }

    public final void i(ll4 ll4Var, boolean z) {
        this.l0 = ll4Var;
        if (z && ll4Var != null) {
            ArrayList arrayList = this.g0;
            if (!arrayList.isEmpty()) {
                ((hk3) ll4Var).h(false, arrayList, this.h0, this.i0);
            }
        }
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.v0 = z;
        setPadding(0, i, 0, i2);
        ov ovVar = this.b;
        if (z) {
            ovVar.y1(0, i, 0, i2);
        } else {
            ovVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ovVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.v0 = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = b6f.w0;
        this.u0 = i;
        yv7.f(i).b(this, yv7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.u0).n(this, yv7.r4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        jf9 jf9Var;
        byte b = this.s;
        byte b2 = 3;
        if (nm.S1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (jf9Var = this.d) == this.b0) {
            this.v0 = true;
            jf9Var.f();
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

    public void setBlurredBackgroundDrawableFactory(kn0 kn0Var) {
        nn0 nn0Var = new nn0(null);
        nn0Var.e = new jz((byte) 20);
        nn0Var.f(385875968, 402653183);
        nn0Var.e(385875968, 402653183);
        nn0Var.d(0, 0);
        nn0Var.f = 1.0f;
        nn0Var.h = 1.0f;
        ml4 ml4Var = this.q0;
        in0 c = kn0Var.c(ml4Var, nn0Var, false);
        ml4Var.b = c;
        c.s(nm.M(11.5f));
        ml4Var.b.r(nm.M(5.0f));
    }

    public void setChatPreviewDelegate(l5a l5aVar) {
        this.m0 = l5aVar;
    }

    public void setUiCallback(tl4 tl4Var) {
        this.s0 = tl4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.t0 = z;
    }

    @Override
    public final void updateColors() {
        try {
            ml4 ml4Var = this.q0;
            if (ml4Var != null) {
                ml4Var.updateColors();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void a0(float f, int i) {
    }
}
