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
public final class po4 extends FrameLayout implements c6c, r18, df4 {
    public static final SpannableStringBuilder[] w0 = new SpannableStringBuilder[3];
    public hp4 H;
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
    public final ho4 W;
    public final fo0 a;
    public final io4 a0;
    public final ev b;
    public final no4 b0;
    public final rkb c;
    public final ko4 c0;
    public an9 d;
    public final mo4 d0;
    public yn4 e;
    public final ko4 e0;
    public final ArrayList f;
    public final ko4 f0;
    public final ArrayList g0;
    public final SparseArray h;
    public final ArrayList h0;
    public boolean i0;
    public final rz3 j0;
    public final bo4 k0;
    public fo4 l0;
    public zda m0;
    public final ArrayList n;
    public final ug6 n0;
    public final co4 o0;
    public final ro p0;
    public final go4 q0;
    public final HashMap r;
    public final b24 r0;
    public byte s;
    public oo4 s0;
    public boolean t0;
    public int u0;
    public boolean v0;
    public int w;
    public String x;
    public String y;

    public po4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new fo0(0, this, i83.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.W = new ho4(0, 0L);
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        this.j0 = new rz3(this, (byte) 5);
        this.k0 = new bo4(this);
        this.p0 = new ro((int[]) null);
        this.r0 = new b24(this, (byte) 26);
        this.P = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.O = parentActivity;
        m7c.h(j6c.X5, null, this);
        ev evVar = new ev((byte) 19, parentActivity, this);
        this.b = evVar;
        evVar.setOnItemClickListener(new t(this, (byte) 29));
        evVar.setOnItemLongClickListener(new ah3(this));
        ug6 ug6Var = new ug6();
        this.n0 = ug6Var;
        evVar.setLayoutManager(ug6Var);
        co4 co4Var = new co4((byte) 0, parentActivity, this);
        this.o0 = co4Var;
        addView(co4Var);
        addView(evVar);
        evVar.setSectionsType(2);
        evVar.setSkipDrawSection(true);
        evVar.setOnScrollListener(new do4(this));
        go4 go4Var = new go4(parentActivity);
        this.q0 = go4Var;
        String u = on6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(go4Var.c, u)) {
            go4Var.c = u;
            go4Var.a.t(u, true, true);
        }
        addView(go4Var, zdf.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.a0 = new io4(this);
        this.b0 = new no4(this, getContext());
        this.c0 = new ko4(this, getContext(), 1);
        this.d0 = new mo4(this, getContext());
        this.e0 = new ko4(this, getContext(), 4);
        this.f0 = new ko4(this, getContext(), 2);
        rkb rkbVar = new rkb(parentActivity, co4Var, 1, null);
        this.c = rkbVar;
        addView(rkbVar);
        evVar.setEmptyView(rkbVar);
        rkbVar.setVisibility(8);
        a();
    }

    public static CharSequence b(ug7 ug7Var, boolean z) {
        return c(ug7Var, z, 0, null);
    }

    public static CharSequence c(ug7 ug7Var, boolean z, int i, TextPaint textPaint) {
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
        if (ug7Var != null && (message = ug7Var.k) != null) {
            if (ug7.f4(message)) {
                ah9 c = bh9.f(ug7Var.K1).c(ug7.J1(ug7Var.k));
                if (c != null) {
                    return c.b;
                }
                return "";
            }
            CharSequence charSequence = null;
            if (ug7Var.v4()) {
                if (ug7Var.b1) {
                    return on6.M0(2131744782, null);
                }
                if (ug7Var.U0) {
                    return on6.M0(2131744783, null);
                }
                return on6.M0(2131744784, null);
            }
            SpannableStringBuilder[] spannableStringBuilderArr = w0;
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
                mq2 mq2Var = new mq2(i3, mutate);
                if (i == 1 || i == 2) {
                    mq2Var.L = 0.85f;
                }
                SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
                spannableStringBuilder.setSpan(mq2Var, 0, spannableStringBuilder.length(), 0);
            }
            TLRPC.Message message2 = ug7Var.k;
            if (message2.saved_peer_id != null) {
                if (ug7Var.S1() >= 0) {
                    user2 = ep7.s1(ztc.w0).X1(Long.valueOf(ug7Var.S1()));
                    chat = null;
                } else if (ug7Var.S1() < 0) {
                    chat = ep7.s1(ztc.w0).M0(Long.valueOf(-ug7Var.S1()));
                    user2 = null;
                    chat2 = null;
                } else {
                    user2 = null;
                    chat = null;
                }
                chat2 = chat;
            } else {
                if (message2.from_id.user_id != 0) {
                    user = ep7.s1(ztc.w0).X1(Long.valueOf(ug7Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if (ug7Var.k.from_id.chat_id != 0) {
                    chat = ep7.s1(ztc.w0).M0(Long.valueOf(ug7Var.k.peer_id.chat_id));
                } else {
                    chat = null;
                }
                if (chat == null) {
                    if (ug7Var.k.from_id.channel_id != 0) {
                        chat = ep7.s1(ztc.w0).M0(Long.valueOf(ug7Var.k.peer_id.channel_id));
                    } else {
                        chat = null;
                    }
                }
                if (ug7Var.k.peer_id.channel_id != 0) {
                    chat2 = ep7.s1(ztc.w0).M0(Long.valueOf(ug7Var.k.peer_id.channel_id));
                } else {
                    chat2 = null;
                }
                if (chat2 == null) {
                    if (ug7Var.k.peer_id.chat_id != 0) {
                        chat2 = ep7.s1(ztc.w0).M0(Long.valueOf(ug7Var.k.peer_id.chat_id));
                    } else {
                        chat2 = null;
                    }
                }
                if (!dg2.V(chat2) && !z) {
                    chat2 = null;
                }
                user2 = user;
            }
            if (user2 != null) {
                if (chat2 != null) {
                    CharSequence charSequence2 = chat2.title;
                    if (dg2.c0(chat2) && (f2 = ep7.s1(ztc.w0).m4.f(chat2.id, ug7.e2(ug7Var.K1, ug7Var.k, true, false))) != null) {
                        charSequence2 = lw4.j(f2, null, null);
                    }
                    if (textPaint == null) {
                        fontMetricsInt3 = null;
                    } else {
                        fontMetricsInt3 = textPaint.getFontMetricsInt();
                    }
                    CharSequence m = m14.m(charSequence2, fontMetricsInt3, false, null, 0);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String k = muc.k(user2, true);
                    if (textPaint == null) {
                        fontMetricsInt4 = null;
                    } else {
                        fontMetricsInt4 = textPaint.getFontMetricsInt();
                    }
                    spannableStringBuilder2.append(m14.m(k, fontMetricsInt4, false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                    charSequence = spannableStringBuilder2;
                } else {
                    String r = muc.r(user2);
                    if (textPaint == null) {
                        fontMetricsInt2 = null;
                    } else {
                        fontMetricsInt2 = textPaint.getFontMetricsInt();
                    }
                    charSequence = m14.m(r, fontMetricsInt2, false, null, 0);
                }
            } else if (chat != null) {
                CharSequence charSequence3 = chat.title;
                if (dg2.c0(chat) && (f = ep7.s1(ztc.w0).m4.f(chat.id, ug7.e2(ug7Var.K1, ug7Var.k, true, false))) != null) {
                    charSequence3 = lw4.j(f, null, null);
                }
                if (textPaint == null) {
                    fontMetricsInt = null;
                } else {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                charSequence = m14.m(charSequence3, fontMetricsInt, false, null, 0);
            }
            if (charSequence != null) {
                return charSequence;
            }
            return "";
        }
        return "";
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        int i;
        float f = this.a.e;
        go4 go4Var = this.q0;
        go4Var.setTranslationY((1.0f - f) * (-cm.M(24.0f)));
        go4Var.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        go4Var.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.Y6));
        hashSet.add(Integer.valueOf(j6c.Z6));
        hashSet.add(Integer.valueOf(j6c.e7));
        hashSet.add(Integer.valueOf(j6c.N8));
        hashSet.add(Integer.valueOf(j6c.W8));
        hashSet.add(Integer.valueOf(j6c.X8));
        hashSet.add(Integer.valueOf(j6c.w9));
        hashSet.add(Integer.valueOf(j6c.v9));
        hashSet.add(Integer.valueOf(j6c.t9));
        hashSet.add(Integer.valueOf(j6c.u9));
        hashSet.add(Integer.valueOf(j6c.s9));
        hashSet.add(Integer.valueOf(j6c.r9));
        hashSet.add(Integer.valueOf(j6c.q9));
        hashSet.add(Integer.valueOf(j6c.p9));
        hashSet.add(Integer.valueOf(j6c.o9));
        hashSet.add(Integer.valueOf(j6c.n9));
        hashSet.add(Integer.valueOf(j6c.m9));
        hashSet.add(Integer.valueOf(j6c.k9));
        hashSet.add(Integer.valueOf(j6c.j9));
        hashSet.add(Integer.valueOf(j6c.d9));
        hashSet.add(Integer.valueOf(j6c.g9));
        hashSet.add(Integer.valueOf(j6c.a9));
        hashSet.add(Integer.valueOf(j6c.c9));
        hashSet.add(Integer.valueOf(j6c.T8));
        hashSet.add(Integer.valueOf(j6c.R8));
        hashSet.add(Integer.valueOf(j6c.V8));
        hashSet.add(Integer.valueOf(j6c.U8));
        hashSet.add(Integer.valueOf(j6c.Q8));
        hashSet.add(Integer.valueOf(j6c.P8));
        hashSet.add(Integer.valueOf(j6c.O8));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.si));
        hashSet.add(Integer.valueOf(j6c.ti));
        hashSet.add(Integer.valueOf(j6c.E6));
        hashSet.add(Integer.valueOf(j6c.D6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.kj));
        hashSet.add(Integer.valueOf(j6c.ri));
        hashSet.add(Integer.valueOf(j6c.u6));
    }

    public final void d(java.util.ArrayList r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.po4.d(java.util.ArrayList, long):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            ev evVar = this.b;
            int childCount = evVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (evVar.getChildAt(i3) instanceof yk3) {
                    ((yk3) evVar.getChildAt(i3)).h0(0, true);
                }
                evVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, ug7 ug7Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        if (ug7Var != null) {
            if (this.s0.k()) {
                this.s0.g(ug7Var, view, i2);
            } else if (view instanceof yk3) {
                this.s0.h(ug7Var);
            } else {
                byte b = this.H.d;
                bo4 bo4Var = this.k0;
                ArrayList arrayList = this.f;
                String str2 = null;
                e eVar = this.P;
                if (b == 0) {
                    PhotoViewer.q0().T1(null, eVar, null);
                    PhotoViewer.q0().n1(arrayList, i, 0L, 0L, 0L, bo4Var);
                    this.V = PhotoViewer.q0().c;
                } else if (b != 3 && b != 5) {
                    if (b == 1) {
                        if (view instanceof jwa) {
                            jwa jwaVar = (jwa) view;
                            TLRPC.Document F0 = ug7Var.F0();
                            if (jwaVar.K) {
                                if (ug7Var.x()) {
                                    PhotoViewer.q0().T1(null, eVar, null);
                                    int indexOf = arrayList.indexOf(ug7Var);
                                    if (indexOf < 0) {
                                        ArrayList r = ny6.r(ug7Var);
                                        PhotoViewer.q0().T1(null, eVar, null);
                                        PhotoViewer.q0().n1(r, 0, 0L, 0L, 0L, bo4Var);
                                        this.V = PhotoViewer.q0().c;
                                        return;
                                    }
                                    PhotoViewer.q0().T1(null, eVar, null);
                                    PhotoViewer.q0().n1(arrayList, indexOf, 0L, 0L, 0L, bo4Var);
                                    this.V = PhotoViewer.q0().c;
                                    return;
                                }
                                cm.t2(ug7Var, this.O, eVar);
                            } else if (!jwaVar.J) {
                                ug7 message = jwaVar.getMessage();
                                message.P = true;
                                kj4.H(k5.a(ztc.w0).a).Z(F0, message, 0, 0);
                                jwaVar.f(true);
                            } else {
                                kj4.H(k5.a(ztc.w0).a).g(F0);
                                jwaVar.f(true);
                            }
                        }
                    } else if (b == 2) {
                        try {
                            TLRPC.MessageMedia messageMedia = ug7Var.k.media;
                            if (messageMedia != null) {
                                webPage = messageMedia.webpage;
                            } else {
                                webPage = null;
                            }
                            if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.L1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.L1.O().k(ug7Var) == null) {
                                        eVar.createArticleViewer(false).L(ug7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str3 = webPage.embed_url;
                                if (str3 != null && str3.length() != 0) {
                                    f14.D0(this.P, ug7Var, this.k0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                ArrayList arrayList2 = ((mwa) view).I;
                                if (arrayList2.size() > 0) {
                                    str2 = ((CharSequence) arrayList2.get(0)).toString();
                                }
                                str = str2;
                            }
                            if (str != null) {
                                g(str);
                            }
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                    }
                } else if (view instanceof fwa) {
                    ((fwa) view).a();
                }
            }
        }
    }

    public final void f(ug7 ug7Var, View view, int i) {
        if (!this.s0.k()) {
            this.s0.c();
        }
        if (this.s0.k()) {
            this.s0.g(ug7Var, view, i);
        }
    }

    public final void g(String str) {
        if (cm.G3(str)) {
            ek.n0(this.P, str, true, true);
        } else {
            l21.u(this.O, str);
        }
    }

    public ArrayList<o7c> getThemeDescriptions() {
        ArrayList<o7c> arrayList = new ArrayList<>();
        arrayList.add(new o7c(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b5));
        arrayList.add(new o7c(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.U6));
        int i = j6c.c7;
        ev evVar = this.b;
        arrayList.add(new o7c(evVar, 8192, new Class[]{jwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i));
        int i2 = j6c.e7;
        arrayList.add(new o7c(evVar, 16384, new Class[]{jwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(evVar, 8, new Class[]{jwa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (n7c) null, j6c.ij));
        arrayList.add(new o7c(evVar, 0, new Class[]{tm6.class}, new String[]{"progressBar"}, (Drawable[]) null, (n7c) null, j6c.b6));
        arrayList.add(new o7c(evVar, 8192, new Class[]{fwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(evVar, 16384, new Class[]{fwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(evVar, 8192, new Class[]{mwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(evVar, 16384, new Class[]{mwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        rkb rkbVar = this.c;
        arrayList.add(new o7c(rkbVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.A6));
        arrayList.add(new o7c(rkbVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.s6));
        return arrayList;
    }

    public final void h(final long j, final long j2, final long j3, final long j4, final hp4 hp4Var, final boolean z, String str, boolean z2) {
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
        if (hp4Var == null) {
            b = -1;
        } else {
            b = hp4Var.d;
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
        this.H = hp4Var;
        this.I = j;
        this.J = j2;
        this.L = j3;
        this.K = j4;
        this.M = str2;
        this.N = z;
        yn4 yn4Var = this.e;
        if (yn4Var != null) {
            cm.r(yn4Var);
        }
        rz3 rz3Var = this.j0;
        cm.r(rz3Var);
        if (!z3 || !z2) {
            ArrayList arrayList2 = this.h0;
            final boolean z5 = z3;
            ArrayList arrayList3 = this.g0;
            rkb rkbVar = this.c;
            ArrayList arrayList4 = this.f;
            long j5 = 0;
            if (!z4 && (hp4Var != null || j2 != 0 || j != 0 || j3 != 0 || j4 != 0)) {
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
                rkbVar.setVisibility(0);
                an9 an9Var = this.d;
                if (an9Var != null) {
                    an9Var.f();
                }
                this.T++;
                ev evVar = this.b;
                if (evVar.getPinnedHeader() != null) {
                    arrayList = arrayList4;
                    evVar.getPinnedHeader().setAlpha(0.0f);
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
            an9 an9Var2 = this.d;
            if (an9Var2 != null) {
                an9Var2.f();
            }
            if (!z5) {
                rz3Var.run();
                rkbVar.e(true, !z2);
            }
            if (TextUtils.isEmpty(str2)) {
                arrayList2.clear();
                arrayList3.clear();
                fo4 fo4Var = this.l0;
                if (fo4Var != null) {
                    ((hm3) fo4Var).i(false, null, null, false);
                }
            }
            final int i = this.T + 1;
            this.T = i;
            final int i2 = ztc.w0;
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
                    final po4 po4Var = po4.this;
                    ArrayList arrayList5 = po4Var.f;
                    final long j8 = j;
                    int i7 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                    long j9 = j2;
                    String str5 = str2;
                    final hp4 hp4Var2 = hp4Var;
                    int i8 = i2;
                    long j10 = j3;
                    long j11 = j4;
                    final boolean z6 = z5;
                    ArrayList arrayList6 = null;
                    if (i7 != 0 && j9 == 0) {
                        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                        tL_messages_search.q = str5;
                        tL_messages_search.limit = 20;
                        if (hp4Var2 == null) {
                            messagesFilter2 = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter2 = hp4Var2.e;
                        }
                        tL_messages_search.filter = messagesFilter2;
                        tL_messages_search.peer = ep7.s1(k5.a(i8).a).j1(j8);
                        if (j10 > 0) {
                            tL_messages_search.min_date = (int) (j10 / 1000);
                        }
                        if (j11 > 0) {
                            tL_messages_search.max_date = (int) (j11 / 1000);
                        }
                        if (z6) {
                            str5 = str5;
                            if (str5.equals(po4Var.x) && !arrayList5.isEmpty()) {
                                tL_messages_search.offset_id = ((ug7) y40.g(1, arrayList5)).f1();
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
                            sr7.a0(i8).P0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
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
                        if (hp4Var2 == null) {
                            messagesFilter = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter = hp4Var2.e;
                        }
                        tL_messages_searchGlobal2.filter = messagesFilter;
                        tL_messages_searchGlobal2.community = ep7.s1(i3).h1(j9);
                        if (j7 > 0) {
                            tL_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                        }
                        if (j6 > 0) {
                            tL_messages_searchGlobal2.max_date = (int) (j6 / 1000);
                        }
                        if (z6 && str5.equals(po4Var.x) && !arrayList5.isEmpty()) {
                            ug7 ug7Var = (ug7) y40.g(i6, arrayList5);
                            tL_messages_searchGlobal2.offset_id = ug7Var.f1();
                            tL_messages_searchGlobal2.offset_rate = po4Var.w;
                            tL_messages_searchGlobal2.offset_peer = ep7.s1(i3).j1(ug7.C1(ug7Var.k.peer_id));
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
                    po4Var.x = str5;
                    po4Var.y = str3;
                    final ArrayList arrayList9 = new ArrayList();
                    jp4.I1(po4Var.x, arrayList9);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final int i9 = i;
                    final String str6 = str5;
                    final int i10 = i3;
                    final long j12 = j7;
                    connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new rvc() {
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
                                    ug7 ug7Var2 = new ug7(i11, messages_messages.messages.get(i12), false, true);
                                    ug7Var2.R5(str7, true);
                                    arrayList10.add(ug7Var2);
                                }
                            }
                            final po4 po4Var2 = po4.this;
                            final int i13 = i9;
                            final boolean z8 = z6;
                            final hp4 hp4Var3 = hp4Var2;
                            final long j13 = j8;
                            final long j14 = j12;
                            final ArrayList arrayList11 = arrayList8;
                            final ArrayList arrayList12 = arrayList9;
                            cm.f3(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.ao4.run():void");
                                }
                            });
                        }
                    });
                }
            };
            this.e = r0;
            cm.g3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 350L);
            co4 co4Var = this.o0;
            if (hp4Var == null) {
                co4Var.setViewType(1);
                return;
            }
            byte b2 = hp4Var.d;
            if (b2 == 0) {
                if (!TextUtils.isEmpty(this.M)) {
                    co4Var.setViewType(1);
                } else {
                    co4Var.setViewType(2);
                }
            } else if (b2 == 1) {
                co4Var.setViewType(3);
            } else if (b2 != 3 && b2 != 5) {
                if (b2 == 2) {
                    co4Var.setViewType(5);
                }
            } else {
                co4Var.setViewType(4);
            }
        }
    }

    public final void i(fo4 fo4Var, boolean z) {
        this.l0 = fo4Var;
        if (z && fo4Var != null) {
            ArrayList arrayList = this.g0;
            if (!arrayList.isEmpty()) {
                ((hm3) fo4Var).i(false, arrayList, this.h0, this.i0);
            }
        }
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.v0 = z;
        setPadding(0, i, 0, i2);
        ev evVar = this.b;
        if (z) {
            evVar.x1(0, i, 0, i2);
        } else {
            evVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) evVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.v0 = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = ztc.w0;
        this.u0 = i;
        v18.f(i).b(this, v18.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.u0).n(this, v18.n4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        an9 an9Var;
        byte b = this.s;
        byte b2 = 3;
        if (cm.R1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (an9Var = this.d) == this.b0) {
            this.v0 = true;
            an9Var.f();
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

    public void setBlurredBackgroundDrawableFactory(jn0 jn0Var) {
        nn0 nn0Var = new nn0(null);
        nn0Var.e = new xz((byte) 19);
        nn0Var.d(385875968, 402653183);
        nn0Var.c(385875968, 402653183);
        nn0Var.b(0, 0);
        nn0Var.f = 1.0f;
        nn0Var.h = 1.0f;
        go4 go4Var = this.q0;
        hn0 c = jn0Var.c(go4Var, nn0Var, false);
        go4Var.b = c;
        c.s(cm.M(11.5f));
        go4Var.b.r(cm.M(5.0f));
    }

    public void setChatPreviewDelegate(zda zdaVar) {
        this.m0 = zdaVar;
    }

    public void setUiCallback(oo4 oo4Var) {
        this.s0 = oo4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.t0 = z;
    }

    @Override
    public final void updateColors() {
        try {
            go4 go4Var = this.q0;
            if (go4Var != null) {
                go4Var.updateColors();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void z0(float f, int i) {
    }
}
