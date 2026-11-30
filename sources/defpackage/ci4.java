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
public final class ci4 extends FrameLayout implements qrb, hq7, d94 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public ti4 E;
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
    public final th4 T;
    public final uh4 U;
    public final ai4 V;
    public final wh4 W;
    public final fm0 a;
    public final yh4 a0;
    public final fu b;
    public final wh4 b0;
    public final u6b c;
    public final wh4 c0;
    public qa9 d;
    public final ArrayList d0;
    public kh4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final l04 g0;
    public final SparseArray h;
    public final nh4 h0;
    public rh4 i0;
    public c1a j0;
    public final e76 k0;
    public final oh4 l0;
    public final pn m0;
    public final ArrayList n;
    public final sh4 n0;
    public final xw3 o0;
    public bi4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public ci4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new fm0(0, this, v43.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new th4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new l04(this, (byte) 3);
        this.h0 = new nh4(this);
        this.m0 = new pn((int[]) null);
        this.o0 = new xw3(this, (byte) 23);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        vsb.h(xrb.d6, null, this);
        fu fuVar = new fu((byte) 19, parentActivity, this);
        this.b = fuVar;
        fuVar.setOnItemClickListener(new o0d(this, (byte) 1));
        fuVar.setOnItemLongClickListener(new h44(this, (byte) 1));
        e76 e76Var = new e76();
        this.k0 = e76Var;
        fuVar.setLayoutManager(e76Var);
        oh4 oh4Var = new oh4((byte) 0, parentActivity, this);
        this.l0 = oh4Var;
        addView(oh4Var);
        addView(fuVar);
        fuVar.setSectionsType(2);
        fuVar.setSkipDrawSection(true);
        fuVar.setOnScrollListener(new ph4(this));
        sh4 sh4Var = new sh4(parentActivity);
        this.n0 = sh4Var;
        String u = xd6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(sh4Var.c, u)) {
            sh4Var.c = u;
            sh4Var.a.t(u, true, true);
        }
        addView(sh4Var, rwe.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new uh4(this);
        this.V = new ai4(this, getContext());
        this.W = new wh4(this, getContext(), 1);
        this.a0 = new yh4(this, getContext());
        this.b0 = new wh4(this, getContext(), 4);
        this.c0 = new wh4(this, getContext(), 2);
        u6b u6bVar = new u6b(parentActivity, oh4Var, 1, null);
        this.c = u6bVar;
        addView(u6bVar);
        fuVar.setEmptyView(u6bVar);
        u6bVar.setVisibility(8);
        a();
    }

    public static CharSequence b(a77 a77Var, boolean z) {
        return c(a77Var, z, 0, null);
    }

    public static CharSequence c(a77 a77Var, boolean z, int i, TextPaint textPaint) {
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
        if (a77Var != null && (message = a77Var.k) != null) {
            if (a77.a4(message)) {
                o49 c = p49.f(a77Var.K1).c(a77.I1(a77Var.k));
                if (c != null) {
                    return c.b;
                }
                return "";
            }
            CharSequence charSequence = null;
            if (a77Var.q4()) {
                if (a77Var.b1) {
                    return xd6.M0(2131744907, null);
                }
                if (a77Var.U0) {
                    return xd6.M0(2131744908, null);
                }
                return xd6.M0(2131744909, null);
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
                gn2 gn2Var = new gn2(i3, mutate);
                if (i == 1 || i == 2) {
                    gn2Var.I = 0.85f;
                }
                SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
                spannableStringBuilder.setSpan(gn2Var, 0, spannableStringBuilder.length(), 0);
            }
            TLRPC.Message message2 = a77Var.k;
            if (message2.saved_peer_id != null) {
                if (a77Var.P1() >= 0) {
                    user2 = ef7.s1(wec.t0).X1(Long.valueOf(a77Var.P1()));
                    chat = null;
                } else if (a77Var.P1() < 0) {
                    chat = ef7.s1(wec.t0).M0(Long.valueOf(-a77Var.P1()));
                    user2 = null;
                    chat2 = null;
                } else {
                    user2 = null;
                    chat = null;
                }
                chat2 = chat;
            } else {
                if (message2.from_id.user_id != 0) {
                    user = ef7.s1(wec.t0).X1(Long.valueOf(a77Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if (a77Var.k.from_id.chat_id != 0) {
                    chat = ef7.s1(wec.t0).M0(Long.valueOf(a77Var.k.peer_id.chat_id));
                } else {
                    chat = null;
                }
                if (chat == null) {
                    if (a77Var.k.from_id.channel_id != 0) {
                        chat = ef7.s1(wec.t0).M0(Long.valueOf(a77Var.k.peer_id.channel_id));
                    } else {
                        chat = null;
                    }
                }
                if (a77Var.k.peer_id.channel_id != 0) {
                    chat2 = ef7.s1(wec.t0).M0(Long.valueOf(a77Var.k.peer_id.channel_id));
                } else {
                    chat2 = null;
                }
                if (chat2 == null) {
                    if (a77Var.k.peer_id.chat_id != 0) {
                        chat2 = ef7.s1(wec.t0).M0(Long.valueOf(a77Var.k.peer_id.chat_id));
                    } else {
                        chat2 = null;
                    }
                }
                if (!gd2.V(chat2) && !z) {
                    chat2 = null;
                }
                user2 = user;
            }
            if (user2 != null) {
                if (chat2 != null) {
                    CharSequence charSequence2 = chat2.title;
                    if (gd2.c0(chat2) && (f2 = ef7.s1(wec.t0).h4.f(chat2.id, a77.b2(a77Var.K1, a77Var.k, true, false))) != null) {
                        charSequence2 = up4.k(f2, null, null);
                    }
                    if (textPaint == null) {
                        fontMetricsInt3 = null;
                    } else {
                        fontMetricsInt3 = textPaint.getFontMetricsInt();
                    }
                    CharSequence m = bw3.m(charSequence2, fontMetricsInt3, false, null, 0);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String k = jfc.k(user2, true);
                    if (textPaint == null) {
                        fontMetricsInt4 = null;
                    } else {
                        fontMetricsInt4 = textPaint.getFontMetricsInt();
                    }
                    spannableStringBuilder2.append(bw3.m(k, fontMetricsInt4, false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                    charSequence = spannableStringBuilder2;
                } else {
                    String r = jfc.r(user2);
                    if (textPaint == null) {
                        fontMetricsInt2 = null;
                    } else {
                        fontMetricsInt2 = textPaint.getFontMetricsInt();
                    }
                    charSequence = bw3.m(r, fontMetricsInt2, false, null, 0);
                }
            } else if (chat != null) {
                CharSequence charSequence3 = chat.title;
                if (gd2.c0(chat) && (f = ef7.s1(wec.t0).h4.f(chat.id, a77.b2(a77Var.K1, a77Var.k, true, false))) != null) {
                    charSequence3 = up4.k(f, null, null);
                }
                if (textPaint == null) {
                    fontMetricsInt = null;
                } else {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                charSequence = bw3.m(charSequence3, fontMetricsInt, false, null, 0);
            }
            if (charSequence != null) {
                return charSequence;
            }
            return "";
        }
        return "";
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        int i;
        float f = this.a.e;
        sh4 sh4Var = this.n0;
        sh4Var.setTranslationY((1.0f - f) * (-hl.M(24.0f)));
        sh4Var.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        sh4Var.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.e7));
        hashSet.add(Integer.valueOf(xrb.f7));
        hashSet.add(Integer.valueOf(xrb.k7));
        hashSet.add(Integer.valueOf(xrb.T8));
        hashSet.add(Integer.valueOf(xrb.c9));
        hashSet.add(Integer.valueOf(xrb.d9));
        hashSet.add(Integer.valueOf(xrb.C9));
        hashSet.add(Integer.valueOf(xrb.B9));
        hashSet.add(Integer.valueOf(xrb.z9));
        hashSet.add(Integer.valueOf(xrb.A9));
        hashSet.add(Integer.valueOf(xrb.y9));
        hashSet.add(Integer.valueOf(xrb.x9));
        hashSet.add(Integer.valueOf(xrb.w9));
        hashSet.add(Integer.valueOf(xrb.v9));
        hashSet.add(Integer.valueOf(xrb.u9));
        hashSet.add(Integer.valueOf(xrb.t9));
        hashSet.add(Integer.valueOf(xrb.s9));
        hashSet.add(Integer.valueOf(xrb.q9));
        hashSet.add(Integer.valueOf(xrb.p9));
        hashSet.add(Integer.valueOf(xrb.j9));
        hashSet.add(Integer.valueOf(xrb.m9));
        hashSet.add(Integer.valueOf(xrb.g9));
        hashSet.add(Integer.valueOf(xrb.i9));
        hashSet.add(Integer.valueOf(xrb.Z8));
        hashSet.add(Integer.valueOf(xrb.X8));
        hashSet.add(Integer.valueOf(xrb.b9));
        hashSet.add(Integer.valueOf(xrb.a9));
        hashSet.add(Integer.valueOf(xrb.W8));
        hashSet.add(Integer.valueOf(xrb.V8));
        hashSet.add(Integer.valueOf(xrb.U8));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.Ai));
        hashSet.add(Integer.valueOf(xrb.Bi));
        hashSet.add(Integer.valueOf(xrb.K6));
        hashSet.add(Integer.valueOf(xrb.J6));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.sj));
        hashSet.add(Integer.valueOf(xrb.zi));
        hashSet.add(Integer.valueOf(xrb.A6));
    }

    public final void d(java.util.ArrayList r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci4.d(java.util.ArrayList, long):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.l4) {
            fu fuVar = this.b;
            int childCount = fuVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (fuVar.getChildAt(i3) instanceof ag3) {
                    ((ag3) fuVar.getChildAt(i3)).k0(0, true);
                }
                fuVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, a77 a77Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        if (a77Var != null) {
            if (this.p0.u()) {
                this.p0.h(a77Var, view, i2);
            } else if (view instanceof ag3) {
                this.p0.r(a77Var);
            } else {
                byte b = this.E.d;
                nh4 nh4Var = this.h0;
                ArrayList arrayList = this.f;
                String str2 = null;
                e eVar = this.M;
                if (b == 0) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, nh4Var);
                    this.S = PhotoViewer.r0().c;
                } else if (b != 3 && b != 5) {
                    if (b == 1) {
                        if (view instanceof sia) {
                            sia siaVar = (sia) view;
                            TLRPC.Document F0 = a77Var.F0();
                            if (siaVar.H) {
                                if (a77Var.x()) {
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    int indexOf = arrayList.indexOf(a77Var);
                                    if (indexOf < 0) {
                                        ArrayList u = se4.u(a77Var);
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        PhotoViewer.r0().n1(u, 0, 0L, 0L, 0L, nh4Var);
                                        this.S = PhotoViewer.r0().c;
                                        return;
                                    }
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, nh4Var);
                                    this.S = PhotoViewer.r0().c;
                                    return;
                                }
                                hl.r2(a77Var, this.L, eVar);
                            } else if (!siaVar.G) {
                                a77 message = siaVar.getMessage();
                                message.P = true;
                                zc4.H(k5.a(wec.t0).a).Y(F0, message, 0, 0);
                                siaVar.f(true);
                            } else {
                                zc4.H(k5.a(wec.t0).a).g(F0);
                                siaVar.f(true);
                            }
                        }
                    } else if (b == 2) {
                        try {
                            TLRPC.MessageMedia messageMedia = a77Var.k.media;
                            if (messageMedia != null) {
                                webPage = messageMedia.webpage;
                            } else {
                                webPage = null;
                            }
                            if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(a77Var) == null) {
                                        eVar.createArticleViewer(false).L(a77Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str3 = webPage.embed_url;
                                if (str3 != null && str3.length() != 0) {
                                    uv3.J0(this.M, a77Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                ArrayList arrayList2 = ((via) view).F;
                                if (arrayList2.size() > 0) {
                                    str2 = ((CharSequence) arrayList2.get(0)).toString();
                                }
                                str = str2;
                            }
                            if (str != null) {
                                g(str);
                            }
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                    }
                } else if (view instanceof oia) {
                    ((oia) view).a();
                }
            }
        }
    }

    public final void f(a77 a77Var, View view, int i) {
        if (!this.p0.u()) {
            this.p0.e();
        }
        if (this.p0.u()) {
            this.p0.h(a77Var, view, i);
        }
    }

    public final void g(String str) {
        if (hl.E3(str)) {
            jj.n0(this.M, str, true, true);
        } else {
            n01.u(this.L, str);
        }
    }

    public ArrayList<xsb> getThemeDescriptions() {
        ArrayList<xsb> arrayList = new ArrayList<>();
        arrayList.add(new xsb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h5));
        arrayList.add(new xsb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.a7));
        int i = xrb.i7;
        fu fuVar = this.b;
        arrayList.add(new xsb(fuVar, 8192, new Class[]{sia.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i));
        int i2 = xrb.k7;
        arrayList.add(new xsb(fuVar, 16384, new Class[]{sia.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(fuVar, 8, new Class[]{sia.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (wsb) null, xrb.qj));
        arrayList.add(new xsb(fuVar, 0, new Class[]{cd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (wsb) null, xrb.h6));
        arrayList.add(new xsb(fuVar, 8192, new Class[]{oia.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(fuVar, 16384, new Class[]{oia.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(fuVar, 8192, new Class[]{via.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(fuVar, 16384, new Class[]{via.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i2));
        u6b u6bVar = this.c;
        arrayList.add(new xsb(u6bVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.G6));
        arrayList.add(new xsb(u6bVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.y6));
        return arrayList;
    }

    public final void h(final long j, final long j2, final long j3, final long j4, final ti4 ti4Var, final boolean z, String str, boolean z2) {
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
        if (ti4Var == null) {
            b = -1;
        } else {
            b = ti4Var.d;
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
        this.E = ti4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        kh4 kh4Var = this.e;
        if (kh4Var != null) {
            hl.r(kh4Var);
        }
        l04 l04Var = this.g0;
        hl.r(l04Var);
        if (!z3 || !z2) {
            ArrayList arrayList2 = this.e0;
            final boolean z5 = z3;
            ArrayList arrayList3 = this.d0;
            u6b u6bVar = this.c;
            ArrayList arrayList4 = this.f;
            long j5 = 0;
            if (!z4 && (ti4Var != null || j2 != 0 || j != 0 || j3 != 0 || j4 != 0)) {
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
                u6bVar.setVisibility(0);
                qa9 qa9Var = this.d;
                if (qa9Var != null) {
                    qa9Var.f();
                }
                this.Q++;
                fu fuVar = this.b;
                if (fuVar.getPinnedHeader() != null) {
                    arrayList = arrayList4;
                    fuVar.getPinnedHeader().setAlpha(0.0f);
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
            qa9 qa9Var2 = this.d;
            if (qa9Var2 != null) {
                qa9Var2.f();
            }
            if (!z5) {
                l04Var.run();
                u6bVar.e(true, !z2);
            }
            if (TextUtils.isEmpty(str2)) {
                arrayList2.clear();
                arrayList3.clear();
                rh4 rh4Var = this.i0;
                if (rh4Var != null) {
                    ((jh3) rh4Var).i(false, null, null, false);
                }
            }
            final int i = this.Q + 1;
            this.Q = i;
            final int i2 = wec.t0;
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
                    final ci4 ci4Var = ci4.this;
                    ArrayList arrayList5 = ci4Var.f;
                    final long j8 = j;
                    int i7 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                    long j9 = j2;
                    String str5 = str2;
                    final ti4 ti4Var2 = ti4Var;
                    int i8 = i2;
                    long j10 = j3;
                    long j11 = j4;
                    final boolean z6 = z5;
                    ArrayList arrayList6 = null;
                    if (i7 != 0 && j9 == 0) {
                        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                        tL_messages_search.q = str5;
                        tL_messages_search.limit = 20;
                        if (ti4Var2 == null) {
                            messagesFilter2 = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter2 = ti4Var2.e;
                        }
                        tL_messages_search.filter = messagesFilter2;
                        tL_messages_search.peer = ef7.s1(k5.a(i8).a).j1(j8);
                        if (j10 > 0) {
                            tL_messages_search.min_date = (int) (j10 / 1000);
                        }
                        if (j11 > 0) {
                            tL_messages_search.max_date = (int) (j11 / 1000);
                        }
                        if (z6) {
                            str5 = str5;
                            if (str5.equals(ci4Var.x) && !arrayList5.isEmpty()) {
                                tL_messages_search.offset_id = ((a77) b00.g(1, arrayList5)).e1();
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
                            uh7.a0(i8).M0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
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
                        if (ti4Var2 == null) {
                            messagesFilter = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter = ti4Var2.e;
                        }
                        tL_messages_searchGlobal2.filter = messagesFilter;
                        tL_messages_searchGlobal2.community = ef7.s1(i3).h1(j9);
                        if (j7 > 0) {
                            tL_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                        }
                        if (j6 > 0) {
                            tL_messages_searchGlobal2.max_date = (int) (j6 / 1000);
                        }
                        if (z6 && str5.equals(ci4Var.x) && !arrayList5.isEmpty()) {
                            a77 a77Var = (a77) b00.g(i6, arrayList5);
                            tL_messages_searchGlobal2.offset_id = a77Var.e1();
                            tL_messages_searchGlobal2.offset_rate = ci4Var.w;
                            tL_messages_searchGlobal2.offset_peer = ef7.s1(i3).j1(a77.B1(a77Var.k.peer_id));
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
                    ci4Var.x = str5;
                    ci4Var.y = str3;
                    final ArrayList arrayList9 = new ArrayList();
                    vi4.E1(ci4Var.x, arrayList9);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final int i9 = i;
                    final String str6 = str5;
                    final int i10 = i3;
                    final long j12 = j7;
                    connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new ggc() {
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
                                    a77 a77Var2 = new a77(i11, messages_messages.messages.get(i12), false, true);
                                    a77Var2.J5(str7, true);
                                    arrayList10.add(a77Var2);
                                }
                            }
                            final ci4 ci4Var2 = ci4.this;
                            final int i13 = i9;
                            final boolean z8 = z6;
                            final ti4 ti4Var3 = ti4Var2;
                            final long j13 = j8;
                            final long j14 = j12;
                            final ArrayList arrayList11 = arrayList8;
                            final ArrayList arrayList12 = arrayList9;
                            hl.d3(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.mh4.run():void");
                                }
                            });
                        }
                    });
                }
            };
            this.e = r0;
            hl.e3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 350L);
            oh4 oh4Var = this.l0;
            if (ti4Var == null) {
                oh4Var.setViewType(1);
                return;
            }
            byte b2 = ti4Var.d;
            if (b2 == 0) {
                if (!TextUtils.isEmpty(this.J)) {
                    oh4Var.setViewType(1);
                } else {
                    oh4Var.setViewType(2);
                }
            } else if (b2 == 1) {
                oh4Var.setViewType(3);
            } else if (b2 != 3 && b2 != 5) {
                if (b2 == 2) {
                    oh4Var.setViewType(5);
                }
            } else {
                oh4Var.setViewType(4);
            }
        }
    }

    public final void i(rh4 rh4Var, boolean z) {
        this.i0 = rh4Var;
        if (z && rh4Var != null) {
            ArrayList arrayList = this.d0;
            if (!arrayList.isEmpty()) {
                ((jh3) rh4Var).i(false, arrayList, this.e0, this.f0);
            }
        }
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        fu fuVar = this.b;
        if (z) {
            fuVar.t1(0, i, 0, i2);
        } else {
            fuVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fuVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.s0 = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = wec.t0;
        this.r0 = i;
        lq7.f(i).b(this, lq7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.r0).n(this, lq7.l4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        qa9 qa9Var;
        byte b = this.s;
        byte b2 = 3;
        if (hl.P1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (qa9Var = this.d) == this.V) {
            this.s0 = true;
            qa9Var.f();
            this.s0 = false;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.s0) {
            return;
        }
        super.requestLayout();
    }

    public void setBlurredBackgroundDrawableFactory(ll0 ll0Var) {
        ol0 ol0Var = new ol0(null);
        ol0Var.e = new wz((byte) 17);
        ol0Var.f(385875968, 402653183);
        ol0Var.e(385875968, 402653183);
        ol0Var.d(0, 0);
        ol0Var.f = 1.0f;
        ol0Var.h = 1.0f;
        sh4 sh4Var = this.n0;
        jl0 c = ll0Var.c(sh4Var, ol0Var, false);
        sh4Var.b = c;
        c.s(hl.M(11.5f));
        sh4Var.b.r(hl.M(5.0f));
    }

    public void setChatPreviewDelegate(c1a c1aVar) {
        this.j0 = c1aVar;
    }

    public void setUiCallback(bi4 bi4Var) {
        this.p0 = bi4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override
    public final void updateColors() {
        try {
            sh4 sh4Var = this.n0;
            if (sh4Var != null) {
                sh4Var.updateColors();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void X(float f, int i) {
    }
}
