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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class op4 extends FrameLayout implements hrd, a38, ag4 {
    public static final SpannableStringBuilder[] w0 = new SpannableStringBuilder[3];
    public eq4 H;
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
    public final gp4 W;
    public final bp0 a;
    public final hp4 a0;
    public final cw b;
    public final mp4 b0;
    public final hmb c;
    public final jp4 c0;
    public no9 d;
    public final lp4 d0;
    public vo4 e;
    public final jp4 e0;
    public final ArrayList f;
    public final jp4 f0;
    public final ArrayList g0;
    public final SparseArray h;
    public final ArrayList h0;
    public boolean i0;
    public final u04 j0;
    public final yo4 k0;
    public ep4 l0;
    public gfa m0;
    public final ArrayList n;
    public final xh6 n0;
    public final ap4 o0;
    public final pp p0;
    public final fp4 q0;
    public final HashMap r;
    public final g24 r0;
    public byte s;
    public np4 s0;
    public boolean t0;
    public int u0;
    public boolean v0;
    public int w;
    public String x;
    public String y;

    public op4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new bp0(0, this, d93.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.W = new gp4(0, 0L);
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        this.j0 = new u04(this, (byte) 5);
        this.k0 = new yo4(this);
        this.p0 = new pp((int[]) null);
        this.r0 = new g24(this, (byte) 29);
        this.P = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.O = parentActivity;
        qsd.h(ord.X5, null, this);
        cw cwVar = new cw((byte) 19, parentActivity, this);
        this.b = cwVar;
        cwVar.setOnItemClickListener(new uo4(this, (byte) 0));
        cwVar.setOnItemLongClickListener(new zo4(this, (byte) 0));
        xh6 xh6Var = new xh6();
        this.n0 = xh6Var;
        cwVar.setLayoutManager(xh6Var);
        ap4 ap4Var = new ap4((byte) 0, parentActivity, this);
        this.o0 = ap4Var;
        addView(ap4Var);
        addView(cwVar);
        cwVar.setSectionsType(2);
        cwVar.setSkipDrawSection(true);
        cwVar.setOnScrollListener(new cp4(this));
        fp4 fp4Var = new fp4(parentActivity);
        this.q0 = fp4Var;
        String u = qo6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(fp4Var.c, u)) {
            fp4Var.c = u;
            fp4Var.a.t(u, true, true);
        }
        addView(fp4Var, tzg.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.a0 = new hp4(this);
        this.b0 = new mp4(this, getContext());
        this.c0 = new jp4(this, getContext(), 1);
        this.d0 = new lp4(this, getContext());
        this.e0 = new jp4(this, getContext(), 4);
        this.f0 = new jp4(this, getContext(), 2);
        hmb hmbVar = new hmb(parentActivity, ap4Var, 1, null);
        this.c = hmbVar;
        addView(hmbVar);
        cwVar.setEmptyView(hmbVar);
        hmbVar.setVisibility(8);
        a();
    }

    public static CharSequence b(vh7 vh7Var, boolean z) {
        return c(vh7Var, z, 0, null);
    }

    public static CharSequence c(vh7 vh7Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.User user;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        TLRPC.User user2;
        Paint.FontMetricsInt fontMetricsInt;
        TLRPC.TL_forumTopic g;
        Paint.FontMetricsInt fontMetricsInt2;
        Paint.FontMetricsInt fontMetricsInt3;
        Paint.FontMetricsInt fontMetricsInt4;
        TLRPC.TL_forumTopic g2;
        int i2;
        int i3;
        if (vh7Var != null && (message = vh7Var.k) != null) {
            if (vh7.m4(message)) {
                oi9 c = pi9.f(vh7Var.K1).c(vh7.M1(vh7Var.k));
                if (c != null) {
                    return c.b;
                }
                return "";
            }
            CharSequence charSequence = null;
            if (vh7Var.C4()) {
                if (vh7Var.b1) {
                    return qo6.M0(2131744711, null);
                }
                if (vh7Var.U0) {
                    return qo6.M0(2131744712, null);
                }
                return qo6.M0(2131744713, null);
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
                hr2 hr2Var = new hr2(i3, mutate);
                if (i == 1 || i == 2) {
                    hr2Var.L = 0.85f;
                }
                SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
                spannableStringBuilder.setSpan(hr2Var, 0, spannableStringBuilder.length(), 0);
            }
            TLRPC.Message message2 = vh7Var.k;
            if (message2.saved_peer_id != null) {
                if (vh7Var.W1() >= 0) {
                    user2 = kq7.w1(mfe.w0).b2(Long.valueOf(vh7Var.W1()));
                    chat = null;
                } else if (vh7Var.W1() < 0) {
                    chat = kq7.w1(mfe.w0).O0(Long.valueOf(-vh7Var.W1()));
                    user2 = null;
                    chat2 = null;
                } else {
                    user2 = null;
                    chat = null;
                }
                chat2 = chat;
            } else {
                if (message2.from_id.user_id != 0) {
                    user = kq7.w1(mfe.w0).b2(Long.valueOf(vh7Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if (vh7Var.k.from_id.chat_id != 0) {
                    chat = kq7.w1(mfe.w0).O0(Long.valueOf(vh7Var.k.peer_id.chat_id));
                } else {
                    chat = null;
                }
                if (chat == null) {
                    if (vh7Var.k.from_id.channel_id != 0) {
                        chat = kq7.w1(mfe.w0).O0(Long.valueOf(vh7Var.k.peer_id.channel_id));
                    } else {
                        chat = null;
                    }
                }
                if (vh7Var.k.peer_id.channel_id != 0) {
                    chat2 = kq7.w1(mfe.w0).O0(Long.valueOf(vh7Var.k.peer_id.channel_id));
                } else {
                    chat2 = null;
                }
                if (chat2 == null) {
                    if (vh7Var.k.peer_id.chat_id != 0) {
                        chat2 = kq7.w1(mfe.w0).O0(Long.valueOf(vh7Var.k.peer_id.chat_id));
                    } else {
                        chat2 = null;
                    }
                }
                if (!yg2.V(chat2) && !z) {
                    chat2 = null;
                }
                user2 = user;
            }
            if (user2 != null) {
                if (chat2 != null) {
                    CharSequence charSequence2 = chat2.title;
                    if (yg2.c0(chat2) && (g2 = kq7.w1(mfe.w0).m4.g(chat2.id, vh7.i2(vh7Var.K1, vh7Var.k, true, false))) != null) {
                        charSequence2 = jx4.j(g2, null, null);
                    }
                    if (textPaint == null) {
                        fontMetricsInt3 = null;
                    } else {
                        fontMetricsInt3 = textPaint.getFontMetricsInt();
                    }
                    CharSequence m = p24.m(charSequence2, fontMetricsInt3, false, null, 0);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String k = zfe.k(user2, true);
                    if (textPaint == null) {
                        fontMetricsInt4 = null;
                    } else {
                        fontMetricsInt4 = textPaint.getFontMetricsInt();
                    }
                    spannableStringBuilder2.append(p24.m(k, fontMetricsInt4, false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                    charSequence = spannableStringBuilder2;
                } else {
                    String r = zfe.r(user2);
                    if (textPaint == null) {
                        fontMetricsInt2 = null;
                    } else {
                        fontMetricsInt2 = textPaint.getFontMetricsInt();
                    }
                    charSequence = p24.m(r, fontMetricsInt2, false, null, 0);
                }
            } else if (chat != null) {
                CharSequence charSequence3 = chat.title;
                if (yg2.c0(chat) && (g = kq7.w1(mfe.w0).m4.g(chat.id, vh7.i2(vh7Var.K1, vh7Var.k, true, false))) != null) {
                    charSequence3 = jx4.j(g, null, null);
                }
                if (textPaint == null) {
                    fontMetricsInt = null;
                } else {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                charSequence = p24.m(charSequence3, fontMetricsInt, false, null, 0);
            }
            if (charSequence != null) {
                return charSequence;
            }
            return "";
        }
        return "";
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        int i;
        float f = this.a.e;
        fp4 fp4Var = this.q0;
        fp4Var.setTranslationY((1.0f - f) * (-an.M(24.0f)));
        fp4Var.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        fp4Var.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.Y6));
        hashSet.add(Integer.valueOf(ord.Z6));
        hashSet.add(Integer.valueOf(ord.e7));
        hashSet.add(Integer.valueOf(ord.N8));
        hashSet.add(Integer.valueOf(ord.W8));
        hashSet.add(Integer.valueOf(ord.X8));
        hashSet.add(Integer.valueOf(ord.w9));
        hashSet.add(Integer.valueOf(ord.v9));
        hashSet.add(Integer.valueOf(ord.t9));
        hashSet.add(Integer.valueOf(ord.u9));
        hashSet.add(Integer.valueOf(ord.s9));
        hashSet.add(Integer.valueOf(ord.r9));
        hashSet.add(Integer.valueOf(ord.q9));
        hashSet.add(Integer.valueOf(ord.p9));
        hashSet.add(Integer.valueOf(ord.o9));
        hashSet.add(Integer.valueOf(ord.n9));
        hashSet.add(Integer.valueOf(ord.m9));
        hashSet.add(Integer.valueOf(ord.k9));
        hashSet.add(Integer.valueOf(ord.j9));
        hashSet.add(Integer.valueOf(ord.d9));
        hashSet.add(Integer.valueOf(ord.g9));
        hashSet.add(Integer.valueOf(ord.a9));
        hashSet.add(Integer.valueOf(ord.c9));
        hashSet.add(Integer.valueOf(ord.T8));
        hashSet.add(Integer.valueOf(ord.R8));
        hashSet.add(Integer.valueOf(ord.V8));
        hashSet.add(Integer.valueOf(ord.U8));
        hashSet.add(Integer.valueOf(ord.Q8));
        hashSet.add(Integer.valueOf(ord.P8));
        hashSet.add(Integer.valueOf(ord.O8));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.si));
        hashSet.add(Integer.valueOf(ord.ti));
        hashSet.add(Integer.valueOf(ord.E6));
        hashSet.add(Integer.valueOf(ord.D6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.kj));
        hashSet.add(Integer.valueOf(ord.ri));
        hashSet.add(Integer.valueOf(ord.u6));
    }

    public final void d(java.util.ArrayList r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.op4.d(java.util.ArrayList, long):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.r4) {
            cw cwVar = this.b;
            int childCount = cwVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (cwVar.getChildAt(i3) instanceof vl3) {
                    ((vl3) cwVar.getChildAt(i3)).i0(0, true);
                }
                cwVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, vh7 vh7Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        if (vh7Var != null) {
            if (this.s0.z()) {
                this.s0.l(vh7Var, view, i2);
            } else if (view instanceof vl3) {
                this.s0.p(vh7Var);
            } else {
                byte b = this.H.d;
                yo4 yo4Var = this.k0;
                ArrayList arrayList = this.f;
                String str2 = null;
                e eVar = this.P;
                if (b == 0) {
                    PhotoViewer.s0().U1(null, eVar, null);
                    PhotoViewer.s0().o1(arrayList, i, 0L, 0L, 0L, yo4Var);
                    this.V = PhotoViewer.s0().c;
                } else if (b != 3 && b != 5) {
                    if (b == 1) {
                        if (view instanceof rxa) {
                            rxa rxaVar = (rxa) view;
                            TLRPC.Document I0 = vh7Var.I0();
                            if (rxaVar.K) {
                                if (vh7Var.x()) {
                                    PhotoViewer.s0().U1(null, eVar, null);
                                    int indexOf = arrayList.indexOf(vh7Var);
                                    if (indexOf < 0) {
                                        ArrayList s = qz6.s(vh7Var);
                                        PhotoViewer.s0().U1(null, eVar, null);
                                        PhotoViewer.s0().o1(s, 0, 0L, 0L, 0L, yo4Var);
                                        this.V = PhotoViewer.s0().c;
                                        return;
                                    }
                                    PhotoViewer.s0().U1(null, eVar, null);
                                    PhotoViewer.s0().o1(arrayList, indexOf, 0L, 0L, 0L, yo4Var);
                                    this.V = PhotoViewer.s0().c;
                                    return;
                                }
                                an.u2(vh7Var, this.O, eVar);
                            } else if (!rxaVar.J) {
                                vh7 message = rxaVar.getMessage();
                                message.P = true;
                                hk4.I(k5.a(mfe.w0).a).a0(I0, message, 0, 0);
                                rxaVar.f(true);
                            } else {
                                hk4.I(k5.a(mfe.w0).a).g(I0);
                                rxaVar.f(true);
                            }
                        }
                    } else if (b == 2) {
                        try {
                            TLRPC.MessageMedia messageMedia = vh7Var.k.media;
                            if (messageMedia != null) {
                                webPage = messageMedia.webpage;
                            } else {
                                webPage = null;
                            }
                            if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(vh7Var) == null) {
                                        eVar.createArticleViewer(false).L(vh7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str3 = webPage.embed_url;
                                if (str3 != null && str3.length() != 0) {
                                    i24.E0(this.P, vh7Var, this.k0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                ArrayList arrayList2 = ((uxa) view).I;
                                if (arrayList2.size() > 0) {
                                    str2 = ((CharSequence) arrayList2.get(0)).toString();
                                }
                                str = str2;
                            }
                            if (str != null) {
                                g(str);
                            }
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                    }
                } else if (view instanceof nxa) {
                    ((nxa) view).a();
                }
            }
        }
    }

    public final void f(vh7 vh7Var, View view, int i) {
        if (!this.s0.z()) {
            this.s0.c();
        }
        if (this.s0.z()) {
            this.s0.l(vh7Var, view, i);
        }
    }

    public final void g(String str) {
        if (an.I3(str)) {
            dl.n0(this.P, str, true, true);
        } else {
            g31.u(this.O, str);
        }
    }

    public ArrayList<ssd> getThemeDescriptions() {
        ArrayList<ssd> arrayList = new ArrayList<>();
        arrayList.add(new ssd(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.b5));
        arrayList.add(new ssd(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.U6));
        int i = ord.c7;
        cw cwVar = this.b;
        arrayList.add(new ssd(cwVar, 8192, new Class[]{rxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i));
        int i2 = ord.e7;
        arrayList.add(new ssd(cwVar, 16384, new Class[]{rxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(cwVar, 8, new Class[]{rxa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (rsd) null, ord.ij));
        arrayList.add(new ssd(cwVar, 0, new Class[]{vn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rsd) null, ord.b6));
        arrayList.add(new ssd(cwVar, 8192, new Class[]{nxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(cwVar, 16384, new Class[]{nxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(cwVar, 8192, new Class[]{uxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(cwVar, 16384, new Class[]{uxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i2));
        hmb hmbVar = this.c;
        arrayList.add(new ssd(hmbVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A6));
        arrayList.add(new ssd(hmbVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.s6));
        return arrayList;
    }

    public final void h(final long j, final long j2, final long j3, final long j4, final eq4 eq4Var, final boolean z, String str, boolean z2) {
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
        if (eq4Var == null) {
            b = -1;
        } else {
            b = eq4Var.d;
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
        this.H = eq4Var;
        this.I = j;
        this.J = j2;
        this.L = j3;
        this.K = j4;
        this.M = str2;
        this.N = z;
        vo4 vo4Var = this.e;
        if (vo4Var != null) {
            an.r(vo4Var);
        }
        u04 u04Var = this.j0;
        an.r(u04Var);
        if (!z3 || !z2) {
            ArrayList arrayList2 = this.h0;
            final boolean z5 = z3;
            ArrayList arrayList3 = this.g0;
            hmb hmbVar = this.c;
            ArrayList arrayList4 = this.f;
            long j5 = 0;
            if (!z4 && (eq4Var != null || j2 != 0 || j != 0 || j3 != 0 || j4 != 0)) {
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
                hmbVar.setVisibility(0);
                no9 no9Var = this.d;
                if (no9Var != null) {
                    no9Var.f();
                }
                this.T++;
                cw cwVar = this.b;
                if (cwVar.getPinnedHeader() != null) {
                    arrayList = arrayList4;
                    cwVar.getPinnedHeader().setAlpha(0.0f);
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
            no9 no9Var2 = this.d;
            if (no9Var2 != null) {
                no9Var2.f();
            }
            if (!z5) {
                u04Var.run();
                hmbVar.e(true, !z2);
            }
            if (TextUtils.isEmpty(str2)) {
                arrayList2.clear();
                arrayList3.clear();
                ep4 ep4Var = this.l0;
                if (ep4Var != null) {
                    ((fn3) ep4Var).i(false, null, null, false);
                }
            }
            final int i = this.T + 1;
            this.T = i;
            final int i2 = mfe.w0;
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
                    pad padVar;
                    TLRPC.MessagesFilter messagesFilter2;
                    final op4 op4Var = op4.this;
                    ArrayList arrayList5 = op4Var.f;
                    final long j8 = j;
                    int i7 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                    long j9 = j2;
                    String str5 = str2;
                    final eq4 eq4Var2 = eq4Var;
                    int i8 = i2;
                    long j10 = j3;
                    long j11 = j4;
                    final boolean z6 = z5;
                    ArrayList arrayList6 = null;
                    if (i7 != 0 && j9 == 0) {
                        pad padVar2 = new pad();
                        padVar2.q = str5;
                        padVar2.limit = 20;
                        if (eq4Var2 == null) {
                            messagesFilter2 = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter2 = eq4Var2.e;
                        }
                        padVar2.filter = messagesFilter2;
                        padVar2.peer = kq7.w1(k5.a(i8).a).n1(j8);
                        if (j10 > 0) {
                            padVar2.min_date = (int) (j10 / 1000);
                        }
                        if (j11 > 0) {
                            padVar2.max_date = (int) (j11 / 1000);
                        }
                        if (z6) {
                            str5 = str5;
                            if (str5.equals(op4Var.x) && !arrayList5.isEmpty()) {
                                padVar2.offset_id = ((vh7) w50.g(1, arrayList5)).i1();
                                i3 = i8;
                                j7 = j10;
                                padVar = padVar2;
                            }
                        } else {
                            str5 = str5;
                        }
                        padVar2.offset_id = 0;
                        i3 = i8;
                        j7 = j10;
                        padVar = padVar2;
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
                            at7.b0(i8).Q0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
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
                        ?? tLMethod = new TLMethod();
                        tLMethod.limit = i5;
                        tLMethod.q = str5;
                        if (eq4Var2 == null) {
                            messagesFilter = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter = eq4Var2.e;
                        }
                        tLMethod.filter = messagesFilter;
                        tLMethod.community = kq7.w1(i3).j1(j9);
                        if (j7 > 0) {
                            tLMethod.min_date = (int) (j7 / 1000);
                        }
                        if (j6 > 0) {
                            tLMethod.max_date = (int) (j6 / 1000);
                        }
                        if (z6 && str5.equals(op4Var.x) && !arrayList5.isEmpty()) {
                            vh7 vh7Var = (vh7) w50.g(i6, arrayList5);
                            tLMethod.offset_id = vh7Var.i1();
                            tLMethod.offset_rate = op4Var.w;
                            tLMethod.offset_peer = kq7.w1(i3).n1(vh7.F1(vh7Var.k.peer_id));
                        } else {
                            tLMethod.offset_rate = 0;
                            tLMethod.offset_id = 0;
                            tLMethod.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        }
                        tLMethod.flags |= i6;
                        tLMethod.folder_id = i4;
                        padVar = tLMethod;
                    }
                    final ArrayList arrayList8 = arrayList6;
                    op4Var.x = str5;
                    op4Var.y = str3;
                    final ArrayList arrayList9 = new ArrayList();
                    gq4.K1(op4Var.x, arrayList9);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final int i9 = i;
                    final String str6 = str5;
                    final int i10 = i3;
                    final long j12 = j7;
                    connectionsManager.sendRequestTyped(padVar, new jhe() {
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
                                    vh7 vh7Var2 = new vh7(i11, messages_messages.messages.get(i12), false, true);
                                    vh7Var2.Y5(str7, true);
                                    arrayList10.add(vh7Var2);
                                }
                            }
                            final op4 op4Var2 = op4.this;
                            final int i13 = i9;
                            final boolean z8 = z6;
                            final eq4 eq4Var3 = eq4Var2;
                            final long j13 = j8;
                            final long j14 = j12;
                            final ArrayList arrayList11 = arrayList8;
                            final ArrayList arrayList12 = arrayList9;
                            an.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.xo4.run():void");
                                }
                            });
                        }
                    });
                }
            };
            this.e = r0;
            an.i3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 350L);
            ap4 ap4Var = this.o0;
            if (eq4Var == null) {
                ap4Var.setViewType(1);
                return;
            }
            byte b2 = eq4Var.d;
            if (b2 == 0) {
                if (!TextUtils.isEmpty(this.M)) {
                    ap4Var.setViewType(1);
                } else {
                    ap4Var.setViewType(2);
                }
            } else if (b2 == 1) {
                ap4Var.setViewType(3);
            } else if (b2 != 3 && b2 != 5) {
                if (b2 == 2) {
                    ap4Var.setViewType(5);
                }
            } else {
                ap4Var.setViewType(4);
            }
        }
    }

    public final void i(ep4 ep4Var, boolean z) {
        this.l0 = ep4Var;
        if (z && ep4Var != null) {
            ArrayList arrayList = this.g0;
            if (!arrayList.isEmpty()) {
                ((fn3) ep4Var).i(false, arrayList, this.h0, this.i0);
            }
        }
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.v0 = z;
        setPadding(0, i, 0, i2);
        cw cwVar = this.b;
        if (z) {
            cwVar.y1(0, i, 0, i2);
        } else {
            cwVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cwVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.v0 = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = mfe.w0;
        this.u0 = i;
        e38.f(i).b(this, e38.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.u0).n(this, e38.r4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        no9 no9Var;
        byte b = this.s;
        byte b2 = 3;
        if (an.S1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (no9Var = this.d) == this.b0) {
            this.v0 = true;
            no9Var.f();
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

    public void setBlurredBackgroundDrawableFactory(go0 go0Var) {
        jo0 jo0Var = new jo0(null);
        jo0Var.e = new yz((byte) 20);
        jo0Var.f(385875968, 402653183);
        jo0Var.e(385875968, 402653183);
        jo0Var.d(0, 0);
        jo0Var.f = 1.0f;
        jo0Var.h = 1.0f;
        fp4 fp4Var = this.q0;
        eo0 c = go0Var.c(fp4Var, jo0Var, false);
        fp4Var.b = c;
        c.s(an.M(11.5f));
        fp4Var.b.r(an.M(5.0f));
    }

    public void setChatPreviewDelegate(gfa gfaVar) {
        this.m0 = gfaVar;
    }

    public void setUiCallback(np4 np4Var) {
        this.s0 = np4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.t0 = z;
    }

    @Override
    public final void updateColors() {
        try {
            fp4 fp4Var = this.q0;
            if (fp4Var != null) {
                fp4Var.updateColors();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void e0(float f, int i) {
    }
}
