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
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class vp4 extends FrameLayout implements w6c, r28, fg4 {
    public static final SpannableStringBuilder[] w0 = new SpannableStringBuilder[3];
    public lq4 H;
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
    public final mp4 W;
    public final ep0 a;
    public final np4 a0;
    public final ew b;
    public final tp4 b0;
    public final plb c;
    public final pp4 c0;
    public tn9 d;
    public final rp4 d0;
    public dp4 e;
    public final pp4 e0;
    public final ArrayList f;
    public final pp4 f0;
    public final ArrayList g0;
    public final SparseArray h;
    public final ArrayList h0;
    public boolean i0;
    public final x04 j0;
    public final gp4 k0;
    public kp4 l0;
    public oea m0;
    public final ArrayList n;
    public final bi6 n0;
    public final hp4 o0;
    public final rp p0;
    public final lp4 q0;
    public final HashMap r;
    public final yo4 r0;
    public byte s;
    public up4 s0;
    public boolean t0;
    public int u0;
    public boolean v0;
    public int w;
    public String x;
    public String y;

    public vp4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new ep0(0, this, k93.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.W = new mp4(0, 0L);
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        this.j0 = new x04(this, (byte) 5);
        this.k0 = new gp4(this);
        this.p0 = new rp((int[]) null);
        this.r0 = new yo4(this, (byte) 1);
        this.P = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.O = parentActivity;
        f8c.h(d7c.X5, null, this);
        ew ewVar = new ew((byte) 19, parentActivity, this);
        this.b = ewVar;
        ewVar.setOnItemClickListener(new cp4(this, (byte) 0));
        ewVar.setOnItemLongClickListener(new ci3(this));
        bi6 bi6Var = new bi6();
        this.n0 = bi6Var;
        ewVar.setLayoutManager(bi6Var);
        hp4 hp4Var = new hp4((byte) 0, parentActivity, this);
        this.o0 = hp4Var;
        addView(hp4Var);
        addView(ewVar);
        ewVar.setSectionsType(2);
        ewVar.setSkipDrawSection(true);
        ewVar.setOnScrollListener(new ip4(this));
        lp4 lp4Var = new lp4(parentActivity);
        this.q0 = lp4Var;
        String u = uo6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(lp4Var.c, u)) {
            lp4Var.c = u;
            lp4Var.a.t(u, true, true);
        }
        addView(lp4Var, eff.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.a0 = new np4(this);
        this.b0 = new tp4(this, getContext());
        this.c0 = new pp4(this, getContext(), 1);
        this.d0 = new rp4(this, getContext());
        this.e0 = new pp4(this, getContext(), 4);
        this.f0 = new pp4(this, getContext(), 2);
        plb plbVar = new plb(parentActivity, hp4Var, 1, null);
        this.c = plbVar;
        addView(plbVar);
        ewVar.setEmptyView(plbVar);
        plbVar.setVisibility(8);
        a();
    }

    public static CharSequence b(qh7 qh7Var, boolean z) {
        return c(qh7Var, z, 0, null);
    }

    public static CharSequence c(qh7 qh7Var, boolean z, int i, TextPaint textPaint) {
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
        if (qh7Var != null && (message = qh7Var.k) != null) {
            if (qh7.m4(message)) {
                uh9 c = vh9.f(qh7Var.K1).c(qh7.M1(qh7Var.k));
                if (c != null) {
                    return c.b;
                }
                return "";
            }
            CharSequence charSequence = null;
            if (qh7Var.C4()) {
                if (qh7Var.b1) {
                    return uo6.M0(2131744711, null);
                }
                if (qh7Var.U0) {
                    return uo6.M0(2131744712, null);
                }
                return uo6.M0(2131744713, null);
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
                nr2 nr2Var = new nr2(i3, mutate);
                if (i == 1 || i == 2) {
                    nr2Var.L = 0.85f;
                }
                SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
                spannableStringBuilder.setSpan(nr2Var, 0, spannableStringBuilder.length(), 0);
            }
            TLRPC.Message message2 = qh7Var.k;
            if (message2.saved_peer_id != null) {
                if (qh7Var.W1() >= 0) {
                    user2 = cq7.w1(yuc.w0).b2(Long.valueOf(qh7Var.W1()));
                    chat = null;
                } else if (qh7Var.W1() < 0) {
                    chat = cq7.w1(yuc.w0).O0(Long.valueOf(-qh7Var.W1()));
                    user2 = null;
                    chat2 = null;
                } else {
                    user2 = null;
                    chat = null;
                }
                chat2 = chat;
            } else {
                if (message2.from_id.user_id != 0) {
                    user = cq7.w1(yuc.w0).b2(Long.valueOf(qh7Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if (qh7Var.k.from_id.chat_id != 0) {
                    chat = cq7.w1(yuc.w0).O0(Long.valueOf(qh7Var.k.peer_id.chat_id));
                } else {
                    chat = null;
                }
                if (chat == null) {
                    if (qh7Var.k.from_id.channel_id != 0) {
                        chat = cq7.w1(yuc.w0).O0(Long.valueOf(qh7Var.k.peer_id.channel_id));
                    } else {
                        chat = null;
                    }
                }
                if (qh7Var.k.peer_id.channel_id != 0) {
                    chat2 = cq7.w1(yuc.w0).O0(Long.valueOf(qh7Var.k.peer_id.channel_id));
                } else {
                    chat2 = null;
                }
                if (chat2 == null) {
                    if (qh7Var.k.peer_id.chat_id != 0) {
                        chat2 = cq7.w1(yuc.w0).O0(Long.valueOf(qh7Var.k.peer_id.chat_id));
                    } else {
                        chat2 = null;
                    }
                }
                if (!fh2.V(chat2) && !z) {
                    chat2 = null;
                }
                user2 = user;
            }
            if (user2 != null) {
                if (chat2 != null) {
                    CharSequence charSequence2 = chat2.title;
                    if (fh2.c0(chat2) && (g2 = cq7.w1(yuc.w0).m4.g(chat2.id, qh7.i2(qh7Var.K1, qh7Var.k, true, false))) != null) {
                        charSequence2 = nx4.j(g2, null, null);
                    }
                    if (textPaint == null) {
                        fontMetricsInt3 = null;
                    } else {
                        fontMetricsInt3 = textPaint.getFontMetricsInt();
                    }
                    CharSequence m = s24.m(charSequence2, fontMetricsInt3, false, null, 0);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String k = lvc.k(user2, true);
                    if (textPaint == null) {
                        fontMetricsInt4 = null;
                    } else {
                        fontMetricsInt4 = textPaint.getFontMetricsInt();
                    }
                    spannableStringBuilder2.append(s24.m(k, fontMetricsInt4, false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                    charSequence = spannableStringBuilder2;
                } else {
                    String r = lvc.r(user2);
                    if (textPaint == null) {
                        fontMetricsInt2 = null;
                    } else {
                        fontMetricsInt2 = textPaint.getFontMetricsInt();
                    }
                    charSequence = s24.m(r, fontMetricsInt2, false, null, 0);
                }
            } else if (chat != null) {
                CharSequence charSequence3 = chat.title;
                if (fh2.c0(chat) && (g = cq7.w1(yuc.w0).m4.g(chat.id, qh7.i2(qh7Var.K1, qh7Var.k, true, false))) != null) {
                    charSequence3 = nx4.j(g, null, null);
                }
                if (textPaint == null) {
                    fontMetricsInt = null;
                } else {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                charSequence = s24.m(charSequence3, fontMetricsInt, false, null, 0);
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
        lp4 lp4Var = this.q0;
        lp4Var.setTranslationY((1.0f - f) * (-cn.M(24.0f)));
        lp4Var.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        lp4Var.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.Y6));
        hashSet.add(Integer.valueOf(d7c.Z6));
        hashSet.add(Integer.valueOf(d7c.e7));
        hashSet.add(Integer.valueOf(d7c.N8));
        hashSet.add(Integer.valueOf(d7c.W8));
        hashSet.add(Integer.valueOf(d7c.X8));
        hashSet.add(Integer.valueOf(d7c.w9));
        hashSet.add(Integer.valueOf(d7c.v9));
        hashSet.add(Integer.valueOf(d7c.t9));
        hashSet.add(Integer.valueOf(d7c.u9));
        hashSet.add(Integer.valueOf(d7c.s9));
        hashSet.add(Integer.valueOf(d7c.r9));
        hashSet.add(Integer.valueOf(d7c.q9));
        hashSet.add(Integer.valueOf(d7c.p9));
        hashSet.add(Integer.valueOf(d7c.o9));
        hashSet.add(Integer.valueOf(d7c.n9));
        hashSet.add(Integer.valueOf(d7c.m9));
        hashSet.add(Integer.valueOf(d7c.k9));
        hashSet.add(Integer.valueOf(d7c.j9));
        hashSet.add(Integer.valueOf(d7c.d9));
        hashSet.add(Integer.valueOf(d7c.g9));
        hashSet.add(Integer.valueOf(d7c.a9));
        hashSet.add(Integer.valueOf(d7c.c9));
        hashSet.add(Integer.valueOf(d7c.T8));
        hashSet.add(Integer.valueOf(d7c.R8));
        hashSet.add(Integer.valueOf(d7c.V8));
        hashSet.add(Integer.valueOf(d7c.U8));
        hashSet.add(Integer.valueOf(d7c.Q8));
        hashSet.add(Integer.valueOf(d7c.P8));
        hashSet.add(Integer.valueOf(d7c.O8));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.si));
        hashSet.add(Integer.valueOf(d7c.ti));
        hashSet.add(Integer.valueOf(d7c.E6));
        hashSet.add(Integer.valueOf(d7c.D6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.kj));
        hashSet.add(Integer.valueOf(d7c.ri));
        hashSet.add(Integer.valueOf(d7c.u6));
    }

    public final void d(java.util.ArrayList r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp4.d(java.util.ArrayList, long):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.r4) {
            ew ewVar = this.b;
            int childCount = ewVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (ewVar.getChildAt(i3) instanceof am3) {
                    ((am3) ewVar.getChildAt(i3)).g0(0, true);
                }
                ewVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, qh7 qh7Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        if (qh7Var != null) {
            if (this.s0.r()) {
                this.s0.g(qh7Var, view, i2);
            } else if (view instanceof am3) {
                this.s0.k(qh7Var);
            } else {
                byte b = this.H.d;
                gp4 gp4Var = this.k0;
                ArrayList arrayList = this.f;
                String str2 = null;
                e eVar = this.P;
                if (b == 0) {
                    PhotoViewer.r0().U1(null, eVar, null);
                    PhotoViewer.r0().o1(arrayList, i, 0L, 0L, 0L, gp4Var);
                    this.V = PhotoViewer.r0().c;
                } else if (b != 3 && b != 5) {
                    if (b == 1) {
                        if (view instanceof zwa) {
                            zwa zwaVar = (zwa) view;
                            TLRPC.Document I0 = qh7Var.I0();
                            if (zwaVar.K) {
                                if (qh7Var.x()) {
                                    PhotoViewer.r0().U1(null, eVar, null);
                                    int indexOf = arrayList.indexOf(qh7Var);
                                    if (indexOf < 0) {
                                        ArrayList s = jz6.s(qh7Var);
                                        PhotoViewer.r0().U1(null, eVar, null);
                                        PhotoViewer.r0().o1(s, 0, 0L, 0L, 0L, gp4Var);
                                        this.V = PhotoViewer.r0().c;
                                        return;
                                    }
                                    PhotoViewer.r0().U1(null, eVar, null);
                                    PhotoViewer.r0().o1(arrayList, indexOf, 0L, 0L, 0L, gp4Var);
                                    this.V = PhotoViewer.r0().c;
                                    return;
                                }
                                cn.u2(qh7Var, this.O, eVar);
                            } else if (!zwaVar.J) {
                                qh7 message = zwaVar.getMessage();
                                message.P = true;
                                mk4.I(k5.a(yuc.w0).a).a0(I0, message, 0, 0);
                                zwaVar.f(true);
                            } else {
                                mk4.I(k5.a(yuc.w0).a).g(I0);
                                zwaVar.f(true);
                            }
                        }
                    } else if (b == 2) {
                        try {
                            TLRPC.MessageMedia messageMedia = qh7Var.k.media;
                            if (messageMedia != null) {
                                webPage = messageMedia.webpage;
                            } else {
                                webPage = null;
                            }
                            if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(qh7Var) == null) {
                                        eVar.createArticleViewer(false).L(qh7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str3 = webPage.embed_url;
                                if (str3 != null && str3.length() != 0) {
                                    l24.E0(this.P, qh7Var, this.k0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                ArrayList arrayList2 = ((cxa) view).I;
                                if (arrayList2.size() > 0) {
                                    str2 = ((CharSequence) arrayList2.get(0)).toString();
                                }
                                str = str2;
                            }
                            if (str != null) {
                                g(str);
                            }
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                    }
                } else if (view instanceof vwa) {
                    ((vwa) view).a();
                }
            }
        }
    }

    public final void f(qh7 qh7Var, View view, int i) {
        if (!this.s0.r()) {
            this.s0.c();
        }
        if (this.s0.r()) {
            this.s0.g(qh7Var, view, i);
        }
    }

    public final void g(String str) {
        if (cn.H3(str)) {
            el.n0(this.P, str, true, true);
        } else {
            k31.u(this.O, str);
        }
    }

    public ArrayList<h8c> getThemeDescriptions() {
        ArrayList<h8c> arrayList = new ArrayList<>();
        arrayList.add(new h8c(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b5));
        arrayList.add(new h8c(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.U6));
        int i = d7c.c7;
        ew ewVar = this.b;
        arrayList.add(new h8c(ewVar, 8192, new Class[]{zwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i));
        int i2 = d7c.e7;
        arrayList.add(new h8c(ewVar, 16384, new Class[]{zwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(ewVar, 8, new Class[]{zwa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (g8c) null, d7c.ij));
        arrayList.add(new h8c(ewVar, 0, new Class[]{zn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (g8c) null, d7c.b6));
        arrayList.add(new h8c(ewVar, 8192, new Class[]{vwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(ewVar, 16384, new Class[]{vwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(ewVar, 8192, new Class[]{cxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(ewVar, 16384, new Class[]{cxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i2));
        plb plbVar = this.c;
        arrayList.add(new h8c(plbVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A6));
        arrayList.add(new h8c(plbVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.s6));
        return arrayList;
    }

    public final void h(final long j, final long j2, final long j3, final long j4, final lq4 lq4Var, final boolean z, String str, boolean z2) {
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
        if (lq4Var == null) {
            b = -1;
        } else {
            b = lq4Var.d;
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
        this.H = lq4Var;
        this.I = j;
        this.J = j2;
        this.L = j3;
        this.K = j4;
        this.M = str2;
        this.N = z;
        dp4 dp4Var = this.e;
        if (dp4Var != null) {
            cn.r(dp4Var);
        }
        x04 x04Var = this.j0;
        cn.r(x04Var);
        if (!z3 || !z2) {
            ArrayList arrayList2 = this.h0;
            final boolean z5 = z3;
            ArrayList arrayList3 = this.g0;
            plb plbVar = this.c;
            ArrayList arrayList4 = this.f;
            long j5 = 0;
            if (!z4 && (lq4Var != null || j2 != 0 || j != 0 || j3 != 0 || j4 != 0)) {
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
                plbVar.setVisibility(0);
                tn9 tn9Var = this.d;
                if (tn9Var != null) {
                    tn9Var.f();
                }
                this.T++;
                ew ewVar = this.b;
                if (ewVar.getPinnedHeader() != null) {
                    arrayList = arrayList4;
                    ewVar.getPinnedHeader().setAlpha(0.0f);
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
            tn9 tn9Var2 = this.d;
            if (tn9Var2 != null) {
                tn9Var2.f();
            }
            if (!z5) {
                x04Var.run();
                plbVar.e(true, !z2);
            }
            if (TextUtils.isEmpty(str2)) {
                arrayList2.clear();
                arrayList3.clear();
                kp4 kp4Var = this.l0;
                if (kp4Var != null) {
                    ((kn3) kp4Var).h(false, null, null, false);
                }
            }
            final int i = this.T + 1;
            this.T = i;
            final int i2 = yuc.w0;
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
                    TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal;
                    TLRPC.MessagesFilter messagesFilter2;
                    final vp4 vp4Var = vp4.this;
                    ArrayList arrayList5 = vp4Var.f;
                    final long j8 = j;
                    int i7 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                    long j9 = j2;
                    String str5 = str2;
                    final lq4 lq4Var2 = lq4Var;
                    int i8 = i2;
                    long j10 = j3;
                    long j11 = j4;
                    final boolean z6 = z5;
                    ArrayList arrayList6 = null;
                    if (i7 != 0 && j9 == 0) {
                        TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
                        tLMethod_messages_search.q = str5;
                        tLMethod_messages_search.limit = 20;
                        if (lq4Var2 == null) {
                            messagesFilter2 = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter2 = lq4Var2.e;
                        }
                        tLMethod_messages_search.filter = messagesFilter2;
                        tLMethod_messages_search.peer = cq7.w1(k5.a(i8).a).n1(j8);
                        if (j10 > 0) {
                            tLMethod_messages_search.min_date = (int) (j10 / 1000);
                        }
                        if (j11 > 0) {
                            tLMethod_messages_search.max_date = (int) (j11 / 1000);
                        }
                        if (z6) {
                            str5 = str5;
                            if (str5.equals(vp4Var.x) && !arrayList5.isEmpty()) {
                                tLMethod_messages_search.offset_id = ((qh7) y50.g(1, arrayList5)).i1();
                                i3 = i8;
                                j7 = j10;
                                tLMethod_messages_searchGlobal = tLMethod_messages_search;
                            }
                        } else {
                            str5 = str5;
                        }
                        tLMethod_messages_search.offset_id = 0;
                        i3 = i8;
                        j7 = j10;
                        tLMethod_messages_searchGlobal = tLMethod_messages_search;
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
                            qs7.a0(i8).P0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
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
                        TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal2 = new TLMethod_messages_searchGlobal();
                        tLMethod_messages_searchGlobal2.limit = i5;
                        tLMethod_messages_searchGlobal2.q = str5;
                        if (lq4Var2 == null) {
                            messagesFilter = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter = lq4Var2.e;
                        }
                        tLMethod_messages_searchGlobal2.filter = messagesFilter;
                        tLMethod_messages_searchGlobal2.community = cq7.w1(i3).j1(j9);
                        if (j7 > 0) {
                            tLMethod_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                        }
                        if (j6 > 0) {
                            tLMethod_messages_searchGlobal2.max_date = (int) (j6 / 1000);
                        }
                        if (z6 && str5.equals(vp4Var.x) && !arrayList5.isEmpty()) {
                            qh7 qh7Var = (qh7) y50.g(i6, arrayList5);
                            tLMethod_messages_searchGlobal2.offset_id = qh7Var.i1();
                            tLMethod_messages_searchGlobal2.offset_rate = vp4Var.w;
                            tLMethod_messages_searchGlobal2.offset_peer = cq7.w1(i3).n1(qh7.F1(qh7Var.k.peer_id));
                        } else {
                            tLMethod_messages_searchGlobal2.offset_rate = 0;
                            tLMethod_messages_searchGlobal2.offset_id = 0;
                            tLMethod_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        }
                        tLMethod_messages_searchGlobal2.flags |= i6;
                        tLMethod_messages_searchGlobal2.folder_id = i4;
                        tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    }
                    final ArrayList arrayList8 = arrayList6;
                    vp4Var.x = str5;
                    vp4Var.y = str3;
                    final ArrayList arrayList9 = new ArrayList();
                    nq4.K1(vp4Var.x, arrayList9);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final int i9 = i;
                    final String str6 = str5;
                    final int i10 = i3;
                    final long j12 = j7;
                    connectionsManager.sendRequestTyped(tLMethod_messages_searchGlobal, new vwc() {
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
                                    qh7 qh7Var2 = new qh7(i11, messages_messages.messages.get(i12), false, true);
                                    qh7Var2.Y5(str7, true);
                                    arrayList10.add(qh7Var2);
                                }
                            }
                            final vp4 vp4Var2 = vp4.this;
                            final int i13 = i9;
                            final boolean z8 = z6;
                            final lq4 lq4Var3 = lq4Var2;
                            final long j13 = j8;
                            final long j14 = j12;
                            final ArrayList arrayList11 = arrayList8;
                            final ArrayList arrayList12 = arrayList9;
                            cn.g3(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.fp4.run():void");
                                }
                            });
                        }
                    });
                }
            };
            this.e = r0;
            cn.h3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 350L);
            hp4 hp4Var = this.o0;
            if (lq4Var == null) {
                hp4Var.setViewType(1);
                return;
            }
            byte b2 = lq4Var.d;
            if (b2 == 0) {
                if (!TextUtils.isEmpty(this.M)) {
                    hp4Var.setViewType(1);
                } else {
                    hp4Var.setViewType(2);
                }
            } else if (b2 == 1) {
                hp4Var.setViewType(3);
            } else if (b2 != 3 && b2 != 5) {
                if (b2 == 2) {
                    hp4Var.setViewType(5);
                }
            } else {
                hp4Var.setViewType(4);
            }
        }
    }

    public final void i(kp4 kp4Var, boolean z) {
        this.l0 = kp4Var;
        if (z && kp4Var != null) {
            ArrayList arrayList = this.g0;
            if (!arrayList.isEmpty()) {
                ((kn3) kp4Var).h(false, arrayList, this.h0, this.i0);
            }
        }
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.v0 = z;
        setPadding(0, i, 0, i2);
        ew ewVar = this.b;
        if (z) {
            ewVar.y1(0, i, 0, i2);
        } else {
            ewVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ewVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.v0 = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = yuc.w0;
        this.u0 = i;
        v28.f(i).b(this, v28.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.u0).n(this, v28.r4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tn9 tn9Var;
        byte b = this.s;
        byte b2 = 3;
        if (cn.S1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (tn9Var = this.d) == this.b0) {
            this.v0 = true;
            tn9Var.f();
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

    public void setBlurredBackgroundDrawableFactory(jo0 jo0Var) {
        mo0 mo0Var = new mo0(null);
        mo0Var.e = new a00((byte) 20);
        mo0Var.f(385875968, 402653183);
        mo0Var.e(385875968, 402653183);
        mo0Var.d(0, 0);
        mo0Var.f = 1.0f;
        mo0Var.h = 1.0f;
        lp4 lp4Var = this.q0;
        ho0 c = jo0Var.c(lp4Var, mo0Var, false);
        lp4Var.b = c;
        c.s(cn.M(11.5f));
        lp4Var.b.r(cn.M(5.0f));
    }

    public void setChatPreviewDelegate(oea oeaVar) {
        this.m0 = oeaVar;
    }

    public void setUiCallback(up4 up4Var) {
        this.s0 = up4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.t0 = z;
    }

    @Override
    public final void updateColors() {
        try {
            lp4 lp4Var = this.q0;
            if (lp4Var != null) {
                lp4Var.updateColors();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 0) {
            a();
        }
    }

    @Override
    public final void u0(float f, int i) {
    }
}
