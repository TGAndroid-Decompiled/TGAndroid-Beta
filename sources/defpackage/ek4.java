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
public final class ek4 extends FrameLayout implements evb, nt7, sa4 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public vk4 E;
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
    public final wj4 T;
    public final xj4 U;
    public final ck4 V;
    public final zj4 W;
    public final dn0 a;
    public final bk4 a0;
    public final su b;
    public final zj4 b0;
    public final gab c;
    public final zj4 c0;
    public sd9 d;
    public final ArrayList d0;
    public mj4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final hw3 g0;
    public final SparseArray h;
    public final pj4 h0;
    public uj4 i0;
    public c4a j0;
    public final g96 k0;
    public final rj4 l0;
    public final co m0;
    public final ArrayList n;
    public final vj4 n0;
    public final zx3 o0;
    public dk4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public ek4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new dn0(0, this, j63.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new wj4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new hw3(this, (byte) 5);
        this.h0 = new pj4(this);
        this.m0 = new co((int[]) null);
        this.o0 = new zx3(this, (byte) 26);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        jwb.h(lvb.d6, null, this);
        su suVar = new su((byte) 19, parentActivity, this);
        this.b = suVar;
        suVar.setOnItemClickListener(new g4d(this, (byte) 1));
        suVar.setOnItemLongClickListener(new qj4(this, (byte) 0));
        g96 g96Var = new g96();
        this.k0 = g96Var;
        suVar.setLayoutManager(g96Var);
        rj4 rj4Var = new rj4((byte) 0, parentActivity, this);
        this.l0 = rj4Var;
        addView(rj4Var);
        addView(suVar);
        suVar.setSectionsType(2);
        suVar.setSkipDrawSection(true);
        suVar.setOnScrollListener(new sj4(this));
        vj4 vj4Var = new vj4(parentActivity);
        this.n0 = vj4Var;
        String u = ag6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(vj4Var.c, u)) {
            vj4Var.c = u;
            vj4Var.a.t(u, true, true);
        }
        addView(vj4Var, j0f.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new xj4(this);
        this.V = new ck4(this, getContext());
        this.W = new zj4(this, getContext(), 1);
        this.a0 = new bk4(this, getContext());
        this.b0 = new zj4(this, getContext(), 4);
        this.c0 = new zj4(this, getContext(), 2);
        gab gabVar = new gab(parentActivity, rj4Var, 1, null);
        this.c = gabVar;
        addView(gabVar);
        suVar.setEmptyView(gabVar);
        gabVar.setVisibility(8);
        a();
    }

    public static CharSequence b(e97 e97Var, boolean z) {
        return c(e97Var, z, 0, null);
    }

    public static CharSequence c(e97 e97Var, boolean z, int i, TextPaint textPaint) {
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
        if (e97Var != null && (message = e97Var.k) != null) {
            if (e97.b4(message)) {
                t79 c = u79.f(e97Var.K1).c(e97.J1(e97Var.k));
                if (c != null) {
                    return c.b;
                }
                return "";
            }
            CharSequence charSequence = null;
            if (e97Var.r4()) {
                if (e97Var.b1) {
                    return ag6.M0(2131744856, null);
                }
                if (e97Var.U0) {
                    return ag6.M0(2131744857, null);
                }
                return ag6.M0(2131744858, null);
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
                no2 no2Var = new no2(i3, mutate);
                if (i == 1 || i == 2) {
                    no2Var.I = 0.85f;
                }
                SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
                spannableStringBuilder.setSpan(no2Var, 0, spannableStringBuilder.length(), 0);
            }
            TLRPC.Message message2 = e97Var.k;
            if (message2.saved_peer_id != null) {
                if (e97Var.Q1() >= 0) {
                    user2 = kh7.s1(nic.t0).X1(Long.valueOf(e97Var.Q1()));
                    chat = null;
                } else if (e97Var.Q1() < 0) {
                    chat = kh7.s1(nic.t0).M0(Long.valueOf(-e97Var.Q1()));
                    user2 = null;
                    chat2 = null;
                } else {
                    user2 = null;
                    chat = null;
                }
                chat2 = chat;
            } else {
                if (message2.from_id.user_id != 0) {
                    user = kh7.s1(nic.t0).X1(Long.valueOf(e97Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if (e97Var.k.from_id.chat_id != 0) {
                    chat = kh7.s1(nic.t0).M0(Long.valueOf(e97Var.k.peer_id.chat_id));
                } else {
                    chat = null;
                }
                if (chat == null) {
                    if (e97Var.k.from_id.channel_id != 0) {
                        chat = kh7.s1(nic.t0).M0(Long.valueOf(e97Var.k.peer_id.channel_id));
                    } else {
                        chat = null;
                    }
                }
                if (e97Var.k.peer_id.channel_id != 0) {
                    chat2 = kh7.s1(nic.t0).M0(Long.valueOf(e97Var.k.peer_id.channel_id));
                } else {
                    chat2 = null;
                }
                if (chat2 == null) {
                    if (e97Var.k.peer_id.chat_id != 0) {
                        chat2 = kh7.s1(nic.t0).M0(Long.valueOf(e97Var.k.peer_id.chat_id));
                    } else {
                        chat2 = null;
                    }
                }
                if (!ne2.V(chat2) && !z) {
                    chat2 = null;
                }
                user2 = user;
            }
            if (user2 != null) {
                if (chat2 != null) {
                    CharSequence charSequence2 = chat2.title;
                    if (ne2.c0(chat2) && (f2 = kh7.s1(nic.t0).j4.f(chat2.id, e97.c2(e97Var.K1, e97Var.k, true, false))) != null) {
                        charSequence2 = tr4.k(f2, null, null);
                    }
                    if (textPaint == null) {
                        fontMetricsInt3 = null;
                    } else {
                        fontMetricsInt3 = textPaint.getFontMetricsInt();
                    }
                    CharSequence m = ux3.m(charSequence2, fontMetricsInt3, false, null, 0);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String k = bjc.k(user2, true);
                    if (textPaint == null) {
                        fontMetricsInt4 = null;
                    } else {
                        fontMetricsInt4 = textPaint.getFontMetricsInt();
                    }
                    spannableStringBuilder2.append(ux3.m(k, fontMetricsInt4, false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                    charSequence = spannableStringBuilder2;
                } else {
                    String r = bjc.r(user2);
                    if (textPaint == null) {
                        fontMetricsInt2 = null;
                    } else {
                        fontMetricsInt2 = textPaint.getFontMetricsInt();
                    }
                    charSequence = ux3.m(r, fontMetricsInt2, false, null, 0);
                }
            } else if (chat != null) {
                CharSequence charSequence3 = chat.title;
                if (ne2.c0(chat) && (f = kh7.s1(nic.t0).j4.f(chat.id, e97.c2(e97Var.K1, e97Var.k, true, false))) != null) {
                    charSequence3 = tr4.k(f, null, null);
                }
                if (textPaint == null) {
                    fontMetricsInt = null;
                } else {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                charSequence = ux3.m(charSequence3, fontMetricsInt, false, null, 0);
            }
            if (charSequence != null) {
                return charSequence;
            }
            return "";
        }
        return "";
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        int i;
        float f = this.a.e;
        vj4 vj4Var = this.n0;
        vj4Var.setTranslationY((1.0f - f) * (-pl.M(24.0f)));
        vj4Var.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        vj4Var.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.e7));
        hashSet.add(Integer.valueOf(lvb.f7));
        hashSet.add(Integer.valueOf(lvb.k7));
        hashSet.add(Integer.valueOf(lvb.T8));
        hashSet.add(Integer.valueOf(lvb.c9));
        hashSet.add(Integer.valueOf(lvb.d9));
        hashSet.add(Integer.valueOf(lvb.C9));
        hashSet.add(Integer.valueOf(lvb.B9));
        hashSet.add(Integer.valueOf(lvb.z9));
        hashSet.add(Integer.valueOf(lvb.A9));
        hashSet.add(Integer.valueOf(lvb.y9));
        hashSet.add(Integer.valueOf(lvb.x9));
        hashSet.add(Integer.valueOf(lvb.w9));
        hashSet.add(Integer.valueOf(lvb.v9));
        hashSet.add(Integer.valueOf(lvb.u9));
        hashSet.add(Integer.valueOf(lvb.t9));
        hashSet.add(Integer.valueOf(lvb.s9));
        hashSet.add(Integer.valueOf(lvb.q9));
        hashSet.add(Integer.valueOf(lvb.p9));
        hashSet.add(Integer.valueOf(lvb.j9));
        hashSet.add(Integer.valueOf(lvb.m9));
        hashSet.add(Integer.valueOf(lvb.g9));
        hashSet.add(Integer.valueOf(lvb.i9));
        hashSet.add(Integer.valueOf(lvb.Z8));
        hashSet.add(Integer.valueOf(lvb.X8));
        hashSet.add(Integer.valueOf(lvb.b9));
        hashSet.add(Integer.valueOf(lvb.a9));
        hashSet.add(Integer.valueOf(lvb.W8));
        hashSet.add(Integer.valueOf(lvb.V8));
        hashSet.add(Integer.valueOf(lvb.U8));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.Ai));
        hashSet.add(Integer.valueOf(lvb.Bi));
        hashSet.add(Integer.valueOf(lvb.K6));
        hashSet.add(Integer.valueOf(lvb.J6));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.sj));
        hashSet.add(Integer.valueOf(lvb.zi));
        hashSet.add(Integer.valueOf(lvb.A6));
    }

    public final void d(java.util.ArrayList r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek4.d(java.util.ArrayList, long):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.n4) {
            su suVar = this.b;
            int childCount = suVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (suVar.getChildAt(i3) instanceof mh3) {
                    ((mh3) suVar.getChildAt(i3)).j0(0, true);
                }
                suVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, e97 e97Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        if (e97Var != null) {
            if (this.p0.A0()) {
                this.p0.n(e97Var, view, i2);
            } else if (view instanceof mh3) {
                this.p0.i0(e97Var);
            } else {
                byte b = this.E.d;
                pj4 pj4Var = this.h0;
                ArrayList arrayList = this.f;
                String str2 = null;
                e eVar = this.M;
                if (b == 0) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, pj4Var);
                    this.S = PhotoViewer.r0().c;
                } else if (b != 3 && b != 5) {
                    if (b == 1) {
                        if (view instanceof vla) {
                            vla vlaVar = (vla) view;
                            TLRPC.Document F0 = e97Var.F0();
                            if (vlaVar.H) {
                                if (e97Var.x()) {
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    int indexOf = arrayList.indexOf(e97Var);
                                    if (indexOf < 0) {
                                        ArrayList u = tg4.u(e97Var);
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        PhotoViewer.r0().n1(u, 0, 0L, 0L, 0L, pj4Var);
                                        this.S = PhotoViewer.r0().c;
                                        return;
                                    }
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, pj4Var);
                                    this.S = PhotoViewer.r0().c;
                                    return;
                                }
                                pl.s2(e97Var, this.L, eVar);
                            } else if (!vlaVar.G) {
                                e97 message = vlaVar.getMessage();
                                message.P = true;
                                ze4.H(k5.a(nic.t0).a).Z(F0, message, 0, 0);
                                vlaVar.f(true);
                            } else {
                                ze4.H(k5.a(nic.t0).a).g(F0);
                                vlaVar.f(true);
                            }
                        }
                    } else if (b == 2) {
                        try {
                            TLRPC.MessageMedia messageMedia = e97Var.k.media;
                            if (messageMedia != null) {
                                webPage = messageMedia.webpage;
                            } else {
                                webPage = null;
                            }
                            if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(e97Var) == null) {
                                        eVar.createArticleViewer(false).L(e97Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str3 = webPage.embed_url;
                                if (str3 != null && str3.length() != 0) {
                                    nx3.D0(this.M, e97Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                ArrayList arrayList2 = ((yla) view).F;
                                if (arrayList2.size() > 0) {
                                    str2 = ((CharSequence) arrayList2.get(0)).toString();
                                }
                                str = str2;
                            }
                            if (str != null) {
                                g(str);
                            }
                        } catch (Exception e) {
                            ef4.g(e, true);
                        }
                    }
                } else if (view instanceof qla) {
                    ((qla) view).a();
                }
            }
        }
    }

    public final void f(e97 e97Var, View view, int i) {
        if (!this.p0.A0()) {
            this.p0.j();
        }
        if (this.p0.A0()) {
            this.p0.n(e97Var, view, i);
        }
    }

    public final void g(String str) {
        if (pl.F3(str)) {
            rj.n0(this.M, str, true, true);
        } else {
            l11.u(this.L, str);
        }
    }

    public ArrayList<lwb> getThemeDescriptions() {
        ArrayList<lwb> arrayList = new ArrayList<>();
        arrayList.add(new lwb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.h5));
        arrayList.add(new lwb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.a7));
        int i = lvb.i7;
        su suVar = this.b;
        arrayList.add(new lwb(suVar, 8192, new Class[]{vla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i));
        int i2 = lvb.k7;
        arrayList.add(new lwb(suVar, 16384, new Class[]{vla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(suVar, 8, new Class[]{vla.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (kwb) null, lvb.qj));
        arrayList.add(new lwb(suVar, 0, new Class[]{ff6.class}, new String[]{"progressBar"}, (Drawable[]) null, (kwb) null, lvb.h6));
        arrayList.add(new lwb(suVar, 8192, new Class[]{qla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(suVar, 16384, new Class[]{qla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(suVar, 8192, new Class[]{yla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(suVar, 16384, new Class[]{yla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i2));
        gab gabVar = this.c;
        arrayList.add(new lwb(gabVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.G6));
        arrayList.add(new lwb(gabVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.y6));
        return arrayList;
    }

    public final void h(final long j, final long j2, final long j3, final long j4, final vk4 vk4Var, final boolean z, String str, boolean z2) {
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
        if (vk4Var == null) {
            b = -1;
        } else {
            b = vk4Var.d;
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
        this.E = vk4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        mj4 mj4Var = this.e;
        if (mj4Var != null) {
            pl.r(mj4Var);
        }
        hw3 hw3Var = this.g0;
        pl.r(hw3Var);
        if (!z3 || !z2) {
            ArrayList arrayList2 = this.e0;
            final boolean z5 = z3;
            ArrayList arrayList3 = this.d0;
            gab gabVar = this.c;
            ArrayList arrayList4 = this.f;
            long j5 = 0;
            if (!z4 && (vk4Var != null || j2 != 0 || j != 0 || j3 != 0 || j4 != 0)) {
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
                gabVar.setVisibility(0);
                sd9 sd9Var = this.d;
                if (sd9Var != null) {
                    sd9Var.f();
                }
                this.Q++;
                su suVar = this.b;
                if (suVar.getPinnedHeader() != null) {
                    arrayList = arrayList4;
                    suVar.getPinnedHeader().setAlpha(0.0f);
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
            sd9 sd9Var2 = this.d;
            if (sd9Var2 != null) {
                sd9Var2.f();
            }
            if (!z5) {
                hw3Var.run();
                gabVar.e(true, !z2);
            }
            if (TextUtils.isEmpty(str2)) {
                arrayList2.clear();
                arrayList3.clear();
                uj4 uj4Var = this.i0;
                if (uj4Var != null) {
                    ((wi3) uj4Var).i(false, null, null, false);
                }
            }
            final int i = this.Q + 1;
            this.Q = i;
            final int i2 = nic.t0;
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
                    final ek4 ek4Var = ek4.this;
                    ArrayList arrayList5 = ek4Var.f;
                    final long j8 = j;
                    int i7 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                    long j9 = j2;
                    String str5 = str2;
                    final vk4 vk4Var2 = vk4Var;
                    int i8 = i2;
                    long j10 = j3;
                    long j11 = j4;
                    final boolean z6 = z5;
                    ArrayList arrayList6 = null;
                    if (i7 != 0 && j9 == 0) {
                        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                        tL_messages_search.q = str5;
                        tL_messages_search.limit = 20;
                        if (vk4Var2 == null) {
                            messagesFilter2 = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter2 = vk4Var2.e;
                        }
                        tL_messages_search.filter = messagesFilter2;
                        tL_messages_search.peer = kh7.s1(k5.a(i8).a).j1(j8);
                        if (j10 > 0) {
                            tL_messages_search.min_date = (int) (j10 / 1000);
                        }
                        if (j11 > 0) {
                            tL_messages_search.max_date = (int) (j11 / 1000);
                        }
                        if (z6) {
                            str5 = str5;
                            if (str5.equals(ek4Var.x) && !arrayList5.isEmpty()) {
                                tL_messages_search.offset_id = ((e97) a10.g(1, arrayList5)).f1();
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
                            ak7.a0(i8).N0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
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
                        if (vk4Var2 == null) {
                            messagesFilter = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter = vk4Var2.e;
                        }
                        tL_messages_searchGlobal2.filter = messagesFilter;
                        tL_messages_searchGlobal2.community = kh7.s1(i3).h1(j9);
                        if (j7 > 0) {
                            tL_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                        }
                        if (j6 > 0) {
                            tL_messages_searchGlobal2.max_date = (int) (j6 / 1000);
                        }
                        if (z6 && str5.equals(ek4Var.x) && !arrayList5.isEmpty()) {
                            e97 e97Var = (e97) a10.g(i6, arrayList5);
                            tL_messages_searchGlobal2.offset_id = e97Var.f1();
                            tL_messages_searchGlobal2.offset_rate = ek4Var.w;
                            tL_messages_searchGlobal2.offset_peer = kh7.s1(i3).j1(e97.C1(e97Var.k.peer_id));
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
                    ek4Var.x = str5;
                    ek4Var.y = str3;
                    final ArrayList arrayList9 = new ArrayList();
                    xk4.H1(ek4Var.x, arrayList9);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final int i9 = i;
                    final String str6 = str5;
                    final int i10 = i3;
                    final long j12 = j7;
                    connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new yjc() {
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
                                    e97 e97Var2 = new e97(i11, messages_messages.messages.get(i12), false, true);
                                    e97Var2.L5(str7, true);
                                    arrayList10.add(e97Var2);
                                }
                            }
                            final ek4 ek4Var2 = ek4.this;
                            final int i13 = i9;
                            final boolean z8 = z6;
                            final vk4 vk4Var3 = vk4Var2;
                            final long j13 = j8;
                            final long j14 = j12;
                            final ArrayList arrayList11 = arrayList8;
                            final ArrayList arrayList12 = arrayList9;
                            pl.e3(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.oj4.run():void");
                                }
                            });
                        }
                    });
                }
            };
            this.e = r0;
            pl.f3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 350L);
            rj4 rj4Var = this.l0;
            if (vk4Var == null) {
                rj4Var.setViewType(1);
                return;
            }
            byte b2 = vk4Var.d;
            if (b2 == 0) {
                if (!TextUtils.isEmpty(this.J)) {
                    rj4Var.setViewType(1);
                } else {
                    rj4Var.setViewType(2);
                }
            } else if (b2 == 1) {
                rj4Var.setViewType(3);
            } else if (b2 != 3 && b2 != 5) {
                if (b2 == 2) {
                    rj4Var.setViewType(5);
                }
            } else {
                rj4Var.setViewType(4);
            }
        }
    }

    public final void i(uj4 uj4Var, boolean z) {
        this.i0 = uj4Var;
        if (z && uj4Var != null) {
            ArrayList arrayList = this.d0;
            if (!arrayList.isEmpty()) {
                ((wi3) uj4Var).i(false, arrayList, this.e0, this.f0);
            }
        }
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        su suVar = this.b;
        if (z) {
            suVar.w1(0, i, 0, i2);
        } else {
            suVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) suVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.s0 = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = nic.t0;
        this.r0 = i;
        rt7.f(i).b(this, rt7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.r0).n(this, rt7.n4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        sd9 sd9Var;
        byte b = this.s;
        byte b2 = 3;
        if (pl.Q1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (sd9Var = this.d) == this.V) {
            this.s0 = true;
            sd9Var.f();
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

    public void setBlurredBackgroundDrawableFactory(jm0 jm0Var) {
        mm0 mm0Var = new mm0(null);
        mm0Var.e = new w00((byte) 17);
        mm0Var.f(385875968, 402653183);
        mm0Var.e(385875968, 402653183);
        mm0Var.d(0, 0);
        mm0Var.f = 1.0f;
        mm0Var.h = 1.0f;
        vj4 vj4Var = this.n0;
        hm0 c = jm0Var.c(vj4Var, mm0Var, false);
        vj4Var.b = c;
        c.s(pl.M(11.5f));
        vj4Var.b.r(pl.M(5.0f));
    }

    public void setChatPreviewDelegate(c4a c4aVar) {
        this.j0 = c4aVar;
    }

    public void setUiCallback(dk4 dk4Var) {
        this.p0 = dk4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override
    public final void updateColors() {
        try {
            vj4 vj4Var = this.n0;
            if (vj4Var != null) {
                vj4Var.updateColors();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void J(float f, int i) {
    }
}
