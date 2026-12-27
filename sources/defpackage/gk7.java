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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public class gk7 extends e implements a38 {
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
    public final ru V;
    public tj9 W;
    public LinearLayout X;
    public int Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public ImageReceiver a0;
    public final long b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public ek7 d;
    public final ak7 d0;
    public w94 e;
    public FrameLayout e0;
    public oo9 f;
    public ck7 f0;
    public fi0 g0;
    public xh6 h;
    public final boolean h0;
    public clb i0;
    public final vh7 n;
    public rkb r;
    public rkb s;
    public final hs w;
    public jz x;
    public final ArrayList y;

    public gk7(vh7 vh7Var) {
        super(null);
        long j;
        this.w = new hs(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new ru(0);
        this.d0 = new ak7(this, (byte) 0);
        this.n = vh7Var;
        if (vh7Var.k.fwd_from == null) {
            j = vh7Var.y0();
            this.b = j;
            this.c = vh7Var.i1();
        } else {
            j = -vh7Var.d1();
            this.b = j;
            this.c = vh7Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().P0(j);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.ak));
    }

    @Override
    public final android.view.View createView(android.content.Context r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk7.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.a == null && chatFull.id == this.b) {
                s0();
                this.a = chatFull;
                q0();
                p0();
                t0();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        i5b i5bVar;
        ArrayList arrayList = new ArrayList();
        k30 k30Var = new k30(this, (byte) 11);
        ck7 ck7Var = this.f0;
        View view = null;
        if (ck7Var != null) {
            i5bVar = ck7Var.getTitleTextView();
        } else {
            i5bVar = null;
        }
        arrayList.add(new ssd(i5bVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.xj));
        ck7 ck7Var2 = this.f0;
        if (ck7Var2 != null) {
            view = ck7Var2.getSubtitleTextView();
        }
        arrayList.add(new ssd(ord.yj, view));
        arrayList.add(new ssd(this.f, 0, new Class[]{sw6.class}, new String[]{"statusColor"}, (Drawable[]) null, k30Var, ord.s6));
        arrayList.add(new ssd(this.f, 0, new Class[]{sw6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, k30Var, ord.h6));
        arrayList.add(new ssd(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A8));
        arrayList.add(new ssd(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.y8));
        arrayList.add(new ssd(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.z8));
        elb.v0(this.r, arrayList, k30Var);
        elb.v0(this.s, arrayList, k30Var);
        return arrayList;
    }

    @Override
    public boolean isLightStatusBar() {
        if (gr2.h(ord.u0(ord.X5, getResourceProvider())) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void k0() {
        View subtitleTextView;
        oo9 oo9Var;
        oo9 oo9Var2;
        oo9 oo9Var3;
        oo9 oo9Var4;
        oo9 oo9Var5 = this.f;
        if (oo9Var5 != null) {
            int childCount = oo9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                oo9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                r0(oo9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = oo9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                oo9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                r0(oo9Var2.Z(i3));
                i3++;
            }
            int cachedChildCount = oo9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                oo9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                r0(oo9Var3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = oo9Var3.getAttachedScrapChildCount();
            while (true) {
                oo9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                r0(oo9Var4.R(i));
                i++;
            }
            oo9Var4.getRecycledViewPool().a();
        }
        fi0 fi0Var = this.g0;
        if (fi0Var != null) {
            fi0Var.b = true;
        }
        ck7 ck7Var = this.f0;
        if (ck7Var == null) {
            subtitleTextView = null;
        } else {
            subtitleTextView = ck7Var.getSubtitleTextView();
        }
        if (subtitleTextView instanceof i5b) {
            ((i5b) subtitleTextView).setLinkTextColor(ord.u0(ord.yj, getResourceProvider()));
        }
    }

    public final boolean l0(vh7 vh7Var) {
        if (vh7Var.I4() && (vh7Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            sw2.v(null, 2131744056, x51.b0(this), 2131624247, 36);
            return true;
        }
        return false;
    }

    public final void m0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        if (tL_error == null) {
            spc spcVar = (spc) tLObject;
            this.K = spcVar.next_offset;
            int i = spcVar.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = spcVar.forwards.size();
            }
            if (this.K == null) {
                z = true;
            } else {
                z = false;
            }
            this.Z = z;
            getMessagesController().j4(spcVar.chats, false);
            getMessagesController().q4(spcVar.users, false);
            ArrayList<f7c> arrayList = spcVar.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                f7c f7cVar = arrayList.get(i2);
                i2++;
                f7c f7cVar2 = f7cVar;
                boolean z2 = f7cVar2 instanceof h7c;
                ArrayList arrayList2 = this.y;
                if (z2) {
                    h7c h7cVar = (h7c) f7cVar2;
                    h7cVar.story.dialogId = dm3.n(h7cVar.peer);
                    TL_stories.StoryItem storyItem = h7cVar.story;
                    storyItem.messageId = storyItem.id;
                    vh7 vh7Var = new vh7(this.currentAccount, storyItem);
                    vh7Var.s0(false);
                    arrayList2.add(vh7Var);
                } else if (f7cVar2 instanceof g7c) {
                    arrayList2.add(new vh7(this.currentAccount, ((g7c) f7cVar2).message, false, true));
                }
            }
            w94 w94Var = this.e;
            if (w94Var != null) {
                w94Var.c();
            }
        }
        this.J = true;
        this.I = false;
        u0();
    }

    public final void n0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        if (tL_error == null) {
            spc spcVar = (spc) tLObject;
            this.K = spcVar.next_offset;
            int i = spcVar.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = spcVar.forwards.size();
            }
            if (this.K == null) {
                z = true;
            } else {
                z = false;
            }
            this.Z = z;
            getMessagesController().j4(spcVar.chats, false);
            getMessagesController().q4(spcVar.users, false);
            ArrayList<f7c> arrayList = spcVar.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                f7c f7cVar = arrayList.get(i2);
                i2++;
                f7c f7cVar2 = f7cVar;
                boolean z2 = f7cVar2 instanceof h7c;
                ArrayList arrayList2 = this.y;
                if (z2) {
                    h7c h7cVar = (h7c) f7cVar2;
                    h7cVar.story.dialogId = dm3.n(h7cVar.peer);
                    TL_stories.StoryItem storyItem = h7cVar.story;
                    storyItem.messageId = storyItem.id;
                    vh7 vh7Var = new vh7(this.currentAccount, storyItem);
                    vh7Var.s0(false);
                    arrayList2.add(vh7Var);
                } else if (f7cVar2 instanceof g7c) {
                    arrayList2.add(new vh7(this.currentAccount, ((g7c) f7cVar2).message, false, true));
                }
            }
            w94 w94Var = this.e;
            if (w94Var != null) {
                w94Var.c();
            }
        }
        this.J = true;
        this.I = false;
        u0();
    }

    public final void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TL_stats.StatsGraph statsGraph;
        TL_stats.StatsGraph statsGraph2;
        this.H = true;
        if (tL_error != null) {
            u0();
            return;
        }
        if (tLObject instanceof tpc) {
            tpc tpcVar = (tpc) tLObject;
            statsGraph = tpcVar.views_graph;
            statsGraph2 = tpcVar.reactions_by_emotion_graph;
        } else {
            TL_stats.TL_messageStats tL_messageStats = (TL_stats.TL_messageStats) tLObject;
            statsGraph = tL_messageStats.views_graph;
            statsGraph2 = tL_messageStats.reactions_by_emotion_graph;
        }
        this.r = elb.o0(statsGraph, qo6.M0(2131742976, null), 1, false);
        this.s = elb.o0(statsGraph2, qo6.M0(2131745949, null), 2, false);
        rkb rkbVar = this.r;
        if (rkbVar != null && rkbVar.d.a.length <= 5) {
            this.H = false;
            ?? tLMethod = new TLMethod();
            rkb rkbVar2 = this.r;
            tLMethod.token = rkbVar2.g;
            long[] jArr = rkbVar2.d.a;
            tLMethod.x = jArr[jArr.length - 1];
            tLMethod.flags |= 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new qi5(this, this.r.g + "_" + tLMethod.x, tLMethod, (byte) 17), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        u0();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            q0();
            p0();
        } else {
            kq7.w1(this.currentAccount).j3(this.classGuid, this.b, true);
        }
        e38.f(this.currentAccount).b(this, e38.V);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e38.f(this.currentAccount).n(this, e38.V);
    }

    @Override
    public final void onResume() {
        super.onResume();
        an.a3(getParentActivity(), this.classGuid);
        ek7 ek7Var = this.d;
        if (ek7Var != null) {
            ek7Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ck7 ck7Var = this.f0;
            if (ck7Var != null) {
                ck7Var.i(ord.u0(ord.xj, getResourceProvider()), ord.u0(ord.yj, getResourceProvider()));
            }
            k0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void p0() {
        if (this.I) {
            return;
        }
        this.I = true;
        ek7 ek7Var = this.d;
        if (ek7Var != null) {
            ek7Var.f();
        }
        vh7 vh7Var = this.n;
        String str = "";
        if (vh7Var.I4()) {
            ?? tLMethod = new TLMethod();
            tLMethod.limit = 100;
            tLMethod.id = vh7Var.l.id;
            tLMethod.peer = getMessagesController().n1(-this.b);
            String str2 = this.K;
            if (str2 != null) {
                str = str2;
            }
            tLMethod.offset = str;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new yj7(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        ?? tLMethod2 = new TLMethod();
        tLMethod2.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = vh7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tLMethod2.msg_id = messageFwdHeader.saved_from_msg_id;
            tLMethod2.channel = getMessagesController().j1(-vh7Var.d1());
        } else {
            tLMethod2.msg_id = vh7Var.i1();
            tLMethod2.channel = getMessagesController().j1(-vh7.E0(vh7Var.k));
        }
        String str3 = this.K;
        if (str3 != null) {
            str = str3;
        }
        tLMethod2.offset = str;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod2, new yj7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void q0() {
        TLMethod<?> tLMethod;
        vh7 vh7Var = this.n;
        if (vh7Var.I4()) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.id = vh7Var.l.id;
            tLMethod2.peer = getMessagesController().n1(-this.b);
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            TLRPC.MessageFwdHeader messageFwdHeader = vh7Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tLMethod3.msg_id = messageFwdHeader.saved_from_msg_id;
                tLMethod3.channel = getMessagesController().j1(-vh7Var.d1());
                tLMethod = tLMethod3;
            } else {
                tLMethod3.msg_id = vh7Var.i1();
                tLMethod3.channel = getMessagesController().j1(-vh7.E0(vh7Var.k));
                tLMethod = tLMethod3;
            }
        }
        getConnectionsManager().sendRequest(tLMethod, new yj7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    public final void r0(View view) {
        if (view instanceof sw6) {
            sw6 sw6Var = (sw6) view;
            int u0 = ord.u0(ord.s6, getResourceProvider());
            int u02 = ord.u0(ord.h6, getResourceProvider());
            sw6Var.S = true;
            sw6Var.L = u0;
            sw6Var.M = u02;
            sw6Var.d(0);
        } else if (view instanceof pkb) {
            ((pkb) view).d();
            qsd.h(ord.X5, getResourceProvider(), view);
        } else {
            boolean z = view instanceof iva;
            if (z && (view.getBackground() instanceof kr2) && (((kr2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((kr2) view.getBackground()).a).setColor(ord.u0(ord.U6, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                kr2 kr2Var = new kr2(new ColorDrawable(ord.u0(ord.U6, getResourceProvider())), ord.Y0(a.b, 2131231238, ord.V6), 0, 0);
                kr2Var.x = true;
                view.setBackground(kr2Var);
            } else if (view instanceof qn1) {
                ((qn1) view).a();
            } else if (view instanceof fk7) {
                int i = fk7.d;
                ((fk7) view).a();
                qsd.h(ord.X5, getResourceProvider(), view);
            }
        }
        if (view instanceof o94) {
            qsd.h(ord.X5, getResourceProvider(), view);
        }
    }

    public final void s0() {
        vh7 vh7Var = this.n;
        boolean I4 = vh7Var.I4();
        ck7 ck7Var = this.f0;
        if (I4) {
            ck7Var.setTitle(qo6.M0(2131743908, null));
            ck7 ck7Var2 = this.f0;
            if (ck7Var2.getSubtitleTextView() != null) {
                ck7Var2.getSubtitleTextView().setVisibility(8);
            }
            ck7 ck7Var3 = this.f0;
            ck7Var3.b = true;
            ck7Var3.setStoriesForceState(1);
            ArrayList arrayList = vh7Var.p0;
            if (arrayList != null) {
                this.f0.getAvatarImageView().j(oz5.f(hk4.y(arrayList, an.b1(false), false, null, false), vh7Var.n0), "50_50", oz5.f(hk4.y(vh7Var.p0, 50, false, null, false), vh7Var.n0), "b1", 0, this.n);
                this.f0.setClipChildren(false);
                this.f0.getAvatarImageView().setScaleX(0.96f);
                this.f0.getAvatarImageView().setScaleY(0.96f);
                return;
            }
            return;
        }
        ck7Var.setTitle(qo6.M0(2131746661, null));
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.b));
        if (O0 != null && !this.c0) {
            this.f0.setChatAvatar(O0);
        }
    }

    public final void t0() {
        TLRPC.ChatFull chatFull;
        if (this.h0 && (chatFull = this.a) != null && chatFull.can_view_stats) {
            s6 y = this.actionBar.y();
            ArrayList arrayList = y.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            y.removeAllViews();
            y.a(0, 2131231253).e(1, 2131232393, qo6.M0(2131743005, null));
        }
    }

    public final void u0() {
        ru ruVar = this.V;
        ruVar.clear();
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
            an.r(this.d0);
            if (this.e0.getVisibility() == 8) {
                this.X.animate().alpha(0.0f).setListener(new jo4(this, (byte) 28));
                this.e0.setVisibility(0);
                this.e0.setAlpha(0.0f);
                this.e0.animate().alpha(1.0f).start();
            }
            int i = this.U;
            this.S = i;
            this.R = i + 1;
            this.U = i + 3;
            ruVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.U;
                this.P = i2;
                this.U = i2 + 2;
                ruVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.U;
                this.Q = i3;
                this.U = i3 + 2;
                ruVar.add(Integer.valueOf(i3 + 1));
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
                ruVar.add(Integer.valueOf(size + 1));
                if (!this.Z) {
                    int i6 = this.U;
                    this.U = i6 + 1;
                    this.O = i6;
                }
            }
        }
        ek7 ek7Var = this.d;
        if (ek7Var != null) {
            ek7Var.f();
        }
    }

    public gk7(long j, vh7 vh7Var, boolean z) {
        super(null);
        this.w = new hs(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new ru(0);
        this.d0 = new ak7(this, (byte) 0);
        this.n = vh7Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().P0(j);
        this.h0 = z;
    }
}
