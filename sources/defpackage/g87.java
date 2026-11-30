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
public class g87 extends e implements ap7 {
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
    public final rs S;
    public m49 T;
    public LinearLayout U;
    public int V;
    public boolean W;
    public ImageReceiver X;
    public boolean Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public final i04 a0;
    public final long b;
    public FrameLayout b0;
    public final int c;
    public c87 c0;
    public e87 d;
    public of0 d0;
    public k34 e;
    public final boolean e0;
    public l99 f;
    public h4b f0;
    public a66 h;
    public final y57 n;
    public w3b r;
    public w3b s;
    public final iq w;
    public j4b x;
    public final ArrayList y;

    public g87(y57 y57Var) {
        super(null);
        long j;
        this.w = new iq(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new rs(0);
        this.a0 = new i04(this, (byte) 29);
        this.n = y57Var;
        if (y57Var.k.fwd_from == null) {
            j = y57Var.x0();
            this.b = j;
            this.c = y57Var.e1();
        } else {
            j = -y57Var.Z0();
            this.b = j;
            this.c = y57Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().N0(j);
    }

    public final void a0() {
        View subtitleTextView;
        l99 l99Var;
        l99 l99Var2;
        l99 l99Var3;
        l99 l99Var4;
        l99 l99Var5 = this.f;
        if (l99Var5 != null) {
            int childCount = l99Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                l99Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                h0(l99Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = l99Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                l99Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                h0(l99Var2.X(i3));
                i3++;
            }
            int cachedChildCount = l99Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                l99Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                h0(l99Var3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = l99Var3.getAttachedScrapChildCount();
            while (true) {
                l99Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                h0(l99Var4.P(i));
                i++;
            }
            l99Var4.getRecycledViewPool().a();
        }
        of0 of0Var = this.d0;
        if (of0Var != null) {
            of0Var.b = true;
        }
        c87 c87Var = this.c0;
        if (c87Var == null) {
            subtitleTextView = null;
        } else {
            subtitleTextView = c87Var.getSubtitleTextView();
        }
        if (subtitleTextView instanceof qoa) {
            ((qoa) subtitleTextView).setLinkTextColor(pqb.v0(pqb.Gj, getResourceProvider()));
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.ik));
    }

    public final boolean b0(y57 y57Var) {
        if (y57Var.w4() && (y57Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            ks2.v(null, 2131744252, e31.b0(this), 2131624232, 36);
            return true;
        }
        return false;
    }

    public final void c0(TLObject tLObject, TLRPC.TL_error tL_error) {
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
            getMessagesController().c4(tL_publicForwards.chats, false);
            getMessagesController().j4(tL_publicForwards.users, false);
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
                    tL_publicForwardStory.story.dialogId = fg3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    y57 y57Var = new y57(this.currentAccount, storyItem);
                    y57Var.r0(false);
                    arrayList2.add(y57Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new y57(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            k34 k34Var = this.e;
            if (k34Var != null) {
                k34Var.c();
            }
        }
        this.G = true;
        this.F = false;
        k0();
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
        nrb.h(pqb.a7, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        k34 k34Var = new k34(context, null);
        this.e = k34Var;
        k34Var.setText(sc6.M0(2131747890, null));
        this.e.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.U = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        this.T = imageView;
        imageView.setAutoRepeat(true);
        this.T.f(2131624225, 120, 120, null);
        this.T.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        int i3 = pqb.Fj;
        nrb.X(textView, i3, getResourceProvider());
        textView.setTag(Integer.valueOf(i3));
        textView.setText(sc6.M0(2131748523, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i4 = pqb.Gj;
        nrb.X(textView2, i4, getResourceProvider());
        textView2.setTag(Integer.valueOf(i4));
        textView2.setText(sc6.M0(2131748522, null));
        textView2.setGravity(1);
        this.U.addView(this.T, que.t(120, 120, 1, 0, 0, 0, 20));
        this.U.addView(textView, que.t(-2, -2, 1, 0, 0, 0, 10));
        this.U.addView(textView2, que.r(-2, -2, 1));
        float f = 0.0f;
        this.U.setAlpha(0.0f);
        frameLayout2.addView(this.U, que.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        l99 l99Var = new l99(context, getResourceProvider());
        this.f = l99Var;
        l99Var.u1();
        l99 l99Var2 = this.f;
        a66 a66Var = new a66(1, false);
        this.h = a66Var;
        l99Var2.setLayoutManager(a66Var);
        ((ooa) this.f.getItemAnimator()).m = false;
        l99 l99Var3 = this.f;
        e87 e87Var = new e87(this, context);
        this.d = e87Var;
        l99Var3.setAdapter(e87Var);
        l99 l99Var4 = this.f;
        if (sc6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        l99Var4.setVerticalScrollbarPosition(i);
        this.actionBar.setAdaptiveBackground(this.f);
        this.f.setOnItemClickListener(new wh4(this, (byte) 13));
        this.f.setOnItemLongClickListener(new gn6(this, (byte) 11));
        this.f.setOnScrollListener(new cp2(this, (byte) 27));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b0 = frameLayout3;
        frameLayout3.addView(this.f, que.c(-1.0f, -1));
        this.b0.addView(this.e, que.c(-1.0f, -1));
        this.b0.setVisibility(8);
        frameLayout2.addView(this.b0, que.c(-1.0f, -1));
        gl.e3(this.a0, 300L);
        k0();
        this.f.setEmptyView(this.e);
        this.c0 = new c87(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.X = imageReceiver;
        imageReceiver.p0(this.c0);
        this.X.q0(gl.M(9.0f));
        this.Z = false;
        y57 y57Var = this.n;
        int i5 = 50;
        if (!y57Var.w4()) {
            if (!y57Var.l5() && (y57.R3(y57Var.k) || y57Var.L3() || y57.K4(y57Var.k))) {
                if (y57Var.Y4()) {
                    str = y57Var.k.media.webpage.type;
                } else {
                    str = null;
                }
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    TLRPC.PhotoSize x = tc4.x(y57Var.p0, 50, false, null, false);
                    TLRPC.PhotoSize x2 = tc4.x(y57Var.p0, gl.Z0(false), false, null, false);
                    if (x == x2) {
                        x2 = null;
                    }
                    if (x != null) {
                        this.Z = true;
                        this.Y = y57.K4(y57Var.k);
                        String s = tc4.s(null, x2);
                        if (!y57Var.z0 && !vq3.q(this.currentAccount).d(y57Var) && !tc4.H(this.currentAccount).T(s)) {
                            this.X.a0(null, null, io5.f(x, y57Var.n0), "50_50", null, this.n, 0);
                        } else {
                            if (y57Var.D == 1 && x2 != null) {
                                i2 = x2.size;
                            } else {
                                i2 = 0;
                            }
                            this.X.Z(io5.f(x2, y57Var.n0), "50_50", io5.f(x, y57Var.n0), "50_50", null, i2, null, this.n, 0);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(y57Var.z)) {
                charSequence = y57Var.z;
            } else {
                boolean isEmpty = TextUtils.isEmpty(y57Var.k.message);
                CharSequence charSequence2 = y57Var.v;
                if (!isEmpty) {
                    if (charSequence2.length() > 150) {
                        charSequence2 = charSequence2.subSequence(0, 150);
                    }
                    charSequence = yv3.m(charSequence2, this.c0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = charSequence2;
                }
            }
            if (!y57.K4(y57Var.k) && !y57.R3(y57Var.k)) {
                this.c0.setSubtitle(charSequence);
            } else {
                c87 c87Var = this.c0;
                if (c87Var.getSubtitleTextView() != null) {
                    c87Var.getSubtitleTextView().setVisibility(8);
                }
            }
        }
        if (!this.Z && !y57Var.w4()) {
            i5 = 56;
        } else {
            this.c0.setRightAvatarPadding(-gl.M(3.0f));
        }
        a aVar = this.actionBar;
        c87 c87Var2 = this.c0;
        if (!this.inPreviewMode) {
            f = i5;
        }
        aVar.addView(c87Var2, 0, que.d(-2, -1.0f, 51, f, 0.0f, 40.0f, 0.0f));
        i0();
        this.c0.i(pqb.v0(i3, getResourceProvider()), pqb.v0(i4, getResourceProvider()));
        View subtitleTextView = this.c0.getSubtitleTextView();
        if (subtitleTextView instanceof qoa) {
            ((qoa) subtitleTextView).setLinkTextColor(pqb.v0(i4, getResourceProvider()));
        }
        nrb.l(this.actionBar, 1, pqb.G6, getResourceProvider());
        nrb.l(this.actionBar, 3, pqb.z8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new gd0(false));
        this.actionBar.setActionBarMenuOnItemClick(new ym5(this, (byte) 11));
        this.c0.setOnClickListener(new qb5(this, (byte) 28));
        j0();
        return this.fragmentView;
    }

    public final void d0(TLObject tLObject, TLRPC.TL_error tL_error) {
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
            getMessagesController().c4(tL_publicForwards.chats, false);
            getMessagesController().j4(tL_publicForwards.users, false);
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
                    tL_publicForwardStory.story.dialogId = fg3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    y57 y57Var = new y57(this.currentAccount, storyItem);
                    y57Var.r0(false);
                    arrayList2.add(y57Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new y57(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            k34 k34Var = this.e;
            if (k34Var != null) {
                k34Var.c();
            }
        }
        this.G = true;
        this.F = false;
        k0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.a == null && chatFull.id == this.b) {
                i0();
                this.a = chatFull;
                g0();
                f0();
                j0();
            }
        }
    }

    public final void e0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TL_stats.StatsGraph statsGraph;
        TL_stats.StatsGraph statsGraph2;
        this.E = true;
        if (tL_error != null) {
            k0();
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
        this.r = k4b.e0(statsGraph, sc6.M0(2131743174, null), 1, false);
        this.s = k4b.e0(statsGraph2, sc6.M0(2131746104, null), 2, false);
        w3b w3bVar = this.r;
        if (w3bVar != null && w3bVar.d.a.length <= 5) {
            this.E = false;
            TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
            w3b w3bVar2 = this.r;
            tL_loadAsyncGraph.token = w3bVar2.g;
            long[] jArr = w3bVar2.d.a;
            tL_loadAsyncGraph.x = jArr[jArr.length - 1];
            tL_loadAsyncGraph.flags |= 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_loadAsyncGraph, new j75(this, this.r.g + "_" + tL_loadAsyncGraph.x, tL_loadAsyncGraph, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        k0();
    }

    public final void f0() {
        if (this.F) {
            return;
        }
        this.F = true;
        e87 e87Var = this.d;
        if (e87Var != null) {
            e87Var.f();
        }
        y57 y57Var = this.n;
        String str = "";
        if (y57Var.w4()) {
            TL_stats.TL_getStoryPublicForwards tL_getStoryPublicForwards = new TL_stats.TL_getStoryPublicForwards();
            tL_getStoryPublicForwards.limit = 100;
            tL_getStoryPublicForwards.id = y57Var.l.id;
            tL_getStoryPublicForwards.peer = getMessagesController().j1(-this.b);
            String str2 = this.H;
            if (str2 != null) {
                str = str2;
            }
            tL_getStoryPublicForwards.offset = str;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getStoryPublicForwards, new a87(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TL_stats.TL_getMessagePublicForwards tL_getMessagePublicForwards = new TL_stats.TL_getMessagePublicForwards();
        tL_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = y57Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tL_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-y57Var.Z0());
        } else {
            tL_getMessagePublicForwards.msg_id = y57Var.e1();
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-y57.B0(y57Var.k));
        }
        String str3 = this.H;
        if (str3 != null) {
            str = str3;
        }
        tL_getMessagePublicForwards.offset = str;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getMessagePublicForwards, new a87(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void g0() {
        TL_stats.TL_getMessageStats tL_getMessageStats;
        y57 y57Var = this.n;
        if (y57Var.w4()) {
            TL_stories.TL_stats_getStoryStats tL_stats_getStoryStats = new TL_stories.TL_stats_getStoryStats();
            tL_stats_getStoryStats.id = y57Var.l.id;
            tL_stats_getStoryStats.peer = getMessagesController().j1(-this.b);
            tL_getMessageStats = tL_stats_getStoryStats;
        } else {
            TL_stats.TL_getMessageStats tL_getMessageStats2 = new TL_stats.TL_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = y57Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tL_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tL_getMessageStats2.channel = getMessagesController().h1(-y57Var.Z0());
                tL_getMessageStats = tL_getMessageStats2;
            } else {
                tL_getMessageStats2.msg_id = y57Var.e1();
                tL_getMessageStats2.channel = getMessagesController().h1(-y57.B0(y57Var.k));
                tL_getMessageStats = tL_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tL_getMessageStats, new a87(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        qoa qoaVar;
        ArrayList arrayList = new ArrayList();
        t00 t00Var = new t00(this, (byte) 11);
        c87 c87Var = this.c0;
        View view = null;
        if (c87Var != null) {
            qoaVar = c87Var.getTitleTextView();
        } else {
            qoaVar = null;
        }
        arrayList.add(new prb(qoaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Fj));
        c87 c87Var2 = this.c0;
        if (c87Var2 != null) {
            view = c87Var2.getSubtitleTextView();
        }
        arrayList.add(new prb(pqb.Gj, view));
        arrayList.add(new prb(this.f, 0, new Class[]{qk6.class}, new String[]{"statusColor"}, (Drawable[]) null, t00Var, pqb.y6));
        arrayList.add(new prb(this.f, 0, new Class[]{qk6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, t00Var, pqb.n6));
        arrayList.add(new prb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.G8));
        arrayList.add(new prb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.E8));
        arrayList.add(new prb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.F8));
        k4b.l0(this.r, arrayList, t00Var);
        k4b.l0(this.s, arrayList, t00Var);
        return arrayList;
    }

    public final void h0(View view) {
        if (view instanceof qk6) {
            qk6 qk6Var = (qk6) view;
            int v0 = pqb.v0(pqb.y6, getResourceProvider());
            int v02 = pqb.v0(pqb.n6, getResourceProvider());
            qk6Var.P = true;
            qk6Var.I = v0;
            qk6Var.J = v02;
            qk6Var.d(0);
        } else if (view instanceof u3b) {
            ((u3b) view).d();
            nrb.h(pqb.d6, getResourceProvider(), view);
        } else {
            boolean z = view instanceof efa;
            if (z && (view.getBackground() instanceof in2) && (((in2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((in2) view.getBackground()).a).setColor(pqb.v0(pqb.a7, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                in2 in2Var = new in2(new ColorDrawable(pqb.v0(pqb.a7, getResourceProvider())), pqb.W0(org.telegram.messenger.a.b, 2131231235, pqb.b7), 0, 0);
                in2Var.x = true;
                view.setBackground(in2Var);
            } else if (view instanceof sk1) {
                ((sk1) view).a();
            } else if (view instanceof f87) {
                int i = f87.d;
                ((f87) view).a();
                nrb.h(pqb.d6, getResourceProvider(), view);
            }
        }
        if (view instanceof c34) {
            nrb.h(pqb.d6, getResourceProvider(), view);
        }
    }

    public final void i0() {
        y57 y57Var = this.n;
        boolean w4 = y57Var.w4();
        c87 c87Var = this.c0;
        if (w4) {
            c87Var.setTitle(sc6.M0(2131744104, null));
            c87 c87Var2 = this.c0;
            if (c87Var2.getSubtitleTextView() != null) {
                c87Var2.getSubtitleTextView().setVisibility(8);
            }
            c87 c87Var3 = this.c0;
            c87Var3.b = true;
            c87Var3.setStoriesForceState(1);
            ArrayList arrayList = y57Var.p0;
            if (arrayList != null) {
                this.c0.getAvatarImageView().j(io5.f(tc4.x(arrayList, gl.Z0(false), false, null, false), y57Var.n0), "50_50", io5.f(tc4.x(y57Var.p0, 50, false, null, false), y57Var.n0), "b1", 0, this.n);
                this.c0.setClipChildren(false);
                this.c0.getAvatarImageView().setScaleX(0.96f);
                this.c0.getAvatarImageView().setScaleY(0.96f);
                return;
            }
            return;
        }
        c87Var.setTitle(sc6.M0(2131746816, null));
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.b));
        if (M0 != null && !this.Z) {
            this.c0.setChatAvatar(M0);
        }
    }

    @Override
    public boolean isLightStatusBar() {
        if (en2.h(pqb.v0(pqb.d6, getResourceProvider())) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void j0() {
        TLRPC.ChatFull chatFull;
        if (this.e0 && (chatFull = this.a) != null && chatFull.can_view_stats) {
            r6 u = this.actionBar.u();
            ArrayList arrayList = u.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            u.removeAllViews();
            u.a(0, 2131231250).e(1, 2131232386, sc6.M0(2131743203, null));
        }
    }

    public final void k0() {
        rs rsVar = this.S;
        rsVar.clear();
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
            gl.r(this.a0);
            if (this.b0.getVisibility() == 8) {
                this.U.animate().alpha(0.0f).setListener(new yd5(this, (byte) 17));
                this.b0.setVisibility(0);
                this.b0.setAlpha(0.0f);
                this.b0.animate().alpha(1.0f).start();
            }
            int i = this.R;
            this.P = i;
            this.O = i + 1;
            this.R = i + 3;
            rsVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.R;
                this.M = i2;
                this.R = i2 + 2;
                rsVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.R;
                this.N = i3;
                this.R = i3 + 2;
                rsVar.add(Integer.valueOf(i3 + 1));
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
                rsVar.add(Integer.valueOf(size + 1));
                if (!this.W) {
                    int i6 = this.R;
                    this.R = i6 + 1;
                    this.L = i6;
                }
            }
        }
        e87 e87Var = this.d;
        if (e87Var != null) {
            e87Var.f();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            g0();
            f0();
        } else {
            ce7.s1(this.currentAccount).e3(this.classGuid, this.b, true);
        }
        ep7.f(this.currentAccount).b(this, ep7.T);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7.f(this.currentAccount).n(this, ep7.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        gl.W2(getParentActivity(), this.classGuid);
        e87 e87Var = this.d;
        if (e87Var != null) {
            e87Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            c87 c87Var = this.c0;
            if (c87Var != null) {
                c87Var.i(pqb.v0(pqb.Fj, getResourceProvider()), pqb.v0(pqb.Gj, getResourceProvider()));
            }
            a0();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public g87(long j, y57 y57Var, boolean z) {
        super(null);
        this.w = new iq(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new rs(0);
        this.a0 = new i04(this, (byte) 29);
        this.n = y57Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().N0(j);
        this.e0 = z;
    }
}
