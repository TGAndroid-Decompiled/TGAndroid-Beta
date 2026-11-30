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
public final class vh4 extends FrameLayout implements hqb, ap7, b94 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public mi4 E;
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
    public final nh4 T;
    public final oh4 U;
    public final th4 V;
    public final qh4 W;
    public final fm0 a;
    public final sh4 a0;
    public final fu b;
    public final qh4 b0;
    public final o5b c;
    public final qh4 c0;
    public k99 d;
    public final ArrayList d0;
    public eh4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final i04 g0;
    public final SparseArray h;
    public final hh4 h0;
    public lh4 i0;
    public vz9 j0;
    public final a66 k0;
    public final ih4 l0;
    public final on m0;
    public final ArrayList n;
    public final mh4 n0;
    public final uw3 o0;
    public uh4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public vh4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new fm0(0, this, t43.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new nh4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new i04(this, (byte) 3);
        this.h0 = new hh4(this);
        this.m0 = new on(null);
        this.o0 = new uw3(this, (byte) 23);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        nrb.h(pqb.d6, null, this);
        fu fuVar = new fu((byte) 19, parentActivity, this);
        this.b = fuVar;
        fuVar.setOnItemClickListener(new xyc(this, (byte) 1));
        fuVar.setOnItemLongClickListener(new e44(this, (byte) 1));
        a66 a66Var = new a66();
        this.k0 = a66Var;
        fuVar.setLayoutManager(a66Var);
        ih4 ih4Var = new ih4((byte) 0, parentActivity, this);
        this.l0 = ih4Var;
        addView(ih4Var);
        addView(fuVar);
        fuVar.setSectionsType(2);
        fuVar.setSkipDrawSection(true);
        fuVar.setOnScrollListener(new jh4(this));
        mh4 mh4Var = new mh4(parentActivity);
        this.n0 = mh4Var;
        String u = sc6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(mh4Var.c, u)) {
            mh4Var.c = u;
            mh4Var.a.t(u, true, true);
        }
        addView(mh4Var, que.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new oh4(this);
        this.V = new th4(this, getContext());
        this.W = new qh4(this, getContext(), 1);
        this.a0 = new sh4(this, getContext());
        this.b0 = new qh4(this, getContext(), 4);
        this.c0 = new qh4(this, getContext(), 2);
        o5b o5bVar = new o5b(parentActivity, ih4Var, 1, null);
        this.c = o5bVar;
        addView(o5bVar);
        fuVar.setEmptyView(o5bVar);
        o5bVar.setVisibility(8);
        a();
    }

    public static CharSequence b(y57 y57Var, boolean z) {
        return c(y57Var, z, 0, null);
    }

    public static CharSequence c(y57 y57Var, boolean z, int i, TextPaint textPaint) {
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
        if (y57Var != null && (message = y57Var.k) != null) {
            if (y57.a4(message)) {
                i39 c = j39.f(y57Var.K1).c(y57.I1(y57Var.k));
                if (c != null) {
                    return c.b;
                }
                return "";
            }
            CharSequence charSequence = null;
            if (y57Var.q4()) {
                if (y57Var.b1) {
                    return sc6.M0(2131744907, null);
                }
                if (y57Var.U0) {
                    return sc6.M0(2131744908, null);
                }
                return sc6.M0(2131744909, null);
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
                fn2 fn2Var = new fn2(i3, mutate);
                if (i == 1 || i == 2) {
                    fn2Var.I = 0.85f;
                }
                SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
                spannableStringBuilder.setSpan(fn2Var, 0, spannableStringBuilder.length(), 0);
            }
            TLRPC.Message message2 = y57Var.k;
            if (message2.saved_peer_id != null) {
                if (y57Var.P1() >= 0) {
                    user2 = ce7.s1(pdc.t0).X1(Long.valueOf(y57Var.P1()));
                    chat = null;
                } else if (y57Var.P1() < 0) {
                    chat = ce7.s1(pdc.t0).M0(Long.valueOf(-y57Var.P1()));
                    user2 = null;
                    chat2 = null;
                } else {
                    user2 = null;
                    chat = null;
                }
                chat2 = chat;
            } else {
                if (message2.from_id.user_id != 0) {
                    user = ce7.s1(pdc.t0).X1(Long.valueOf(y57Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if (y57Var.k.from_id.chat_id != 0) {
                    chat = ce7.s1(pdc.t0).M0(Long.valueOf(y57Var.k.peer_id.chat_id));
                } else {
                    chat = null;
                }
                if (chat == null) {
                    if (y57Var.k.from_id.channel_id != 0) {
                        chat = ce7.s1(pdc.t0).M0(Long.valueOf(y57Var.k.peer_id.channel_id));
                    } else {
                        chat = null;
                    }
                }
                if (y57Var.k.peer_id.channel_id != 0) {
                    chat2 = ce7.s1(pdc.t0).M0(Long.valueOf(y57Var.k.peer_id.channel_id));
                } else {
                    chat2 = null;
                }
                if (chat2 == null) {
                    if (y57Var.k.peer_id.chat_id != 0) {
                        chat2 = ce7.s1(pdc.t0).M0(Long.valueOf(y57Var.k.peer_id.chat_id));
                    } else {
                        chat2 = null;
                    }
                }
                if (!fd2.V(chat2) && !z) {
                    chat2 = null;
                }
                user2 = user;
            }
            if (user2 != null) {
                if (chat2 != null) {
                    CharSequence charSequence2 = chat2.title;
                    if (fd2.c0(chat2) && (f2 = ce7.s1(pdc.t0).h4.f(chat2.id, y57.b2(y57Var.K1, y57Var.k, true, false))) != null) {
                        charSequence2 = pp4.k(f2, null, null);
                    }
                    if (textPaint == null) {
                        fontMetricsInt3 = null;
                    } else {
                        fontMetricsInt3 = textPaint.getFontMetricsInt();
                    }
                    CharSequence m = yv3.m(charSequence2, fontMetricsInt3, false, null, 0);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String k = cec.k(user2, true);
                    if (textPaint == null) {
                        fontMetricsInt4 = null;
                    } else {
                        fontMetricsInt4 = textPaint.getFontMetricsInt();
                    }
                    spannableStringBuilder2.append(yv3.m(k, fontMetricsInt4, false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                    charSequence = spannableStringBuilder2;
                } else {
                    String r = cec.r(user2);
                    if (textPaint == null) {
                        fontMetricsInt2 = null;
                    } else {
                        fontMetricsInt2 = textPaint.getFontMetricsInt();
                    }
                    charSequence = yv3.m(r, fontMetricsInt2, false, null, 0);
                }
            } else if (chat != null) {
                CharSequence charSequence3 = chat.title;
                if (fd2.c0(chat) && (f = ce7.s1(pdc.t0).h4.f(chat.id, y57.b2(y57Var.K1, y57Var.k, true, false))) != null) {
                    charSequence3 = pp4.k(f, null, null);
                }
                if (textPaint == null) {
                    fontMetricsInt = null;
                } else {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                charSequence = yv3.m(charSequence3, fontMetricsInt, false, null, 0);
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
        mh4 mh4Var = this.n0;
        mh4Var.setTranslationY((1.0f - f) * (-gl.M(24.0f)));
        mh4Var.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        mh4Var.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.e7));
        hashSet.add(Integer.valueOf(pqb.f7));
        hashSet.add(Integer.valueOf(pqb.k7));
        hashSet.add(Integer.valueOf(pqb.T8));
        hashSet.add(Integer.valueOf(pqb.c9));
        hashSet.add(Integer.valueOf(pqb.d9));
        hashSet.add(Integer.valueOf(pqb.C9));
        hashSet.add(Integer.valueOf(pqb.B9));
        hashSet.add(Integer.valueOf(pqb.z9));
        hashSet.add(Integer.valueOf(pqb.A9));
        hashSet.add(Integer.valueOf(pqb.y9));
        hashSet.add(Integer.valueOf(pqb.x9));
        hashSet.add(Integer.valueOf(pqb.w9));
        hashSet.add(Integer.valueOf(pqb.v9));
        hashSet.add(Integer.valueOf(pqb.u9));
        hashSet.add(Integer.valueOf(pqb.t9));
        hashSet.add(Integer.valueOf(pqb.s9));
        hashSet.add(Integer.valueOf(pqb.q9));
        hashSet.add(Integer.valueOf(pqb.p9));
        hashSet.add(Integer.valueOf(pqb.j9));
        hashSet.add(Integer.valueOf(pqb.m9));
        hashSet.add(Integer.valueOf(pqb.g9));
        hashSet.add(Integer.valueOf(pqb.i9));
        hashSet.add(Integer.valueOf(pqb.Z8));
        hashSet.add(Integer.valueOf(pqb.X8));
        hashSet.add(Integer.valueOf(pqb.b9));
        hashSet.add(Integer.valueOf(pqb.a9));
        hashSet.add(Integer.valueOf(pqb.W8));
        hashSet.add(Integer.valueOf(pqb.V8));
        hashSet.add(Integer.valueOf(pqb.U8));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.Ai));
        hashSet.add(Integer.valueOf(pqb.Bi));
        hashSet.add(Integer.valueOf(pqb.K6));
        hashSet.add(Integer.valueOf(pqb.J6));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.sj));
        hashSet.add(Integer.valueOf(pqb.zi));
        hashSet.add(Integer.valueOf(pqb.A6));
    }

    public final void d(java.util.ArrayList r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh4.d(java.util.ArrayList, long):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.l4) {
            fu fuVar = this.b;
            int childCount = fuVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (fuVar.getChildAt(i3) instanceof xf3) {
                    ((xf3) fuVar.getChildAt(i3)).j0(0, true);
                }
                fuVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, y57 y57Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        if (y57Var != null) {
            if (this.p0.u()) {
                this.p0.h(y57Var, view, i2);
            } else if (view instanceof xf3) {
                this.p0.r(y57Var);
            } else {
                byte b = this.E.d;
                hh4 hh4Var = this.h0;
                ArrayList arrayList = this.f;
                String str2 = null;
                e eVar = this.M;
                if (b == 0) {
                    PhotoViewer.q0().T1(null, eVar, null);
                    PhotoViewer.q0().n1(arrayList, i, 0L, 0L, 0L, hh4Var);
                    this.S = PhotoViewer.q0().c;
                } else if (b != 3 && b != 5) {
                    if (b == 1) {
                        if (view instanceof mha) {
                            mha mhaVar = (mha) view;
                            TLRPC.Document F0 = y57Var.F0();
                            if (mhaVar.H) {
                                if (y57Var.x()) {
                                    PhotoViewer.q0().T1(null, eVar, null);
                                    int indexOf = arrayList.indexOf(y57Var);
                                    if (indexOf < 0) {
                                        ArrayList t = me4.t(y57Var);
                                        PhotoViewer.q0().T1(null, eVar, null);
                                        PhotoViewer.q0().n1(t, 0, 0L, 0L, 0L, hh4Var);
                                        this.S = PhotoViewer.q0().c;
                                        return;
                                    }
                                    PhotoViewer.q0().T1(null, eVar, null);
                                    PhotoViewer.q0().n1(arrayList, indexOf, 0L, 0L, 0L, hh4Var);
                                    this.S = PhotoViewer.q0().c;
                                    return;
                                }
                                gl.r2(y57Var, this.L, eVar);
                            } else if (!mhaVar.G) {
                                y57 message = mhaVar.getMessage();
                                message.P = true;
                                tc4.H(k5.a(pdc.t0).a).Y(F0, message, 0, 0);
                                mhaVar.f(true);
                            } else {
                                tc4.H(k5.a(pdc.t0).a).g(F0);
                                mhaVar.f(true);
                            }
                        }
                    } else if (b == 2) {
                        try {
                            TLRPC.MessageMedia messageMedia = y57Var.k.media;
                            if (messageMedia != null) {
                                webPage = messageMedia.webpage;
                            } else {
                                webPage = null;
                            }
                            if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(y57Var) == null) {
                                        eVar.createArticleViewer(false).L(y57Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str3 = webPage.embed_url;
                                if (str3 != null && str3.length() != 0) {
                                    rv3.J0(this.M, y57Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                ArrayList arrayList2 = ((pha) view).F;
                                if (arrayList2.size() > 0) {
                                    str2 = ((CharSequence) arrayList2.get(0)).toString();
                                }
                                str = str2;
                            }
                            if (str != null) {
                                g(str);
                            }
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                    }
                } else if (view instanceof iha) {
                    ((iha) view).a();
                }
            }
        }
    }

    public final void f(y57 y57Var, View view, int i) {
        if (!this.p0.u()) {
            this.p0.e();
        }
        if (this.p0.u()) {
            this.p0.h(y57Var, view, i);
        }
    }

    public final void g(String str) {
        if (gl.E3(str)) {
            ij.n0(this.M, str, true, true);
        } else {
            n01.u(this.L, str);
        }
    }

    public ArrayList<prb> getThemeDescriptions() {
        ArrayList<prb> arrayList = new ArrayList<>();
        arrayList.add(new prb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h5));
        arrayList.add(new prb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.a7));
        int i = pqb.i7;
        fu fuVar = this.b;
        arrayList.add(new prb(fuVar, 8192, new Class[]{mha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i));
        int i2 = pqb.k7;
        arrayList.add(new prb(fuVar, 16384, new Class[]{mha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(fuVar, 8, new Class[]{mha.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (orb) null, pqb.qj));
        arrayList.add(new prb(fuVar, 0, new Class[]{yb6.class}, new String[]{"progressBar"}, (Drawable[]) null, (orb) null, pqb.h6));
        arrayList.add(new prb(fuVar, 8192, new Class[]{iha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(fuVar, 16384, new Class[]{iha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(fuVar, 8192, new Class[]{pha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(fuVar, 16384, new Class[]{pha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i2));
        o5b o5bVar = this.c;
        arrayList.add(new prb(o5bVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.G6));
        arrayList.add(new prb(o5bVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.y6));
        return arrayList;
    }

    public final void h(final long j, final long j2, final long j3, final long j4, final mi4 mi4Var, final boolean z, String str, boolean z2) {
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
        if (mi4Var == null) {
            b = -1;
        } else {
            b = mi4Var.d;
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
        this.E = mi4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        eh4 eh4Var = this.e;
        if (eh4Var != null) {
            gl.r(eh4Var);
        }
        i04 i04Var = this.g0;
        gl.r(i04Var);
        if (!z3 || !z2) {
            ArrayList arrayList2 = this.e0;
            final boolean z5 = z3;
            ArrayList arrayList3 = this.d0;
            o5b o5bVar = this.c;
            ArrayList arrayList4 = this.f;
            long j5 = 0;
            if (!z4 && (mi4Var != null || j2 != 0 || j != 0 || j3 != 0 || j4 != 0)) {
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
                o5bVar.setVisibility(0);
                k99 k99Var = this.d;
                if (k99Var != null) {
                    k99Var.f();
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
            k99 k99Var2 = this.d;
            if (k99Var2 != null) {
                k99Var2.f();
            }
            if (!z5) {
                i04Var.run();
                o5bVar.e(true, !z2);
            }
            if (TextUtils.isEmpty(str2)) {
                arrayList2.clear();
                arrayList3.clear();
                lh4 lh4Var = this.i0;
                if (lh4Var != null) {
                    ((gh3) lh4Var).i(false, null, null, false);
                }
            }
            final int i = this.Q + 1;
            this.Q = i;
            final int i2 = pdc.t0;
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
                    final vh4 vh4Var = vh4.this;
                    ArrayList arrayList5 = vh4Var.f;
                    final long j8 = j;
                    int i7 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                    long j9 = j2;
                    String str5 = str2;
                    final mi4 mi4Var2 = mi4Var;
                    int i8 = i2;
                    long j10 = j3;
                    long j11 = j4;
                    final boolean z6 = z5;
                    ArrayList arrayList6 = null;
                    if (i7 != 0 && j9 == 0) {
                        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                        tL_messages_search.q = str5;
                        tL_messages_search.limit = 20;
                        if (mi4Var2 == null) {
                            messagesFilter2 = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter2 = mi4Var2.e;
                        }
                        tL_messages_search.filter = messagesFilter2;
                        tL_messages_search.peer = ce7.s1(k5.a(i8).a).j1(j8);
                        if (j10 > 0) {
                            tL_messages_search.min_date = (int) (j10 / 1000);
                        }
                        if (j11 > 0) {
                            tL_messages_search.max_date = (int) (j11 / 1000);
                        }
                        if (z6) {
                            str5 = str5;
                            if (str5.equals(vh4Var.x) && !arrayList5.isEmpty()) {
                                tL_messages_search.offset_id = ((y57) b00.g(1, arrayList5)).e1();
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
                            rg7.a0(i8).M0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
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
                        if (mi4Var2 == null) {
                            messagesFilter = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter = mi4Var2.e;
                        }
                        tL_messages_searchGlobal2.filter = messagesFilter;
                        tL_messages_searchGlobal2.community = ce7.s1(i3).h1(j9);
                        if (j7 > 0) {
                            tL_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                        }
                        if (j6 > 0) {
                            tL_messages_searchGlobal2.max_date = (int) (j6 / 1000);
                        }
                        if (z6 && str5.equals(vh4Var.x) && !arrayList5.isEmpty()) {
                            y57 y57Var = (y57) b00.g(i6, arrayList5);
                            tL_messages_searchGlobal2.offset_id = y57Var.e1();
                            tL_messages_searchGlobal2.offset_rate = vh4Var.w;
                            tL_messages_searchGlobal2.offset_peer = ce7.s1(i3).j1(y57.B1(y57Var.k.peer_id));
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
                    vh4Var.x = str5;
                    vh4Var.y = str3;
                    final ArrayList arrayList9 = new ArrayList();
                    oi4.E1(vh4Var.x, arrayList9);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final int i9 = i;
                    final String str6 = str5;
                    final int i10 = i3;
                    final long j12 = j7;
                    connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new zec() {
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
                                    y57 y57Var2 = new y57(i11, messages_messages.messages.get(i12), false, true);
                                    y57Var2.J5(str7, true);
                                    arrayList10.add(y57Var2);
                                }
                            }
                            final vh4 vh4Var2 = vh4.this;
                            final int i13 = i9;
                            final boolean z8 = z6;
                            final mi4 mi4Var3 = mi4Var2;
                            final long j13 = j8;
                            final long j14 = j12;
                            final ArrayList arrayList11 = arrayList8;
                            final ArrayList arrayList12 = arrayList9;
                            gl.d3(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.gh4.run():void");
                                }
                            });
                        }
                    });
                }
            };
            this.e = r0;
            gl.e3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 350L);
            ih4 ih4Var = this.l0;
            if (mi4Var == null) {
                ih4Var.setViewType(1);
                return;
            }
            byte b2 = mi4Var.d;
            if (b2 == 0) {
                if (!TextUtils.isEmpty(this.J)) {
                    ih4Var.setViewType(1);
                } else {
                    ih4Var.setViewType(2);
                }
            } else if (b2 == 1) {
                ih4Var.setViewType(3);
            } else if (b2 != 3 && b2 != 5) {
                if (b2 == 2) {
                    ih4Var.setViewType(5);
                }
            } else {
                ih4Var.setViewType(4);
            }
        }
    }

    public final void i(lh4 lh4Var, boolean z) {
        this.i0 = lh4Var;
        if (z && lh4Var != null) {
            ArrayList arrayList = this.d0;
            if (!arrayList.isEmpty()) {
                ((gh3) lh4Var).i(false, arrayList, this.e0, this.f0);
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
        int i = pdc.t0;
        this.r0 = i;
        ep7.f(i).b(this, ep7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.r0).n(this, ep7.l4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        k99 k99Var;
        byte b = this.s;
        byte b2 = 3;
        if (gl.P1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (k99Var = this.d) == this.V) {
            this.s0 = true;
            k99Var.f();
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
        mh4 mh4Var = this.n0;
        jl0 c = ll0Var.c(mh4Var, ol0Var, false);
        mh4Var.b = c;
        c.s(gl.M(11.5f));
        mh4Var.b.r(gl.M(5.0f));
    }

    public void setChatPreviewDelegate(vz9 vz9Var) {
        this.j0 = vz9Var;
    }

    public void setUiCallback(uh4 uh4Var) {
        this.p0 = uh4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 0) {
            a();
        }
    }

    @Override
    public final void updateColors() {
        try {
            mh4 mh4Var = this.n0;
            if (mh4Var != null) {
                mh4Var.updateColors();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void v0(float f, int i) {
    }
}
