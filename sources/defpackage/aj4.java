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
public final class aj4 extends FrameLayout implements vsb, jr7, z94 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public qj4 E;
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
    public final si4 T;
    public final ti4 U;
    public final yi4 V;
    public final vi4 W;
    public final qm0 a;
    public final xi4 a0;
    public final eu b;
    public final vi4 b0;
    public final z7b c;
    public final vi4 c0;
    public sb9 d;
    public final ArrayList d0;
    public ii4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final mv3 g0;
    public final SparseArray h;
    public final li4 h0;
    public qi4 i0;
    public e2a j0;
    public final b86 k0;
    public final ni4 l0;
    public final on m0;
    public final ArrayList n;
    public final ri4 n0;
    public final px3 o0;
    public zi4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public aj4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new qm0(0, this, q53.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new si4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new mv3(this, (byte) 5);
        this.h0 = new li4(this);
        this.m0 = new on((int[]) null);
        this.o0 = new px3(this, (byte) 24);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        aub.h(ctb.d6, null, this);
        eu euVar = new eu((byte) 19, parentActivity, this);
        this.b = euVar;
        euVar.setOnItemClickListener(new r1d(this, (byte) 1));
        euVar.setOnItemLongClickListener(new mi4(this, (byte) 0));
        b86 b86Var = new b86();
        this.k0 = b86Var;
        euVar.setLayoutManager(b86Var);
        ni4 ni4Var = new ni4((byte) 0, parentActivity, this);
        this.l0 = ni4Var;
        addView(ni4Var);
        addView(euVar);
        euVar.setSectionsType(2);
        euVar.setSkipDrawSection(true);
        euVar.setOnScrollListener(new oi4(this));
        ri4 ri4Var = new ri4(parentActivity);
        this.n0 = ri4Var;
        String u = ve6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(ri4Var.c, u)) {
            ri4Var.c = u;
            ri4Var.a.t(u, true, true);
        }
        addView(ri4Var, uxe.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new ti4(this);
        this.V = new yi4(this, getContext());
        this.W = new vi4(this, getContext(), 1);
        this.a0 = new xi4(this, getContext());
        this.b0 = new vi4(this, getContext(), 4);
        this.c0 = new vi4(this, getContext(), 2);
        z7b z7bVar = new z7b(parentActivity, ni4Var, 1, null);
        this.c = z7bVar;
        addView(z7bVar);
        euVar.setEmptyView(z7bVar);
        z7bVar.setVisibility(8);
        a();
    }

    public static CharSequence b(a87 a87Var, boolean z) {
        return c(a87Var, z, 0, null);
    }

    public static CharSequence c(a87 a87Var, boolean z, int i, TextPaint textPaint) {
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
        if (a87Var != null && (message = a87Var.k) != null) {
            if (a87.a4(message)) {
                q59 c = r59.f(a87Var.K1).c(a87.I1(a87Var.k));
                if (c != null) {
                    return c.b;
                }
                return "";
            }
            CharSequence charSequence = null;
            if (a87Var.q4()) {
                if (a87Var.b1) {
                    return ve6.M0(2131744907, null);
                }
                if (a87Var.U0) {
                    return ve6.M0(2131744908, null);
                }
                return ve6.M0(2131744909, null);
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
                zn2 zn2Var = new zn2(i3, mutate);
                if (i == 1 || i == 2) {
                    zn2Var.I = 0.85f;
                }
                SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
                spannableStringBuilder.setSpan(zn2Var, 0, spannableStringBuilder.length(), 0);
            }
            TLRPC.Message message2 = a87Var.k;
            if (message2.saved_peer_id != null) {
                if (a87Var.P1() >= 0) {
                    user2 = fg7.s1(bgc.t0).X1(Long.valueOf(a87Var.P1()));
                    chat = null;
                } else if (a87Var.P1() < 0) {
                    chat = fg7.s1(bgc.t0).M0(Long.valueOf(-a87Var.P1()));
                    user2 = null;
                    chat2 = null;
                } else {
                    user2 = null;
                    chat = null;
                }
                chat2 = chat;
            } else {
                if (message2.from_id.user_id != 0) {
                    user = fg7.s1(bgc.t0).X1(Long.valueOf(a87Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if (a87Var.k.from_id.chat_id != 0) {
                    chat = fg7.s1(bgc.t0).M0(Long.valueOf(a87Var.k.peer_id.chat_id));
                } else {
                    chat = null;
                }
                if (chat == null) {
                    if (a87Var.k.from_id.channel_id != 0) {
                        chat = fg7.s1(bgc.t0).M0(Long.valueOf(a87Var.k.peer_id.channel_id));
                    } else {
                        chat = null;
                    }
                }
                if (a87Var.k.peer_id.channel_id != 0) {
                    chat2 = fg7.s1(bgc.t0).M0(Long.valueOf(a87Var.k.peer_id.channel_id));
                } else {
                    chat2 = null;
                }
                if (chat2 == null) {
                    if (a87Var.k.peer_id.chat_id != 0) {
                        chat2 = fg7.s1(bgc.t0).M0(Long.valueOf(a87Var.k.peer_id.chat_id));
                    } else {
                        chat2 = null;
                    }
                }
                if (!ae2.V(chat2) && !z) {
                    chat2 = null;
                }
                user2 = user;
            }
            if (user2 != null) {
                if (chat2 != null) {
                    CharSequence charSequence2 = chat2.title;
                    if (ae2.c0(chat2) && (f2 = fg7.s1(bgc.t0).h4.f(chat2.id, a87.b2(a87Var.K1, a87Var.k, true, false))) != null) {
                        charSequence2 = rq4.k(f2, null, null);
                    }
                    if (textPaint == null) {
                        fontMetricsInt3 = null;
                    } else {
                        fontMetricsInt3 = textPaint.getFontMetricsInt();
                    }
                    CharSequence m = zw3.m(charSequence2, fontMetricsInt3, false, null, 0);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String k = ogc.k(user2, true);
                    if (textPaint == null) {
                        fontMetricsInt4 = null;
                    } else {
                        fontMetricsInt4 = textPaint.getFontMetricsInt();
                    }
                    spannableStringBuilder2.append(zw3.m(k, fontMetricsInt4, false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                    charSequence = spannableStringBuilder2;
                } else {
                    String r = ogc.r(user2);
                    if (textPaint == null) {
                        fontMetricsInt2 = null;
                    } else {
                        fontMetricsInt2 = textPaint.getFontMetricsInt();
                    }
                    charSequence = zw3.m(r, fontMetricsInt2, false, null, 0);
                }
            } else if (chat != null) {
                CharSequence charSequence3 = chat.title;
                if (ae2.c0(chat) && (f = fg7.s1(bgc.t0).h4.f(chat.id, a87.b2(a87Var.K1, a87Var.k, true, false))) != null) {
                    charSequence3 = rq4.k(f, null, null);
                }
                if (textPaint == null) {
                    fontMetricsInt = null;
                } else {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                charSequence = zw3.m(charSequence3, fontMetricsInt, false, null, 0);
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
        ri4 ri4Var = this.n0;
        ri4Var.setTranslationY((1.0f - f) * (-gl.M(24.0f)));
        ri4Var.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        ri4Var.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.e7));
        hashSet.add(Integer.valueOf(ctb.f7));
        hashSet.add(Integer.valueOf(ctb.k7));
        hashSet.add(Integer.valueOf(ctb.T8));
        hashSet.add(Integer.valueOf(ctb.c9));
        hashSet.add(Integer.valueOf(ctb.d9));
        hashSet.add(Integer.valueOf(ctb.C9));
        hashSet.add(Integer.valueOf(ctb.B9));
        hashSet.add(Integer.valueOf(ctb.z9));
        hashSet.add(Integer.valueOf(ctb.A9));
        hashSet.add(Integer.valueOf(ctb.y9));
        hashSet.add(Integer.valueOf(ctb.x9));
        hashSet.add(Integer.valueOf(ctb.w9));
        hashSet.add(Integer.valueOf(ctb.v9));
        hashSet.add(Integer.valueOf(ctb.u9));
        hashSet.add(Integer.valueOf(ctb.t9));
        hashSet.add(Integer.valueOf(ctb.s9));
        hashSet.add(Integer.valueOf(ctb.q9));
        hashSet.add(Integer.valueOf(ctb.p9));
        hashSet.add(Integer.valueOf(ctb.j9));
        hashSet.add(Integer.valueOf(ctb.m9));
        hashSet.add(Integer.valueOf(ctb.g9));
        hashSet.add(Integer.valueOf(ctb.i9));
        hashSet.add(Integer.valueOf(ctb.Z8));
        hashSet.add(Integer.valueOf(ctb.X8));
        hashSet.add(Integer.valueOf(ctb.b9));
        hashSet.add(Integer.valueOf(ctb.a9));
        hashSet.add(Integer.valueOf(ctb.W8));
        hashSet.add(Integer.valueOf(ctb.V8));
        hashSet.add(Integer.valueOf(ctb.U8));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.Ai));
        hashSet.add(Integer.valueOf(ctb.Bi));
        hashSet.add(Integer.valueOf(ctb.K6));
        hashSet.add(Integer.valueOf(ctb.J6));
        hashSet.add(Integer.valueOf(ctb.z6));
        hashSet.add(Integer.valueOf(ctb.sj));
        hashSet.add(Integer.valueOf(ctb.zi));
        hashSet.add(Integer.valueOf(ctb.A6));
    }

    public final void d(java.util.ArrayList r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj4.d(java.util.ArrayList, long):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.l4) {
            eu euVar = this.b;
            int childCount = euVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (euVar.getChildAt(i3) instanceof tg3) {
                    ((tg3) euVar.getChildAt(i3)).j0(0, true);
                }
                euVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, a87 a87Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        if (a87Var != null) {
            if (this.p0.j0()) {
                this.p0.s(a87Var, view, i2);
            } else if (view instanceof tg3) {
                this.p0.w(a87Var);
            } else {
                byte b = this.E.d;
                li4 li4Var = this.h0;
                ArrayList arrayList = this.f;
                String str2 = null;
                e eVar = this.M;
                if (b == 0) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, li4Var);
                    this.S = PhotoViewer.r0().c;
                } else if (b != 3 && b != 5) {
                    if (b == 1) {
                        if (view instanceof xja) {
                            xja xjaVar = (xja) view;
                            TLRPC.Document F0 = a87Var.F0();
                            if (xjaVar.H) {
                                if (a87Var.x()) {
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    int indexOf = arrayList.indexOf(a87Var);
                                    if (indexOf < 0) {
                                        ArrayList u = of4.u(a87Var);
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        PhotoViewer.r0().n1(u, 0, 0L, 0L, 0L, li4Var);
                                        this.S = PhotoViewer.r0().c;
                                        return;
                                    }
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, li4Var);
                                    this.S = PhotoViewer.r0().c;
                                    return;
                                }
                                gl.r2(a87Var, this.L, eVar);
                            } else if (!xjaVar.G) {
                                a87 message = xjaVar.getMessage();
                                message.P = true;
                                vd4.H(k5.a(bgc.t0).a).Z(F0, message, 0, 0);
                                xjaVar.f(true);
                            } else {
                                vd4.H(k5.a(bgc.t0).a).g(F0);
                                xjaVar.f(true);
                            }
                        }
                    } else if (b == 2) {
                        try {
                            TLRPC.MessageMedia messageMedia = a87Var.k.media;
                            if (messageMedia != null) {
                                webPage = messageMedia.webpage;
                            } else {
                                webPage = null;
                            }
                            if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(a87Var) == null) {
                                        eVar.createArticleViewer(false).L(a87Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str3 = webPage.embed_url;
                                if (str3 != null && str3.length() != 0) {
                                    sw3.D0(this.M, a87Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                ArrayList arrayList2 = ((aka) view).F;
                                if (arrayList2.size() > 0) {
                                    str2 = ((CharSequence) arrayList2.get(0)).toString();
                                }
                                str = str2;
                            }
                            if (str != null) {
                                g(str);
                            }
                        } catch (Exception e) {
                            ae4.g(e, true);
                        }
                    }
                } else if (view instanceof tja) {
                    ((tja) view).a();
                }
            }
        }
    }

    public final void f(a87 a87Var, View view, int i) {
        if (!this.p0.j0()) {
            this.p0.i();
        }
        if (this.p0.j0()) {
            this.p0.s(a87Var, view, i);
        }
    }

    public final void g(String str) {
        if (gl.E3(str)) {
            ij.n0(this.M, str, true, true);
        } else {
            y01.u(this.L, str);
        }
    }

    public ArrayList<cub> getThemeDescriptions() {
        ArrayList<cub> arrayList = new ArrayList<>();
        arrayList.add(new cub(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.h5));
        arrayList.add(new cub(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.a7));
        int i = ctb.i7;
        eu euVar = this.b;
        arrayList.add(new cub(euVar, 8192, new Class[]{xja.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i));
        int i2 = ctb.k7;
        arrayList.add(new cub(euVar, 16384, new Class[]{xja.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub(euVar, 8, new Class[]{xja.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (bub) null, ctb.qj));
        arrayList.add(new cub(euVar, 0, new Class[]{ae6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bub) null, ctb.h6));
        arrayList.add(new cub(euVar, 8192, new Class[]{tja.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(euVar, 16384, new Class[]{tja.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub(euVar, 8192, new Class[]{aka.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(euVar, 16384, new Class[]{aka.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i2));
        z7b z7bVar = this.c;
        arrayList.add(new cub(z7bVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.G6));
        arrayList.add(new cub(z7bVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.y6));
        return arrayList;
    }

    public final void h(final long j, final long j2, final long j3, final long j4, final qj4 qj4Var, final boolean z, String str, boolean z2) {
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
        if (qj4Var == null) {
            b = -1;
        } else {
            b = qj4Var.d;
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
        this.E = qj4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        ii4 ii4Var = this.e;
        if (ii4Var != null) {
            gl.r(ii4Var);
        }
        mv3 mv3Var = this.g0;
        gl.r(mv3Var);
        if (!z3 || !z2) {
            ArrayList arrayList2 = this.e0;
            final boolean z5 = z3;
            ArrayList arrayList3 = this.d0;
            z7b z7bVar = this.c;
            ArrayList arrayList4 = this.f;
            long j5 = 0;
            if (!z4 && (qj4Var != null || j2 != 0 || j != 0 || j3 != 0 || j4 != 0)) {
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
                z7bVar.setVisibility(0);
                sb9 sb9Var = this.d;
                if (sb9Var != null) {
                    sb9Var.f();
                }
                this.Q++;
                eu euVar = this.b;
                if (euVar.getPinnedHeader() != null) {
                    arrayList = arrayList4;
                    euVar.getPinnedHeader().setAlpha(0.0f);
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
            sb9 sb9Var2 = this.d;
            if (sb9Var2 != null) {
                sb9Var2.f();
            }
            if (!z5) {
                mv3Var.run();
                z7bVar.e(true, !z2);
            }
            if (TextUtils.isEmpty(str2)) {
                arrayList2.clear();
                arrayList3.clear();
                qi4 qi4Var = this.i0;
                if (qi4Var != null) {
                    ((di3) qi4Var).i(false, null, null, false);
                }
            }
            final int i = this.Q + 1;
            this.Q = i;
            final int i2 = bgc.t0;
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
                    final aj4 aj4Var = aj4.this;
                    ArrayList arrayList5 = aj4Var.f;
                    final long j8 = j;
                    int i7 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                    long j9 = j2;
                    String str5 = str2;
                    final qj4 qj4Var2 = qj4Var;
                    int i8 = i2;
                    long j10 = j3;
                    long j11 = j4;
                    final boolean z6 = z5;
                    ArrayList arrayList6 = null;
                    if (i7 != 0 && j9 == 0) {
                        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                        tL_messages_search.q = str5;
                        tL_messages_search.limit = 20;
                        if (qj4Var2 == null) {
                            messagesFilter2 = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter2 = qj4Var2.e;
                        }
                        tL_messages_search.filter = messagesFilter2;
                        tL_messages_search.peer = fg7.s1(k5.a(i8).a).j1(j8);
                        if (j10 > 0) {
                            tL_messages_search.min_date = (int) (j10 / 1000);
                        }
                        if (j11 > 0) {
                            tL_messages_search.max_date = (int) (j11 / 1000);
                        }
                        if (z6) {
                            str5 = str5;
                            if (str5.equals(aj4Var.x) && !arrayList5.isEmpty()) {
                                tL_messages_search.offset_id = ((a87) m00.g(1, arrayList5)).e1();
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
                            vi7.a0(i8).M0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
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
                        if (qj4Var2 == null) {
                            messagesFilter = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter = qj4Var2.e;
                        }
                        tL_messages_searchGlobal2.filter = messagesFilter;
                        tL_messages_searchGlobal2.community = fg7.s1(i3).h1(j9);
                        if (j7 > 0) {
                            tL_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                        }
                        if (j6 > 0) {
                            tL_messages_searchGlobal2.max_date = (int) (j6 / 1000);
                        }
                        if (z6 && str5.equals(aj4Var.x) && !arrayList5.isEmpty()) {
                            a87 a87Var = (a87) m00.g(i6, arrayList5);
                            tL_messages_searchGlobal2.offset_id = a87Var.e1();
                            tL_messages_searchGlobal2.offset_rate = aj4Var.w;
                            tL_messages_searchGlobal2.offset_peer = fg7.s1(i3).j1(a87.B1(a87Var.k.peer_id));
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
                    aj4Var.x = str5;
                    aj4Var.y = str3;
                    final ArrayList arrayList9 = new ArrayList();
                    sj4.H1(aj4Var.x, arrayList9);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final int i9 = i;
                    final String str6 = str5;
                    final int i10 = i3;
                    final long j12 = j7;
                    connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new lhc() {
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
                                    a87 a87Var2 = new a87(i11, messages_messages.messages.get(i12), false, true);
                                    a87Var2.J5(str7, true);
                                    arrayList10.add(a87Var2);
                                }
                            }
                            final aj4 aj4Var2 = aj4.this;
                            final int i13 = i9;
                            final boolean z8 = z6;
                            final qj4 qj4Var3 = qj4Var2;
                            final long j13 = j8;
                            final long j14 = j12;
                            final ArrayList arrayList11 = arrayList8;
                            final ArrayList arrayList12 = arrayList9;
                            gl.d3(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.ki4.run():void");
                                }
                            });
                        }
                    });
                }
            };
            this.e = r0;
            gl.e3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 350L);
            ni4 ni4Var = this.l0;
            if (qj4Var == null) {
                ni4Var.setViewType(1);
                return;
            }
            byte b2 = qj4Var.d;
            if (b2 == 0) {
                if (!TextUtils.isEmpty(this.J)) {
                    ni4Var.setViewType(1);
                } else {
                    ni4Var.setViewType(2);
                }
            } else if (b2 == 1) {
                ni4Var.setViewType(3);
            } else if (b2 != 3 && b2 != 5) {
                if (b2 == 2) {
                    ni4Var.setViewType(5);
                }
            } else {
                ni4Var.setViewType(4);
            }
        }
    }

    public final void i(qi4 qi4Var, boolean z) {
        this.i0 = qi4Var;
        if (z && qi4Var != null) {
            ArrayList arrayList = this.d0;
            if (!arrayList.isEmpty()) {
                ((di3) qi4Var).i(false, arrayList, this.e0, this.f0);
            }
        }
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        eu euVar = this.b;
        if (z) {
            euVar.w1(0, i, 0, i2);
        } else {
            euVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) euVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.s0 = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = bgc.t0;
        this.r0 = i;
        nr7.f(i).b(this, nr7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.r0).n(this, nr7.l4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        sb9 sb9Var;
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
        if (b != b2 && (sb9Var = this.d) == this.V) {
            this.s0 = true;
            sb9Var.f();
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

    public void setBlurredBackgroundDrawableFactory(wl0 wl0Var) {
        zl0 zl0Var = new zl0(null);
        zl0Var.e = new i00((byte) 17);
        zl0Var.f(385875968, 402653183);
        zl0Var.e(385875968, 402653183);
        zl0Var.d(0, 0);
        zl0Var.f = 1.0f;
        zl0Var.h = 1.0f;
        ri4 ri4Var = this.n0;
        ul0 c = wl0Var.c(ri4Var, zl0Var, false);
        ri4Var.b = c;
        c.s(gl.M(11.5f));
        ri4Var.b.r(gl.M(5.0f));
    }

    public void setChatPreviewDelegate(e2a e2aVar) {
        this.j0 = e2aVar;
    }

    public void setUiCallback(zi4 zi4Var) {
        this.p0 = zi4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override
    public final void updateColors() {
        try {
            ri4 ri4Var = this.n0;
            if (ri4Var != null) {
                ri4Var.updateColors();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (i == 0) {
            a();
        }
    }

    @Override
    public final void D(float f, int i) {
    }
}
