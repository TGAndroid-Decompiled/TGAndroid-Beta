package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public class ej7 extends e implements r18 {
    public boolean H;
    public boolean I;
    public boolean J;
    public String K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final tt V;
    public ei9 W;
    public LinearLayout X;
    public int Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public ImageReceiver a0;
    public final long b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public cj7 d;
    public final zi7 d0;
    public v84 e;
    public FrameLayout e0;
    public bn9 f;
    public aj7 f0;
    public hh0 g0;
    public ug6 h;
    public final boolean h0;
    public ljb i0;
    public final ug7 n;
    public ajb r;
    public ajb s;
    public final jr w;
    public ly x;
    public final ArrayList y;

    public ej7(ug7 ug7Var) {
        super(null);
        long j;
        this.w = new jr(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new tt(0);
        this.d0 = new zi7(this, (byte) 0);
        this.n = ug7Var;
        if (ug7Var.k.fwd_from == null) {
            j = ug7Var.x0();
            this.b = j;
            this.c = ug7Var.f1();
        } else {
            j = -ug7Var.a1();
            this.b = j;
            this.c = ug7Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().N0(j);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.ak));
    }

    @Override
    public final View createView(Context context) {
        int i;
        CharSequence charSequence;
        String str;
        int i2;
        this.actionBar.setBackButtonImage(2131231248);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        m7c.h(j6c.U6, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        v84 v84Var = new v84(context, null);
        this.e = v84Var;
        v84Var.setText(on6.M0(2131747777, null));
        this.e.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.X = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        this.W = imageView;
        imageView.setAutoRepeat(true);
        this.W.f(2131624239, 120, 120, null);
        this.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        int i3 = j6c.xj;
        m7c.X(textView, i3, getResourceProvider());
        textView.setTag(Integer.valueOf(i3));
        textView.setText(on6.M0(2131748459, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i4 = j6c.yj;
        m7c.X(textView2, i4, getResourceProvider());
        textView2.setTag(Integer.valueOf(i4));
        textView2.setText(on6.M0(2131748458, null));
        textView2.setGravity(1);
        this.X.addView(this.W, zdf.t(120, 120, 1, 0, 0, 0, 20));
        this.X.addView(textView, zdf.t(-2, -2, 1, 0, 0, 0, 10));
        this.X.addView(textView2, zdf.r(-2, -2, 1));
        float f = 0.0f;
        this.X.setAlpha(0.0f);
        frameLayout2.addView(this.X, zdf.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        bn9 bn9Var = new bn9(context, getResourceProvider());
        this.f = bn9Var;
        bn9Var.y1();
        bn9 bn9Var2 = this.f;
        ug6 ug6Var = new ug6(1, false);
        this.h = ug6Var;
        bn9Var2.setLayoutManager(ug6Var);
        ((r3b) this.f.getItemAnimator()).m = false;
        bn9 bn9Var3 = this.f;
        cj7 cj7Var = new cj7(this, context);
        this.d = cj7Var;
        bn9Var3.setAdapter(cj7Var);
        bn9 bn9Var4 = this.f;
        if (on6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        bn9Var4.setVerticalScrollbarPosition(i);
        this.actionBar.setAdaptiveBackground(this.f);
        this.f.setOnItemClickListener(new qo4(this, (byte) 14));
        this.f.setOnItemLongClickListener(new vw6(this, (byte) 12));
        this.f.setOnScrollListener(new gs2(this, (byte) 29));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.e0 = frameLayout3;
        frameLayout3.addView(this.f, zdf.c(-1.0f, -1));
        this.e0.addView(this.e, zdf.c(-1.0f, -1));
        this.e0.setVisibility(8);
        frameLayout2.addView(this.e0, zdf.c(-1.0f, -1));
        cm.g3(this.d0, 300L);
        t0();
        this.f.setEmptyView(this.e);
        this.f0 = new aj7(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.a0 = imageReceiver;
        imageReceiver.o0(this.f0);
        this.a0.p0(cm.M(9.0f));
        this.c0 = false;
        ug7 ug7Var = this.n;
        int i5 = 50;
        if (!ug7Var.B4()) {
            if (!ug7Var.t5() && (ug7.W3(ug7Var.k) || ug7Var.Q3() || ug7.Q4(ug7Var.k))) {
                if (ug7Var.e5()) {
                    str = ug7Var.k.media.webpage.type;
                } else {
                    str = null;
                }
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    TLRPC.PhotoSize x = kj4.x(ug7Var.p0, 50, false, null, false);
                    TLRPC.PhotoSize x2 = kj4.x(ug7Var.p0, cm.a1(false), false, null, false);
                    if (x == x2) {
                        x2 = null;
                    }
                    if (x != null) {
                        this.c0 = true;
                        this.b0 = ug7.Q4(ug7Var.k);
                        String s = kj4.s(null, x2);
                        if (!ug7Var.z0 && !bw3.q(this.currentAccount).d(ug7Var) && !kj4.H(this.currentAccount).U(s)) {
                            this.a0.Z(null, null, qy5.f(x, ug7Var.n0), "50_50", null, this.n, 0);
                        } else {
                            if (ug7Var.D == 1 && x2 != null) {
                                i2 = x2.size;
                            } else {
                                i2 = 0;
                            }
                            this.a0.Y(qy5.f(x2, ug7Var.n0), "50_50", qy5.f(x, ug7Var.n0), "50_50", null, i2, null, this.n, 0);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(ug7Var.z)) {
                charSequence = ug7Var.z;
            } else {
                boolean isEmpty = TextUtils.isEmpty(ug7Var.k.message);
                CharSequence charSequence2 = ug7Var.v;
                if (!isEmpty) {
                    if (charSequence2.length() > 150) {
                        charSequence2 = charSequence2.subSequence(0, 150);
                    }
                    charSequence = m14.m(charSequence2, this.f0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = charSequence2;
                }
            }
            if (!ug7.Q4(ug7Var.k) && !ug7.W3(ug7Var.k)) {
                this.f0.setSubtitle(charSequence);
            } else {
                aj7 aj7Var = this.f0;
                if (aj7Var.getSubtitleTextView() != null) {
                    aj7Var.getSubtitleTextView().setVisibility(8);
                }
            }
        }
        if (!this.c0 && !ug7Var.B4()) {
            i5 = 56;
        } else {
            this.f0.setRightAvatarPadding(-cm.M(3.0f));
        }
        a aVar = this.actionBar;
        aj7 aj7Var2 = this.f0;
        if (!this.inPreviewMode) {
            f = i5;
        }
        aVar.addView(aj7Var2, 0, zdf.d(-2, -1.0f, 51, f, 0.0f, 40.0f, 0.0f));
        r0();
        this.f0.i(j6c.u0(i3, getResourceProvider()), j6c.u0(i4, getResourceProvider()));
        View subtitleTextView = this.f0.getSubtitleTextView();
        if (subtitleTextView instanceof t3b) {
            ((t3b) subtitleTextView).setLinkTextColor(j6c.u0(i4, getResourceProvider()));
        }
        m7c.l(this.actionBar, 1, j6c.A6, getResourceProvider());
        m7c.l(this.actionBar, 3, j6c.t8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new af0(false));
        this.actionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 10));
        this.f0.setOnClickListener(new k67(this, (byte) 2));
        s0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.a == null && chatFull.id == this.b) {
                r0();
                this.a = chatFull;
                p0();
                o0();
                s0();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        t3b t3bVar;
        ArrayList arrayList = new ArrayList();
        l20 l20Var = new l20(this, (byte) 11);
        aj7 aj7Var = this.f0;
        View view = null;
        if (aj7Var != null) {
            t3bVar = aj7Var.getTitleTextView();
        } else {
            t3bVar = null;
        }
        arrayList.add(new o7c(t3bVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.xj));
        aj7 aj7Var2 = this.f0;
        if (aj7Var2 != null) {
            view = aj7Var2.getSubtitleTextView();
        }
        arrayList.add(new o7c(j6c.yj, view));
        arrayList.add(new o7c(this.f, 0, new Class[]{ov6.class}, new String[]{"statusColor"}, (Drawable[]) null, l20Var, j6c.s6));
        arrayList.add(new o7c(this.f, 0, new Class[]{ov6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, l20Var, j6c.h6));
        arrayList.add(new o7c(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.A8));
        arrayList.add(new o7c(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.y8));
        arrayList.add(new o7c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.z8));
        njb.u0(this.r, arrayList, l20Var);
        njb.u0(this.s, arrayList, l20Var);
        return arrayList;
    }

    @Override
    public boolean isLightStatusBar() {
        if (lq2.h(j6c.u0(j6c.X5, getResourceProvider())) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void j0() {
        View subtitleTextView;
        bn9 bn9Var;
        bn9 bn9Var2;
        bn9 bn9Var3;
        bn9 bn9Var4;
        bn9 bn9Var5 = this.f;
        if (bn9Var5 != null) {
            int childCount = bn9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                bn9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                q0(bn9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = bn9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                bn9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                q0(bn9Var2.Z(i3));
                i3++;
            }
            int cachedChildCount = bn9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                bn9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                q0(bn9Var3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = bn9Var3.getAttachedScrapChildCount();
            while (true) {
                bn9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                q0(bn9Var4.R(i));
                i++;
            }
            bn9Var4.getRecycledViewPool().a();
        }
        hh0 hh0Var = this.g0;
        if (hh0Var != null) {
            hh0Var.b = true;
        }
        aj7 aj7Var = this.f0;
        if (aj7Var == null) {
            subtitleTextView = null;
        } else {
            subtitleTextView = aj7Var.getSubtitleTextView();
        }
        if (subtitleTextView instanceof t3b) {
            ((t3b) subtitleTextView).setLinkTextColor(j6c.u0(j6c.yj, getResourceProvider()));
        }
    }

    public final boolean k0(ug7 ug7Var) {
        if (ug7Var.B4() && (ug7Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            xv2.v(null, 2131744127, d51.b0(this), 2131624246, 36);
            return true;
        }
        return false;
    }

    public final void l0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        if (tL_error == null) {
            TL_stats.TL_publicForwards tL_publicForwards = (TL_stats.TL_publicForwards) tLObject;
            if ((tL_publicForwards.flags & 1) != 0) {
                this.K = tL_publicForwards.next_offset;
            } else {
                this.K = null;
            }
            int i = tL_publicForwards.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = tL_publicForwards.forwards.size();
            }
            if (this.K == null) {
                z = true;
            } else {
                z = false;
            }
            this.Z = z;
            getMessagesController().d4(tL_publicForwards.chats, false);
            getMessagesController().k4(tL_publicForwards.users, false);
            ArrayList<TL_stats.PublicForward> arrayList = tL_publicForwards.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_stats.PublicForward publicForward = arrayList.get(i2);
                i2++;
                TL_stats.PublicForward publicForward2 = publicForward;
                boolean z2 = publicForward2 instanceof TL_stories.TL_publicForwardStory;
                ArrayList arrayList2 = this.y;
                if (z2) {
                    TL_stories.TL_publicForwardStory tL_publicForwardStory = (TL_stories.TL_publicForwardStory) publicForward2;
                    tL_publicForwardStory.story.dialogId = gl3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    ug7 ug7Var = new ug7(this.currentAccount, storyItem);
                    ug7Var.r0(false);
                    arrayList2.add(ug7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new ug7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            v84 v84Var = this.e;
            if (v84Var != null) {
                v84Var.c();
            }
        }
        this.J = true;
        this.I = false;
        t0();
    }

    public final void m0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        if (tL_error == null) {
            TL_stats.TL_publicForwards tL_publicForwards = (TL_stats.TL_publicForwards) tLObject;
            if ((tL_publicForwards.flags & 1) != 0) {
                this.K = tL_publicForwards.next_offset;
            } else {
                this.K = null;
            }
            int i = tL_publicForwards.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = tL_publicForwards.forwards.size();
            }
            if (this.K == null) {
                z = true;
            } else {
                z = false;
            }
            this.Z = z;
            getMessagesController().d4(tL_publicForwards.chats, false);
            getMessagesController().k4(tL_publicForwards.users, false);
            ArrayList<TL_stats.PublicForward> arrayList = tL_publicForwards.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_stats.PublicForward publicForward = arrayList.get(i2);
                i2++;
                TL_stats.PublicForward publicForward2 = publicForward;
                boolean z2 = publicForward2 instanceof TL_stories.TL_publicForwardStory;
                ArrayList arrayList2 = this.y;
                if (z2) {
                    TL_stories.TL_publicForwardStory tL_publicForwardStory = (TL_stories.TL_publicForwardStory) publicForward2;
                    tL_publicForwardStory.story.dialogId = gl3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    ug7 ug7Var = new ug7(this.currentAccount, storyItem);
                    ug7Var.r0(false);
                    arrayList2.add(ug7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new ug7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            v84 v84Var = this.e;
            if (v84Var != null) {
                v84Var.c();
            }
        }
        this.J = true;
        this.I = false;
        t0();
    }

    public final void n0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TL_stats.StatsGraph statsGraph;
        TL_stats.StatsGraph statsGraph2;
        this.H = true;
        if (tL_error != null) {
            t0();
            return;
        }
        if (tLObject instanceof TL_stories.TL_stats_storyStats) {
            TL_stories.TL_stats_storyStats tL_stats_storyStats = (TL_stories.TL_stats_storyStats) tLObject;
            statsGraph = tL_stats_storyStats.views_graph;
            statsGraph2 = tL_stats_storyStats.reactions_by_emotion_graph;
        } else {
            TL_stats.TL_messageStats tL_messageStats = (TL_stats.TL_messageStats) tLObject;
            statsGraph = tL_messageStats.views_graph;
            statsGraph2 = tL_messageStats.reactions_by_emotion_graph;
        }
        this.r = njb.n0(statsGraph, on6.M0(2131743049, null), 1, false);
        this.s = njb.n0(statsGraph2, on6.M0(2131745991, null), 2, false);
        ajb ajbVar = this.r;
        if (ajbVar != null && ajbVar.d.a.length <= 5) {
            this.H = false;
            TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
            ajb ajbVar2 = this.r;
            tL_loadAsyncGraph.token = ajbVar2.g;
            long[] jArr = ajbVar2.d.a;
            tL_loadAsyncGraph.x = jArr[jArr.length - 1];
            tL_loadAsyncGraph.flags |= 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_loadAsyncGraph, new sh5(this, this.r.g + "_" + tL_loadAsyncGraph.x, tL_loadAsyncGraph, (byte) 17), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        t0();
    }

    public final void o0() {
        if (this.I) {
            return;
        }
        this.I = true;
        cj7 cj7Var = this.d;
        if (cj7Var != null) {
            cj7Var.f();
        }
        ug7 ug7Var = this.n;
        String str = "";
        if (ug7Var.B4()) {
            TL_stats.TL_getStoryPublicForwards tL_getStoryPublicForwards = new TL_stats.TL_getStoryPublicForwards();
            tL_getStoryPublicForwards.limit = 100;
            tL_getStoryPublicForwards.id = ug7Var.l.id;
            tL_getStoryPublicForwards.peer = getMessagesController().j1(-this.b);
            String str2 = this.K;
            if (str2 != null) {
                str = str2;
            }
            tL_getStoryPublicForwards.offset = str;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getStoryPublicForwards, new xi7(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TL_stats.TL_getMessagePublicForwards tL_getMessagePublicForwards = new TL_stats.TL_getMessagePublicForwards();
        tL_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = ug7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tL_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-ug7Var.a1());
        } else {
            tL_getMessagePublicForwards.msg_id = ug7Var.f1();
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-ug7.B0(ug7Var.k));
        }
        String str3 = this.K;
        if (str3 != null) {
            str = str3;
        }
        tL_getMessagePublicForwards.offset = str;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getMessagePublicForwards, new xi7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            p0();
            o0();
        } else {
            ep7.s1(this.currentAccount).e3(this.classGuid, this.b, true);
        }
        v18.f(this.currentAccount).b(this, v18.V);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, v18.V);
    }

    @Override
    public final void onResume() {
        super.onResume();
        cm.Y2(getParentActivity(), this.classGuid);
        cj7 cj7Var = this.d;
        if (cj7Var != null) {
            cj7Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            aj7 aj7Var = this.f0;
            if (aj7Var != null) {
                aj7Var.i(j6c.u0(j6c.xj, getResourceProvider()), j6c.u0(j6c.yj, getResourceProvider()));
            }
            j0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void p0() {
        TL_stats.TL_getMessageStats tL_getMessageStats;
        ug7 ug7Var = this.n;
        if (ug7Var.B4()) {
            TL_stories.TL_stats_getStoryStats tL_stats_getStoryStats = new TL_stories.TL_stats_getStoryStats();
            tL_stats_getStoryStats.id = ug7Var.l.id;
            tL_stats_getStoryStats.peer = getMessagesController().j1(-this.b);
            tL_getMessageStats = tL_stats_getStoryStats;
        } else {
            TL_stats.TL_getMessageStats tL_getMessageStats2 = new TL_stats.TL_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = ug7Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tL_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tL_getMessageStats2.channel = getMessagesController().h1(-ug7Var.a1());
                tL_getMessageStats = tL_getMessageStats2;
            } else {
                tL_getMessageStats2.msg_id = ug7Var.f1();
                tL_getMessageStats2.channel = getMessagesController().h1(-ug7.B0(ug7Var.k));
                tL_getMessageStats = tL_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tL_getMessageStats, new xi7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    public final void q0(View view) {
        if (view instanceof ov6) {
            ov6 ov6Var = (ov6) view;
            int u0 = j6c.u0(j6c.s6, getResourceProvider());
            int u02 = j6c.u0(j6c.h6, getResourceProvider());
            ov6Var.S = true;
            ov6Var.L = u0;
            ov6Var.M = u02;
            ov6Var.d(0);
        } else if (view instanceof yib) {
            ((yib) view).d();
            m7c.h(j6c.X5, getResourceProvider(), view);
        } else {
            boolean z = view instanceof aua;
            if (z && (view.getBackground() instanceof pq2) && (((pq2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((pq2) view.getBackground()).a).setColor(j6c.u0(j6c.U6, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                pq2 pq2Var = new pq2(new ColorDrawable(j6c.u0(j6c.U6, getResourceProvider())), j6c.W0(org.telegram.messenger.a.b, 2131231237, j6c.V6), 0, 0);
                pq2Var.x = true;
                view.setBackground(pq2Var);
            } else if (view instanceof ym1) {
                ((ym1) view).a();
            } else if (view instanceof dj7) {
                int i = dj7.d;
                ((dj7) view).a();
                m7c.h(j6c.X5, getResourceProvider(), view);
            }
        }
        if (view instanceof n84) {
            m7c.h(j6c.X5, getResourceProvider(), view);
        }
    }

    public final void r0() {
        ug7 ug7Var = this.n;
        boolean B4 = ug7Var.B4();
        aj7 aj7Var = this.f0;
        if (B4) {
            aj7Var.setTitle(on6.M0(2131743979, null));
            aj7 aj7Var2 = this.f0;
            if (aj7Var2.getSubtitleTextView() != null) {
                aj7Var2.getSubtitleTextView().setVisibility(8);
            }
            aj7 aj7Var3 = this.f0;
            aj7Var3.b = true;
            aj7Var3.setStoriesForceState(1);
            ArrayList arrayList = ug7Var.p0;
            if (arrayList != null) {
                this.f0.getAvatarImageView().j(qy5.f(kj4.x(arrayList, cm.a1(false), false, null, false), ug7Var.n0), "50_50", qy5.f(kj4.x(ug7Var.p0, 50, false, null, false), ug7Var.n0), "b1", 0, this.n);
                this.f0.setClipChildren(false);
                this.f0.getAvatarImageView().setScaleX(0.96f);
                this.f0.getAvatarImageView().setScaleY(0.96f);
                return;
            }
            return;
        }
        aj7Var.setTitle(on6.M0(2131746703, null));
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.b));
        if (M0 != null && !this.c0) {
            this.f0.setChatAvatar(M0);
        }
    }

    public final void s0() {
        TLRPC.ChatFull chatFull;
        if (this.h0 && (chatFull = this.a) != null && chatFull.can_view_stats) {
            s6 w = this.actionBar.w();
            ArrayList arrayList = w.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            w.removeAllViews();
            w.a(0, 2131231252).e(1, 2131232392, on6.M0(2131743078, null));
        }
    }

    public final void t0() {
        tt ttVar = this.V;
        ttVar.clear();
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.S = -1;
        this.R = -1;
        this.U = 0;
        if (this.J && this.H) {
            cm.r(this.d0);
            if (this.e0.getVisibility() == 8) {
                this.X.animate().alpha(0.0f).setListener(new g15(this, (byte) 26));
                this.e0.setVisibility(0);
                this.e0.setAlpha(0.0f);
                this.e0.animate().alpha(1.0f).start();
            }
            int i = this.U;
            this.S = i;
            this.R = i + 1;
            this.U = i + 3;
            ttVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.U;
                this.P = i2;
                this.U = i2 + 2;
                ttVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.U;
                this.Q = i3;
                this.U = i3 + 2;
                ttVar.add(Integer.valueOf(i3 + 1));
            }
            ArrayList arrayList = this.y;
            if (!arrayList.isEmpty()) {
                int i4 = this.U;
                int i5 = i4 + 1;
                this.U = i5;
                this.L = i4;
                this.M = i5;
                int size = arrayList.size() + i5;
                this.N = size;
                this.T = size;
                this.U = size + 2;
                ttVar.add(Integer.valueOf(size + 1));
                if (!this.Z) {
                    int i6 = this.U;
                    this.U = i6 + 1;
                    this.O = i6;
                }
            }
        }
        cj7 cj7Var = this.d;
        if (cj7Var != null) {
            cj7Var.f();
        }
    }

    public ej7(long j, ug7 ug7Var, boolean z) {
        super(null);
        this.w = new jr(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new tt(0);
        this.d0 = new zi7(this, (byte) 0);
        this.n = ug7Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().N0(j);
        this.h0 = z;
    }
}
