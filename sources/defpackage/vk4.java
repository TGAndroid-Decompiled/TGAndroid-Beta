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
public final class vk4 extends FrameLayout implements h0c, tw7, nb4 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public ml4 E;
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
    public final nk4 T;
    public final ok4 U;
    public final tk4 V;
    public final qk4 W;
    public final mn0 a;
    public final sk4 a0;
    public final cv b;
    public final qk4 b0;
    public final teb c;
    public final qk4 c0;
    public ai9 d;
    public final ArrayList d0;
    public ek4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final gx3 g0;
    public final SparseArray h;
    public final hk4 h0;
    public lk4 i0;
    public e8a j0;
    public final cc6 k0;
    public final ik4 l0;
    public final qo m0;
    public final ArrayList n;
    public final mk4 n0;
    public final nz3 o0;
    public uk4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public vk4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new mn0(0, this, a73.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new nk4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new gx3(this, (byte) 5);
        this.h0 = new hk4(this);
        this.m0 = new qo((int[]) null);
        this.o0 = new nz3(this, (byte) 24);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        r1c.h(p0c.X5, null, this);
        cv cvVar = new cv((byte) 19, parentActivity, this);
        this.b = cvVar;
        cvVar.setOnItemClickListener(new u(this, (byte) 29));
        cvVar.setOnItemLongClickListener(new zd3(this));
        cc6 cc6Var = new cc6();
        this.k0 = cc6Var;
        cvVar.setLayoutManager(cc6Var);
        ik4 ik4Var = new ik4((byte) 0, parentActivity, this);
        this.l0 = ik4Var;
        addView(ik4Var);
        addView(cvVar);
        cvVar.setSectionsType(2);
        cvVar.setSkipDrawSection(true);
        cvVar.setOnScrollListener(new jk4(this));
        mk4 mk4Var = new mk4(parentActivity);
        this.n0 = mk4Var;
        String u = wi6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(mk4Var.c, u)) {
            mk4Var.c = u;
            mk4Var.a.t(u, true, true);
        }
        addView(mk4Var, o6f.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new ok4(this);
        this.V = new tk4(this, getContext());
        this.W = new qk4(this, getContext(), 1);
        this.a0 = new sk4(this, getContext());
        this.b0 = new qk4(this, getContext(), 4);
        this.c0 = new qk4(this, getContext(), 2);
        teb tebVar = new teb(parentActivity, ik4Var, 1, null);
        this.c = tebVar;
        addView(tebVar);
        cvVar.setEmptyView(tebVar);
        tebVar.setVisibility(8);
        a();
    }

    public static CharSequence b(fc7 fc7Var, boolean z) {
        return c(fc7Var, z, 0, null);
    }

    public static CharSequence c(fc7 fc7Var, boolean z, int i, TextPaint textPaint) {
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
        if (fc7Var != null && (message = fc7Var.k) != null) {
            if (fc7.k4(message)) {
                ac9 c = bc9.f(fc7Var.K1).c(fc7.M1(fc7Var.k));
                if (c != null) {
                    return c.b;
                }
                return "";
            }
            CharSequence charSequence = null;
            if (fc7Var.A4()) {
                if (fc7Var.b1) {
                    return wi6.M0(2131744739, null);
                }
                if (fc7Var.U0) {
                    return wi6.M0(2131744740, null);
                }
                return wi6.M0(2131744741, null);
            }
            SpannableStringBuilder[] spannableStringBuilderArr = t0;
            if (spannableStringBuilderArr[i] == null) {
                spannableStringBuilderArr[i] = new SpannableStringBuilder(">");
                if (i == 0) {
                    i2 = 2131230878;
                } else if (i == 1) {
                    i2 = 2131232243;
                } else if (i == 2) {
                    i2 = 2131232242;
                } else {
                    return "";
                }
                Drawable mutate = a.b.getDrawable(i2).mutate();
                if (i == 0) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                gp2 gp2Var = new gp2(i3, mutate);
                if (i == 1 || i == 2) {
                    gp2Var.I = 0.85f;
                }
                SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
                spannableStringBuilder.setSpan(gp2Var, 0, spannableStringBuilder.length(), 0);
            }
            TLRPC.Message message2 = fc7Var.k;
            if (message2.saved_peer_id != null) {
                if (fc7Var.T1() >= 0) {
                    user2 = pk7.u1(znc.t0).Z1(Long.valueOf(fc7Var.T1()));
                    chat = null;
                } else if (fc7Var.T1() < 0) {
                    chat = pk7.u1(znc.t0).M0(Long.valueOf(-fc7Var.T1()));
                    user2 = null;
                    chat2 = null;
                } else {
                    user2 = null;
                    chat = null;
                }
                chat2 = chat;
            } else {
                if (message2.from_id.user_id != 0) {
                    user = pk7.u1(znc.t0).Z1(Long.valueOf(fc7Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if (fc7Var.k.from_id.chat_id != 0) {
                    chat = pk7.u1(znc.t0).M0(Long.valueOf(fc7Var.k.peer_id.chat_id));
                } else {
                    chat = null;
                }
                if (chat == null) {
                    if (fc7Var.k.from_id.channel_id != 0) {
                        chat = pk7.u1(znc.t0).M0(Long.valueOf(fc7Var.k.peer_id.channel_id));
                    } else {
                        chat = null;
                    }
                }
                if (fc7Var.k.peer_id.channel_id != 0) {
                    chat2 = pk7.u1(znc.t0).M0(Long.valueOf(fc7Var.k.peer_id.channel_id));
                } else {
                    chat2 = null;
                }
                if (chat2 == null) {
                    if (fc7Var.k.peer_id.chat_id != 0) {
                        chat2 = pk7.u1(znc.t0).M0(Long.valueOf(fc7Var.k.peer_id.chat_id));
                    } else {
                        chat2 = null;
                    }
                }
                if (!bf2.V(chat2) && !z) {
                    chat2 = null;
                }
                user2 = user;
            }
            if (user2 != null) {
                if (chat2 != null) {
                    CharSequence charSequence2 = chat2.title;
                    if (bf2.c0(chat2) && (g2 = pk7.u1(znc.t0).j4.g(chat2.id, fc7.f2(fc7Var.K1, fc7Var.k, true, false))) != null) {
                        charSequence2 = ps4.j(g2, null, null);
                    }
                    if (textPaint == null) {
                        fontMetricsInt3 = null;
                    } else {
                        fontMetricsInt3 = textPaint.getFontMetricsInt();
                    }
                    CharSequence m = sy3.m(charSequence2, fontMetricsInt3, false, null, 0);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String k = moc.k(user2, true);
                    if (textPaint == null) {
                        fontMetricsInt4 = null;
                    } else {
                        fontMetricsInt4 = textPaint.getFontMetricsInt();
                    }
                    spannableStringBuilder2.append(sy3.m(k, fontMetricsInt4, false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                    charSequence = spannableStringBuilder2;
                } else {
                    String r = moc.r(user2);
                    if (textPaint == null) {
                        fontMetricsInt2 = null;
                    } else {
                        fontMetricsInt2 = textPaint.getFontMetricsInt();
                    }
                    charSequence = sy3.m(r, fontMetricsInt2, false, null, 0);
                }
            } else if (chat != null) {
                CharSequence charSequence3 = chat.title;
                if (bf2.c0(chat) && (g = pk7.u1(znc.t0).j4.g(chat.id, fc7.f2(fc7Var.K1, fc7Var.k, true, false))) != null) {
                    charSequence3 = ps4.j(g, null, null);
                }
                if (textPaint == null) {
                    fontMetricsInt = null;
                } else {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                charSequence = sy3.m(charSequence3, fontMetricsInt, false, null, 0);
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
        mk4 mk4Var = this.n0;
        mk4Var.setTranslationY((1.0f - f) * (-bm.M(24.0f)));
        mk4Var.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        mk4Var.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.Y6));
        hashSet.add(Integer.valueOf(p0c.Z6));
        hashSet.add(Integer.valueOf(p0c.e7));
        hashSet.add(Integer.valueOf(p0c.N8));
        hashSet.add(Integer.valueOf(p0c.W8));
        hashSet.add(Integer.valueOf(p0c.X8));
        hashSet.add(Integer.valueOf(p0c.w9));
        hashSet.add(Integer.valueOf(p0c.v9));
        hashSet.add(Integer.valueOf(p0c.t9));
        hashSet.add(Integer.valueOf(p0c.u9));
        hashSet.add(Integer.valueOf(p0c.s9));
        hashSet.add(Integer.valueOf(p0c.r9));
        hashSet.add(Integer.valueOf(p0c.q9));
        hashSet.add(Integer.valueOf(p0c.p9));
        hashSet.add(Integer.valueOf(p0c.o9));
        hashSet.add(Integer.valueOf(p0c.n9));
        hashSet.add(Integer.valueOf(p0c.m9));
        hashSet.add(Integer.valueOf(p0c.k9));
        hashSet.add(Integer.valueOf(p0c.j9));
        hashSet.add(Integer.valueOf(p0c.d9));
        hashSet.add(Integer.valueOf(p0c.g9));
        hashSet.add(Integer.valueOf(p0c.a9));
        hashSet.add(Integer.valueOf(p0c.c9));
        hashSet.add(Integer.valueOf(p0c.T8));
        hashSet.add(Integer.valueOf(p0c.R8));
        hashSet.add(Integer.valueOf(p0c.V8));
        hashSet.add(Integer.valueOf(p0c.U8));
        hashSet.add(Integer.valueOf(p0c.Q8));
        hashSet.add(Integer.valueOf(p0c.P8));
        hashSet.add(Integer.valueOf(p0c.O8));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.si));
        hashSet.add(Integer.valueOf(p0c.ti));
        hashSet.add(Integer.valueOf(p0c.E6));
        hashSet.add(Integer.valueOf(p0c.D6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.kj));
        hashSet.add(Integer.valueOf(p0c.ri));
        hashSet.add(Integer.valueOf(p0c.u6));
    }

    public final void d(java.util.ArrayList r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk4.d(java.util.ArrayList, long):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.q4) {
            cv cvVar = this.b;
            int childCount = cvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (cvVar.getChildAt(i3) instanceof ii3) {
                    ((ii3) cvVar.getChildAt(i3)).h0(0, true);
                }
                cvVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, fc7 fc7Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        if (fc7Var != null) {
            if (this.p0.m()) {
                this.p0.f(fc7Var, view, i2);
            } else if (view instanceof ii3) {
                this.p0.h(fc7Var);
            } else {
                byte b = this.E.d;
                hk4 hk4Var = this.h0;
                ArrayList arrayList = this.f;
                String str2 = null;
                e eVar = this.M;
                if (b == 0) {
                    PhotoViewer.s0().U1(null, eVar, null);
                    PhotoViewer.s0().o1(arrayList, i, 0L, 0L, 0L, hk4Var);
                    this.S = PhotoViewer.s0().c;
                } else if (b != 3 && b != 5) {
                    if (b == 1) {
                        if (view instanceof jqa) {
                            jqa jqaVar = (jqa) view;
                            TLRPC.Document I0 = fc7Var.I0();
                            if (jqaVar.H) {
                                if (fc7Var.x()) {
                                    PhotoViewer.s0().U1(null, eVar, null);
                                    int indexOf = arrayList.indexOf(fc7Var);
                                    if (indexOf < 0) {
                                        ArrayList t = ho4.t(fc7Var);
                                        PhotoViewer.s0().U1(null, eVar, null);
                                        PhotoViewer.s0().o1(t, 0, 0L, 0L, 0L, hk4Var);
                                        this.S = PhotoViewer.s0().c;
                                        return;
                                    }
                                    PhotoViewer.s0().U1(null, eVar, null);
                                    PhotoViewer.s0().o1(arrayList, indexOf, 0L, 0L, 0L, hk4Var);
                                    this.S = PhotoViewer.s0().c;
                                    return;
                                }
                                bm.u2(fc7Var, this.L, eVar);
                            } else if (!jqaVar.G) {
                                fc7 message = jqaVar.getMessage();
                                message.P = true;
                                uf4.I(k5.a(znc.t0).a).a0(I0, message, 0, 0);
                                jqaVar.f(true);
                            } else {
                                uf4.I(k5.a(znc.t0).a).g(I0);
                                jqaVar.f(true);
                            }
                        }
                    } else if (b == 2) {
                        try {
                            TLRPC.MessageMedia messageMedia = fc7Var.k.media;
                            if (messageMedia != null) {
                                webPage = messageMedia.webpage;
                            } else {
                                webPage = null;
                            }
                            if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.L1;
                                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.L1.P().k(fc7Var) == null) {
                                        eVar.createArticleViewer(false).L(fc7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str3 = webPage.embed_url;
                                if (str3 != null && str3.length() != 0) {
                                    ly3.E0(this.M, fc7Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                ArrayList arrayList2 = ((mqa) view).F;
                                if (arrayList2.size() > 0) {
                                    str2 = ((CharSequence) arrayList2.get(0)).toString();
                                }
                                str = str2;
                            }
                            if (str != null) {
                                g(str);
                            }
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                    }
                } else if (view instanceof fqa) {
                    ((fqa) view).a();
                }
            }
        }
    }

    public final void f(fc7 fc7Var, View view, int i) {
        if (!this.p0.m()) {
            this.p0.c();
        }
        if (this.p0.m()) {
            this.p0.f(fc7Var, view, i);
        }
    }

    public final void g(String str) {
        if (bm.H3(str)) {
            dk.n0(this.M, str, true, true);
        } else {
            s11.u(this.L, str);
        }
    }

    public ArrayList<t1c> getThemeDescriptions() {
        ArrayList<t1c> arrayList = new ArrayList<>();
        arrayList.add(new t1c(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b5));
        arrayList.add(new t1c(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.U6));
        int i = p0c.c7;
        cv cvVar = this.b;
        arrayList.add(new t1c(cvVar, 8192, new Class[]{jqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i));
        int i2 = p0c.e7;
        arrayList.add(new t1c(cvVar, 16384, new Class[]{jqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(cvVar, 8, new Class[]{jqa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (s1c) null, p0c.ij));
        arrayList.add(new t1c(cvVar, 0, new Class[]{bi6.class}, new String[]{"progressBar"}, (Drawable[]) null, (s1c) null, p0c.b6));
        arrayList.add(new t1c(cvVar, 8192, new Class[]{fqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(cvVar, 16384, new Class[]{fqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(cvVar, 8192, new Class[]{mqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(cvVar, 16384, new Class[]{mqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i2));
        teb tebVar = this.c;
        arrayList.add(new t1c(tebVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.A6));
        arrayList.add(new t1c(tebVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.s6));
        return arrayList;
    }

    public final void h(final long j, final long j2, final long j3, final long j4, final ml4 ml4Var, final boolean z, String str, boolean z2) {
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
        if (ml4Var == null) {
            b = -1;
        } else {
            b = ml4Var.d;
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
        this.E = ml4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        ek4 ek4Var = this.e;
        if (ek4Var != null) {
            bm.r(ek4Var);
        }
        gx3 gx3Var = this.g0;
        bm.r(gx3Var);
        if (!z3 || !z2) {
            ArrayList arrayList2 = this.e0;
            final boolean z5 = z3;
            ArrayList arrayList3 = this.d0;
            teb tebVar = this.c;
            ArrayList arrayList4 = this.f;
            long j5 = 0;
            if (!z4 && (ml4Var != null || j2 != 0 || j != 0 || j3 != 0 || j4 != 0)) {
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
                tebVar.setVisibility(0);
                ai9 ai9Var = this.d;
                if (ai9Var != null) {
                    ai9Var.f();
                }
                this.Q++;
                cv cvVar = this.b;
                if (cvVar.getPinnedHeader() != null) {
                    arrayList = arrayList4;
                    cvVar.getPinnedHeader().setAlpha(0.0f);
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
            ai9 ai9Var2 = this.d;
            if (ai9Var2 != null) {
                ai9Var2.f();
            }
            if (!z5) {
                gx3Var.run();
                tebVar.e(true, !z2);
            }
            if (TextUtils.isEmpty(str2)) {
                arrayList2.clear();
                arrayList3.clear();
                lk4 lk4Var = this.i0;
                if (lk4Var != null) {
                    ((sj3) lk4Var).h(false, null, null, false);
                }
            }
            final int i = this.Q + 1;
            this.Q = i;
            final int i2 = znc.t0;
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
                    final vk4 vk4Var = vk4.this;
                    ArrayList arrayList5 = vk4Var.f;
                    final long j8 = j;
                    int i7 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                    long j9 = j2;
                    String str5 = str2;
                    final ml4 ml4Var2 = ml4Var;
                    int i8 = i2;
                    long j10 = j3;
                    long j11 = j4;
                    final boolean z6 = z5;
                    ArrayList arrayList6 = null;
                    if (i7 != 0 && j9 == 0) {
                        TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
                        tLMethod_messages_search.q = str5;
                        tLMethod_messages_search.limit = 20;
                        if (ml4Var2 == null) {
                            messagesFilter2 = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter2 = ml4Var2.e;
                        }
                        tLMethod_messages_search.filter = messagesFilter2;
                        tLMethod_messages_search.peer = pk7.u1(k5.a(i8).a).l1(j8);
                        if (j10 > 0) {
                            tLMethod_messages_search.min_date = (int) (j10 / 1000);
                        }
                        if (j11 > 0) {
                            tLMethod_messages_search.max_date = (int) (j11 / 1000);
                        }
                        if (z6) {
                            str5 = str5;
                            if (str5.equals(vk4Var.x) && !arrayList5.isEmpty()) {
                                tLMethod_messages_search.offset_id = ((fc7) o40.h(1, arrayList5)).i1();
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
                            en7.a0(i8).P0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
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
                        if (ml4Var2 == null) {
                            messagesFilter = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter = ml4Var2.e;
                        }
                        tLMethod_messages_searchGlobal2.filter = messagesFilter;
                        tLMethod_messages_searchGlobal2.community = pk7.u1(i3).h1(j9);
                        if (j7 > 0) {
                            tLMethod_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                        }
                        if (j6 > 0) {
                            tLMethod_messages_searchGlobal2.max_date = (int) (j6 / 1000);
                        }
                        if (z6 && str5.equals(vk4Var.x) && !arrayList5.isEmpty()) {
                            fc7 fc7Var = (fc7) o40.h(i6, arrayList5);
                            tLMethod_messages_searchGlobal2.offset_id = fc7Var.i1();
                            tLMethod_messages_searchGlobal2.offset_rate = vk4Var.w;
                            tLMethod_messages_searchGlobal2.offset_peer = pk7.u1(i3).l1(fc7.F1(fc7Var.k.peer_id));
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
                    vk4Var.x = str5;
                    vk4Var.y = str3;
                    final ArrayList arrayList9 = new ArrayList();
                    ol4.J1(vk4Var.x, arrayList9);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final int i9 = i;
                    final String str6 = str5;
                    final int i10 = i3;
                    final long j12 = j7;
                    connectionsManager.sendRequestTyped(tLMethod_messages_searchGlobal, new vpc() {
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
                                    fc7 fc7Var2 = new fc7(i11, messages_messages.messages.get(i12), false, true);
                                    fc7Var2.W5(str7, true);
                                    arrayList10.add(fc7Var2);
                                }
                            }
                            final vk4 vk4Var2 = vk4.this;
                            final int i13 = i9;
                            final boolean z8 = z6;
                            final ml4 ml4Var3 = ml4Var2;
                            final long j13 = j8;
                            final long j14 = j12;
                            final ArrayList arrayList11 = arrayList8;
                            final ArrayList arrayList12 = arrayList9;
                            bm.g3(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.gk4.run():void");
                                }
                            });
                        }
                    });
                }
            };
            this.e = r0;
            bm.h3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 350L);
            ik4 ik4Var = this.l0;
            if (ml4Var == null) {
                ik4Var.setViewType(1);
                return;
            }
            byte b2 = ml4Var.d;
            if (b2 == 0) {
                if (!TextUtils.isEmpty(this.J)) {
                    ik4Var.setViewType(1);
                } else {
                    ik4Var.setViewType(2);
                }
            } else if (b2 == 1) {
                ik4Var.setViewType(3);
            } else if (b2 != 3 && b2 != 5) {
                if (b2 == 2) {
                    ik4Var.setViewType(5);
                }
            } else {
                ik4Var.setViewType(4);
            }
        }
    }

    public final void i(lk4 lk4Var, boolean z) {
        this.i0 = lk4Var;
        if (z && lk4Var != null) {
            ArrayList arrayList = this.d0;
            if (!arrayList.isEmpty()) {
                ((sj3) lk4Var).h(false, arrayList, this.e0, this.f0);
            }
        }
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        cv cvVar = this.b;
        if (z) {
            cvVar.y1(0, i, 0, i2);
        } else {
            cvVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cvVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.s0 = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = znc.t0;
        this.r0 = i;
        xw7.f(i).b(this, xw7.q4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.r0).n(this, xw7.q4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ai9 ai9Var;
        byte b = this.s;
        byte b2 = 3;
        if (bm.S1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (ai9Var = this.d) == this.V) {
            this.s0 = true;
            ai9Var.f();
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

    public void setBlurredBackgroundDrawableFactory(sm0 sm0Var) {
        vm0 vm0Var = new vm0(null);
        vm0Var.e = new sz((byte) 18);
        vm0Var.f(385875968, 402653183);
        vm0Var.e(385875968, 402653183);
        vm0Var.d(0, 0);
        vm0Var.f = 1.0f;
        vm0Var.h = 1.0f;
        mk4 mk4Var = this.n0;
        qm0 c = sm0Var.c(mk4Var, vm0Var, false);
        mk4Var.b = c;
        c.s(bm.M(11.5f));
        mk4Var.b.r(bm.M(5.0f));
    }

    public void setChatPreviewDelegate(e8a e8aVar) {
        this.j0 = e8aVar;
    }

    public void setUiCallback(uk4 uk4Var) {
        this.p0 = uk4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override
    public final void updateColors() {
        try {
            mk4 mk4Var = this.n0;
            if (mk4Var != null) {
                mk4Var.updateColors();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            a();
        }
    }

    @Override
    public final void o0(float f, int i) {
    }
}
