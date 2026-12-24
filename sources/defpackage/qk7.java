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
public class qk7 extends e implements f38 {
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
    public yj9 W;
    public LinearLayout X;
    public int Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public ImageReceiver a0;
    public final long b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public ok7 d;
    public final kk7 d0;
    public ca4 e;
    public FrameLayout e0;
    public uo9 f;
    public mk7 f0;
    public ii0 g0;
    public di6 h;
    public final boolean h0;
    public jlb i0;
    public final fi7 n;
    public ykb r;
    public ykb s;
    public final js w;
    public lz x;
    public final ArrayList y;

    public qk7(fi7 fi7Var) {
        super(null);
        long j;
        this.w = new js(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new tu(0);
        this.d0 = new kk7(this, (byte) 0);
        this.n = fi7Var;
        if (fi7Var.k.fwd_from == null) {
            j = fi7Var.y0();
            this.b = j;
            this.c = fi7Var.i1();
        } else {
            j = -fi7Var.d1();
            this.b = j;
            this.c = fi7Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().O0(j);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.ak));
    }

    @Override
    public final android.view.View createView(android.content.Context r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk7.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.V) {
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
        p5b p5bVar;
        ArrayList arrayList = new ArrayList();
        m30 m30Var = new m30(this, (byte) 11);
        mk7 mk7Var = this.f0;
        View view = null;
        if (mk7Var != null) {
            p5bVar = mk7Var.getTitleTextView();
        } else {
            p5bVar = null;
        }
        arrayList.add(new p9c(p5bVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.xj));
        mk7 mk7Var2 = this.f0;
        if (mk7Var2 != null) {
            view = mk7Var2.getSubtitleTextView();
        }
        arrayList.add(new p9c(l8c.yj, view));
        arrayList.add(new p9c(this.f, 0, new Class[]{yw6.class}, new String[]{"statusColor"}, (Drawable[]) null, m30Var, l8c.s6));
        arrayList.add(new p9c(this.f, 0, new Class[]{yw6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, m30Var, l8c.h6));
        arrayList.add(new p9c(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.A8));
        arrayList.add(new p9c(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.y8));
        arrayList.add(new p9c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.z8));
        llb.u0(this.r, arrayList, m30Var);
        llb.u0(this.s, arrayList, m30Var);
        return arrayList;
    }

    @Override
    public boolean isLightStatusBar() {
        if (or2.h(l8c.u0(l8c.X5, getResourceProvider())) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void j0() {
        View subtitleTextView;
        uo9 uo9Var;
        uo9 uo9Var2;
        uo9 uo9Var3;
        uo9 uo9Var4;
        uo9 uo9Var5 = this.f;
        if (uo9Var5 != null) {
            int childCount = uo9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                uo9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                q0(uo9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = uo9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                uo9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                q0(uo9Var2.Z(i3));
                i3++;
            }
            int cachedChildCount = uo9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                uo9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                q0(uo9Var3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = uo9Var3.getAttachedScrapChildCount();
            while (true) {
                uo9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                q0(uo9Var4.R(i));
                i++;
            }
            uo9Var4.getRecycledViewPool().a();
        }
        ii0 ii0Var = this.g0;
        if (ii0Var != null) {
            ii0Var.b = true;
        }
        mk7 mk7Var = this.f0;
        if (mk7Var == null) {
            subtitleTextView = null;
        } else {
            subtitleTextView = mk7Var.getSubtitleTextView();
        }
        if (subtitleTextView instanceof p5b) {
            ((p5b) subtitleTextView).setLinkTextColor(l8c.u0(l8c.yj, getResourceProvider()));
        }
    }

    public final boolean k0(fi7 fi7Var) {
        if (fi7Var.I4() && (fi7Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            ax2.v(null, 2131744053, d61.b0(this), 2131624247, 36);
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
            getMessagesController().h4(tL_publicForwards.chats, false);
            getMessagesController().o4(tL_publicForwards.users, false);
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
                    tL_publicForwardStory.story.dialogId = km3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    fi7 fi7Var = new fi7(this.currentAccount, storyItem);
                    fi7Var.s0(false);
                    arrayList2.add(fi7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new fi7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            ca4 ca4Var = this.e;
            if (ca4Var != null) {
                ca4Var.c();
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
            getMessagesController().h4(tL_publicForwards.chats, false);
            getMessagesController().o4(tL_publicForwards.users, false);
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
                    tL_publicForwardStory.story.dialogId = km3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    fi7 fi7Var = new fi7(this.currentAccount, storyItem);
                    fi7Var.s0(false);
                    arrayList2.add(fi7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new fi7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            ca4 ca4Var = this.e;
            if (ca4Var != null) {
                ca4Var.c();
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
        this.r = llb.n0(statsGraph, xo6.M0(2131742973, null), 1, false);
        this.s = llb.n0(statsGraph2, xo6.M0(2131745946, null), 2, false);
        ykb ykbVar = this.r;
        if (ykbVar != null && ykbVar.d.a.length <= 5) {
            this.H = false;
            TLMethod_stats_loadAsyncGraph tLMethod_stats_loadAsyncGraph = new TLMethod_stats_loadAsyncGraph();
            ykb ykbVar2 = this.r;
            tLMethod_stats_loadAsyncGraph.token = ykbVar2.g;
            long[] jArr = ykbVar2.d.a;
            tLMethod_stats_loadAsyncGraph.x = jArr[jArr.length - 1];
            tLMethod_stats_loadAsyncGraph.flags |= 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_stats_loadAsyncGraph, new zi5(this, this.r.g + "_" + tLMethod_stats_loadAsyncGraph.x, tLMethod_stats_loadAsyncGraph, (byte) 17), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        t0();
    }

    public final void o0() {
        if (this.I) {
            return;
        }
        this.I = true;
        ok7 ok7Var = this.d;
        if (ok7Var != null) {
            ok7Var.f();
        }
        fi7 fi7Var = this.n;
        String str = "";
        if (fi7Var.I4()) {
            TLMethod_stats_getStoryPublicForwards tLMethod_stats_getStoryPublicForwards = new TLMethod_stats_getStoryPublicForwards();
            tLMethod_stats_getStoryPublicForwards.limit = 100;
            tLMethod_stats_getStoryPublicForwards.id = fi7Var.l.id;
            tLMethod_stats_getStoryPublicForwards.peer = getMessagesController().m1(-this.b);
            String str2 = this.K;
            if (str2 != null) {
                str = str2;
            }
            tLMethod_stats_getStoryPublicForwards.offset = str;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_stats_getStoryPublicForwards, new ik7(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TLMethod_stats_getMessagePublicForwards tLMethod_stats_getMessagePublicForwards = new TLMethod_stats_getMessagePublicForwards();
        tLMethod_stats_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = fi7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tLMethod_stats_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tLMethod_stats_getMessagePublicForwards.channel = getMessagesController().i1(-fi7Var.d1());
        } else {
            tLMethod_stats_getMessagePublicForwards.msg_id = fi7Var.i1();
            tLMethod_stats_getMessagePublicForwards.channel = getMessagesController().i1(-fi7.E0(fi7Var.k));
        }
        String str3 = this.K;
        if (str3 != null) {
            str = str3;
        }
        tLMethod_stats_getMessagePublicForwards.offset = str;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_stats_getMessagePublicForwards, new ik7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            p0();
            o0();
        } else {
            pq7.v1(this.currentAccount).i3(this.classGuid, this.b, true);
        }
        j38.f(this.currentAccount).b(this, j38.V);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        j38.f(this.currentAccount).n(this, j38.V);
    }

    @Override
    public final void onResume() {
        super.onResume();
        cn.Z2(getParentActivity(), this.classGuid);
        ok7 ok7Var = this.d;
        if (ok7Var != null) {
            ok7Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            mk7 mk7Var = this.f0;
            if (mk7Var != null) {
                mk7Var.i(l8c.u0(l8c.xj, getResourceProvider()), l8c.u0(l8c.yj, getResourceProvider()));
            }
            j0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void p0() {
        TLMethod_stats_getMessageStats tLMethod_stats_getMessageStats;
        fi7 fi7Var = this.n;
        if (fi7Var.I4()) {
            TLMethod_stats_getStoryStats tLMethod_stats_getStoryStats = new TLMethod_stats_getStoryStats();
            tLMethod_stats_getStoryStats.id = fi7Var.l.id;
            tLMethod_stats_getStoryStats.peer = getMessagesController().m1(-this.b);
            tLMethod_stats_getMessageStats = tLMethod_stats_getStoryStats;
        } else {
            TLMethod_stats_getMessageStats tLMethod_stats_getMessageStats2 = new TLMethod_stats_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = fi7Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tLMethod_stats_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tLMethod_stats_getMessageStats2.channel = getMessagesController().i1(-fi7Var.d1());
                tLMethod_stats_getMessageStats = tLMethod_stats_getMessageStats2;
            } else {
                tLMethod_stats_getMessageStats2.msg_id = fi7Var.i1();
                tLMethod_stats_getMessageStats2.channel = getMessagesController().i1(-fi7.E0(fi7Var.k));
                tLMethod_stats_getMessageStats = tLMethod_stats_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tLMethod_stats_getMessageStats, new ik7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    public final void q0(View view) {
        if (view instanceof yw6) {
            yw6 yw6Var = (yw6) view;
            int u0 = l8c.u0(l8c.s6, getResourceProvider());
            int u02 = l8c.u0(l8c.h6, getResourceProvider());
            yw6Var.S = true;
            yw6Var.L = u0;
            yw6Var.M = u02;
            yw6Var.d(0);
        } else if (view instanceof wkb) {
            ((wkb) view).d();
            n9c.h(l8c.X5, getResourceProvider(), view);
        } else {
            boolean z = view instanceof qva;
            if (z && (view.getBackground() instanceof sr2) && (((sr2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((sr2) view.getBackground()).a).setColor(l8c.u0(l8c.U6, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                sr2 sr2Var = new sr2(new ColorDrawable(l8c.u0(l8c.U6, getResourceProvider())), l8c.Y0(a.b, 2131231238, l8c.V6), 0, 0);
                sr2Var.x = true;
                view.setBackground(sr2Var);
            } else if (view instanceof wn1) {
                ((wn1) view).a();
            } else if (view instanceof pk7) {
                int i = pk7.d;
                ((pk7) view).a();
                n9c.h(l8c.X5, getResourceProvider(), view);
            }
        }
        if (view instanceof u94) {
            n9c.h(l8c.X5, getResourceProvider(), view);
        }
    }

    public final void r0() {
        fi7 fi7Var = this.n;
        boolean I4 = fi7Var.I4();
        mk7 mk7Var = this.f0;
        if (I4) {
            mk7Var.setTitle(xo6.M0(2131743905, null));
            mk7 mk7Var2 = this.f0;
            if (mk7Var2.getSubtitleTextView() != null) {
                mk7Var2.getSubtitleTextView().setVisibility(8);
            }
            mk7 mk7Var3 = this.f0;
            mk7Var3.b = true;
            mk7Var3.setStoriesForceState(1);
            ArrayList arrayList = fi7Var.p0;
            if (arrayList != null) {
                this.f0.getAvatarImageView().j(xz5.f(ok4.y(arrayList, cn.b1(false), false, null, false), fi7Var.n0), "50_50", xz5.f(ok4.y(fi7Var.p0, 50, false, null, false), fi7Var.n0), "b1", 0, this.n);
                this.f0.setClipChildren(false);
                this.f0.getAvatarImageView().setScaleX(0.96f);
                this.f0.getAvatarImageView().setScaleY(0.96f);
                return;
            }
            return;
        }
        mk7Var.setTitle(xo6.M0(2131746658, null));
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.b));
        if (N0 != null && !this.c0) {
            this.f0.setChatAvatar(N0);
        }
    }

    public final void s0() {
        TLRPC.ChatFull chatFull;
        if (this.h0 && (chatFull = this.a) != null && chatFull.can_view_stats) {
            s6 y = this.actionBar.y();
            ArrayList arrayList = y.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            y.removeAllViews();
            y.a(0, 2131231253).e(1, 2131232393, xo6.M0(2131743002, null));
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
                this.X.animate().alpha(0.0f).setListener(new so4(this, (byte) 28));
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
        ok7 ok7Var = this.d;
        if (ok7Var != null) {
            ok7Var.f();
        }
    }

    public qk7(long j, fi7 fi7Var, boolean z) {
        super(null);
        this.w = new js(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new tu(0);
        this.d0 = new kk7(this, (byte) 0);
        this.n = fi7Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().O0(j);
        this.h0 = z;
    }
}
