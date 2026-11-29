package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public class a97 extends e implements kp7 {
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
    public final st S;
    public t49 T;
    public LinearLayout U;
    public int V;
    public boolean W;
    public ImageReceiver X;
    public boolean Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public final e14 a0;
    public final long b;
    public FrameLayout b0;
    public final int c;
    public w87 c0;
    public y87 d;
    public og0 d0;
    public g44 e;
    public final boolean e0;
    public u99 f;
    public n4b f0;
    public v66 h;
    public final s67 n;
    public c4b r;
    public c4b s;
    public final ir w;
    public p4b x;
    public final ArrayList y;

    public a97(s67 s67Var) {
        super(null);
        long j;
        this.w = new ir(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new st(0);
        this.a0 = new e14(this, (byte) 29);
        this.n = s67Var;
        if (s67Var.k.fwd_from == null) {
            j = s67Var.x0();
            this.b = j;
            this.c = s67Var.e1();
        } else {
            j = -s67Var.Z0();
            this.b = j;
            this.c = s67Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().O0(j);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.ik));
    }

    public final void c0() {
        View subtitleTextView;
        u99 u99Var;
        u99 u99Var2;
        u99 u99Var3;
        u99 u99Var4;
        u99 u99Var5 = this.f;
        if (u99Var5 != null) {
            int childCount = u99Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                u99Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                j0(u99Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = u99Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                u99Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                j0(u99Var2.X(i3));
                i3++;
            }
            int cachedChildCount = u99Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                u99Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                j0(u99Var3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = u99Var3.getAttachedScrapChildCount();
            while (true) {
                u99Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                j0(u99Var4.P(i));
                i++;
            }
            u99Var4.getRecycledViewPool().a();
        }
        og0 og0Var = this.d0;
        if (og0Var != null) {
            og0Var.b = true;
        }
        w87 w87Var = this.c0;
        if (w87Var == null) {
            subtitleTextView = null;
        } else {
            subtitleTextView = w87Var.getSubtitleTextView();
        }
        if (subtitleTextView instanceof yoa) {
            ((yoa) subtitleTextView).setLinkTextColor(brb.v0(brb.Gj, getResourceProvider()));
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a97.createView(android.content.Context):android.view.View");
    }

    public final boolean d0(s67 s67Var) {
        if (s67Var.w4() && (s67Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            ht2.v(null, 2131744228, d41.b0(this), 2131624230, 36);
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.T) {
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
                    tL_publicForwardStory.story.dialogId = fh3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    s67 s67Var = new s67(this.currentAccount, storyItem);
                    s67Var.r0(false);
                    arrayList2.add(s67Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new s67(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            g44 g44Var = this.e;
            if (g44Var != null) {
                g44Var.c();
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
                    tL_publicForwardStory.story.dialogId = fh3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    s67 s67Var = new s67(this.currentAccount, storyItem);
                    s67Var.r0(false);
                    arrayList2.add(s67Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new s67(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            g44 g44Var = this.e;
            if (g44Var != null) {
                g44Var.c();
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
        this.r = q4b.g0(statsGraph, nd6.M0(2131743150, null), 1, false);
        this.s = q4b.g0(statsGraph2, nd6.M0(2131746080, null), 2, false);
        c4b c4bVar = this.r;
        if (c4bVar != null && c4bVar.d.a.length <= 5) {
            this.E = false;
            TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
            c4b c4bVar2 = this.r;
            tL_loadAsyncGraph.token = c4bVar2.g;
            long[] jArr = c4bVar2.d.a;
            tL_loadAsyncGraph.x = jArr[jArr.length - 1];
            tL_loadAsyncGraph.flags |= 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_loadAsyncGraph, new e85(this, this.r.g + "_" + tL_loadAsyncGraph.x, tL_loadAsyncGraph, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        m0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        yoa yoaVar;
        ArrayList arrayList = new ArrayList();
        t10 t10Var = new t10(this, (byte) 11);
        w87 w87Var = this.c0;
        View view = null;
        if (w87Var != null) {
            yoaVar = w87Var.getTitleTextView();
        } else {
            yoaVar = null;
        }
        arrayList.add(new csb(yoaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Fj));
        w87 w87Var2 = this.c0;
        if (w87Var2 != null) {
            view = w87Var2.getSubtitleTextView();
        }
        arrayList.add(new csb(brb.Gj, view));
        arrayList.add(new csb(this.f, 0, new Class[]{ll6.class}, new String[]{"statusColor"}, (Drawable[]) null, t10Var, brb.y6));
        arrayList.add(new csb(this.f, 0, new Class[]{ll6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, t10Var, brb.n6));
        arrayList.add(new csb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.G8));
        arrayList.add(new csb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.E8));
        arrayList.add(new csb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.F8));
        q4b.n0(this.r, arrayList, t10Var);
        q4b.n0(this.s, arrayList, t10Var);
        return arrayList;
    }

    public final void h0() {
        if (this.F) {
            return;
        }
        this.F = true;
        y87 y87Var = this.d;
        if (y87Var != null) {
            y87Var.f();
        }
        s67 s67Var = this.n;
        String str = "";
        if (s67Var.w4()) {
            TL_stats.TL_getStoryPublicForwards tL_getStoryPublicForwards = new TL_stats.TL_getStoryPublicForwards();
            tL_getStoryPublicForwards.limit = 100;
            tL_getStoryPublicForwards.id = s67Var.l.id;
            tL_getStoryPublicForwards.peer = getMessagesController().k1(-this.b);
            String str2 = this.H;
            if (str2 != null) {
                str = str2;
            }
            tL_getStoryPublicForwards.offset = str;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getStoryPublicForwards, new u87(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TL_stats.TL_getMessagePublicForwards tL_getMessagePublicForwards = new TL_stats.TL_getMessagePublicForwards();
        tL_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = s67Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tL_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tL_getMessagePublicForwards.channel = getMessagesController().i1(-s67Var.Z0());
        } else {
            tL_getMessagePublicForwards.msg_id = s67Var.e1();
            tL_getMessagePublicForwards.channel = getMessagesController().i1(-s67.B0(s67Var.k));
        }
        String str3 = this.H;
        if (str3 != null) {
            str = str3;
        }
        tL_getMessagePublicForwards.offset = str;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getMessagePublicForwards, new u87(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void i0() {
        TL_stats.TL_getMessageStats tL_getMessageStats;
        s67 s67Var = this.n;
        if (s67Var.w4()) {
            TL_stories.TL_stats_getStoryStats tL_stats_getStoryStats = new TL_stories.TL_stats_getStoryStats();
            tL_stats_getStoryStats.id = s67Var.l.id;
            tL_stats_getStoryStats.peer = getMessagesController().k1(-this.b);
            tL_getMessageStats = tL_stats_getStoryStats;
        } else {
            TL_stats.TL_getMessageStats tL_getMessageStats2 = new TL_stats.TL_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = s67Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tL_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tL_getMessageStats2.channel = getMessagesController().i1(-s67Var.Z0());
                tL_getMessageStats = tL_getMessageStats2;
            } else {
                tL_getMessageStats2.msg_id = s67Var.e1();
                tL_getMessageStats2.channel = getMessagesController().i1(-s67.B0(s67Var.k));
                tL_getMessageStats = tL_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tL_getMessageStats, new u87(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    @Override
    public boolean isLightStatusBar() {
        if (co2.h(brb.v0(brb.d6, getResourceProvider())) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void j0(View view) {
        if (view instanceof ll6) {
            ll6 ll6Var = (ll6) view;
            int v0 = brb.v0(brb.y6, getResourceProvider());
            int v02 = brb.v0(brb.n6, getResourceProvider());
            ll6Var.P = true;
            ll6Var.I = v0;
            ll6Var.J = v02;
            ll6Var.d(0);
        } else if (view instanceof a4b) {
            ((a4b) view).d();
            asb.h(brb.d6, getResourceProvider(), view);
        } else {
            boolean z = view instanceof kfa;
            if (z && (view.getBackground() instanceof go2) && (((go2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((go2) view.getBackground()).a).setColor(brb.v0(brb.a7, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                go2 go2Var = new go2(new ColorDrawable(brb.v0(brb.a7, getResourceProvider())), brb.W0(a.b, 2131231233, brb.b7), 0, 0);
                go2Var.x = true;
                view.setBackground(go2Var);
            } else if (view instanceof ql1) {
                ((ql1) view).a();
            } else if (view instanceof z87) {
                int i = z87.d;
                ((z87) view).a();
                asb.h(brb.d6, getResourceProvider(), view);
            }
        }
        if (view instanceof y34) {
            asb.h(brb.d6, getResourceProvider(), view);
        }
    }

    public final void k0() {
        s67 s67Var = this.n;
        boolean w4 = s67Var.w4();
        w87 w87Var = this.c0;
        if (w4) {
            w87Var.setTitle(nd6.M0(2131744080, null));
            w87 w87Var2 = this.c0;
            if (w87Var2.getSubtitleTextView() != null) {
                w87Var2.getSubtitleTextView().setVisibility(8);
            }
            w87 w87Var3 = this.c0;
            w87Var3.b = true;
            w87Var3.setStoriesForceState(1);
            ArrayList arrayList = s67Var.p0;
            if (arrayList != null) {
                this.c0.getAvatarImageView().j(ep5.f(ad4.w(arrayList, hm.Y0(false), false, null, false), s67Var.n0), "50_50", ep5.f(ad4.w(s67Var.p0, 50, false, null, false), s67Var.n0), "b1", 0, this.n);
                this.c0.setClipChildren(false);
                this.c0.getAvatarImageView().setScaleX(0.96f);
                this.c0.getAvatarImageView().setScaleY(0.96f);
                return;
            }
            return;
        }
        w87Var.setTitle(nd6.M0(2131746792, null));
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.b));
        if (N0 != null && !this.Z) {
            this.c0.setChatAvatar(N0);
        }
    }

    public final void l0() {
        TLRPC.ChatFull chatFull;
        if (this.e0 && (chatFull = this.a) != null && chatFull.can_view_stats) {
            r6 u = this.actionBar.u();
            ArrayList arrayList = u.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            u.removeAllViews();
            u.a(0, 2131231248).e(1, 2131232384, nd6.M0(2131743179, null));
        }
    }

    public final void m0() {
        st stVar = this.S;
        stVar.clear();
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
            hm.r(this.a0);
            if (this.b0.getVisibility() == 8) {
                this.U.animate().alpha(0.0f).setListener(new zb5(this, (byte) 19));
                this.b0.setVisibility(0);
                this.b0.setAlpha(0.0f);
                this.b0.animate().alpha(1.0f).start();
            }
            int i = this.R;
            this.P = i;
            this.O = i + 1;
            this.R = i + 3;
            stVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.R;
                this.M = i2;
                this.R = i2 + 2;
                stVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.R;
                this.N = i3;
                this.R = i3 + 2;
                stVar.add(Integer.valueOf(i3 + 1));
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
                stVar.add(Integer.valueOf(size + 1));
                if (!this.W) {
                    int i6 = this.R;
                    this.R = i6 + 1;
                    this.L = i6;
                }
            }
        }
        y87 y87Var = this.d;
        if (y87Var != null) {
            y87Var.f();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            i0();
            h0();
        } else {
            ye7.t1(this.currentAccount).f3(this.classGuid, this.b, true);
        }
        op7.f(this.currentAccount).b(this, op7.T);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.f(this.currentAccount).n(this, op7.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        hm.V2(getParentActivity(), this.classGuid);
        y87 y87Var = this.d;
        if (y87Var != null) {
            y87Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            w87 w87Var = this.c0;
            if (w87Var != null) {
                w87Var.i(brb.v0(brb.Fj, getResourceProvider()), brb.v0(brb.Gj, getResourceProvider()));
            }
            c0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public a97(long j, s67 s67Var, boolean z) {
        super(null);
        this.w = new ir(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new st(0);
        this.a0 = new e14(this, (byte) 29);
        this.n = s67Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().O0(j);
        this.e0 = z;
    }
}
