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
public class cb7 extends e implements as7 {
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
    public final dt S;
    public o79 T;
    public LinearLayout U;
    public int V;
    public boolean W;
    public ImageReceiver X;
    public boolean Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public final z87 a0;
    public final long b;
    public FrameLayout b0;
    public final int c;
    public ya7 c0;
    public ab7 d;
    public lg0 d0;
    public e54 e;
    public final boolean e0;
    public mc9 f;
    public m7b f0;
    public v86 h;
    public final t87 n;
    public b7b r;
    public b7b s;
    public final uq w;
    public o7b x;
    public final ArrayList y;

    public cb7(t87 t87Var) {
        super(null);
        long j;
        this.w = new uq(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new dt(0);
        this.a0 = new z87(this, (byte) 1);
        this.n = t87Var;
        if (t87Var.k.fwd_from == null) {
            j = t87Var.x0();
            this.b = j;
            this.c = t87Var.e1();
        } else {
            j = -t87Var.Z0();
            this.b = j;
            this.c = t87Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().N0(j);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.L6));
        hashSet.add(Integer.valueOf(xtb.b7));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.s8));
        hashSet.add(Integer.valueOf(xtb.ik));
    }

    public final void c0() {
        View subtitleTextView;
        mc9 mc9Var;
        mc9 mc9Var2;
        mc9 mc9Var3;
        mc9 mc9Var4;
        mc9 mc9Var5 = this.f;
        if (mc9Var5 != null) {
            int childCount = mc9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                mc9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                j0(mc9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = mc9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                mc9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                j0(mc9Var2.X(i3));
                i3++;
            }
            int cachedChildCount = mc9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                mc9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                j0(mc9Var3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = mc9Var3.getAttachedScrapChildCount();
            while (true) {
                mc9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                j0(mc9Var4.P(i));
                i++;
            }
            mc9Var4.getRecycledViewPool().a();
        }
        lg0 lg0Var = this.d0;
        if (lg0Var != null) {
            lg0Var.b = true;
        }
        ya7 ya7Var = this.c0;
        if (ya7Var == null) {
            subtitleTextView = null;
        } else {
            subtitleTextView = ya7Var.getSubtitleTextView();
        }
        if (subtitleTextView instanceof ura) {
            ((ura) subtitleTextView).setLinkTextColor(xtb.v0(xtb.Gj, getResourceProvider()));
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
        vub.h(xtb.a7, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        e54 e54Var = new e54(context, null);
        this.e = e54Var;
        e54Var.setText(pf6.M0(2131747885, null));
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
        textView.setTypeface(ol.o());
        int i3 = xtb.Fj;
        vub.X(textView, i3, getResourceProvider());
        textView.setTag(Integer.valueOf(i3));
        textView.setText(pf6.M0(2131748520, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i4 = xtb.Gj;
        vub.X(textView2, i4, getResourceProvider());
        textView2.setTag(Integer.valueOf(i4));
        textView2.setText(pf6.M0(2131748519, null));
        textView2.setGravity(1);
        this.U.addView(this.T, tye.t(120, 120, 1, 0, 0, 0, 20));
        this.U.addView(textView, tye.t(-2, -2, 1, 0, 0, 0, 10));
        this.U.addView(textView2, tye.r(-2, -2, 1));
        float f = 0.0f;
        this.U.setAlpha(0.0f);
        frameLayout2.addView(this.U, tye.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        mc9 mc9Var = new mc9(context, getResourceProvider());
        this.f = mc9Var;
        mc9Var.y1();
        mc9 mc9Var2 = this.f;
        v86 v86Var = new v86(1, false);
        this.h = v86Var;
        mc9Var2.setLayoutManager(v86Var);
        ((sra) this.f.getItemAnimator()).m = false;
        mc9 mc9Var3 = this.f;
        ab7 ab7Var = new ab7(this, context);
        this.d = ab7Var;
        mc9Var3.setAdapter(ab7Var);
        mc9 mc9Var4 = this.f;
        if (pf6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        mc9Var4.setVerticalScrollbarPosition(i);
        this.actionBar.setAdaptiveBackground(this.f);
        this.f.setOnItemClickListener(new vj4(this, (byte) 13));
        this.f.setOnItemLongClickListener(new aq6(this, (byte) 11));
        this.f.setOnScrollListener(new gq2(this, (byte) 28));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b0 = frameLayout3;
        frameLayout3.addView(this.f, tye.c(-1.0f, -1));
        this.b0.addView(this.e, tye.c(-1.0f, -1));
        this.b0.setVisibility(8);
        frameLayout2.addView(this.b0, tye.c(-1.0f, -1));
        ol.e3(this.a0, 300L);
        m0();
        this.f.setEmptyView(this.e);
        this.c0 = new ya7(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.X = imageReceiver;
        imageReceiver.p0(this.c0);
        this.X.q0(ol.M(9.0f));
        this.Z = false;
        t87 t87Var = this.n;
        int i5 = 50;
        if (!t87Var.w4()) {
            if (!t87Var.m5() && (t87.R3(t87Var.k) || t87Var.L3() || t87.K4(t87Var.k))) {
                if (t87Var.Y4()) {
                    str = t87Var.k.media.webpage.type;
                } else {
                    str = null;
                }
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    TLRPC.PhotoSize x = qe4.x(t87Var.p0, 50, false, null, false);
                    TLRPC.PhotoSize x2 = qe4.x(t87Var.p0, ol.Z0(false), false, null, false);
                    if (x == x2) {
                        x2 = null;
                    }
                    if (x != null) {
                        this.Z = true;
                        this.Y = t87.K4(t87Var.k);
                        String s = qe4.s(null, x2);
                        if (!t87Var.z0 && !ms3.q(this.currentAccount).d(t87Var) && !qe4.H(this.currentAccount).U(s)) {
                            this.X.a0(null, null, dr5.f(x, t87Var.n0), "50_50", null, this.n, 0);
                        } else {
                            if (t87Var.D == 1 && x2 != null) {
                                i2 = x2.size;
                            } else {
                                i2 = 0;
                            }
                            this.X.Z(dr5.f(x2, t87Var.n0), "50_50", dr5.f(x, t87Var.n0), "50_50", null, i2, null, this.n, 0);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(t87Var.z)) {
                charSequence = t87Var.z;
            } else {
                boolean isEmpty = TextUtils.isEmpty(t87Var.k.message);
                CharSequence charSequence2 = t87Var.v;
                if (!isEmpty) {
                    if (charSequence2.length() > 150) {
                        charSequence2 = charSequence2.subSequence(0, 150);
                    }
                    charSequence = sx3.m(charSequence2, this.c0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = charSequence2;
                }
            }
            if (!t87.K4(t87Var.k) && !t87.R3(t87Var.k)) {
                this.c0.setSubtitle(charSequence);
            } else {
                ya7 ya7Var = this.c0;
                if (ya7Var.getSubtitleTextView() != null) {
                    ya7Var.getSubtitleTextView().setVisibility(8);
                }
            }
        }
        if (!this.Z && !t87Var.w4()) {
            i5 = 56;
        } else {
            this.c0.setRightAvatarPadding(-ol.M(3.0f));
        }
        a aVar = this.actionBar;
        ya7 ya7Var2 = this.c0;
        if (!this.inPreviewMode) {
            f = i5;
        }
        aVar.addView(ya7Var2, 0, tye.d(-2, -1.0f, 51, f, 0.0f, 40.0f, 0.0f));
        k0();
        this.c0.i(xtb.v0(i3, getResourceProvider()), xtb.v0(i4, getResourceProvider()));
        View subtitleTextView = this.c0.getSubtitleTextView();
        if (subtitleTextView instanceof ura) {
            ((ura) subtitleTextView).setLinkTextColor(xtb.v0(i4, getResourceProvider()));
        }
        vub.l(this.actionBar, 1, xtb.G6, getResourceProvider());
        vub.l(this.actionBar, 3, xtb.z8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new de0(false));
        this.actionBar.setActionBarMenuOnItemClick(new yv5(this, (byte) 10));
        this.c0.setOnClickListener(new ne5(this, (byte) 28));
        l0();
        return this.fragmentView;
    }

    public final boolean d0(t87 t87Var) {
        if (t87Var.w4() && (t87Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            wt2.v(null, 2131744246, b41.b0(this), 2131624232, 36);
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.T) {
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
            getMessagesController().b4(tL_publicForwards.chats, false);
            getMessagesController().i4(tL_publicForwards.users, false);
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
                    tL_publicForwardStory.story.dialogId = uh3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    t87 t87Var = new t87(this.currentAccount, storyItem);
                    t87Var.r0(false);
                    arrayList2.add(t87Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new t87(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            e54 e54Var = this.e;
            if (e54Var != null) {
                e54Var.c();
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
            getMessagesController().b4(tL_publicForwards.chats, false);
            getMessagesController().i4(tL_publicForwards.users, false);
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
                    tL_publicForwardStory.story.dialogId = uh3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    t87 t87Var = new t87(this.currentAccount, storyItem);
                    t87Var.r0(false);
                    arrayList2.add(t87Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new t87(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            e54 e54Var = this.e;
            if (e54Var != null) {
                e54Var.c();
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
        this.r = p7b.g0(statsGraph, pf6.M0(2131743168, null), 1, false);
        this.s = p7b.g0(statsGraph2, pf6.M0(2131746099, null), 2, false);
        b7b b7bVar = this.r;
        if (b7bVar != null && b7bVar.d.a.length <= 5) {
            this.E = false;
            TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
            b7b b7bVar2 = this.r;
            tL_loadAsyncGraph.token = b7bVar2.g;
            long[] jArr = b7bVar2.d.a;
            tL_loadAsyncGraph.x = jArr[jArr.length - 1];
            tL_loadAsyncGraph.flags |= 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_loadAsyncGraph, new fa5(this, this.r.g + "_" + tL_loadAsyncGraph.x, tL_loadAsyncGraph, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        m0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ura uraVar;
        ArrayList arrayList = new ArrayList();
        r10 r10Var = new r10(this, (byte) 11);
        ya7 ya7Var = this.c0;
        View view = null;
        if (ya7Var != null) {
            uraVar = ya7Var.getTitleTextView();
        } else {
            uraVar = null;
        }
        arrayList.add(new xub(uraVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.Fj));
        ya7 ya7Var2 = this.c0;
        if (ya7Var2 != null) {
            view = ya7Var2.getSubtitleTextView();
        }
        arrayList.add(new xub(xtb.Gj, view));
        arrayList.add(new xub(this.f, 0, new Class[]{ln6.class}, new String[]{"statusColor"}, (Drawable[]) null, r10Var, xtb.y6));
        arrayList.add(new xub(this.f, 0, new Class[]{ln6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, r10Var, xtb.n6));
        arrayList.add(new xub(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.G8));
        arrayList.add(new xub(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.E8));
        arrayList.add(new xub(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.F8));
        p7b.n0(this.r, arrayList, r10Var);
        p7b.n0(this.s, arrayList, r10Var);
        return arrayList;
    }

    public final void h0() {
        if (this.F) {
            return;
        }
        this.F = true;
        ab7 ab7Var = this.d;
        if (ab7Var != null) {
            ab7Var.f();
        }
        t87 t87Var = this.n;
        String str = "";
        if (t87Var.w4()) {
            TL_stats.TL_getStoryPublicForwards tL_getStoryPublicForwards = new TL_stats.TL_getStoryPublicForwards();
            tL_getStoryPublicForwards.limit = 100;
            tL_getStoryPublicForwards.id = t87Var.l.id;
            tL_getStoryPublicForwards.peer = getMessagesController().j1(-this.b);
            String str2 = this.H;
            if (str2 != null) {
                str = str2;
            }
            tL_getStoryPublicForwards.offset = str;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getStoryPublicForwards, new wa7(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TL_stats.TL_getMessagePublicForwards tL_getMessagePublicForwards = new TL_stats.TL_getMessagePublicForwards();
        tL_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = t87Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tL_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-t87Var.Z0());
        } else {
            tL_getMessagePublicForwards.msg_id = t87Var.e1();
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-t87.B0(t87Var.k));
        }
        String str3 = this.H;
        if (str3 != null) {
            str = str3;
        }
        tL_getMessagePublicForwards.offset = str;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getMessagePublicForwards, new wa7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void i0() {
        TL_stats.TL_getMessageStats tL_getMessageStats;
        t87 t87Var = this.n;
        if (t87Var.w4()) {
            TL_stories.TL_stats_getStoryStats tL_stats_getStoryStats = new TL_stories.TL_stats_getStoryStats();
            tL_stats_getStoryStats.id = t87Var.l.id;
            tL_stats_getStoryStats.peer = getMessagesController().j1(-this.b);
            tL_getMessageStats = tL_stats_getStoryStats;
        } else {
            TL_stats.TL_getMessageStats tL_getMessageStats2 = new TL_stats.TL_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = t87Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tL_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tL_getMessageStats2.channel = getMessagesController().h1(-t87Var.Z0());
                tL_getMessageStats = tL_getMessageStats2;
            } else {
                tL_getMessageStats2.msg_id = t87Var.e1();
                tL_getMessageStats2.channel = getMessagesController().h1(-t87.B0(t87Var.k));
                tL_getMessageStats = tL_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tL_getMessageStats, new wa7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    @Override
    public boolean isLightStatusBar() {
        if (lo2.h(xtb.v0(xtb.d6, getResourceProvider())) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void j0(View view) {
        if (view instanceof ln6) {
            ln6 ln6Var = (ln6) view;
            int v0 = xtb.v0(xtb.y6, getResourceProvider());
            int v02 = xtb.v0(xtb.n6, getResourceProvider());
            ln6Var.P = true;
            ln6Var.I = v0;
            ln6Var.J = v02;
            ln6Var.d(0);
        } else if (view instanceof z6b) {
            ((z6b) view).d();
            vub.h(xtb.d6, getResourceProvider(), view);
        } else {
            boolean z = view instanceof fia;
            if (z && (view.getBackground() instanceof po2) && (((po2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((po2) view.getBackground()).a).setColor(xtb.v0(xtb.a7, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                po2 po2Var = new po2(new ColorDrawable(xtb.v0(xtb.a7, getResourceProvider())), xtb.W0(org.telegram.messenger.a.b, 2131231235, xtb.b7), 0, 0);
                po2Var.x = true;
                view.setBackground(po2Var);
            } else if (view instanceof rl1) {
                ((rl1) view).a();
            } else if (view instanceof bb7) {
                int i = bb7.d;
                ((bb7) view).a();
                vub.h(xtb.d6, getResourceProvider(), view);
            }
        }
        if (view instanceof w44) {
            vub.h(xtb.d6, getResourceProvider(), view);
        }
    }

    public final void k0() {
        t87 t87Var = this.n;
        boolean w4 = t87Var.w4();
        ya7 ya7Var = this.c0;
        if (w4) {
            ya7Var.setTitle(pf6.M0(2131744098, null));
            ya7 ya7Var2 = this.c0;
            if (ya7Var2.getSubtitleTextView() != null) {
                ya7Var2.getSubtitleTextView().setVisibility(8);
            }
            ya7 ya7Var3 = this.c0;
            ya7Var3.b = true;
            ya7Var3.setStoriesForceState(1);
            ArrayList arrayList = t87Var.p0;
            if (arrayList != null) {
                this.c0.getAvatarImageView().j(dr5.f(qe4.x(arrayList, ol.Z0(false), false, null, false), t87Var.n0), "50_50", dr5.f(qe4.x(t87Var.p0, 50, false, null, false), t87Var.n0), "b1", 0, this.n);
                this.c0.setClipChildren(false);
                this.c0.getAvatarImageView().setScaleX(0.96f);
                this.c0.getAvatarImageView().setScaleY(0.96f);
                return;
            }
            return;
        }
        ya7Var.setTitle(pf6.M0(2131746811, null));
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.b));
        if (M0 != null && !this.Z) {
            this.c0.setChatAvatar(M0);
        }
    }

    public final void l0() {
        TLRPC.ChatFull chatFull;
        if (this.e0 && (chatFull = this.a) != null && chatFull.can_view_stats) {
            r6 w = this.actionBar.w();
            ArrayList arrayList = w.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            w.removeAllViews();
            w.a(0, 2131231250).e(1, 2131232386, pf6.M0(2131743197, null));
        }
    }

    public final void m0() {
        dt dtVar = this.S;
        dtVar.clear();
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
            ol.r(this.a0);
            if (this.b0.getVisibility() == 8) {
                this.U.animate().alpha(0.0f).setListener(new ae5(this, (byte) 19));
                this.b0.setVisibility(0);
                this.b0.setAlpha(0.0f);
                this.b0.animate().alpha(1.0f).start();
            }
            int i = this.R;
            this.P = i;
            this.O = i + 1;
            this.R = i + 3;
            dtVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.R;
                this.M = i2;
                this.R = i2 + 2;
                dtVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.R;
                this.N = i3;
                this.R = i3 + 2;
                dtVar.add(Integer.valueOf(i3 + 1));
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
                dtVar.add(Integer.valueOf(size + 1));
                if (!this.W) {
                    int i6 = this.R;
                    this.R = i6 + 1;
                    this.L = i6;
                }
            }
        }
        ab7 ab7Var = this.d;
        if (ab7Var != null) {
            ab7Var.f();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            i0();
            h0();
        } else {
            zg7.s1(this.currentAccount).d3(this.classGuid, this.b, true);
        }
        es7.f(this.currentAccount).b(this, es7.T);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es7.f(this.currentAccount).n(this, es7.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ol.W2(getParentActivity(), this.classGuid);
        ab7 ab7Var = this.d;
        if (ab7Var != null) {
            ab7Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ya7 ya7Var = this.c0;
            if (ya7Var != null) {
                ya7Var.i(xtb.v0(xtb.Fj, getResourceProvider()), xtb.v0(xtb.Gj, getResourceProvider()));
            }
            c0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public cb7(long j, t87 t87Var, boolean z) {
        super(null);
        this.w = new uq(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new dt(0);
        this.a0 = new z87(this, (byte) 1);
        this.n = t87Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().N0(j);
        this.e0 = z;
    }
}
