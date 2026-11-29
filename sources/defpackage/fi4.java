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
public final class fi4 extends FrameLayout implements tqb, kp7, v94 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public vi4 E;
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
    public final wh4 T;
    public final xh4 U;
    public final di4 V;
    public final zh4 W;
    public final fn0 a;
    public final bi4 a0;
    public final fv b;
    public final zh4 b0;
    public final v5b c;
    public final zh4 c0;
    public t99 d;
    public final ArrayList d0;
    public nh4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final e14 g0;
    public final SparseArray h;
    public final qh4 h0;
    public uh4 i0;
    public d0a j0;
    public final v66 k0;
    public final rh4 l0;
    public final qo m0;
    public final ArrayList n;
    public final vh4 n0;
    public final zw3 o0;
    public ei4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public fi4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new fn0(0, this, r53.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new wh4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new e14(this, (byte) 3);
        this.h0 = new qh4(this);
        this.m0 = new qo((int[]) null);
        this.o0 = new zw3(this, (byte) 26);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        asb.h(brb.d6, null, this);
        fv fvVar = new fv((byte) 19, parentActivity, this);
        this.b = fvVar;
        fvVar.setOnItemClickListener(new mh4(this, (byte) 0));
        fvVar.setOnItemLongClickListener(new a54(this, (byte) 1));
        v66 v66Var = new v66();
        this.k0 = v66Var;
        fvVar.setLayoutManager(v66Var);
        rh4 rh4Var = new rh4((byte) 0, parentActivity, this);
        this.l0 = rh4Var;
        addView(rh4Var);
        addView(fvVar);
        fvVar.setSectionsType(2);
        fvVar.setSkipDrawSection(true);
        fvVar.setOnScrollListener(new sh4(this));
        vh4 vh4Var = new vh4(parentActivity);
        this.n0 = vh4Var;
        String u = nd6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(vh4Var.c, u)) {
            vh4Var.c = u;
            vh4Var.a.t(u, true, true);
        }
        addView(vh4Var, dve.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new xh4(this);
        this.V = new di4(this, getContext());
        this.W = new zh4(this, getContext(), 1);
        this.a0 = new bi4(this, getContext());
        this.b0 = new zh4(this, getContext(), 4);
        this.c0 = new zh4(this, getContext(), 2);
        v5b v5bVar = new v5b(parentActivity, rh4Var, 1, null);
        this.c = v5bVar;
        addView(v5bVar);
        fvVar.setEmptyView(v5bVar);
        v5bVar.setVisibility(8);
        a();
    }

    public static CharSequence b(s67 s67Var, boolean z) {
        return c(s67Var, z, 0, null);
    }

    public static CharSequence c(s67 s67Var, boolean z, int i, TextPaint textPaint) {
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
        if (s67Var != null && (message = s67Var.k) != null) {
            if (s67.a4(message)) {
                p39 c = q39.f(s67Var.K1).c(s67.I1(s67Var.k));
                if (c != null) {
                    return c.b;
                }
                return "";
            }
            CharSequence charSequence = null;
            if (s67Var.q4()) {
                if (s67Var.b1) {
                    return nd6.M0(2131744883, null);
                }
                if (s67Var.U0) {
                    return nd6.M0(2131744884, null);
                }
                return nd6.M0(2131744885, null);
            }
            SpannableStringBuilder[] spannableStringBuilderArr = t0;
            if (spannableStringBuilderArr[i] == null) {
                spannableStringBuilderArr[i] = new SpannableStringBuilder(">");
                if (i == 0) {
                    i2 = 2131230876;
                } else if (i == 1) {
                    i2 = 2131232235;
                } else if (i == 2) {
                    i2 = 2131232234;
                } else {
                    return "";
                }
                Drawable mutate = a.b.getDrawable(i2).mutate();
                if (i == 0) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                do2 do2Var = new do2(i3, mutate);
                if (i == 1 || i == 2) {
                    do2Var.I = 0.85f;
                }
                SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
                spannableStringBuilder.setSpan(do2Var, 0, spannableStringBuilder.length(), 0);
            }
            TLRPC.Message message2 = s67Var.k;
            if (message2.saved_peer_id != null) {
                if (s67Var.P1() >= 0) {
                    user2 = ye7.t1(aec.t0).Y1(Long.valueOf(s67Var.P1()));
                    chat = null;
                } else if (s67Var.P1() < 0) {
                    chat = ye7.t1(aec.t0).N0(Long.valueOf(-s67Var.P1()));
                    user2 = null;
                    chat2 = null;
                } else {
                    user2 = null;
                    chat = null;
                }
                chat2 = chat;
            } else {
                if (message2.from_id.user_id != 0) {
                    user = ye7.t1(aec.t0).Y1(Long.valueOf(s67Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if (s67Var.k.from_id.chat_id != 0) {
                    chat = ye7.t1(aec.t0).N0(Long.valueOf(s67Var.k.peer_id.chat_id));
                } else {
                    chat = null;
                }
                if (chat == null) {
                    if (s67Var.k.from_id.channel_id != 0) {
                        chat = ye7.t1(aec.t0).N0(Long.valueOf(s67Var.k.peer_id.channel_id));
                    } else {
                        chat = null;
                    }
                }
                if (s67Var.k.peer_id.channel_id != 0) {
                    chat2 = ye7.t1(aec.t0).N0(Long.valueOf(s67Var.k.peer_id.channel_id));
                } else {
                    chat2 = null;
                }
                if (chat2 == null) {
                    if (s67Var.k.peer_id.chat_id != 0) {
                        chat2 = ye7.t1(aec.t0).N0(Long.valueOf(s67Var.k.peer_id.chat_id));
                    } else {
                        chat2 = null;
                    }
                }
                if (!de2.V(chat2) && !z) {
                    chat2 = null;
                }
                user2 = user;
            }
            if (user2 != null) {
                if (chat2 != null) {
                    CharSequence charSequence2 = chat2.title;
                    if (de2.c0(chat2) && (f2 = ye7.t1(aec.t0).h4.f(chat2.id, s67.b2(s67Var.K1, s67Var.k, true, false))) != null) {
                        charSequence2 = up4.k(f2, null, null);
                    }
                    if (textPaint == null) {
                        fontMetricsInt3 = null;
                    } else {
                        fontMetricsInt3 = textPaint.getFontMetricsInt();
                    }
                    CharSequence m = uw3.m(charSequence2, fontMetricsInt3, false, null, 0);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String k = nec.k(user2, true);
                    if (textPaint == null) {
                        fontMetricsInt4 = null;
                    } else {
                        fontMetricsInt4 = textPaint.getFontMetricsInt();
                    }
                    spannableStringBuilder2.append(uw3.m(k, fontMetricsInt4, false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                    charSequence = spannableStringBuilder2;
                } else {
                    String r = nec.r(user2);
                    if (textPaint == null) {
                        fontMetricsInt2 = null;
                    } else {
                        fontMetricsInt2 = textPaint.getFontMetricsInt();
                    }
                    charSequence = uw3.m(r, fontMetricsInt2, false, null, 0);
                }
            } else if (chat != null) {
                CharSequence charSequence3 = chat.title;
                if (de2.c0(chat) && (f = ye7.t1(aec.t0).h4.f(chat.id, s67.b2(s67Var.K1, s67Var.k, true, false))) != null) {
                    charSequence3 = up4.k(f, null, null);
                }
                if (textPaint == null) {
                    fontMetricsInt = null;
                } else {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                charSequence = uw3.m(charSequence3, fontMetricsInt, false, null, 0);
            }
            if (charSequence != null) {
                return charSequence;
            }
            return "";
        }
        return "";
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        int i;
        float f = this.a.e;
        vh4 vh4Var = this.n0;
        vh4Var.setTranslationY((1.0f - f) * (-hm.L(24.0f)));
        vh4Var.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        vh4Var.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.e7));
        hashSet.add(Integer.valueOf(brb.f7));
        hashSet.add(Integer.valueOf(brb.k7));
        hashSet.add(Integer.valueOf(brb.T8));
        hashSet.add(Integer.valueOf(brb.c9));
        hashSet.add(Integer.valueOf(brb.d9));
        hashSet.add(Integer.valueOf(brb.C9));
        hashSet.add(Integer.valueOf(brb.B9));
        hashSet.add(Integer.valueOf(brb.z9));
        hashSet.add(Integer.valueOf(brb.A9));
        hashSet.add(Integer.valueOf(brb.y9));
        hashSet.add(Integer.valueOf(brb.x9));
        hashSet.add(Integer.valueOf(brb.w9));
        hashSet.add(Integer.valueOf(brb.v9));
        hashSet.add(Integer.valueOf(brb.u9));
        hashSet.add(Integer.valueOf(brb.t9));
        hashSet.add(Integer.valueOf(brb.s9));
        hashSet.add(Integer.valueOf(brb.q9));
        hashSet.add(Integer.valueOf(brb.p9));
        hashSet.add(Integer.valueOf(brb.j9));
        hashSet.add(Integer.valueOf(brb.m9));
        hashSet.add(Integer.valueOf(brb.g9));
        hashSet.add(Integer.valueOf(brb.i9));
        hashSet.add(Integer.valueOf(brb.Z8));
        hashSet.add(Integer.valueOf(brb.X8));
        hashSet.add(Integer.valueOf(brb.b9));
        hashSet.add(Integer.valueOf(brb.a9));
        hashSet.add(Integer.valueOf(brb.W8));
        hashSet.add(Integer.valueOf(brb.V8));
        hashSet.add(Integer.valueOf(brb.U8));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.Ai));
        hashSet.add(Integer.valueOf(brb.Bi));
        hashSet.add(Integer.valueOf(brb.K6));
        hashSet.add(Integer.valueOf(brb.J6));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.sj));
        hashSet.add(Integer.valueOf(brb.zi));
        hashSet.add(Integer.valueOf(brb.A6));
    }

    public final void d(java.util.ArrayList r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi4.d(java.util.ArrayList, long):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.l4) {
            fv fvVar = this.b;
            int childCount = fvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (fvVar.getChildAt(i3) instanceof xg3) {
                    ((xg3) fvVar.getChildAt(i3)).k0(0, true);
                }
                fvVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, s67 s67Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        if (s67Var != null) {
            if (this.p0.u()) {
                this.p0.h(s67Var, view, i2);
            } else if (view instanceof xg3) {
                this.p0.r(s67Var);
            } else {
                byte b = this.E.d;
                qh4 qh4Var = this.h0;
                ArrayList arrayList = this.f;
                String str2 = null;
                e eVar = this.M;
                if (b == 0) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, qh4Var);
                    this.S = PhotoViewer.r0().c;
                } else if (b != 3 && b != 5) {
                    if (b == 1) {
                        if (view instanceof tha) {
                            tha thaVar = (tha) view;
                            TLRPC.Document F0 = s67Var.F0();
                            if (thaVar.H) {
                                if (s67Var.x()) {
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    int indexOf = arrayList.indexOf(s67Var);
                                    if (indexOf < 0) {
                                        ArrayList t = te4.t(s67Var);
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        PhotoViewer.r0().n1(t, 0, 0L, 0L, 0L, qh4Var);
                                        this.S = PhotoViewer.r0().c;
                                        return;
                                    }
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, qh4Var);
                                    this.S = PhotoViewer.r0().c;
                                    return;
                                }
                                hm.q2(s67Var, this.L, eVar);
                            } else if (!thaVar.G) {
                                s67 message = thaVar.getMessage();
                                message.P = true;
                                ad4.G(k5.a(aec.t0).a).X(F0, message, 0, 0);
                                thaVar.f(true);
                            } else {
                                ad4.G(k5.a(aec.t0).a).f(F0);
                                thaVar.f(true);
                            }
                        }
                    } else if (b == 2) {
                        try {
                            TLRPC.MessageMedia messageMedia = s67Var.k.media;
                            if (messageMedia != null) {
                                webPage = messageMedia.webpage;
                            } else {
                                webPage = null;
                            }
                            if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(s67Var) == null) {
                                        eVar.createArticleViewer(false).L(s67Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str3 = webPage.embed_url;
                                if (str3 != null && str3.length() != 0) {
                                    nw3.J0(this.M, s67Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                ArrayList arrayList2 = ((wha) view).F;
                                if (arrayList2.size() > 0) {
                                    str2 = ((CharSequence) arrayList2.get(0)).toString();
                                }
                                str = str2;
                            }
                            if (str != null) {
                                g(str);
                            }
                        } catch (Exception e) {
                            fd4.g(e, true);
                        }
                    }
                } else if (view instanceof pha) {
                    ((pha) view).a();
                }
            }
        }
    }

    public final void f(s67 s67Var, View view, int i) {
        if (!this.p0.u()) {
            this.p0.e();
        }
        if (this.p0.u()) {
            this.p0.h(s67Var, view, i);
        }
    }

    public final void g(String str) {
        if (hm.D3(str)) {
            jk.n0(this.M, str, true, true);
        } else {
            m11.u(this.L, str);
        }
    }

    public ArrayList<csb> getThemeDescriptions() {
        ArrayList<csb> arrayList = new ArrayList<>();
        arrayList.add(new csb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.h5));
        arrayList.add(new csb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.a7));
        int i = brb.i7;
        fv fvVar = this.b;
        arrayList.add(new csb(fvVar, 8192, new Class[]{tha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i));
        int i2 = brb.k7;
        arrayList.add(new csb(fvVar, 16384, new Class[]{tha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(fvVar, 8, new Class[]{tha.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (bsb) null, brb.qj));
        arrayList.add(new csb(fvVar, 0, new Class[]{tc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bsb) null, brb.h6));
        arrayList.add(new csb(fvVar, 8192, new Class[]{pha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(fvVar, 16384, new Class[]{pha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(fvVar, 8192, new Class[]{wha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(fvVar, 16384, new Class[]{wha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i2));
        v5b v5bVar = this.c;
        arrayList.add(new csb(v5bVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.G6));
        arrayList.add(new csb(v5bVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.y6));
        return arrayList;
    }

    public final void h(final long j, final long j2, final long j3, final long j4, final vi4 vi4Var, final boolean z, String str, boolean z2) {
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
        if (vi4Var == null) {
            b = -1;
        } else {
            b = vi4Var.d;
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
        this.E = vi4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        nh4 nh4Var = this.e;
        if (nh4Var != null) {
            hm.r(nh4Var);
        }
        e14 e14Var = this.g0;
        hm.r(e14Var);
        if (!z3 || !z2) {
            ArrayList arrayList2 = this.e0;
            final boolean z5 = z3;
            ArrayList arrayList3 = this.d0;
            v5b v5bVar = this.c;
            ArrayList arrayList4 = this.f;
            long j5 = 0;
            if (!z4 && (vi4Var != null || j2 != 0 || j != 0 || j3 != 0 || j4 != 0)) {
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
                v5bVar.setVisibility(0);
                t99 t99Var = this.d;
                if (t99Var != null) {
                    t99Var.f();
                }
                this.Q++;
                fv fvVar = this.b;
                if (fvVar.getPinnedHeader() != null) {
                    arrayList = arrayList4;
                    fvVar.getPinnedHeader().setAlpha(0.0f);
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
            t99 t99Var2 = this.d;
            if (t99Var2 != null) {
                t99Var2.f();
            }
            if (!z5) {
                e14Var.run();
                v5bVar.e(true, !z2);
            }
            if (TextUtils.isEmpty(str2)) {
                arrayList2.clear();
                arrayList3.clear();
                uh4 uh4Var = this.i0;
                if (uh4Var != null) {
                    ((gi3) uh4Var).g(false, null, null, false);
                }
            }
            final int i = this.Q + 1;
            this.Q = i;
            final int i2 = aec.t0;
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
                    final fi4 fi4Var = fi4.this;
                    ArrayList arrayList5 = fi4Var.f;
                    final long j8 = j;
                    int i7 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                    long j9 = j2;
                    String str5 = str2;
                    final vi4 vi4Var2 = vi4Var;
                    int i8 = i2;
                    long j10 = j3;
                    long j11 = j4;
                    final boolean z6 = z5;
                    ArrayList arrayList6 = null;
                    if (i7 != 0 && j9 == 0) {
                        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                        tL_messages_search.q = str5;
                        tL_messages_search.limit = 20;
                        if (vi4Var2 == null) {
                            messagesFilter2 = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter2 = vi4Var2.e;
                        }
                        tL_messages_search.filter = messagesFilter2;
                        tL_messages_search.peer = ye7.t1(k5.a(i8).a).k1(j8);
                        if (j10 > 0) {
                            tL_messages_search.min_date = (int) (j10 / 1000);
                        }
                        if (j11 > 0) {
                            tL_messages_search.max_date = (int) (j11 / 1000);
                        }
                        if (z6) {
                            str5 = str5;
                            if (str5.equals(fi4Var.x) && !arrayList5.isEmpty()) {
                                tL_messages_search.offset_id = ((s67) b10.g(1, arrayList5)).e1();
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
                            nh7.a0(i8).M0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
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
                        if (vi4Var2 == null) {
                            messagesFilter = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter = vi4Var2.e;
                        }
                        tL_messages_searchGlobal2.filter = messagesFilter;
                        tL_messages_searchGlobal2.community = ye7.t1(i3).i1(j9);
                        if (j7 > 0) {
                            tL_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                        }
                        if (j6 > 0) {
                            tL_messages_searchGlobal2.max_date = (int) (j6 / 1000);
                        }
                        if (z6 && str5.equals(fi4Var.x) && !arrayList5.isEmpty()) {
                            s67 s67Var = (s67) b10.g(i6, arrayList5);
                            tL_messages_searchGlobal2.offset_id = s67Var.e1();
                            tL_messages_searchGlobal2.offset_rate = fi4Var.w;
                            tL_messages_searchGlobal2.offset_peer = ye7.t1(i3).k1(s67.B1(s67Var.k.peer_id));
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
                    fi4Var.x = str5;
                    fi4Var.y = str3;
                    final ArrayList arrayList9 = new ArrayList();
                    xi4.D1(fi4Var.x, arrayList9);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final int i9 = i;
                    final String str6 = str5;
                    final int i10 = i3;
                    final long j12 = j7;
                    connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new kfc() {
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
                                    s67 s67Var2 = new s67(i11, messages_messages.messages.get(i12), false, true);
                                    s67Var2.J5(str7, true);
                                    arrayList10.add(s67Var2);
                                }
                            }
                            final fi4 fi4Var2 = fi4.this;
                            final int i13 = i9;
                            final boolean z8 = z6;
                            final vi4 vi4Var3 = vi4Var2;
                            final long j13 = j8;
                            final long j14 = j12;
                            final ArrayList arrayList11 = arrayList8;
                            final ArrayList arrayList12 = arrayList9;
                            hm.c3(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.ph4.run():void");
                                }
                            });
                        }
                    });
                }
            };
            this.e = r0;
            hm.d3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 350L);
            rh4 rh4Var = this.l0;
            if (vi4Var == null) {
                rh4Var.setViewType(1);
                return;
            }
            byte b2 = vi4Var.d;
            if (b2 == 0) {
                if (!TextUtils.isEmpty(this.J)) {
                    rh4Var.setViewType(1);
                } else {
                    rh4Var.setViewType(2);
                }
            } else if (b2 == 1) {
                rh4Var.setViewType(3);
            } else if (b2 != 3 && b2 != 5) {
                if (b2 == 2) {
                    rh4Var.setViewType(5);
                }
            } else {
                rh4Var.setViewType(4);
            }
        }
    }

    public final void i(uh4 uh4Var, boolean z) {
        this.i0 = uh4Var;
        if (z && uh4Var != null) {
            ArrayList arrayList = this.d0;
            if (!arrayList.isEmpty()) {
                ((gi3) uh4Var).g(false, arrayList, this.e0, this.f0);
            }
        }
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        fv fvVar = this.b;
        if (z) {
            fvVar.s1(0, i, 0, i2);
        } else {
            fvVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fvVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.s0 = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = aec.t0;
        this.r0 = i;
        op7.f(i).b(this, op7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.r0).n(this, op7.l4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        t99 t99Var;
        byte b = this.s;
        byte b2 = 3;
        if (hm.O1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (t99Var = this.d) == this.V) {
            this.s0 = true;
            t99Var.f();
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

    public void setBlurredBackgroundDrawableFactory(lm0 lm0Var) {
        om0 om0Var = new om0(null);
        om0Var.e = new w00((byte) 17);
        om0Var.f(385875968, 402653183);
        om0Var.e(385875968, 402653183);
        om0Var.d(0, 0);
        om0Var.f = 1.0f;
        om0Var.h = 1.0f;
        vh4 vh4Var = this.n0;
        jm0 c = lm0Var.c(vh4Var, om0Var, false);
        vh4Var.b = c;
        c.s(hm.L(11.5f));
        vh4Var.b.r(hm.L(5.0f));
    }

    public void setChatPreviewDelegate(d0a d0aVar) {
        this.j0 = d0aVar;
    }

    public void setUiCallback(ei4 ei4Var) {
        this.p0 = ei4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override
    public final void updateColors() {
        try {
            vh4 vh4Var = this.n0;
            if (vh4Var != null) {
                vh4Var.updateColors();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void X(float f, int i) {
    }
}
