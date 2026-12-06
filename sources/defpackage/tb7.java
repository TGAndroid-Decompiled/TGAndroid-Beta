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
public class tb7 extends e implements ut7 {
    public boolean E;
    public boolean F;
    public boolean G;
    public String H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public final kt S;
    public g99 T;
    public LinearLayout U;
    public int V;
    public boolean W;
    public ImageReceiver X;
    public boolean Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public final q97 a0;
    public final long b;
    public FrameLayout b0;
    public final int c;
    public pb7 c0;
    public rb7 d;
    public rg0 d0;
    public j54 e;
    public final boolean e0;
    public ce9 f;
    public i9b f0;
    public l96 h;
    public final k97 n;
    public x8b r;
    public x8b s;
    public final ar w;
    public k9b x;
    public final ArrayList y;

    public tb7(k97 k97Var) {
        super(null);
        long j;
        this.w = new ar(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new kt(0);
        this.a0 = new q97(this, (byte) 1);
        this.n = k97Var;
        if (k97Var.k.fwd_from == null) {
            j = k97Var.x0();
            this.b = j;
            this.c = k97Var.f1();
        } else {
            j = -k97Var.a1();
            this.b = j;
            this.c = k97Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().N0(j);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.gk));
    }

    public final void c0() {
        View subtitleTextView;
        ce9 ce9Var;
        ce9 ce9Var2;
        ce9 ce9Var3;
        ce9 ce9Var4;
        ce9 ce9Var5 = this.f;
        if (ce9Var5 != null) {
            int childCount = ce9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                ce9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                j0(ce9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = ce9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                ce9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                j0(ce9Var2.X(i3));
                i3++;
            }
            int cachedChildCount = ce9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                ce9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                j0(ce9Var3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = ce9Var3.getAttachedScrapChildCount();
            while (true) {
                ce9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                j0(ce9Var4.P(i));
                i++;
            }
            ce9Var4.getRecycledViewPool().a();
        }
        rg0 rg0Var = this.d0;
        if (rg0Var != null) {
            rg0Var.b = true;
        }
        pb7 pb7Var = this.c0;
        if (pb7Var == null) {
            subtitleTextView = null;
        } else {
            subtitleTextView = pb7Var.getSubtitleTextView();
        }
        if (subtitleTextView instanceof tta) {
            ((tta) subtitleTextView).setLinkTextColor(svb.w0(svb.Ej, getResourceProvider()));
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        CharSequence charSequence;
        String str;
        int i2;
        this.actionBar.setBackButtonImage(2131231246);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        qwb.h(svb.a7, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        j54 j54Var = new j54(context, null);
        this.e = j54Var;
        j54Var.setText(fg6.M0(2131747846, null));
        this.e.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.U = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        this.T = imageView;
        imageView.setAutoRepeat(true);
        this.T.f(2131624226, 120, 120, null);
        this.T.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        int i3 = svb.Dj;
        qwb.X(textView, i3, getResourceProvider());
        textView.setTag(Integer.valueOf(i3));
        textView.setText(fg6.M0(2131748521, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i4 = svb.Ej;
        qwb.X(textView2, i4, getResourceProvider());
        textView2.setTag(Integer.valueOf(i4));
        textView2.setText(fg6.M0(2131748520, null));
        textView2.setGravity(1);
        this.U.addView(this.T, n0f.t(120, 120, 1, 0, 0, 0, 20));
        this.U.addView(textView, n0f.t(-2, -2, 1, 0, 0, 0, 10));
        this.U.addView(textView2, n0f.r(-2, -2, 1));
        float f = 0.0f;
        this.U.setAlpha(0.0f);
        frameLayout2.addView(this.U, n0f.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        ce9 ce9Var = new ce9(context, getResourceProvider());
        this.f = ce9Var;
        ce9Var.y1();
        ce9 ce9Var2 = this.f;
        l96 l96Var = new l96(1, false);
        this.h = l96Var;
        ce9Var2.setLayoutManager(l96Var);
        ((rta) this.f.getItemAnimator()).m = false;
        ce9 ce9Var3 = this.f;
        rb7 rb7Var = new rb7(this, context);
        this.d = rb7Var;
        ce9Var3.setAdapter(rb7Var);
        ce9 ce9Var4 = this.f;
        if (fg6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        ce9Var4.setVerticalScrollbarPosition(i);
        this.actionBar.setAdaptiveBackground(this.f);
        this.f.setOnItemClickListener(new hk4(this, (byte) 13));
        this.f.setOnItemLongClickListener(new sq6(this, (byte) 11));
        this.f.setOnScrollListener(new lq2(this, (byte) 28));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b0 = frameLayout3;
        frameLayout3.addView(this.f, n0f.c(-1.0f, -1));
        this.b0.addView(this.e, n0f.c(-1.0f, -1));
        this.b0.setVisibility(8);
        frameLayout2.addView(this.b0, n0f.c(-1.0f, -1));
        ul.f3(this.a0, 300L);
        m0();
        this.f.setEmptyView(this.e);
        this.c0 = new pb7(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.X = imageReceiver;
        imageReceiver.p0(this.c0);
        this.X.q0(ul.M(9.0f));
        this.Z = false;
        k97 k97Var = this.n;
        int i5 = 50;
        if (!k97Var.x4()) {
            if (!k97Var.n5() && (k97.S3(k97Var.k) || k97Var.M3() || k97.L4(k97Var.k))) {
                if (k97Var.Z4()) {
                    str = k97Var.k.media.webpage.type;
                } else {
                    str = null;
                }
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    TLRPC.PhotoSize x = df4.x(k97Var.p0, 50, false, null, false);
                    TLRPC.PhotoSize x2 = df4.x(k97Var.p0, ul.Z0(false), false, null, false);
                    if (x == x2) {
                        x2 = null;
                    }
                    if (x != null) {
                        this.Z = true;
                        this.Y = k97.L4(k97Var.k);
                        String s = df4.s(null, x2);
                        if (!k97Var.z0 && !ss3.q(this.currentAccount).d(k97Var) && !df4.H(this.currentAccount).U(s)) {
                            this.X.a0(null, null, sr5.f(x, k97Var.n0), "50_50", null, this.n, 0);
                        } else {
                            if (k97Var.D == 1 && x2 != null) {
                                i2 = x2.size;
                            } else {
                                i2 = 0;
                            }
                            this.X.Z(sr5.f(x2, k97Var.n0), "50_50", sr5.f(x, k97Var.n0), "50_50", null, i2, null, this.n, 0);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(k97Var.z)) {
                charSequence = k97Var.z;
            } else {
                boolean isEmpty = TextUtils.isEmpty(k97Var.k.message);
                CharSequence charSequence2 = k97Var.v;
                if (!isEmpty) {
                    if (charSequence2.length() > 150) {
                        charSequence2 = charSequence2.subSequence(0, 150);
                    }
                    charSequence = yx3.m(charSequence2, this.c0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = charSequence2;
                }
            }
            if (!k97.L4(k97Var.k) && !k97.S3(k97Var.k)) {
                this.c0.setSubtitle(charSequence);
            } else {
                pb7 pb7Var = this.c0;
                if (pb7Var.getSubtitleTextView() != null) {
                    pb7Var.getSubtitleTextView().setVisibility(8);
                }
            }
        }
        if (!this.Z && !k97Var.x4()) {
            i5 = 56;
        } else {
            this.c0.setRightAvatarPadding(-ul.M(3.0f));
        }
        a aVar = this.actionBar;
        pb7 pb7Var2 = this.c0;
        if (!this.inPreviewMode) {
            f = i5;
        }
        aVar.addView(pb7Var2, 0, n0f.d(-2, -1.0f, 51, f, 0.0f, 40.0f, 0.0f));
        k0();
        this.c0.i(svb.w0(i3, getResourceProvider()), svb.w0(i4, getResourceProvider()));
        View subtitleTextView = this.c0.getSubtitleTextView();
        if (subtitleTextView instanceof tta) {
            ((tta) subtitleTextView).setLinkTextColor(svb.w0(i4, getResourceProvider()));
        }
        qwb.l(this.actionBar, 1, svb.G6, getResourceProvider());
        qwb.l(this.actionBar, 3, svb.z8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new je0(false));
        this.actionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 10));
        this.c0.setOnClickListener(new bf5(this, (byte) 28));
        l0();
        return this.fragmentView;
    }

    public final boolean d0(k97 k97Var) {
        if (k97Var.x4() && (k97Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            gu2.u(null, 2131744202, h41.b0(this), 2131624233, 36);
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.a == null && chatFull.id == this.b) {
                k0();
                this.a = chatFull;
                i0();
                h0();
                l0();
            }
        }
    }

    public final void e0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        if (tL_error == null) {
            TL_stats.TL_publicForwards tL_publicForwards = (TL_stats.TL_publicForwards) tLObject;
            if ((tL_publicForwards.flags & 1) != 0) {
                this.H = tL_publicForwards.next_offset;
            } else {
                this.H = null;
            }
            int i = tL_publicForwards.count;
            if (i != 0) {
                this.V = i;
            } else if (this.V == 0) {
                this.V = tL_publicForwards.forwards.size();
            }
            if (this.H == null) {
                z = true;
            } else {
                z = false;
            }
            this.W = z;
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
                    tL_publicForwardStory.story.dialogId = ai3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    k97 k97Var = new k97(this.currentAccount, storyItem);
                    k97Var.r0(false);
                    arrayList2.add(k97Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new k97(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            j54 j54Var = this.e;
            if (j54Var != null) {
                j54Var.c();
            }
        }
        this.G = true;
        this.F = false;
        m0();
    }

    public final void f0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        if (tL_error == null) {
            TL_stats.TL_publicForwards tL_publicForwards = (TL_stats.TL_publicForwards) tLObject;
            if ((tL_publicForwards.flags & 1) != 0) {
                this.H = tL_publicForwards.next_offset;
            } else {
                this.H = null;
            }
            int i = tL_publicForwards.count;
            if (i != 0) {
                this.V = i;
            } else if (this.V == 0) {
                this.V = tL_publicForwards.forwards.size();
            }
            if (this.H == null) {
                z = true;
            } else {
                z = false;
            }
            this.W = z;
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
                    tL_publicForwardStory.story.dialogId = ai3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    k97 k97Var = new k97(this.currentAccount, storyItem);
                    k97Var.r0(false);
                    arrayList2.add(k97Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new k97(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            j54 j54Var = this.e;
            if (j54Var != null) {
                j54Var.c();
            }
        }
        this.G = true;
        this.F = false;
        m0();
    }

    public final void g0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TL_stats.StatsGraph statsGraph;
        TL_stats.StatsGraph statsGraph2;
        this.E = true;
        if (tL_error != null) {
            m0();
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
        this.r = l9b.g0(statsGraph, fg6.M0(2131743124, null), 1, false);
        this.s = l9b.g0(statsGraph2, fg6.M0(2131746060, null), 2, false);
        x8b x8bVar = this.r;
        if (x8bVar != null && x8bVar.d.a.length <= 5) {
            this.E = false;
            TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
            x8b x8bVar2 = this.r;
            tL_loadAsyncGraph.token = x8bVar2.g;
            long[] jArr = x8bVar2.d.a;
            tL_loadAsyncGraph.x = jArr[jArr.length - 1];
            tL_loadAsyncGraph.flags |= 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_loadAsyncGraph, new ua5(this, this.r.g + "_" + tL_loadAsyncGraph.x, tL_loadAsyncGraph, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        m0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        tta ttaVar;
        ArrayList arrayList = new ArrayList();
        x10 x10Var = new x10(this, (byte) 11);
        pb7 pb7Var = this.c0;
        View view = null;
        if (pb7Var != null) {
            ttaVar = pb7Var.getTitleTextView();
        } else {
            ttaVar = null;
        }
        arrayList.add(new swb(ttaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Dj));
        pb7 pb7Var2 = this.c0;
        if (pb7Var2 != null) {
            view = pb7Var2.getSubtitleTextView();
        }
        arrayList.add(new swb(svb.Ej, view));
        arrayList.add(new swb(this.f, 0, new Class[]{co6.class}, new String[]{"statusColor"}, (Drawable[]) null, x10Var, svb.y6));
        arrayList.add(new swb(this.f, 0, new Class[]{co6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, x10Var, svb.n6));
        arrayList.add(new swb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.G8));
        arrayList.add(new swb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.E8));
        arrayList.add(new swb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.F8));
        l9b.n0(this.r, arrayList, x10Var);
        l9b.n0(this.s, arrayList, x10Var);
        return arrayList;
    }

    public final void h0() {
        if (this.F) {
            return;
        }
        this.F = true;
        rb7 rb7Var = this.d;
        if (rb7Var != null) {
            rb7Var.f();
        }
        k97 k97Var = this.n;
        String str = "";
        if (k97Var.x4()) {
            TL_stats.TL_getStoryPublicForwards tL_getStoryPublicForwards = new TL_stats.TL_getStoryPublicForwards();
            tL_getStoryPublicForwards.limit = 100;
            tL_getStoryPublicForwards.id = k97Var.l.id;
            tL_getStoryPublicForwards.peer = getMessagesController().j1(-this.b);
            String str2 = this.H;
            if (str2 != null) {
                str = str2;
            }
            tL_getStoryPublicForwards.offset = str;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getStoryPublicForwards, new nb7(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TL_stats.TL_getMessagePublicForwards tL_getMessagePublicForwards = new TL_stats.TL_getMessagePublicForwards();
        tL_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = k97Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tL_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-k97Var.a1());
        } else {
            tL_getMessagePublicForwards.msg_id = k97Var.f1();
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-k97.B0(k97Var.k));
        }
        String str3 = this.H;
        if (str3 != null) {
            str = str3;
        }
        tL_getMessagePublicForwards.offset = str;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getMessagePublicForwards, new nb7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void i0() {
        TL_stats.TL_getMessageStats tL_getMessageStats;
        k97 k97Var = this.n;
        if (k97Var.x4()) {
            TL_stories.TL_stats_getStoryStats tL_stats_getStoryStats = new TL_stories.TL_stats_getStoryStats();
            tL_stats_getStoryStats.id = k97Var.l.id;
            tL_stats_getStoryStats.peer = getMessagesController().j1(-this.b);
            tL_getMessageStats = tL_stats_getStoryStats;
        } else {
            TL_stats.TL_getMessageStats tL_getMessageStats2 = new TL_stats.TL_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = k97Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tL_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tL_getMessageStats2.channel = getMessagesController().h1(-k97Var.a1());
                tL_getMessageStats = tL_getMessageStats2;
            } else {
                tL_getMessageStats2.msg_id = k97Var.f1();
                tL_getMessageStats2.channel = getMessagesController().h1(-k97.B0(k97Var.k));
                tL_getMessageStats = tL_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tL_getMessageStats, new nb7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    @Override
    public boolean isLightStatusBar() {
        if (qo2.h(svb.w0(svb.d6, getResourceProvider())) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void j0(View view) {
        if (view instanceof co6) {
            co6 co6Var = (co6) view;
            int w0 = svb.w0(svb.y6, getResourceProvider());
            int w02 = svb.w0(svb.n6, getResourceProvider());
            co6Var.P = true;
            co6Var.I = w0;
            co6Var.J = w02;
            co6Var.d(0);
        } else if (view instanceof v8b) {
            ((v8b) view).d();
            qwb.h(svb.d6, getResourceProvider(), view);
        } else {
            boolean z = view instanceof xja;
            if (z && (view.getBackground() instanceof uo2) && (((uo2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((uo2) view.getBackground()).a).setColor(svb.w0(svb.a7, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                uo2 uo2Var = new uo2(new ColorDrawable(svb.w0(svb.a7, getResourceProvider())), svb.X0(org.telegram.messenger.a.b, 2131231235, svb.b7), 0, 0);
                uo2Var.x = true;
                view.setBackground(uo2Var);
            } else if (view instanceof xl1) {
                ((xl1) view).a();
            } else if (view instanceof sb7) {
                int i = sb7.d;
                ((sb7) view).a();
                qwb.h(svb.d6, getResourceProvider(), view);
            }
        }
        if (view instanceof b54) {
            qwb.h(svb.d6, getResourceProvider(), view);
        }
    }

    public final void k0() {
        k97 k97Var = this.n;
        boolean x4 = k97Var.x4();
        pb7 pb7Var = this.c0;
        if (x4) {
            pb7Var.setTitle(fg6.M0(2131744054, null));
            pb7 pb7Var2 = this.c0;
            if (pb7Var2.getSubtitleTextView() != null) {
                pb7Var2.getSubtitleTextView().setVisibility(8);
            }
            pb7 pb7Var3 = this.c0;
            pb7Var3.b = true;
            pb7Var3.setStoriesForceState(1);
            ArrayList arrayList = k97Var.p0;
            if (arrayList != null) {
                this.c0.getAvatarImageView().j(sr5.f(df4.x(arrayList, ul.Z0(false), false, null, false), k97Var.n0), "50_50", sr5.f(df4.x(k97Var.p0, 50, false, null, false), k97Var.n0), "b1", 0, this.n);
                this.c0.setClipChildren(false);
                this.c0.getAvatarImageView().setScaleX(0.96f);
                this.c0.getAvatarImageView().setScaleY(0.96f);
                return;
            }
            return;
        }
        pb7Var.setTitle(fg6.M0(2131746772, null));
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.b));
        if (M0 != null && !this.Z) {
            this.c0.setChatAvatar(M0);
        }
    }

    public final void l0() {
        TLRPC.ChatFull chatFull;
        if (this.e0 && (chatFull = this.a) != null && chatFull.can_view_stats) {
            s6 x = this.actionBar.x();
            ArrayList arrayList = x.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            x.removeAllViews();
            x.a(0, 2131231250).e(1, 2131232386, fg6.M0(2131743153, null));
        }
    }

    public final void m0() {
        kt ktVar = this.S;
        ktVar.clear();
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.P = -1;
        this.O = -1;
        this.R = 0;
        if (this.G && this.E) {
            ul.r(this.a0);
            if (this.b0.getVisibility() == 8) {
                this.U.animate().alpha(0.0f).setListener(new xw4(this, (byte) 23));
                this.b0.setVisibility(0);
                this.b0.setAlpha(0.0f);
                this.b0.animate().alpha(1.0f).start();
            }
            int i = this.R;
            this.P = i;
            this.O = i + 1;
            this.R = i + 3;
            ktVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.R;
                this.M = i2;
                this.R = i2 + 2;
                ktVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.R;
                this.N = i3;
                this.R = i3 + 2;
                ktVar.add(Integer.valueOf(i3 + 1));
            }
            ArrayList arrayList = this.y;
            if (!arrayList.isEmpty()) {
                int i4 = this.R;
                int i5 = i4 + 1;
                this.R = i5;
                this.I = i4;
                this.J = i5;
                int size = arrayList.size() + i5;
                this.K = size;
                this.Q = size;
                this.R = size + 2;
                ktVar.add(Integer.valueOf(size + 1));
                if (!this.W) {
                    int i6 = this.R;
                    this.R = i6 + 1;
                    this.L = i6;
                }
            }
        }
        rb7 rb7Var = this.d;
        if (rb7Var != null) {
            rb7Var.f();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            i0();
            h0();
        } else {
            qh7.s1(this.currentAccount).e3(this.classGuid, this.b, true);
        }
        yt7.f(this.currentAccount).b(this, yt7.V);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.f(this.currentAccount).n(this, yt7.V);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ul.X2(getParentActivity(), this.classGuid);
        rb7 rb7Var = this.d;
        if (rb7Var != null) {
            rb7Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            pb7 pb7Var = this.c0;
            if (pb7Var != null) {
                pb7Var.i(svb.w0(svb.Dj, getResourceProvider()), svb.w0(svb.Ej, getResourceProvider()));
            }
            c0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public tb7(long j, k97 k97Var, boolean z) {
        super(null);
        this.w = new ar(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new kt(0);
        this.a0 = new q97(this, (byte) 1);
        this.n = k97Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().N0(j);
        this.e0 = z;
    }
}
