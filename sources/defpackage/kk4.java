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
public final class kk4 extends FrameLayout implements bwb, nu7, za4 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public bl4 E;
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
    public final ck4 T;
    public final dk4 U;
    public final ik4 V;
    public final fk4 W;
    public final on0 a;
    public final hk4 a0;
    public final bv b;
    public final fk4 b0;
    public final gbb c;
    public final fk4 c0;
    public xe9 d;
    public final ArrayList d0;
    public tj4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final ow3 g0;
    public final SparseArray h;
    public final wj4 h0;
    public ak4 i0;
    public y4a j0;
    public final pa6 k0;
    public final xj4 l0;
    public final po m0;
    public final ArrayList n;
    public final bk4 n0;
    public final fy3 o0;
    public jk4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public kk4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new on0(0, this, r63.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new ck4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new ow3(this, (byte) 5);
        this.h0 = new wj4(this);
        this.m0 = new po((int[]) null);
        this.o0 = new fy3(this, (byte) 26);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        hxb.h(jwb.d6, null, this);
        bv bvVar = new bv((byte) 19, parentActivity, this);
        this.b = bvVar;
        bvVar.setOnItemClickListener(new u(this, (byte) 29));
        bvVar.setOnItemLongClickListener(new no6(this));
        pa6 pa6Var = new pa6();
        this.k0 = pa6Var;
        bvVar.setLayoutManager(pa6Var);
        xj4 xj4Var = new xj4((byte) 0, parentActivity, this);
        this.l0 = xj4Var;
        addView(xj4Var);
        addView(bvVar);
        bvVar.setSectionsType(2);
        bvVar.setSkipDrawSection(true);
        bvVar.setOnScrollListener(new yj4(this));
        bk4 bk4Var = new bk4(parentActivity);
        this.n0 = bk4Var;
        String u = jh6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(bk4Var.c, u)) {
            bk4Var.c = u;
            bk4Var.a.t(u, true, true);
        }
        addView(bk4Var, b1f.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new dk4(this);
        this.V = new ik4(this, getContext());
        this.W = new fk4(this, getContext(), 1);
        this.a0 = new hk4(this, getContext());
        this.b0 = new fk4(this, getContext(), 4);
        this.c0 = new fk4(this, getContext(), 2);
        gbb gbbVar = new gbb(parentActivity, xj4Var, 1, null);
        this.c = gbbVar;
        addView(gbbVar);
        bvVar.setEmptyView(gbbVar);
        gbbVar.setVisibility(8);
        a();
    }

    public static CharSequence b(ca7 ca7Var, boolean z) {
        return c(ca7Var, z, 0, null);
    }

    public static CharSequence c(ca7 ca7Var, boolean z, int i, TextPaint textPaint) {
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
        if (ca7Var != null && (message = ca7Var.k) != null) {
            if (ca7.b4(message)) {
                y89 c = z89.f(ca7Var.K1).c(ca7.J1(ca7Var.k));
                if (c != null) {
                    return c.b;
                }
                return "";
            }
            CharSequence charSequence = null;
            if (ca7Var.r4()) {
                if (ca7Var.b1) {
                    return jh6.M0(2131744834, null);
                }
                if (ca7Var.U0) {
                    return jh6.M0(2131744835, null);
                }
                return jh6.M0(2131744836, null);
            }
            SpannableStringBuilder[] spannableStringBuilderArr = t0;
            if (spannableStringBuilderArr[i] == null) {
                spannableStringBuilderArr[i] = new SpannableStringBuilder(">");
                if (i == 0) {
                    i2 = 2131230878;
                } else if (i == 1) {
                    i2 = 2131232239;
                } else if (i == 2) {
                    i2 = 2131232238;
                } else {
                    return "";
                }
                Drawable mutate = a.b.getDrawable(i2).mutate();
                if (i == 0) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                wo2 wo2Var = new wo2(i3, mutate);
                if (i == 1 || i == 2) {
                    wo2Var.I = 0.85f;
                }
                SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
                spannableStringBuilder.setSpan(wo2Var, 0, spannableStringBuilder.length(), 0);
            }
            TLRPC.Message message2 = ca7Var.k;
            if (message2.saved_peer_id != null) {
                if (ca7Var.Q1() >= 0) {
                    user2 = li7.s1(djc.t0).X1(Long.valueOf(ca7Var.Q1()));
                    chat = null;
                } else if (ca7Var.Q1() < 0) {
                    chat = li7.s1(djc.t0).M0(Long.valueOf(-ca7Var.Q1()));
                    user2 = null;
                    chat2 = null;
                } else {
                    user2 = null;
                    chat = null;
                }
                chat2 = chat;
            } else {
                if (message2.from_id.user_id != 0) {
                    user = li7.s1(djc.t0).X1(Long.valueOf(ca7Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if (ca7Var.k.from_id.chat_id != 0) {
                    chat = li7.s1(djc.t0).M0(Long.valueOf(ca7Var.k.peer_id.chat_id));
                } else {
                    chat = null;
                }
                if (chat == null) {
                    if (ca7Var.k.from_id.channel_id != 0) {
                        chat = li7.s1(djc.t0).M0(Long.valueOf(ca7Var.k.peer_id.channel_id));
                    } else {
                        chat = null;
                    }
                }
                if (ca7Var.k.peer_id.channel_id != 0) {
                    chat2 = li7.s1(djc.t0).M0(Long.valueOf(ca7Var.k.peer_id.channel_id));
                } else {
                    chat2 = null;
                }
                if (chat2 == null) {
                    if (ca7Var.k.peer_id.chat_id != 0) {
                        chat2 = li7.s1(djc.t0).M0(Long.valueOf(ca7Var.k.peer_id.chat_id));
                    } else {
                        chat2 = null;
                    }
                }
                if (!ve2.V(chat2) && !z) {
                    chat2 = null;
                }
                user2 = user;
            }
            if (user2 != null) {
                if (chat2 != null) {
                    CharSequence charSequence2 = chat2.title;
                    if (ve2.c0(chat2) && (f2 = li7.s1(djc.t0).j4.f(chat2.id, ca7.c2(ca7Var.K1, ca7Var.k, true, false))) != null) {
                        charSequence2 = zr4.k(f2, null, null);
                    }
                    if (textPaint == null) {
                        fontMetricsInt3 = null;
                    } else {
                        fontMetricsInt3 = textPaint.getFontMetricsInt();
                    }
                    CharSequence m = ay3.m(charSequence2, fontMetricsInt3, false, null, 0);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String k = rjc.k(user2, true);
                    if (textPaint == null) {
                        fontMetricsInt4 = null;
                    } else {
                        fontMetricsInt4 = textPaint.getFontMetricsInt();
                    }
                    spannableStringBuilder2.append(ay3.m(k, fontMetricsInt4, false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                    charSequence = spannableStringBuilder2;
                } else {
                    String r = rjc.r(user2);
                    if (textPaint == null) {
                        fontMetricsInt2 = null;
                    } else {
                        fontMetricsInt2 = textPaint.getFontMetricsInt();
                    }
                    charSequence = ay3.m(r, fontMetricsInt2, false, null, 0);
                }
            } else if (chat != null) {
                CharSequence charSequence3 = chat.title;
                if (ve2.c0(chat) && (f = li7.s1(djc.t0).j4.f(chat.id, ca7.c2(ca7Var.K1, ca7Var.k, true, false))) != null) {
                    charSequence3 = zr4.k(f, null, null);
                }
                if (textPaint == null) {
                    fontMetricsInt = null;
                } else {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                charSequence = ay3.m(charSequence3, fontMetricsInt, false, null, 0);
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
        bk4 bk4Var = this.n0;
        bk4Var.setTranslationY((1.0f - f) * (-am.M(24.0f)));
        bk4Var.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        bk4Var.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.e7));
        hashSet.add(Integer.valueOf(jwb.f7));
        hashSet.add(Integer.valueOf(jwb.k7));
        hashSet.add(Integer.valueOf(jwb.T8));
        hashSet.add(Integer.valueOf(jwb.c9));
        hashSet.add(Integer.valueOf(jwb.d9));
        hashSet.add(Integer.valueOf(jwb.C9));
        hashSet.add(Integer.valueOf(jwb.B9));
        hashSet.add(Integer.valueOf(jwb.z9));
        hashSet.add(Integer.valueOf(jwb.A9));
        hashSet.add(Integer.valueOf(jwb.y9));
        hashSet.add(Integer.valueOf(jwb.x9));
        hashSet.add(Integer.valueOf(jwb.w9));
        hashSet.add(Integer.valueOf(jwb.v9));
        hashSet.add(Integer.valueOf(jwb.u9));
        hashSet.add(Integer.valueOf(jwb.t9));
        hashSet.add(Integer.valueOf(jwb.s9));
        hashSet.add(Integer.valueOf(jwb.q9));
        hashSet.add(Integer.valueOf(jwb.p9));
        hashSet.add(Integer.valueOf(jwb.j9));
        hashSet.add(Integer.valueOf(jwb.m9));
        hashSet.add(Integer.valueOf(jwb.g9));
        hashSet.add(Integer.valueOf(jwb.i9));
        hashSet.add(Integer.valueOf(jwb.Z8));
        hashSet.add(Integer.valueOf(jwb.X8));
        hashSet.add(Integer.valueOf(jwb.b9));
        hashSet.add(Integer.valueOf(jwb.a9));
        hashSet.add(Integer.valueOf(jwb.W8));
        hashSet.add(Integer.valueOf(jwb.V8));
        hashSet.add(Integer.valueOf(jwb.U8));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.yi));
        hashSet.add(Integer.valueOf(jwb.zi));
        hashSet.add(Integer.valueOf(jwb.K6));
        hashSet.add(Integer.valueOf(jwb.J6));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.qj));
        hashSet.add(Integer.valueOf(jwb.xi));
        hashSet.add(Integer.valueOf(jwb.A6));
    }

    public final void d(java.util.ArrayList r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk4.d(java.util.ArrayList, long):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.n4) {
            bv bvVar = this.b;
            int childCount = bvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (bvVar.getChildAt(i3) instanceof xh3) {
                    ((xh3) bvVar.getChildAt(i3)).i0(0, true);
                }
                bvVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, ca7 ca7Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        if (ca7Var != null) {
            if (this.p0.U()) {
                this.p0.r(ca7Var, view, i2);
            } else if (view instanceof xh3) {
                this.p0.H(ca7Var);
            } else {
                byte b = this.E.d;
                wj4 wj4Var = this.h0;
                ArrayList arrayList = this.f;
                String str2 = null;
                e eVar = this.M;
                if (b == 0) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, wj4Var);
                    this.S = PhotoViewer.r0().c;
                } else if (b != 3 && b != 5) {
                    if (b == 1) {
                        if (view instanceof wma) {
                            wma wmaVar = (wma) view;
                            TLRPC.Document F0 = ca7Var.F0();
                            if (wmaVar.H) {
                                if (ca7Var.x()) {
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    int indexOf = arrayList.indexOf(ca7Var);
                                    if (indexOf < 0) {
                                        ArrayList t = ah4.t(ca7Var);
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        PhotoViewer.r0().n1(t, 0, 0L, 0L, 0L, wj4Var);
                                        this.S = PhotoViewer.r0().c;
                                        return;
                                    }
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, wj4Var);
                                    this.S = PhotoViewer.r0().c;
                                    return;
                                }
                                am.t2(ca7Var, this.L, eVar);
                            } else if (!wmaVar.G) {
                                ca7 message = wmaVar.getMessage();
                                message.P = true;
                                gf4.H(k5.a(djc.t0).a).Z(F0, message, 0, 0);
                                wmaVar.f(true);
                            } else {
                                gf4.H(k5.a(djc.t0).a).g(F0);
                                wmaVar.f(true);
                            }
                        }
                    } else if (b == 2) {
                        try {
                            TLRPC.MessageMedia messageMedia = ca7Var.k.media;
                            if (messageMedia != null) {
                                webPage = messageMedia.webpage;
                            } else {
                                webPage = null;
                            }
                            if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(ca7Var) == null) {
                                        eVar.createArticleViewer(false).L(ca7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str3 = webPage.embed_url;
                                if (str3 != null && str3.length() != 0) {
                                    tx3.D0(this.M, ca7Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                ArrayList arrayList2 = ((zma) view).F;
                                if (arrayList2.size() > 0) {
                                    str2 = ((CharSequence) arrayList2.get(0)).toString();
                                }
                                str = str2;
                            }
                            if (str != null) {
                                g(str);
                            }
                        } catch (Exception e) {
                            lf4.g(e, true);
                        }
                    }
                } else if (view instanceof rma) {
                    ((rma) view).a();
                }
            }
        }
    }

    public final void f(ca7 ca7Var, View view, int i) {
        if (!this.p0.U()) {
            this.p0.j();
        }
        if (this.p0.U()) {
            this.p0.r(ca7Var, view, i);
        }
    }

    public final void g(String str) {
        if (am.G3(str)) {
            ck.n0(this.M, str, true, true);
        } else {
            v11.u(this.L, str);
        }
    }

    public ArrayList<jxb> getThemeDescriptions() {
        ArrayList<jxb> arrayList = new ArrayList<>();
        arrayList.add(new jxb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.h5));
        arrayList.add(new jxb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.a7));
        int i = jwb.i7;
        bv bvVar = this.b;
        arrayList.add(new jxb(bvVar, 8192, new Class[]{wma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i));
        int i2 = jwb.k7;
        arrayList.add(new jxb(bvVar, 16384, new Class[]{wma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(bvVar, 8, new Class[]{wma.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (ixb) null, jwb.oj));
        arrayList.add(new jxb(bvVar, 0, new Class[]{og6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ixb) null, jwb.h6));
        arrayList.add(new jxb(bvVar, 8192, new Class[]{rma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(bvVar, 16384, new Class[]{rma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(bvVar, 8192, new Class[]{zma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(bvVar, 16384, new Class[]{zma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i2));
        gbb gbbVar = this.c;
        arrayList.add(new jxb(gbbVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.G6));
        arrayList.add(new jxb(gbbVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.y6));
        return arrayList;
    }

    public final void h(final long j, final long j2, final long j3, final long j4, final bl4 bl4Var, final boolean z, String str, boolean z2) {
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
        if (bl4Var == null) {
            b = -1;
        } else {
            b = bl4Var.d;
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
        this.E = bl4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        tj4 tj4Var = this.e;
        if (tj4Var != null) {
            am.r(tj4Var);
        }
        ow3 ow3Var = this.g0;
        am.r(ow3Var);
        if (!z3 || !z2) {
            ArrayList arrayList2 = this.e0;
            final boolean z5 = z3;
            ArrayList arrayList3 = this.d0;
            gbb gbbVar = this.c;
            ArrayList arrayList4 = this.f;
            long j5 = 0;
            if (!z4 && (bl4Var != null || j2 != 0 || j != 0 || j3 != 0 || j4 != 0)) {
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
                gbbVar.setVisibility(0);
                xe9 xe9Var = this.d;
                if (xe9Var != null) {
                    xe9Var.f();
                }
                this.Q++;
                bv bvVar = this.b;
                if (bvVar.getPinnedHeader() != null) {
                    arrayList = arrayList4;
                    bvVar.getPinnedHeader().setAlpha(0.0f);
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
            xe9 xe9Var2 = this.d;
            if (xe9Var2 != null) {
                xe9Var2.f();
            }
            if (!z5) {
                ow3Var.run();
                gbbVar.e(true, !z2);
            }
            if (TextUtils.isEmpty(str2)) {
                arrayList2.clear();
                arrayList3.clear();
                ak4 ak4Var = this.i0;
                if (ak4Var != null) {
                    ((gj3) ak4Var).i(false, null, null, false);
                }
            }
            final int i = this.Q + 1;
            this.Q = i;
            final int i2 = djc.t0;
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
                    final kk4 kk4Var = kk4.this;
                    ArrayList arrayList5 = kk4Var.f;
                    final long j8 = j;
                    int i7 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                    long j9 = j2;
                    String str5 = str2;
                    final bl4 bl4Var2 = bl4Var;
                    int i8 = i2;
                    long j10 = j3;
                    long j11 = j4;
                    final boolean z6 = z5;
                    ArrayList arrayList6 = null;
                    if (i7 != 0 && j9 == 0) {
                        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                        tL_messages_search.q = str5;
                        tL_messages_search.limit = 20;
                        if (bl4Var2 == null) {
                            messagesFilter2 = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter2 = bl4Var2.e;
                        }
                        tL_messages_search.filter = messagesFilter2;
                        tL_messages_search.peer = li7.s1(k5.a(i8).a).j1(j8);
                        if (j10 > 0) {
                            tL_messages_search.min_date = (int) (j10 / 1000);
                        }
                        if (j11 > 0) {
                            tL_messages_search.max_date = (int) (j11 / 1000);
                        }
                        if (z6) {
                            str5 = str5;
                            if (str5.equals(kk4Var.x) && !arrayList5.isEmpty()) {
                                tL_messages_search.offset_id = ((ca7) j10.g(1, arrayList5)).f1();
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
                            zk7.a0(i8).N0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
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
                        if (bl4Var2 == null) {
                            messagesFilter = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter = bl4Var2.e;
                        }
                        tL_messages_searchGlobal2.filter = messagesFilter;
                        tL_messages_searchGlobal2.community = li7.s1(i3).h1(j9);
                        if (j7 > 0) {
                            tL_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                        }
                        if (j6 > 0) {
                            tL_messages_searchGlobal2.max_date = (int) (j6 / 1000);
                        }
                        if (z6 && str5.equals(kk4Var.x) && !arrayList5.isEmpty()) {
                            ca7 ca7Var = (ca7) j10.g(i6, arrayList5);
                            tL_messages_searchGlobal2.offset_id = ca7Var.f1();
                            tL_messages_searchGlobal2.offset_rate = kk4Var.w;
                            tL_messages_searchGlobal2.offset_peer = li7.s1(i3).j1(ca7.C1(ca7Var.k.peer_id));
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
                    kk4Var.x = str5;
                    kk4Var.y = str3;
                    final ArrayList arrayList9 = new ArrayList();
                    dl4.I1(kk4Var.x, arrayList9);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final int i9 = i;
                    final String str6 = str5;
                    final int i10 = i3;
                    final long j12 = j7;
                    connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new qkc() {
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
                                    ca7 ca7Var2 = new ca7(i11, messages_messages.messages.get(i12), false, true);
                                    ca7Var2.M5(str7, true);
                                    arrayList10.add(ca7Var2);
                                }
                            }
                            final kk4 kk4Var2 = kk4.this;
                            final int i13 = i9;
                            final boolean z8 = z6;
                            final bl4 bl4Var3 = bl4Var2;
                            final long j13 = j8;
                            final long j14 = j12;
                            final ArrayList arrayList11 = arrayList8;
                            final ArrayList arrayList12 = arrayList9;
                            am.f3(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.vj4.run():void");
                                }
                            });
                        }
                    });
                }
            };
            this.e = r0;
            am.g3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 350L);
            xj4 xj4Var = this.l0;
            if (bl4Var == null) {
                xj4Var.setViewType(1);
                return;
            }
            byte b2 = bl4Var.d;
            if (b2 == 0) {
                if (!TextUtils.isEmpty(this.J)) {
                    xj4Var.setViewType(1);
                } else {
                    xj4Var.setViewType(2);
                }
            } else if (b2 == 1) {
                xj4Var.setViewType(3);
            } else if (b2 != 3 && b2 != 5) {
                if (b2 == 2) {
                    xj4Var.setViewType(5);
                }
            } else {
                xj4Var.setViewType(4);
            }
        }
    }

    public final void i(ak4 ak4Var, boolean z) {
        this.i0 = ak4Var;
        if (z && ak4Var != null) {
            ArrayList arrayList = this.d0;
            if (!arrayList.isEmpty()) {
                ((gj3) ak4Var).i(false, arrayList, this.e0, this.f0);
            }
        }
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        bv bvVar = this.b;
        if (z) {
            bvVar.x1(0, i, 0, i2);
        } else {
            bvVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bvVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.s0 = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = djc.t0;
        this.r0 = i;
        ru7.f(i).b(this, ru7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.r0).n(this, ru7.n4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        xe9 xe9Var;
        byte b = this.s;
        byte b2 = 3;
        if (am.R1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (xe9Var = this.d) == this.V) {
            this.s0 = true;
            xe9Var.f();
            this.s0 = false;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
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

    public void setBlurredBackgroundDrawableFactory(tm0 tm0Var) {
        xm0 xm0Var = new xm0(null);
        xm0Var.e = new f10((byte) 17);
        xm0Var.d(385875968, 402653183);
        xm0Var.c(385875968, 402653183);
        xm0Var.b(0, 0);
        xm0Var.f = 1.0f;
        xm0Var.h = 1.0f;
        bk4 bk4Var = this.n0;
        rm0 c = tm0Var.c(bk4Var, xm0Var, false);
        bk4Var.b = c;
        c.s(am.M(11.5f));
        bk4Var.b.r(am.M(5.0f));
    }

    public void setChatPreviewDelegate(y4a y4aVar) {
        this.j0 = y4aVar;
    }

    public void setUiCallback(jk4 jk4Var) {
        this.p0 = jk4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override
    public final void updateColors() {
        try {
            bk4 bk4Var = this.n0;
            if (bk4Var != null) {
                bk4Var.updateColors();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void I(float f, int i) {
    }
}
