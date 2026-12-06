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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class gk4 extends FrameLayout implements kvb, ut7, wa4 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public xk4 E;
    public long F;
    public long G;
    public long H;
    public long I;
    public String J;
    public boolean K;
    public final Activity L;
    public final e M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public int S;
    public final yj4 T;
    public final zj4 U;
    public final ek4 V;
    public final bk4 W;
    public final in0 a;
    public final dk4 a0;
    public final xu b;
    public final bk4 b0;
    public final pab c;
    public final bk4 c0;
    public be9 d;
    public final ArrayList d0;
    public pj4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final lw3 g0;
    public final SparseArray h;
    public final sj4 h0;
    public wj4 i0;
    public m4a j0;
    public final l96 k0;
    public final tj4 l0;
    public final io m0;
    public final ArrayList n;
    public final xj4 n0;
    public final dy3 o0;
    public fk4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public gk4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new in0(0, this, n63.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new yj4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new lw3(this, (byte) 5);
        this.h0 = new sj4(this);
        this.m0 = new io((int[]) null);
        this.o0 = new dy3(this, (byte) 26);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        qwb.h(svb.d6, null, this);
        xu xuVar = new xu((byte) 19, parentActivity, this);
        this.b = xuVar;
        xuVar.setOnItemClickListener(new n4d(this, (byte) 1));
        xuVar.setOnItemLongClickListener(new v35(this, (byte) 27));
        l96 l96Var = new l96();
        this.k0 = l96Var;
        xuVar.setLayoutManager(l96Var);
        tj4 tj4Var = new tj4((byte) 0, parentActivity, this);
        this.l0 = tj4Var;
        addView(tj4Var);
        addView(xuVar);
        xuVar.setSectionsType(2);
        xuVar.setSkipDrawSection(true);
        xuVar.setOnScrollListener(new uj4(this));
        xj4 xj4Var = new xj4(parentActivity);
        this.n0 = xj4Var;
        String u = fg6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(xj4Var.c, u)) {
            xj4Var.c = u;
            xj4Var.a.t(u, true, true);
        }
        addView(xj4Var, n0f.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new zj4(this);
        this.V = new ek4(this, getContext());
        this.W = new bk4(this, getContext(), 1);
        this.a0 = new dk4(this, getContext());
        this.b0 = new bk4(this, getContext(), 4);
        this.c0 = new bk4(this, getContext(), 2);
        pab pabVar = new pab(parentActivity, tj4Var, 1, null);
        this.c = pabVar;
        addView(pabVar);
        xuVar.setEmptyView(pabVar);
        pabVar.setVisibility(8);
        a();
    }

    public static CharSequence b(k97 k97Var, boolean z) {
        return c(k97Var, z, 0, null);
    }

    public static CharSequence c(k97 k97Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.User user;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        TLRPC.User user2;
        Paint.FontMetricsInt fontMetricsInt;
        TLRPC.TL_forumTopic f;
        Paint.FontMetricsInt fontMetricsInt2;
        Paint.FontMetricsInt fontMetricsInt3;
        Paint.FontMetricsInt fontMetricsInt4;
        TLRPC.TL_forumTopic f2;
        int i2;
        int i3;
        if (k97Var != null && (message = k97Var.k) != null) {
            if (k97.b4(message)) {
                c89 c = d89.f(k97Var.K1).c(k97.J1(k97Var.k));
                if (c != null) {
                    return c.b;
                }
                return "";
            }
            CharSequence charSequence = null;
            if (k97Var.r4()) {
                if (k97Var.b1) {
                    return fg6.M0(2131744857, null);
                }
                if (k97Var.U0) {
                    return fg6.M0(2131744858, null);
                }
                return fg6.M0(2131744859, null);
            }
            SpannableStringBuilder[] spannableStringBuilderArr = t0;
            if (spannableStringBuilderArr[i] == null) {
                spannableStringBuilderArr[i] = new SpannableStringBuilder(">");
                if (i == 0) {
                    i2 = 2131230878;
                } else if (i == 1) {
                    i2 = 2131232237;
                } else if (i == 2) {
                    i2 = 2131232236;
                } else {
                    return "";
                }
                Drawable mutate = a.b.getDrawable(i2).mutate();
                if (i == 0) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                ro2 ro2Var = new ro2(i3, mutate);
                if (i == 1 || i == 2) {
                    ro2Var.I = 0.85f;
                }
                SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
                spannableStringBuilder.setSpan(ro2Var, 0, spannableStringBuilder.length(), 0);
            }
            TLRPC.Message message2 = k97Var.k;
            if (message2.saved_peer_id != null) {
                if (k97Var.Q1() >= 0) {
                    user2 = qh7.s1(uic.t0).X1(Long.valueOf(k97Var.Q1()));
                    chat = null;
                } else if (k97Var.Q1() < 0) {
                    chat = qh7.s1(uic.t0).M0(Long.valueOf(-k97Var.Q1()));
                    user2 = null;
                    chat2 = null;
                } else {
                    user2 = null;
                    chat = null;
                }
                chat2 = chat;
            } else {
                if (message2.from_id.user_id != 0) {
                    user = qh7.s1(uic.t0).X1(Long.valueOf(k97Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if (k97Var.k.from_id.chat_id != 0) {
                    chat = qh7.s1(uic.t0).M0(Long.valueOf(k97Var.k.peer_id.chat_id));
                } else {
                    chat = null;
                }
                if (chat == null) {
                    if (k97Var.k.from_id.channel_id != 0) {
                        chat = qh7.s1(uic.t0).M0(Long.valueOf(k97Var.k.peer_id.channel_id));
                    } else {
                        chat = null;
                    }
                }
                if (k97Var.k.peer_id.channel_id != 0) {
                    chat2 = qh7.s1(uic.t0).M0(Long.valueOf(k97Var.k.peer_id.channel_id));
                } else {
                    chat2 = null;
                }
                if (chat2 == null) {
                    if (k97Var.k.peer_id.chat_id != 0) {
                        chat2 = qh7.s1(uic.t0).M0(Long.valueOf(k97Var.k.peer_id.chat_id));
                    } else {
                        chat2 = null;
                    }
                }
                if (!se2.V(chat2) && !z) {
                    chat2 = null;
                }
                user2 = user;
            }
            if (user2 != null) {
                if (chat2 != null) {
                    CharSequence charSequence2 = chat2.title;
                    if (se2.c0(chat2) && (f2 = qh7.s1(uic.t0).j4.f(chat2.id, k97.c2(k97Var.K1, k97Var.k, true, false))) != null) {
                        charSequence2 = vr4.k(f2, null, null);
                    }
                    if (textPaint == null) {
                        fontMetricsInt3 = null;
                    } else {
                        fontMetricsInt3 = textPaint.getFontMetricsInt();
                    }
                    CharSequence m = yx3.m(charSequence2, fontMetricsInt3, false, null, 0);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String k = ijc.k(user2, true);
                    if (textPaint == null) {
                        fontMetricsInt4 = null;
                    } else {
                        fontMetricsInt4 = textPaint.getFontMetricsInt();
                    }
                    spannableStringBuilder2.append(yx3.m(k, fontMetricsInt4, false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                    charSequence = spannableStringBuilder2;
                } else {
                    String r = ijc.r(user2);
                    if (textPaint == null) {
                        fontMetricsInt2 = null;
                    } else {
                        fontMetricsInt2 = textPaint.getFontMetricsInt();
                    }
                    charSequence = yx3.m(r, fontMetricsInt2, false, null, 0);
                }
            } else if (chat != null) {
                CharSequence charSequence3 = chat.title;
                if (se2.c0(chat) && (f = qh7.s1(uic.t0).j4.f(chat.id, k97.c2(k97Var.K1, k97Var.k, true, false))) != null) {
                    charSequence3 = vr4.k(f, null, null);
                }
                if (textPaint == null) {
                    fontMetricsInt = null;
                } else {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                charSequence = yx3.m(charSequence3, fontMetricsInt, false, null, 0);
            }
            if (charSequence != null) {
                return charSequence;
            }
            return "";
        }
        return "";
    }

    public final void a() {
        int i;
        float f = this.a.e;
        xj4 xj4Var = this.n0;
        xj4Var.setTranslationY((1.0f - f) * (-ul.M(24.0f)));
        xj4Var.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        xj4Var.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.e7));
        hashSet.add(Integer.valueOf(svb.f7));
        hashSet.add(Integer.valueOf(svb.k7));
        hashSet.add(Integer.valueOf(svb.T8));
        hashSet.add(Integer.valueOf(svb.c9));
        hashSet.add(Integer.valueOf(svb.d9));
        hashSet.add(Integer.valueOf(svb.C9));
        hashSet.add(Integer.valueOf(svb.B9));
        hashSet.add(Integer.valueOf(svb.z9));
        hashSet.add(Integer.valueOf(svb.A9));
        hashSet.add(Integer.valueOf(svb.y9));
        hashSet.add(Integer.valueOf(svb.x9));
        hashSet.add(Integer.valueOf(svb.w9));
        hashSet.add(Integer.valueOf(svb.v9));
        hashSet.add(Integer.valueOf(svb.u9));
        hashSet.add(Integer.valueOf(svb.t9));
        hashSet.add(Integer.valueOf(svb.s9));
        hashSet.add(Integer.valueOf(svb.q9));
        hashSet.add(Integer.valueOf(svb.p9));
        hashSet.add(Integer.valueOf(svb.j9));
        hashSet.add(Integer.valueOf(svb.m9));
        hashSet.add(Integer.valueOf(svb.g9));
        hashSet.add(Integer.valueOf(svb.i9));
        hashSet.add(Integer.valueOf(svb.Z8));
        hashSet.add(Integer.valueOf(svb.X8));
        hashSet.add(Integer.valueOf(svb.b9));
        hashSet.add(Integer.valueOf(svb.a9));
        hashSet.add(Integer.valueOf(svb.W8));
        hashSet.add(Integer.valueOf(svb.V8));
        hashSet.add(Integer.valueOf(svb.U8));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.yi));
        hashSet.add(Integer.valueOf(svb.zi));
        hashSet.add(Integer.valueOf(svb.K6));
        hashSet.add(Integer.valueOf(svb.J6));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.qj));
        hashSet.add(Integer.valueOf(svb.xi));
        hashSet.add(Integer.valueOf(svb.A6));
    }

    public final void d(java.util.ArrayList r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk4.d(java.util.ArrayList, long):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.n4) {
            xu xuVar = this.b;
            int childCount = xuVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (xuVar.getChildAt(i3) instanceof sh3) {
                    ((sh3) xuVar.getChildAt(i3)).j0(0, true);
                }
                xuVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, k97 k97Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        if (k97Var != null) {
            if (this.p0.v()) {
                this.p0.o(k97Var, view, i2);
            } else if (view instanceof sh3) {
                this.p0.p(k97Var);
            } else {
                byte b = this.E.d;
                sj4 sj4Var = this.h0;
                ArrayList arrayList = this.f;
                String str2 = null;
                e eVar = this.M;
                if (b == 0) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, sj4Var);
                    this.S = PhotoViewer.r0().c;
                } else if (b != 3 && b != 5) {
                    if (b == 1) {
                        if (view instanceof hma) {
                            hma hmaVar = (hma) view;
                            TLRPC.Document F0 = k97Var.F0();
                            if (hmaVar.H) {
                                if (k97Var.x()) {
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    int indexOf = arrayList.indexOf(k97Var);
                                    if (indexOf < 0) {
                                        ArrayList t = xg4.t(k97Var);
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        PhotoViewer.r0().n1(t, 0, 0L, 0L, 0L, sj4Var);
                                        this.S = PhotoViewer.r0().c;
                                        return;
                                    }
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, sj4Var);
                                    this.S = PhotoViewer.r0().c;
                                    return;
                                }
                                ul.s2(k97Var, this.L, eVar);
                            } else if (!hmaVar.G) {
                                k97 message = hmaVar.getMessage();
                                message.P = true;
                                df4.H(k5.a(uic.t0).a).Z(F0, message, 0, 0);
                                hmaVar.f(true);
                            } else {
                                df4.H(k5.a(uic.t0).a).g(F0);
                                hmaVar.f(true);
                            }
                        }
                    } else if (b == 2) {
                        try {
                            TLRPC.MessageMedia messageMedia = k97Var.k.media;
                            if (messageMedia != null) {
                                webPage = messageMedia.webpage;
                            } else {
                                webPage = null;
                            }
                            if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(k97Var) == null) {
                                        eVar.createArticleViewer(false).L(k97Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str3 = webPage.embed_url;
                                if (str3 != null && str3.length() != 0) {
                                    rx3.D0(this.M, k97Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                ArrayList arrayList2 = ((kma) view).F;
                                if (arrayList2.size() > 0) {
                                    str2 = ((CharSequence) arrayList2.get(0)).toString();
                                }
                                str = str2;
                            }
                            if (str != null) {
                                g(str);
                            }
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                    }
                } else if (view instanceof cma) {
                    ((cma) view).a();
                }
            }
        }
    }

    public final void f(k97 k97Var, View view, int i) {
        if (!this.p0.v()) {
            this.p0.i();
        }
        if (this.p0.v()) {
            this.p0.o(k97Var, view, i);
        }
    }

    public final void g(String str) {
        if (ul.F3(str)) {
            xj.n0(this.M, str, true, true);
        } else {
            q11.u(this.L, str);
        }
    }

    public ArrayList<swb> getThemeDescriptions() {
        ArrayList<swb> arrayList = new ArrayList<>();
        arrayList.add(new swb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h5));
        arrayList.add(new swb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.a7));
        int i = svb.i7;
        xu xuVar = this.b;
        arrayList.add(new swb(xuVar, 8192, new Class[]{hma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i));
        int i2 = svb.k7;
        arrayList.add(new swb(xuVar, 16384, new Class[]{hma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(xuVar, 8, new Class[]{hma.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (rwb) null, svb.oj));
        arrayList.add(new swb(xuVar, 0, new Class[]{kf6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rwb) null, svb.h6));
        arrayList.add(new swb(xuVar, 8192, new Class[]{cma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(xuVar, 16384, new Class[]{cma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(xuVar, 8192, new Class[]{kma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(xuVar, 16384, new Class[]{kma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i2));
        pab pabVar = this.c;
        arrayList.add(new swb(pabVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.G6));
        arrayList.add(new swb(pabVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.y6));
        return arrayList;
    }

    public final void h(final long j, final long j2, final long j3, final long j4, final xk4 xk4Var, final boolean z, String str, boolean z2) {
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
        if (xk4Var == null) {
            b = -1;
        } else {
            b = xk4Var.d;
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
        this.E = xk4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        pj4 pj4Var = this.e;
        if (pj4Var != null) {
            ul.r(pj4Var);
        }
        lw3 lw3Var = this.g0;
        ul.r(lw3Var);
        if (!z3 || !z2) {
            ArrayList arrayList2 = this.e0;
            final boolean z5 = z3;
            ArrayList arrayList3 = this.d0;
            pab pabVar = this.c;
            ArrayList arrayList4 = this.f;
            long j5 = 0;
            if (!z4 && (xk4Var != null || j2 != 0 || j != 0 || j3 != 0 || j4 != 0)) {
                if (!z2 || arrayList4.isEmpty()) {
                    arrayList = arrayList4;
                } else {
                    return;
                }
            } else {
                arrayList4.clear();
                this.n.clear();
                this.r.clear();
                this.N = true;
                pabVar.setVisibility(0);
                be9 be9Var = this.d;
                if (be9Var != null) {
                    be9Var.f();
                }
                this.Q++;
                xu xuVar = this.b;
                if (xuVar.getPinnedHeader() != null) {
                    arrayList = arrayList4;
                    xuVar.getPinnedHeader().setAlpha(0.0f);
                } else {
                    arrayList = arrayList4;
                }
                arrayList3.clear();
                arrayList2.clear();
                if (!z4) {
                    return;
                }
            }
            this.N = true;
            be9 be9Var2 = this.d;
            if (be9Var2 != null) {
                be9Var2.f();
            }
            if (!z5) {
                lw3Var.run();
                pabVar.e(true, !z2);
            }
            if (TextUtils.isEmpty(str2)) {
                arrayList2.clear();
                arrayList3.clear();
                wj4 wj4Var = this.i0;
                if (wj4Var != null) {
                    ((cj3) wj4Var).h(false, null, null, false);
                }
            }
            final int i = this.Q + 1;
            this.Q = i;
            final int i2 = uic.t0;
            ?? r0 = new Runnable() {
                @Override
                public final void run() {
                    long j6;
                    int i3;
                    int i4;
                    long j7;
                    int i5;
                    int i6;
                    TLRPC.MessagesFilter messagesFilter;
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal;
                    TLRPC.MessagesFilter messagesFilter2;
                    final gk4 gk4Var = gk4.this;
                    ArrayList arrayList5 = gk4Var.f;
                    final long j8 = j;
                    int i7 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                    long j9 = j2;
                    String str5 = str2;
                    final xk4 xk4Var2 = xk4Var;
                    int i8 = i2;
                    long j10 = j3;
                    long j11 = j4;
                    final boolean z6 = z5;
                    ArrayList arrayList6 = null;
                    if (i7 != 0 && j9 == 0) {
                        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                        tL_messages_search.q = str5;
                        tL_messages_search.limit = 20;
                        if (xk4Var2 == null) {
                            messagesFilter2 = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter2 = xk4Var2.e;
                        }
                        tL_messages_search.filter = messagesFilter2;
                        tL_messages_search.peer = qh7.s1(k5.a(i8).a).j1(j8);
                        if (j10 > 0) {
                            tL_messages_search.min_date = (int) (j10 / 1000);
                        }
                        if (j11 > 0) {
                            tL_messages_search.max_date = (int) (j11 / 1000);
                        }
                        if (z6) {
                            str5 = str5;
                            if (str5.equals(gk4Var.x) && !arrayList5.isEmpty()) {
                                tL_messages_search.offset_id = ((k97) f10.g(1, arrayList5)).f1();
                                i3 = i8;
                                j7 = j10;
                                tL_messages_searchGlobal = tL_messages_search;
                            }
                        } else {
                            str5 = str5;
                        }
                        tL_messages_search.offset_id = 0;
                        i3 = i8;
                        j7 = j10;
                        tL_messages_searchGlobal = tL_messages_search;
                    } else {
                        boolean isEmpty = TextUtils.isEmpty(str5);
                        boolean z7 = z;
                        if (!isEmpty) {
                            ArrayList arrayList7 = new ArrayList();
                            j7 = j10;
                            i5 = 20;
                            j6 = j11;
                            i3 = i8;
                            i6 = 1;
                            gk7.a0(i8).N0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                            i4 = z7 ? 1 : 0;
                            arrayList6 = arrayList7;
                        } else {
                            j6 = j11;
                            i3 = i8;
                            i4 = z7 ? 1 : 0;
                            j7 = j10;
                            i5 = 20;
                            i6 = 1;
                        }
                        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                        tL_messages_searchGlobal2.limit = i5;
                        tL_messages_searchGlobal2.q = str5;
                        if (xk4Var2 == null) {
                            messagesFilter = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter = xk4Var2.e;
                        }
                        tL_messages_searchGlobal2.filter = messagesFilter;
                        tL_messages_searchGlobal2.community = qh7.s1(i3).h1(j9);
                        if (j7 > 0) {
                            tL_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                        }
                        if (j6 > 0) {
                            tL_messages_searchGlobal2.max_date = (int) (j6 / 1000);
                        }
                        if (z6 && str5.equals(gk4Var.x) && !arrayList5.isEmpty()) {
                            k97 k97Var = (k97) f10.g(i6, arrayList5);
                            tL_messages_searchGlobal2.offset_id = k97Var.f1();
                            tL_messages_searchGlobal2.offset_rate = gk4Var.w;
                            tL_messages_searchGlobal2.offset_peer = qh7.s1(i3).j1(k97.C1(k97Var.k.peer_id));
                        } else {
                            tL_messages_searchGlobal2.offset_rate = 0;
                            tL_messages_searchGlobal2.offset_id = 0;
                            tL_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        }
                        tL_messages_searchGlobal2.flags |= i6;
                        tL_messages_searchGlobal2.folder_id = i4;
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                    final ArrayList arrayList8 = arrayList6;
                    gk4Var.x = str5;
                    gk4Var.y = str3;
                    final ArrayList arrayList9 = new ArrayList();
                    zk4.I1(gk4Var.x, arrayList9);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final int i9 = i;
                    final String str6 = str5;
                    final int i10 = i3;
                    final long j12 = j7;
                    connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new fkc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                            final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            final ArrayList arrayList10 = new ArrayList();
                            final int i11 = i10;
                            final String str7 = str6;
                            if (tL_error == null) {
                                int size = messages_messages.messages.size();
                                for (int i12 = 0; i12 < size; i12++) {
                                    k97 k97Var2 = new k97(i11, messages_messages.messages.get(i12), false, true);
                                    k97Var2.L5(str7, true);
                                    arrayList10.add(k97Var2);
                                }
                            }
                            final gk4 gk4Var2 = gk4.this;
                            final int i13 = i9;
                            final boolean z8 = z6;
                            final xk4 xk4Var3 = xk4Var2;
                            final long j13 = j8;
                            final long j14 = j12;
                            final ArrayList arrayList11 = arrayList8;
                            final ArrayList arrayList12 = arrayList9;
                            ul.e3(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.rj4.run():void");
                                }
                            });
                        }
                    });
                }
            };
            this.e = r0;
            ul.f3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 350L);
            tj4 tj4Var = this.l0;
            if (xk4Var == null) {
                tj4Var.setViewType(1);
                return;
            }
            byte b2 = xk4Var.d;
            if (b2 == 0) {
                if (!TextUtils.isEmpty(this.J)) {
                    tj4Var.setViewType(1);
                } else {
                    tj4Var.setViewType(2);
                }
            } else if (b2 == 1) {
                tj4Var.setViewType(3);
            } else if (b2 != 3 && b2 != 5) {
                if (b2 == 2) {
                    tj4Var.setViewType(5);
                }
            } else {
                tj4Var.setViewType(4);
            }
        }
    }

    public final void i(wj4 wj4Var, boolean z) {
        this.i0 = wj4Var;
        if (z && wj4Var != null) {
            ArrayList arrayList = this.d0;
            if (!arrayList.isEmpty()) {
                ((cj3) wj4Var).h(false, arrayList, this.e0, this.f0);
            }
        }
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        xu xuVar = this.b;
        if (z) {
            xuVar.x1(0, i, 0, i2);
        } else {
            xuVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xuVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.s0 = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = uic.t0;
        this.r0 = i;
        yt7.f(i).b(this, yt7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.r0).n(this, yt7.n4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        be9 be9Var;
        byte b = this.s;
        byte b2 = 3;
        if (ul.Q1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (be9Var = this.d) == this.V) {
            this.s0 = true;
            be9Var.f();
            this.s0 = false;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0) {
            a();
        }
    }

    @Override
    public final void requestLayout() {
        if (this.s0) {
            return;
        }
        super.requestLayout();
    }

    public void setBlurredBackgroundDrawableFactory(nm0 nm0Var) {
        rm0 rm0Var = new rm0(null);
        rm0Var.e = new b10((byte) 17);
        rm0Var.d(385875968, 402653183);
        rm0Var.c(385875968, 402653183);
        rm0Var.b(0, 0);
        rm0Var.f = 1.0f;
        rm0Var.h = 1.0f;
        xj4 xj4Var = this.n0;
        lm0 c = nm0Var.c(xj4Var, rm0Var, false);
        xj4Var.b = c;
        c.s(ul.M(11.5f));
        xj4Var.b.r(ul.M(5.0f));
    }

    public void setChatPreviewDelegate(m4a m4aVar) {
        this.j0 = m4aVar;
    }

    public void setUiCallback(fk4 fk4Var) {
        this.p0 = fk4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override
    public final void updateColors() {
        try {
            xj4 xj4Var = this.n0;
            if (xj4Var != null) {
                xj4Var.updateColors();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void J(float f, int i) {
    }
}
