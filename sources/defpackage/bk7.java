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
import org.telegram.tlgen.TLMethod_stats_getMessagePublicForwards;
import org.telegram.tlgen.TLMethod_stats_getMessageStats;
import org.telegram.tlgen.TLMethod_stats_getStoryPublicForwards;
import org.telegram.tlgen.TLMethod_stats_getStoryStats;
import org.telegram.tlgen.TLMethod_stats_loadAsyncGraph;
import org.telegram.ui.ActionBar.e;
public class bk7 extends e implements r28 {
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
    public final tu V;
    public yi9 W;
    public LinearLayout X;
    public int Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public ImageReceiver a0;
    public final long b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public zj7 d;
    public final vj7 d0;
    public aa4 e;
    public FrameLayout e0;
    public un9 f;
    public xj7 f0;
    public ii0 g0;
    public bi6 h;
    public final boolean h0;
    public kkb i0;
    public final qh7 n;
    public zjb r;
    public zjb s;
    public final js w;
    public lz x;
    public final ArrayList y;

    public bk7(qh7 qh7Var) {
        super(null);
        long j;
        this.w = new js(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new tu(0);
        this.d0 = new vj7(this, (byte) 0);
        this.n = qh7Var;
        if (qh7Var.k.fwd_from == null) {
            j = qh7Var.y0();
            this.b = j;
            this.c = qh7Var.i1();
        } else {
            j = -qh7Var.d1();
            this.b = j;
            this.c = qh7Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().P0(j);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.ak));
    }

    @Override
    public final android.view.View createView(android.content.Context r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk7.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.V) {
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
        q4b q4bVar;
        ArrayList arrayList = new ArrayList();
        m30 m30Var = new m30(this, (byte) 11);
        xj7 xj7Var = this.f0;
        View view = null;
        if (xj7Var != null) {
            q4bVar = xj7Var.getTitleTextView();
        } else {
            q4bVar = null;
        }
        arrayList.add(new h8c(q4bVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.xj));
        xj7 xj7Var2 = this.f0;
        if (xj7Var2 != null) {
            view = xj7Var2.getSubtitleTextView();
        }
        arrayList.add(new h8c(d7c.yj, view));
        arrayList.add(new h8c(this.f, 0, new Class[]{ww6.class}, new String[]{"statusColor"}, (Drawable[]) null, m30Var, d7c.s6));
        arrayList.add(new h8c(this.f, 0, new Class[]{ww6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, m30Var, d7c.h6));
        arrayList.add(new h8c(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A8));
        arrayList.add(new h8c(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.y8));
        arrayList.add(new h8c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.z8));
        mkb.v0(this.r, arrayList, m30Var);
        mkb.v0(this.s, arrayList, m30Var);
        return arrayList;
    }

    @Override
    public boolean isLightStatusBar() {
        if (mr2.h(d7c.u0(d7c.X5, getResourceProvider())) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void j0() {
        View subtitleTextView;
        un9 un9Var;
        un9 un9Var2;
        un9 un9Var3;
        un9 un9Var4;
        un9 un9Var5 = this.f;
        if (un9Var5 != null) {
            int childCount = un9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                un9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                q0(un9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = un9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                un9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                q0(un9Var2.Z(i3));
                i3++;
            }
            int cachedChildCount = un9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                un9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                q0(un9Var3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = un9Var3.getAttachedScrapChildCount();
            while (true) {
                un9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                q0(un9Var4.R(i));
                i++;
            }
            un9Var4.getRecycledViewPool().a();
        }
        ii0 ii0Var = this.g0;
        if (ii0Var != null) {
            ii0Var.b = true;
        }
        xj7 xj7Var = this.f0;
        if (xj7Var == null) {
            subtitleTextView = null;
        } else {
            subtitleTextView = xj7Var.getSubtitleTextView();
        }
        if (subtitleTextView instanceof q4b) {
            ((q4b) subtitleTextView).setLinkTextColor(d7c.u0(d7c.yj, getResourceProvider()));
        }
    }

    public final boolean k0(qh7 qh7Var) {
        if (qh7Var.I4() && (qh7Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            yw2.v(null, 2131744056, b61.b0(this), 2131624247, 36);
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
            getMessagesController().i4(tL_publicForwards.chats, false);
            getMessagesController().p4(tL_publicForwards.users, false);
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
                    tL_publicForwardStory.story.dialogId = im3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    qh7 qh7Var = new qh7(this.currentAccount, storyItem);
                    qh7Var.s0(false);
                    arrayList2.add(qh7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new qh7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            aa4 aa4Var = this.e;
            if (aa4Var != null) {
                aa4Var.c();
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
            getMessagesController().i4(tL_publicForwards.chats, false);
            getMessagesController().p4(tL_publicForwards.users, false);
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
                    tL_publicForwardStory.story.dialogId = im3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    qh7 qh7Var = new qh7(this.currentAccount, storyItem);
                    qh7Var.s0(false);
                    arrayList2.add(qh7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new qh7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            aa4 aa4Var = this.e;
            if (aa4Var != null) {
                aa4Var.c();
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
        this.r = mkb.n0(statsGraph, uo6.M0(2131742976, null), 1, false);
        this.s = mkb.n0(statsGraph2, uo6.M0(2131745949, null), 2, false);
        zjb zjbVar = this.r;
        if (zjbVar != null && zjbVar.d.a.length <= 5) {
            this.H = false;
            TLMethod_stats_loadAsyncGraph tLMethod_stats_loadAsyncGraph = new TLMethod_stats_loadAsyncGraph();
            zjb zjbVar2 = this.r;
            tLMethod_stats_loadAsyncGraph.token = zjbVar2.g;
            long[] jArr = zjbVar2.d.a;
            tLMethod_stats_loadAsyncGraph.x = jArr[jArr.length - 1];
            tLMethod_stats_loadAsyncGraph.flags |= 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_stats_loadAsyncGraph, new vi5(this, this.r.g + "_" + tLMethod_stats_loadAsyncGraph.x, tLMethod_stats_loadAsyncGraph, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        t0();
    }

    public final void o0() {
        if (this.I) {
            return;
        }
        this.I = true;
        zj7 zj7Var = this.d;
        if (zj7Var != null) {
            zj7Var.f();
        }
        qh7 qh7Var = this.n;
        String str = "";
        if (qh7Var.I4()) {
            TLMethod_stats_getStoryPublicForwards tLMethod_stats_getStoryPublicForwards = new TLMethod_stats_getStoryPublicForwards();
            tLMethod_stats_getStoryPublicForwards.limit = 100;
            tLMethod_stats_getStoryPublicForwards.id = qh7Var.l.id;
            tLMethod_stats_getStoryPublicForwards.peer = getMessagesController().n1(-this.b);
            String str2 = this.K;
            if (str2 != null) {
                str = str2;
            }
            tLMethod_stats_getStoryPublicForwards.offset = str;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_stats_getStoryPublicForwards, new tj7(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TLMethod_stats_getMessagePublicForwards tLMethod_stats_getMessagePublicForwards = new TLMethod_stats_getMessagePublicForwards();
        tLMethod_stats_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = qh7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tLMethod_stats_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tLMethod_stats_getMessagePublicForwards.channel = getMessagesController().j1(-qh7Var.d1());
        } else {
            tLMethod_stats_getMessagePublicForwards.msg_id = qh7Var.i1();
            tLMethod_stats_getMessagePublicForwards.channel = getMessagesController().j1(-qh7.E0(qh7Var.k));
        }
        String str3 = this.K;
        if (str3 != null) {
            str = str3;
        }
        tLMethod_stats_getMessagePublicForwards.offset = str;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_stats_getMessagePublicForwards, new tj7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            p0();
            o0();
        } else {
            cq7.w1(this.currentAccount).j3(this.classGuid, this.b, true);
        }
        v28.f(this.currentAccount).b(this, v28.V);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, v28.V);
    }

    @Override
    public final void onResume() {
        super.onResume();
        cn.Z2(getParentActivity(), this.classGuid);
        zj7 zj7Var = this.d;
        if (zj7Var != null) {
            zj7Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            xj7 xj7Var = this.f0;
            if (xj7Var != null) {
                xj7Var.i(d7c.u0(d7c.xj, getResourceProvider()), d7c.u0(d7c.yj, getResourceProvider()));
            }
            j0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void p0() {
        TLMethod_stats_getMessageStats tLMethod_stats_getMessageStats;
        qh7 qh7Var = this.n;
        if (qh7Var.I4()) {
            TLMethod_stats_getStoryStats tLMethod_stats_getStoryStats = new TLMethod_stats_getStoryStats();
            tLMethod_stats_getStoryStats.id = qh7Var.l.id;
            tLMethod_stats_getStoryStats.peer = getMessagesController().n1(-this.b);
            tLMethod_stats_getMessageStats = tLMethod_stats_getStoryStats;
        } else {
            TLMethod_stats_getMessageStats tLMethod_stats_getMessageStats2 = new TLMethod_stats_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = qh7Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tLMethod_stats_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tLMethod_stats_getMessageStats2.channel = getMessagesController().j1(-qh7Var.d1());
                tLMethod_stats_getMessageStats = tLMethod_stats_getMessageStats2;
            } else {
                tLMethod_stats_getMessageStats2.msg_id = qh7Var.i1();
                tLMethod_stats_getMessageStats2.channel = getMessagesController().j1(-qh7.E0(qh7Var.k));
                tLMethod_stats_getMessageStats = tLMethod_stats_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tLMethod_stats_getMessageStats, new tj7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    public final void q0(View view) {
        if (view instanceof ww6) {
            ww6 ww6Var = (ww6) view;
            int u0 = d7c.u0(d7c.s6, getResourceProvider());
            int u02 = d7c.u0(d7c.h6, getResourceProvider());
            ww6Var.S = true;
            ww6Var.L = u0;
            ww6Var.M = u02;
            ww6Var.d(0);
        } else if (view instanceof xjb) {
            ((xjb) view).d();
            f8c.h(d7c.X5, getResourceProvider(), view);
        } else {
            boolean z = view instanceof qua;
            if (z && (view.getBackground() instanceof qr2) && (((qr2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((qr2) view.getBackground()).a).setColor(d7c.u0(d7c.U6, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                qr2 qr2Var = new qr2(new ColorDrawable(d7c.u0(d7c.U6, getResourceProvider())), d7c.Y0(a.b, 2131231238, d7c.V6), 0, 0);
                qr2Var.x = true;
                view.setBackground(qr2Var);
            } else if (view instanceof un1) {
                ((un1) view).a();
            } else if (view instanceof ak7) {
                int i = ak7.d;
                ((ak7) view).a();
                f8c.h(d7c.X5, getResourceProvider(), view);
            }
        }
        if (view instanceof s94) {
            f8c.h(d7c.X5, getResourceProvider(), view);
        }
    }

    public final void r0() {
        qh7 qh7Var = this.n;
        boolean I4 = qh7Var.I4();
        xj7 xj7Var = this.f0;
        if (I4) {
            xj7Var.setTitle(uo6.M0(2131743908, null));
            xj7 xj7Var2 = this.f0;
            if (xj7Var2.getSubtitleTextView() != null) {
                xj7Var2.getSubtitleTextView().setVisibility(8);
            }
            xj7 xj7Var3 = this.f0;
            xj7Var3.b = true;
            xj7Var3.setStoriesForceState(1);
            ArrayList arrayList = qh7Var.p0;
            if (arrayList != null) {
                this.f0.getAvatarImageView().j(tz5.f(mk4.y(arrayList, cn.b1(false), false, null, false), qh7Var.n0), "50_50", tz5.f(mk4.y(qh7Var.p0, 50, false, null, false), qh7Var.n0), "b1", 0, this.n);
                this.f0.setClipChildren(false);
                this.f0.getAvatarImageView().setScaleX(0.96f);
                this.f0.getAvatarImageView().setScaleY(0.96f);
                return;
            }
            return;
        }
        xj7Var.setTitle(uo6.M0(2131746661, null));
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.b));
        if (O0 != null && !this.c0) {
            this.f0.setChatAvatar(O0);
        }
    }

    public final void s0() {
        TLRPC.ChatFull chatFull;
        if (this.h0 && (chatFull = this.a) != null && chatFull.can_view_stats) {
            s6 z = this.actionBar.z();
            ArrayList arrayList = z.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            z.removeAllViews();
            z.a(0, 2131231253).e(1, 2131232393, uo6.M0(2131743005, null));
        }
    }

    public final void t0() {
        tu tuVar = this.V;
        tuVar.clear();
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
            cn.r(this.d0);
            if (this.e0.getVisibility() == 8) {
                this.X.animate().alpha(0.0f).setListener(new qo4(this, (byte) 28));
                this.e0.setVisibility(0);
                this.e0.setAlpha(0.0f);
                this.e0.animate().alpha(1.0f).start();
            }
            int i = this.U;
            this.S = i;
            this.R = i + 1;
            this.U = i + 3;
            tuVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.U;
                this.P = i2;
                this.U = i2 + 2;
                tuVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.U;
                this.Q = i3;
                this.U = i3 + 2;
                tuVar.add(Integer.valueOf(i3 + 1));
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
                tuVar.add(Integer.valueOf(size + 1));
                if (!this.Z) {
                    int i6 = this.U;
                    this.U = i6 + 1;
                    this.O = i6;
                }
            }
        }
        zj7 zj7Var = this.d;
        if (zj7Var != null) {
            zj7Var.f();
        }
    }

    public bk7(long j, qh7 qh7Var, boolean z) {
        super(null);
        this.w = new js(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new tu(0);
        this.d0 = new vj7(this, (byte) 0);
        this.n = qh7Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().P0(j);
        this.h0 = z;
    }
}
