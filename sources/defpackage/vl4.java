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
public final class vl4 extends FrameLayout implements rle, ax7, lc4 {
    public static final SpannableStringBuilder[] w0 = new SpannableStringBuilder[3];
    public lm4 H;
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
    public final ol4 W;
    public final fo0 a;
    public final pl4 a0;
    public final ov b;
    public final tl4 b0;
    public final scb c;
    public final rl4 c0;
    public bh9 d;
    public final sl4 d0;
    public fl4 e;
    public final rl4 e0;
    public final ArrayList f;
    public final rl4 f0;
    public final ArrayList g0;
    public final SparseArray h;
    public final ArrayList h0;
    public boolean i0;
    public final ru3 j0;
    public final il4 k0;
    public ml4 l0;
    public h7a m0;
    public final ArrayList n;
    public final xb6 n0;
    public final jl4 o0;
    public final cp p0;
    public final nl4 q0;
    public final HashMap r;
    public final al4 r0;
    public byte s;
    public ul4 s0;
    public boolean t0;
    public int u0;
    public boolean v0;
    public int w;
    public String x;
    public String y;

    public vl4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new fo0(0, this, i63.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.W = new ol4(0, 0L);
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        this.j0 = new ru3(this, (byte) 7);
        this.k0 = new il4(this);
        this.p0 = new cp((int[]) null);
        this.r0 = new al4(this, (byte) 1);
        this.P = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.O = parentActivity;
        ane.h(yle.X5, null, this);
        ov ovVar = new ov((byte) 19, parentActivity, this);
        this.b = ovVar;
        ovVar.setOnItemClickListener(new el4(this, (byte) 0));
        ovVar.setOnItemLongClickListener(new zd3(this, (byte) 6));
        xb6 xb6Var = new xb6();
        this.n0 = xb6Var;
        ovVar.setLayoutManager(xb6Var);
        jl4 jl4Var = new jl4((byte) 0, parentActivity, this);
        this.o0 = jl4Var;
        addView(jl4Var);
        addView(ovVar);
        ovVar.setSectionsType(2);
        ovVar.setSkipDrawSection(true);
        ovVar.setOnScrollListener(new kl4(this));
        nl4 nl4Var = new nl4(parentActivity);
        this.q0 = nl4Var;
        String u = fj6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(nl4Var.c, u)) {
            nl4Var.c = u;
            nl4Var.a.t(u, true, true);
        }
        addView(nl4Var, euh.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.a0 = new pl4(this);
        this.b0 = new tl4(this, getContext());
        this.c0 = new rl4(this, getContext(), 1);
        this.d0 = new sl4(this, getContext());
        this.e0 = new rl4(this, getContext(), 4);
        this.f0 = new rl4(this, getContext(), 2);
        scb scbVar = new scb(parentActivity, jl4Var, 1, null);
        this.c = scbVar;
        addView(scbVar);
        ovVar.setEmptyView(scbVar);
        scbVar.setVisibility(8);
        a();
    }

    public static CharSequence b(dc7 dc7Var, boolean z) {
        return c(dc7Var, z, 0, null);
    }

    public static CharSequence c(dc7 dc7Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        k2d k2dVar;
        bxb bxbVar;
        bxb bxbVar2;
        k2d k2dVar2;
        Paint.FontMetricsInt fontMetricsInt;
        TLRPC.TL_forumTopic g;
        Paint.FontMetricsInt fontMetricsInt2;
        Paint.FontMetricsInt fontMetricsInt3;
        Paint.FontMetricsInt fontMetricsInt4;
        TLRPC.TL_forumTopic g2;
        int i2;
        int i3;
        if (dc7Var != null && (message = dc7Var.k) != null) {
            if (dc7.o4(message)) {
                ib9 c = jb9.f(dc7Var.K1).c(dc7.N1(dc7Var.k));
                if (c != null) {
                    return c.b;
                }
                return "";
            }
            CharSequence charSequence = null;
            if (dc7Var.E4()) {
                if (dc7Var.b1) {
                    return fj6.M0(2131744678, null);
                }
                if (dc7Var.U0) {
                    return fj6.M0(2131744679, null);
                }
                return fj6.M0(2131744680, null);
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
                to2 to2Var = new to2(i3, mutate);
                if (i == 1 || i == 2) {
                    to2Var.L = 0.85f;
                }
                SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
                spannableStringBuilder.setSpan(to2Var, 0, spannableStringBuilder.length(), 0);
            }
            TLRPC.Message message2 = dc7Var.k;
            if (message2.saved_peer_id != null) {
                if (dc7Var.X1() >= 0) {
                    k2dVar2 = mk7.w1(t9f.w0).b2(Long.valueOf(dc7Var.X1()));
                    bxbVar = null;
                } else if (dc7Var.X1() < 0) {
                    bxbVar = mk7.w1(t9f.w0).O0(Long.valueOf(-dc7Var.X1()));
                    k2dVar2 = null;
                    bxbVar2 = null;
                } else {
                    k2dVar2 = null;
                    bxbVar = null;
                }
                bxbVar2 = bxbVar;
            } else {
                if (message2.from_id.user_id != 0) {
                    k2dVar = mk7.w1(t9f.w0).b2(Long.valueOf(dc7Var.k.from_id.user_id));
                } else {
                    k2dVar = null;
                }
                if (dc7Var.k.from_id.chat_id != 0) {
                    bxbVar = mk7.w1(t9f.w0).O0(Long.valueOf(dc7Var.k.peer_id.chat_id));
                } else {
                    bxbVar = null;
                }
                if (bxbVar == null) {
                    if (dc7Var.k.from_id.channel_id != 0) {
                        bxbVar = mk7.w1(t9f.w0).O0(Long.valueOf(dc7Var.k.peer_id.channel_id));
                    } else {
                        bxbVar = null;
                    }
                }
                if (dc7Var.k.peer_id.channel_id != 0) {
                    bxbVar2 = mk7.w1(t9f.w0).O0(Long.valueOf(dc7Var.k.peer_id.channel_id));
                } else {
                    bxbVar2 = null;
                }
                if (bxbVar2 == null) {
                    if (dc7Var.k.peer_id.chat_id != 0) {
                        bxbVar2 = mk7.w1(t9f.w0).O0(Long.valueOf(dc7Var.k.peer_id.chat_id));
                    } else {
                        bxbVar2 = null;
                    }
                }
                if (!qe2.V(bxbVar2) && !z) {
                    bxbVar2 = null;
                }
                k2dVar2 = k2dVar;
            }
            if (k2dVar2 != null) {
                if (bxbVar2 != null) {
                    CharSequence charSequence2 = bxbVar2.title;
                    if (qe2.c0(bxbVar2) && (g2 = mk7.w1(t9f.w0).m4.g(bxbVar2.id, dc7.j2(dc7Var.K1, dc7Var.k, true, false))) != null) {
                        charSequence2 = lt4.j(g2, null, null);
                    }
                    if (textPaint == null) {
                        fontMetricsInt3 = null;
                    } else {
                        fontMetricsInt3 = textPaint.getFontMetricsInt();
                    }
                    CharSequence m = oz3.m(charSequence2, fontMetricsInt3, false, null, 0);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String k = faf.k(k2dVar2, true);
                    if (textPaint == null) {
                        fontMetricsInt4 = null;
                    } else {
                        fontMetricsInt4 = textPaint.getFontMetricsInt();
                    }
                    spannableStringBuilder2.append(oz3.m(k, fontMetricsInt4, false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                    charSequence = spannableStringBuilder2;
                } else {
                    String r = faf.r(k2dVar2);
                    if (textPaint == null) {
                        fontMetricsInt2 = null;
                    } else {
                        fontMetricsInt2 = textPaint.getFontMetricsInt();
                    }
                    charSequence = oz3.m(r, fontMetricsInt2, false, null, 0);
                }
            } else if (bxbVar != null) {
                CharSequence charSequence3 = bxbVar.title;
                if (qe2.c0(bxbVar) && (g = mk7.w1(t9f.w0).m4.g(bxbVar.id, dc7.j2(dc7Var.K1, dc7Var.k, true, false))) != null) {
                    charSequence3 = lt4.j(g, null, null);
                }
                if (textPaint == null) {
                    fontMetricsInt = null;
                } else {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                charSequence = oz3.m(charSequence3, fontMetricsInt, false, null, 0);
            }
            if (charSequence != null) {
                return charSequence;
            }
            return "";
        }
        return "";
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        int i;
        float f = this.a.e;
        nl4 nl4Var = this.q0;
        nl4Var.setTranslationY((1.0f - f) * (-nm.M(24.0f)));
        nl4Var.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        nl4Var.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.Y6));
        hashSet.add(Integer.valueOf(yle.Z6));
        hashSet.add(Integer.valueOf(yle.e7));
        hashSet.add(Integer.valueOf(yle.N8));
        hashSet.add(Integer.valueOf(yle.W8));
        hashSet.add(Integer.valueOf(yle.X8));
        hashSet.add(Integer.valueOf(yle.w9));
        hashSet.add(Integer.valueOf(yle.v9));
        hashSet.add(Integer.valueOf(yle.t9));
        hashSet.add(Integer.valueOf(yle.u9));
        hashSet.add(Integer.valueOf(yle.s9));
        hashSet.add(Integer.valueOf(yle.r9));
        hashSet.add(Integer.valueOf(yle.q9));
        hashSet.add(Integer.valueOf(yle.p9));
        hashSet.add(Integer.valueOf(yle.o9));
        hashSet.add(Integer.valueOf(yle.n9));
        hashSet.add(Integer.valueOf(yle.m9));
        hashSet.add(Integer.valueOf(yle.k9));
        hashSet.add(Integer.valueOf(yle.j9));
        hashSet.add(Integer.valueOf(yle.d9));
        hashSet.add(Integer.valueOf(yle.g9));
        hashSet.add(Integer.valueOf(yle.a9));
        hashSet.add(Integer.valueOf(yle.c9));
        hashSet.add(Integer.valueOf(yle.T8));
        hashSet.add(Integer.valueOf(yle.R8));
        hashSet.add(Integer.valueOf(yle.V8));
        hashSet.add(Integer.valueOf(yle.U8));
        hashSet.add(Integer.valueOf(yle.Q8));
        hashSet.add(Integer.valueOf(yle.P8));
        hashSet.add(Integer.valueOf(yle.O8));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.si));
        hashSet.add(Integer.valueOf(yle.ti));
        hashSet.add(Integer.valueOf(yle.E6));
        hashSet.add(Integer.valueOf(yle.D6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.kj));
        hashSet.add(Integer.valueOf(yle.ri));
        hashSet.add(Integer.valueOf(yle.u6));
    }

    public final void d(java.util.ArrayList r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl4.d(java.util.ArrayList, long):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.r4) {
            ov ovVar = this.b;
            int childCount = ovVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (ovVar.getChildAt(i3) instanceof yi3) {
                    ((yi3) ovVar.getChildAt(i3)).j0(0, true);
                }
                ovVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, dc7 dc7Var, int i2) {
        d5d d5dVar;
        String str;
        if (dc7Var != null) {
            if (this.s0.q()) {
                this.s0.i(dc7Var, view, i2);
            } else if (view instanceof yi3) {
                this.s0.m(dc7Var);
            } else {
                byte b = this.H.d;
                il4 il4Var = this.k0;
                ArrayList arrayList = this.f;
                String str2 = null;
                e eVar = this.P;
                if (b == 0) {
                    PhotoViewer.s0().U1(null, eVar, null);
                    PhotoViewer.s0().o1(arrayList, i, 0L, 0L, 0L, il4Var);
                    this.V = PhotoViewer.s0().c;
                } else if (b != 3 && b != 5) {
                    if (b == 1) {
                        if (view instanceof cpa) {
                            cpa cpaVar = (cpa) view;
                            TLRPC.Document I0 = dc7Var.I0();
                            if (cpaVar.K) {
                                if (dc7Var.x()) {
                                    PhotoViewer.s0().U1(null, eVar, null);
                                    int indexOf = arrayList.indexOf(dc7Var);
                                    if (indexOf < 0) {
                                        ArrayList t = zt6.t(dc7Var);
                                        PhotoViewer.s0().U1(null, eVar, null);
                                        PhotoViewer.s0().o1(t, 0, 0L, 0L, 0L, il4Var);
                                        this.V = PhotoViewer.s0().c;
                                        return;
                                    }
                                    PhotoViewer.s0().U1(null, eVar, null);
                                    PhotoViewer.s0().o1(arrayList, indexOf, 0L, 0L, 0L, il4Var);
                                    this.V = PhotoViewer.s0().c;
                                    return;
                                }
                                nm.u2(dc7Var, this.O, eVar);
                            } else if (!cpaVar.J) {
                                dc7 message = cpaVar.getMessage();
                                message.P = true;
                                pg4.I(j5.a(t9f.w0).a).a0(I0, message, 0, 0);
                                cpaVar.f(true);
                            } else {
                                pg4.I(j5.a(t9f.w0).a).g(I0);
                                cpaVar.f(true);
                            }
                        }
                    } else if (b == 2) {
                        try {
                            TLRPC.MessageMedia messageMedia = dc7Var.k.media;
                            if (messageMedia != null) {
                                d5dVar = messageMedia.webpage;
                            } else {
                                d5dVar = null;
                            }
                            if (d5dVar != null && !(d5dVar instanceof f5d)) {
                                if (d5dVar.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(dc7Var) == null) {
                                        eVar.createArticleViewer(false).L(dc7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str3 = d5dVar.embed_url;
                                if (str3 != null && str3.length() != 0) {
                                    hz3.E0(this.P, dc7Var, this.k0, d5dVar.site_name, d5dVar.description, d5dVar.url, d5dVar.embed_url, d5dVar.embed_width, d5dVar.embed_height, -1, false);
                                    return;
                                }
                                str = d5dVar.url;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                ArrayList arrayList2 = ((fpa) view).I;
                                if (arrayList2.size() > 0) {
                                    str2 = ((CharSequence) arrayList2.get(0)).toString();
                                }
                                str = str2;
                            }
                            if (str != null) {
                                g(str);
                            }
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                    }
                } else if (view instanceof yoa) {
                    ((yoa) view).a();
                }
            }
        }
    }

    public final void f(dc7 dc7Var, View view, int i) {
        if (!this.s0.q()) {
            this.s0.g();
        }
        if (this.s0.q()) {
            this.s0.i(dc7Var, view, i);
        }
    }

    public final void g(String str) {
        if (nm.I3(str)) {
            qk.n0(this.P, str, true, true);
        } else {
            f21.u(this.O, str);
        }
    }

    public ArrayList<cne> getThemeDescriptions() {
        ArrayList<cne> arrayList = new ArrayList<>();
        arrayList.add(new cne(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b5));
        arrayList.add(new cne(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.U6));
        int i = yle.c7;
        ov ovVar = this.b;
        arrayList.add(new cne(ovVar, 8192, new Class[]{cpa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i));
        int i2 = yle.e7;
        arrayList.add(new cne(ovVar, 16384, new Class[]{cpa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(ovVar, 8, new Class[]{cpa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (bne) null, yle.ij));
        arrayList.add(new cne(ovVar, 0, new Class[]{th6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bne) null, yle.b6));
        arrayList.add(new cne(ovVar, 8192, new Class[]{yoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(ovVar, 16384, new Class[]{yoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(ovVar, 8192, new Class[]{fpa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(ovVar, 16384, new Class[]{fpa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i2));
        scb scbVar = this.c;
        arrayList.add(new cne(scbVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A6));
        arrayList.add(new cne(scbVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.s6));
        return arrayList;
    }

    public final void h(final long j, final long j2, final long j3, final long j4, final lm4 lm4Var, final boolean z, String str, boolean z2) {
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
        if (lm4Var == null) {
            b = -1;
        } else {
            b = lm4Var.d;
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
        this.H = lm4Var;
        this.I = j;
        this.J = j2;
        this.L = j3;
        this.K = j4;
        this.M = str2;
        this.N = z;
        fl4 fl4Var = this.e;
        if (fl4Var != null) {
            nm.r(fl4Var);
        }
        ru3 ru3Var = this.j0;
        nm.r(ru3Var);
        if (!z3 || !z2) {
            ArrayList arrayList2 = this.h0;
            final boolean z5 = z3;
            ArrayList arrayList3 = this.g0;
            scb scbVar = this.c;
            ArrayList arrayList4 = this.f;
            long j5 = 0;
            if (!z4 && (lm4Var != null || j2 != 0 || j != 0 || j3 != 0 || j4 != 0)) {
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
                scbVar.setVisibility(0);
                bh9 bh9Var = this.d;
                if (bh9Var != null) {
                    bh9Var.f();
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
            bh9 bh9Var2 = this.d;
            if (bh9Var2 != null) {
                bh9Var2.f();
            }
            if (!z5) {
                ru3Var.run();
                scbVar.e(true, !z2);
            }
            if (TextUtils.isEmpty(str2)) {
                arrayList2.clear();
                arrayList3.clear();
                ml4 ml4Var = this.l0;
                if (ml4Var != null) {
                    ((ik3) ml4Var).h(false, null, null, false);
                }
            }
            final int i = this.T + 1;
            this.T = i;
            final int i2 = t9f.w0;
            ?? r0 = new Runnable() {
                @Override
                public final void run() {
                    long j6;
                    final lm4 lm4Var2;
                    long j7;
                    int i3;
                    int i4;
                    int i5;
                    sic sicVar;
                    k5e k5eVar;
                    sic sicVar2;
                    final vl4 vl4Var = vl4.this;
                    ArrayList arrayList5 = vl4Var.f;
                    long j8 = j;
                    int i6 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                    long j9 = j2;
                    final String str5 = str2;
                    lm4 lm4Var3 = lm4Var;
                    int i7 = i2;
                    long j10 = j3;
                    long j11 = j4;
                    final boolean z6 = z5;
                    ArrayList arrayList6 = null;
                    if (i6 != 0 && j9 == 0) {
                        k5e k5eVar2 = new k5e();
                        k5eVar2.q = str5;
                        k5eVar2.limit = 20;
                        if (lm4Var3 == null) {
                            sicVar2 = new tic((byte) 2);
                        } else {
                            sicVar2 = lm4Var3.e;
                        }
                        k5eVar2.filter = sicVar2;
                        k5eVar2.peer = mk7.w1(j5.a(i7).a).n1(j8);
                        j6 = j8;
                        if (j10 > 0) {
                            k5eVar2.min_date = (int) (j10 / 1000);
                        }
                        if (j11 > 0) {
                            k5eVar2.max_date = (int) (j11 / 1000);
                        }
                        if (z6 && str5.equals(vl4Var.x) && !arrayList5.isEmpty()) {
                            k5eVar2.offset_id = ((dc7) h50.g(1, arrayList5)).j1();
                        } else {
                            k5eVar2.offset_id = 0;
                        }
                        lm4Var2 = lm4Var3;
                        j7 = j10;
                        i3 = i7;
                        k5eVar = k5eVar2;
                    } else {
                        j6 = j8;
                        boolean isEmpty = TextUtils.isEmpty(str5);
                        boolean z7 = z;
                        if (!isEmpty) {
                            ArrayList arrayList7 = new ArrayList();
                            j7 = j10;
                            lm4Var2 = lm4Var3;
                            i3 = i7;
                            i5 = 20;
                            cn7.c0(i7).R0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                            i4 = z7 ? 1 : 0;
                            arrayList6 = arrayList7;
                        } else {
                            lm4Var2 = lm4Var3;
                            j7 = j10;
                            i3 = i7;
                            i4 = z7 ? 1 : 0;
                            i5 = 20;
                        }
                        ?? tLMethod = new TLMethod();
                        tLMethod.limit = i5;
                        tLMethod.q = str5;
                        if (lm4Var2 == null) {
                            sicVar = new tic((byte) 2);
                        } else {
                            sicVar = lm4Var2.e;
                        }
                        tLMethod.filter = sicVar;
                        tLMethod.community = mk7.w1(i3).j1(j9);
                        if (j7 > 0) {
                            tLMethod.min_date = (int) (j7 / 1000);
                        }
                        if (j11 > 0) {
                            tLMethod.max_date = (int) (j11 / 1000);
                        }
                        if (z6 && str5.equals(vl4Var.x) && !arrayList5.isEmpty()) {
                            dc7 dc7Var = (dc7) h50.g(1, arrayList5);
                            tLMethod.offset_id = dc7Var.j1();
                            tLMethod.offset_rate = vl4Var.w;
                            tLMethod.offset_peer = mk7.w1(i3).n1(dc7.G1(dc7Var.k.peer_id));
                        } else {
                            tLMethod.offset_rate = 0;
                            tLMethod.offset_id = 0;
                            tLMethod.offset_peer = new TLObject();
                        }
                        tLMethod.flags |= 1;
                        tLMethod.folder_id = i4;
                        k5eVar = tLMethod;
                    }
                    final ArrayList arrayList8 = arrayList6;
                    vl4Var.x = str5;
                    vl4Var.y = str3;
                    final ArrayList arrayList9 = new ArrayList();
                    nm4.K1(vl4Var.x, arrayList9);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final int i8 = i;
                    final long j12 = j6;
                    final long j13 = j7;
                    final int i9 = i3;
                    connectionsManager.sendRequestTyped(k5eVar, new nbf() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            final ifd ifdVar = (ifd) obj;
                            final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            final ArrayList arrayList10 = new ArrayList();
                            final int i10 = i9;
                            final String str6 = str5;
                            if (tL_error == null) {
                                int size = ifdVar.messages.size();
                                for (int i11 = 0; i11 < size; i11++) {
                                    dc7 dc7Var2 = new dc7(i10, ifdVar.messages.get(i11), false, true);
                                    dc7Var2.a6(str6, true);
                                    arrayList10.add(dc7Var2);
                                }
                            }
                            final vl4 vl4Var2 = vl4.this;
                            final int i12 = i8;
                            final boolean z8 = z6;
                            final lm4 lm4Var4 = lm4Var2;
                            final long j14 = j12;
                            final long j15 = j13;
                            final ArrayList arrayList11 = arrayList8;
                            final ArrayList arrayList12 = arrayList9;
                            nm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.hl4.run():void");
                                }
                            });
                        }
                    });
                }
            };
            this.e = r0;
            nm.i3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 350L);
            jl4 jl4Var = this.o0;
            if (lm4Var == null) {
                jl4Var.setViewType(1);
                return;
            }
            byte b2 = lm4Var.d;
            if (b2 == 0) {
                if (!TextUtils.isEmpty(this.M)) {
                    jl4Var.setViewType(1);
                } else {
                    jl4Var.setViewType(2);
                }
            } else if (b2 == 1) {
                jl4Var.setViewType(3);
            } else if (b2 != 3 && b2 != 5) {
                if (b2 == 2) {
                    jl4Var.setViewType(5);
                }
            } else {
                jl4Var.setViewType(4);
            }
        }
    }

    public final void i(ml4 ml4Var, boolean z) {
        this.l0 = ml4Var;
        if (z && ml4Var != null) {
            ArrayList arrayList = this.g0;
            if (!arrayList.isEmpty()) {
                ((ik3) ml4Var).h(false, arrayList, this.h0, this.i0);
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
        int i = t9f.w0;
        this.u0 = i;
        ex7.f(i).b(this, ex7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.u0).n(this, ex7.r4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        bh9 bh9Var;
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
        if (b != b2 && (bh9Var = this.d) == this.b0) {
            this.v0 = true;
            bh9Var.f();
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
        nl4 nl4Var = this.q0;
        in0 c = kn0Var.c(nl4Var, nn0Var, false);
        nl4Var.b = c;
        c.s(nm.M(11.5f));
        nl4Var.b.r(nm.M(5.0f));
    }

    public void setChatPreviewDelegate(h7a h7aVar) {
        this.m0 = h7aVar;
    }

    public void setUiCallback(ul4 ul4Var) {
        this.s0 = ul4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.t0 = z;
    }

    @Override
    public final void updateColors() {
        try {
            nl4 nl4Var = this.q0;
            if (nl4Var != null) {
                nl4Var.updateColors();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void V(float f, int i) {
    }
}
