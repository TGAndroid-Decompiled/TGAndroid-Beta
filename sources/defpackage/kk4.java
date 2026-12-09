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
public final class kk4 extends FrameLayout implements fwb, zu7, ab4 {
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
    public final nn0 a;
    public final hk4 a0;
    public final cv b;
    public final fk4 b0;
    public final kbb c;
    public final fk4 c0;
    public gf9 d;
    public final ArrayList d0;
    public tj4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final qw3 g0;
    public final SparseArray h;
    public final wj4 h0;
    public ak4 i0;
    public g5a j0;
    public final ra6 k0;
    public final xj4 l0;
    public final po m0;
    public final ArrayList n;
    public final bk4 n0;
    public final ux3 o0;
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
        this.a = new nn0(0, this, t63.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new ck4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new qw3(this, (byte) 5);
        this.h0 = new wj4(this);
        this.m0 = new po((int[]) null);
        this.o0 = new ux3(this, (byte) 28);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        lxb.h(nwb.d6, null, this);
        cv cvVar = new cv((byte) 19, parentActivity, this);
        this.b = cvVar;
        cvVar.setOnItemClickListener(new u(this, (byte) 29));
        cvVar.setOnItemLongClickListener(new a55(this, (byte) 27));
        ra6 ra6Var = new ra6();
        this.k0 = ra6Var;
        cvVar.setLayoutManager(ra6Var);
        xj4 xj4Var = new xj4((byte) 0, parentActivity, this);
        this.l0 = xj4Var;
        addView(xj4Var);
        addView(cvVar);
        cvVar.setSectionsType(2);
        cvVar.setSkipDrawSection(true);
        cvVar.setOnScrollListener(new yj4(this));
        bk4 bk4Var = new bk4(parentActivity);
        this.n0 = bk4Var;
        String u = kh6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(bk4Var.c, u)) {
            bk4Var.c = u;
            bk4Var.a.t(u, true, true);
        }
        addView(bk4Var, k1f.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new dk4(this);
        this.V = new ik4(this, getContext());
        this.W = new fk4(this, getContext(), 1);
        this.a0 = new hk4(this, getContext());
        this.b0 = new fk4(this, getContext(), 4);
        this.c0 = new fk4(this, getContext(), 2);
        kbb kbbVar = new kbb(parentActivity, xj4Var, 1, null);
        this.c = kbbVar;
        addView(kbbVar);
        cvVar.setEmptyView(kbbVar);
        kbbVar.setVisibility(8);
        a();
    }

    public static CharSequence b(pa7 pa7Var, boolean z) {
        return c(pa7Var, z, 0, null);
    }

    public static CharSequence c(pa7 pa7Var, boolean z, int i, TextPaint textPaint) {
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
        if (pa7Var != null && (message = pa7Var.k) != null) {
            if (pa7.b4(message)) {
                h99 c = i99.f(pa7Var.K1).c(pa7.J1(pa7Var.k));
                if (c != null) {
                    return c.b;
                }
                return "";
            }
            CharSequence charSequence = null;
            if (pa7Var.r4()) {
                if (pa7Var.b1) {
                    return kh6.M0(2131744848, null);
                }
                if (pa7Var.U0) {
                    return kh6.M0(2131744849, null);
                }
                return kh6.M0(2131744850, null);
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
            TLRPC.Message message2 = pa7Var.k;
            if (message2.saved_peer_id != null) {
                if (pa7Var.Q1() >= 0) {
                    user2 = xi7.s1(njc.t0).X1(Long.valueOf(pa7Var.Q1()));
                    chat = null;
                } else if (pa7Var.Q1() < 0) {
                    chat = xi7.s1(njc.t0).M0(Long.valueOf(-pa7Var.Q1()));
                    user2 = null;
                    chat2 = null;
                } else {
                    user2 = null;
                    chat = null;
                }
                chat2 = chat;
            } else {
                if (message2.from_id.user_id != 0) {
                    user = xi7.s1(njc.t0).X1(Long.valueOf(pa7Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if (pa7Var.k.from_id.chat_id != 0) {
                    chat = xi7.s1(njc.t0).M0(Long.valueOf(pa7Var.k.peer_id.chat_id));
                } else {
                    chat = null;
                }
                if (chat == null) {
                    if (pa7Var.k.from_id.channel_id != 0) {
                        chat = xi7.s1(njc.t0).M0(Long.valueOf(pa7Var.k.peer_id.channel_id));
                    } else {
                        chat = null;
                    }
                }
                if (pa7Var.k.peer_id.channel_id != 0) {
                    chat2 = xi7.s1(njc.t0).M0(Long.valueOf(pa7Var.k.peer_id.channel_id));
                } else {
                    chat2 = null;
                }
                if (chat2 == null) {
                    if (pa7Var.k.peer_id.chat_id != 0) {
                        chat2 = xi7.s1(njc.t0).M0(Long.valueOf(pa7Var.k.peer_id.chat_id));
                    } else {
                        chat2 = null;
                    }
                }
                if (!we2.V(chat2) && !z) {
                    chat2 = null;
                }
                user2 = user;
            }
            if (user2 != null) {
                if (chat2 != null) {
                    CharSequence charSequence2 = chat2.title;
                    if (we2.c0(chat2) && (f2 = xi7.s1(njc.t0).j4.f(chat2.id, pa7.c2(pa7Var.K1, pa7Var.k, true, false))) != null) {
                        charSequence2 = bs4.k(f2, null, null);
                    }
                    if (textPaint == null) {
                        fontMetricsInt3 = null;
                    } else {
                        fontMetricsInt3 = textPaint.getFontMetricsInt();
                    }
                    CharSequence m = dy3.m(charSequence2, fontMetricsInt3, false, null, 0);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String k = bkc.k(user2, true);
                    if (textPaint == null) {
                        fontMetricsInt4 = null;
                    } else {
                        fontMetricsInt4 = textPaint.getFontMetricsInt();
                    }
                    spannableStringBuilder2.append(dy3.m(k, fontMetricsInt4, false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                    charSequence = spannableStringBuilder2;
                } else {
                    String r = bkc.r(user2);
                    if (textPaint == null) {
                        fontMetricsInt2 = null;
                    } else {
                        fontMetricsInt2 = textPaint.getFontMetricsInt();
                    }
                    charSequence = dy3.m(r, fontMetricsInt2, false, null, 0);
                }
            } else if (chat != null) {
                CharSequence charSequence3 = chat.title;
                if (we2.c0(chat) && (f = xi7.s1(njc.t0).j4.f(chat.id, pa7.c2(pa7Var.K1, pa7Var.k, true, false))) != null) {
                    charSequence3 = bs4.k(f, null, null);
                }
                if (textPaint == null) {
                    fontMetricsInt = null;
                } else {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                charSequence = dy3.m(charSequence3, fontMetricsInt, false, null, 0);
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
        bk4Var.setTranslationY((1.0f - f) * (-bm.M(24.0f)));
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
        hashSet.add(Integer.valueOf(nwb.e7));
        hashSet.add(Integer.valueOf(nwb.f7));
        hashSet.add(Integer.valueOf(nwb.k7));
        hashSet.add(Integer.valueOf(nwb.T8));
        hashSet.add(Integer.valueOf(nwb.c9));
        hashSet.add(Integer.valueOf(nwb.d9));
        hashSet.add(Integer.valueOf(nwb.C9));
        hashSet.add(Integer.valueOf(nwb.B9));
        hashSet.add(Integer.valueOf(nwb.z9));
        hashSet.add(Integer.valueOf(nwb.A9));
        hashSet.add(Integer.valueOf(nwb.y9));
        hashSet.add(Integer.valueOf(nwb.x9));
        hashSet.add(Integer.valueOf(nwb.w9));
        hashSet.add(Integer.valueOf(nwb.v9));
        hashSet.add(Integer.valueOf(nwb.u9));
        hashSet.add(Integer.valueOf(nwb.t9));
        hashSet.add(Integer.valueOf(nwb.s9));
        hashSet.add(Integer.valueOf(nwb.q9));
        hashSet.add(Integer.valueOf(nwb.p9));
        hashSet.add(Integer.valueOf(nwb.j9));
        hashSet.add(Integer.valueOf(nwb.m9));
        hashSet.add(Integer.valueOf(nwb.g9));
        hashSet.add(Integer.valueOf(nwb.i9));
        hashSet.add(Integer.valueOf(nwb.Z8));
        hashSet.add(Integer.valueOf(nwb.X8));
        hashSet.add(Integer.valueOf(nwb.b9));
        hashSet.add(Integer.valueOf(nwb.a9));
        hashSet.add(Integer.valueOf(nwb.W8));
        hashSet.add(Integer.valueOf(nwb.V8));
        hashSet.add(Integer.valueOf(nwb.U8));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.yi));
        hashSet.add(Integer.valueOf(nwb.zi));
        hashSet.add(Integer.valueOf(nwb.K6));
        hashSet.add(Integer.valueOf(nwb.J6));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.qj));
        hashSet.add(Integer.valueOf(nwb.xi));
        hashSet.add(Integer.valueOf(nwb.A6));
    }

    public final void d(java.util.ArrayList r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk4.d(java.util.ArrayList, long):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.n4) {
            cv cvVar = this.b;
            int childCount = cvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (cvVar.getChildAt(i3) instanceof yh3) {
                    ((yh3) cvVar.getChildAt(i3)).i0(0, true);
                }
                cvVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, pa7 pa7Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        if (pa7Var != null) {
            if (this.p0.x()) {
                this.p0.n(pa7Var, view, i2);
            } else if (view instanceof yh3) {
                this.p0.r(pa7Var);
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
                        if (view instanceof dna) {
                            dna dnaVar = (dna) view;
                            TLRPC.Document F0 = pa7Var.F0();
                            if (dnaVar.H) {
                                if (pa7Var.x()) {
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    int indexOf = arrayList.indexOf(pa7Var);
                                    if (indexOf < 0) {
                                        ArrayList t = bh4.t(pa7Var);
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
                                bm.t2(pa7Var, this.L, eVar);
                            } else if (!dnaVar.G) {
                                pa7 message = dnaVar.getMessage();
                                message.P = true;
                                hf4.H(k5.a(njc.t0).a).Z(F0, message, 0, 0);
                                dnaVar.f(true);
                            } else {
                                hf4.H(k5.a(njc.t0).a).g(F0);
                                dnaVar.f(true);
                            }
                        }
                    } else if (b == 2) {
                        try {
                            TLRPC.MessageMedia messageMedia = pa7Var.k.media;
                            if (messageMedia != null) {
                                webPage = messageMedia.webpage;
                            } else {
                                webPage = null;
                            }
                            if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(pa7Var) == null) {
                                        eVar.createArticleViewer(false).L(pa7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str3 = webPage.embed_url;
                                if (str3 != null && str3.length() != 0) {
                                    wx3.D0(this.M, pa7Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                ArrayList arrayList2 = ((gna) view).F;
                                if (arrayList2.size() > 0) {
                                    str2 = ((CharSequence) arrayList2.get(0)).toString();
                                }
                                str = str2;
                            }
                            if (str != null) {
                                g(str);
                            }
                        } catch (Exception e) {
                            mf4.g(e, true);
                        }
                    }
                } else if (view instanceof yma) {
                    ((yma) view).a();
                }
            }
        }
    }

    public final void f(pa7 pa7Var, View view, int i) {
        if (!this.p0.x()) {
            this.p0.j();
        }
        if (this.p0.x()) {
            this.p0.n(pa7Var, view, i);
        }
    }

    public final void g(String str) {
        if (bm.G3(str)) {
            dk.n0(this.M, str, true, true);
        } else {
            v11.u(this.L, str);
        }
    }

    public ArrayList<nxb> getThemeDescriptions() {
        ArrayList<nxb> arrayList = new ArrayList<>();
        arrayList.add(new nxb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h5));
        arrayList.add(new nxb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.a7));
        int i = nwb.i7;
        cv cvVar = this.b;
        arrayList.add(new nxb(cvVar, 8192, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i));
        int i2 = nwb.k7;
        arrayList.add(new nxb(cvVar, 16384, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(cvVar, 8, new Class[]{dna.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (mxb) null, nwb.oj));
        arrayList.add(new nxb(cvVar, 0, new Class[]{pg6.class}, new String[]{"progressBar"}, (Drawable[]) null, (mxb) null, nwb.h6));
        arrayList.add(new nxb(cvVar, 8192, new Class[]{yma.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(cvVar, 16384, new Class[]{yma.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(cvVar, 8192, new Class[]{gna.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(cvVar, 16384, new Class[]{gna.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i2));
        kbb kbbVar = this.c;
        arrayList.add(new nxb(kbbVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.G6));
        arrayList.add(new nxb(kbbVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.y6));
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
            bm.r(tj4Var);
        }
        qw3 qw3Var = this.g0;
        bm.r(qw3Var);
        if (!z3 || !z2) {
            ArrayList arrayList2 = this.e0;
            final boolean z5 = z3;
            ArrayList arrayList3 = this.d0;
            kbb kbbVar = this.c;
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
                kbbVar.setVisibility(0);
                gf9 gf9Var = this.d;
                if (gf9Var != null) {
                    gf9Var.f();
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
            gf9 gf9Var2 = this.d;
            if (gf9Var2 != null) {
                gf9Var2.f();
            }
            if (!z5) {
                qw3Var.run();
                kbbVar.e(true, !z2);
            }
            if (TextUtils.isEmpty(str2)) {
                arrayList2.clear();
                arrayList3.clear();
                ak4 ak4Var = this.i0;
                if (ak4Var != null) {
                    ((hj3) ak4Var).i(false, null, null, false);
                }
            }
            final int i = this.Q + 1;
            this.Q = i;
            final int i2 = njc.t0;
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
                        tL_messages_search.peer = xi7.s1(k5.a(i8).a).j1(j8);
                        if (j10 > 0) {
                            tL_messages_search.min_date = (int) (j10 / 1000);
                        }
                        if (j11 > 0) {
                            tL_messages_search.max_date = (int) (j11 / 1000);
                        }
                        if (z6) {
                            str5 = str5;
                            if (str5.equals(kk4Var.x) && !arrayList5.isEmpty()) {
                                tL_messages_search.offset_id = ((pa7) k10.g(1, arrayList5)).f1();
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
                            ml7.a0(i8).N0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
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
                        tL_messages_searchGlobal2.community = xi7.s1(i3).h1(j9);
                        if (j7 > 0) {
                            tL_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                        }
                        if (j6 > 0) {
                            tL_messages_searchGlobal2.max_date = (int) (j6 / 1000);
                        }
                        if (z6 && str5.equals(kk4Var.x) && !arrayList5.isEmpty()) {
                            pa7 pa7Var = (pa7) k10.g(i6, arrayList5);
                            tL_messages_searchGlobal2.offset_id = pa7Var.f1();
                            tL_messages_searchGlobal2.offset_rate = kk4Var.w;
                            tL_messages_searchGlobal2.offset_peer = xi7.s1(i3).j1(pa7.C1(pa7Var.k.peer_id));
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
                    connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new zkc() {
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
                                    pa7 pa7Var2 = new pa7(i11, messages_messages.messages.get(i12), false, true);
                                    pa7Var2.L5(str7, true);
                                    arrayList10.add(pa7Var2);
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
                            bm.f3(new Runnable() {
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
            bm.g3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 350L);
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
                ((hj3) ak4Var).i(false, arrayList, this.e0, this.f0);
            }
        }
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        cv cvVar = this.b;
        if (z) {
            cvVar.x1(0, i, 0, i2);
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
        int i = njc.t0;
        this.r0 = i;
        dv7.f(i).b(this, dv7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.r0).n(this, dv7.n4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        gf9 gf9Var;
        byte b = this.s;
        byte b2 = 3;
        if (bm.R1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (gf9Var = this.d) == this.V) {
            this.s0 = true;
            gf9Var.f();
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
        wm0 wm0Var = new wm0(null);
        wm0Var.e = new g10((byte) 17);
        wm0Var.d(385875968, 402653183);
        wm0Var.c(385875968, 402653183);
        wm0Var.b(0, 0);
        wm0Var.f = 1.0f;
        wm0Var.h = 1.0f;
        bk4 bk4Var = this.n0;
        qm0 c = sm0Var.c(bk4Var, wm0Var, false);
        bk4Var.b = c;
        c.s(bm.M(11.5f));
        bk4Var.b.r(bm.M(5.0f));
    }

    public void setChatPreviewDelegate(g5a g5aVar) {
        this.j0 = g5aVar;
    }

    public void setUiCallback(jk4 jk4Var) {
        this.p0 = jk4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 0) {
            a();
        }
    }

    @Override
    public final void updateColors() {
        try {
            bk4 bk4Var = this.n0;
            if (bk4Var != null) {
                bk4Var.updateColors();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void D(float f, int i) {
    }
}
