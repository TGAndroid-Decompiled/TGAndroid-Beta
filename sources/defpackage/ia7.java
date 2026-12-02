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
public class ia7 extends e implements kr7 {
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
    public final qs S;
    public w69 T;
    public LinearLayout U;
    public int V;
    public boolean W;
    public ImageReceiver X;
    public boolean Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public final f87 a0;
    public final long b;
    public FrameLayout b0;
    public final int c;
    public ea7 c0;
    public ga7 d;
    public yf0 d0;
    public j44 e;
    public final boolean e0;
    public ub9 f;
    public t6b f0;
    public a86 h;
    public final z77 n;
    public i6b r;
    public i6b s;
    public final hq w;
    public v6b x;
    public final ArrayList y;

    public ia7(z77 z77Var) {
        super(null);
        long j;
        this.w = new hq(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new qs(0);
        this.a0 = new f87(this, (byte) 1);
        this.n = z77Var;
        if (z77Var.k.fwd_from == null) {
            j = z77Var.x0();
            this.b = j;
            this.c = z77Var.e1();
        } else {
            j = -z77Var.Z0();
            this.b = j;
            this.c = z77Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().N0(j);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.s8));
        hashSet.add(Integer.valueOf(etb.ik));
    }

    public final void c0() {
        View subtitleTextView;
        ub9 ub9Var;
        ub9 ub9Var2;
        ub9 ub9Var3;
        ub9 ub9Var4;
        ub9 ub9Var5 = this.f;
        if (ub9Var5 != null) {
            int childCount = ub9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                ub9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                j0(ub9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = ub9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                ub9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                j0(ub9Var2.X(i3));
                i3++;
            }
            int cachedChildCount = ub9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                ub9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                j0(ub9Var3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = ub9Var3.getAttachedScrapChildCount();
            while (true) {
                ub9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                j0(ub9Var4.P(i));
                i++;
            }
            ub9Var4.getRecycledViewPool().a();
        }
        yf0 yf0Var = this.d0;
        if (yf0Var != null) {
            yf0Var.b = true;
        }
        ea7 ea7Var = this.c0;
        if (ea7Var == null) {
            subtitleTextView = null;
        } else {
            subtitleTextView = ea7Var.getSubtitleTextView();
        }
        if (subtitleTextView instanceof era) {
            ((era) subtitleTextView).setLinkTextColor(etb.v0(etb.Gj, getResourceProvider()));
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
        cub.h(etb.a7, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        j44 j44Var = new j44(context, null);
        this.e = j44Var;
        j44Var.setText(ue6.M0(2131747885, null));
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
        int i3 = etb.Fj;
        cub.X(textView, i3, getResourceProvider());
        textView.setTag(Integer.valueOf(i3));
        textView.setText(ue6.M0(2131748520, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i4 = etb.Gj;
        cub.X(textView2, i4, getResourceProvider());
        textView2.setTag(Integer.valueOf(i4));
        textView2.setText(ue6.M0(2131748519, null));
        textView2.setGravity(1);
        this.U.addView(this.T, vxe.t(120, 120, 1, 0, 0, 0, 20));
        this.U.addView(textView, vxe.t(-2, -2, 1, 0, 0, 0, 10));
        this.U.addView(textView2, vxe.r(-2, -2, 1));
        float f = 0.0f;
        this.U.setAlpha(0.0f);
        frameLayout2.addView(this.U, vxe.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        ub9 ub9Var = new ub9(context, getResourceProvider());
        this.f = ub9Var;
        ub9Var.x1();
        ub9 ub9Var2 = this.f;
        a86 a86Var = new a86(1, false);
        this.h = a86Var;
        ub9Var2.setLayoutManager(a86Var);
        ((cra) this.f.getItemAnimator()).m = false;
        ub9 ub9Var3 = this.f;
        ga7 ga7Var = new ga7(this, context);
        this.d = ga7Var;
        ub9Var3.setAdapter(ga7Var);
        ub9 ub9Var4 = this.f;
        if (ue6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        ub9Var4.setVerticalScrollbarPosition(i);
        this.actionBar.setAdaptiveBackground(this.f);
        this.f.setOnItemClickListener(new aj4(this, (byte) 13));
        this.f.setOnItemLongClickListener(new gp6(this, (byte) 11));
        this.f.setOnScrollListener(new tp2(this, (byte) 28));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b0 = frameLayout3;
        frameLayout3.addView(this.f, vxe.c(-1.0f, -1));
        this.b0.addView(this.e, vxe.c(-1.0f, -1));
        this.b0.setVisibility(8);
        frameLayout2.addView(this.b0, vxe.c(-1.0f, -1));
        gl.e3(this.a0, 300L);
        m0();
        this.f.setEmptyView(this.e);
        this.c0 = new ea7(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.X = imageReceiver;
        imageReceiver.p0(this.c0);
        this.X.q0(gl.M(9.0f));
        this.Z = false;
        z77 z77Var = this.n;
        int i5 = 50;
        if (!z77Var.w4()) {
            if (!z77Var.l5() && (z77.R3(z77Var.k) || z77Var.L3() || z77.K4(z77Var.k))) {
                if (z77Var.Y4()) {
                    str = z77Var.k.media.webpage.type;
                } else {
                    str = null;
                }
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    TLRPC.PhotoSize x = ud4.x(z77Var.p0, 50, false, null, false);
                    TLRPC.PhotoSize x2 = ud4.x(z77Var.p0, gl.Z0(false), false, null, false);
                    if (x == x2) {
                        x2 = null;
                    }
                    if (x != null) {
                        this.Z = true;
                        this.Y = z77.K4(z77Var.k);
                        String s = ud4.s(null, x2);
                        if (!z77Var.z0 && !sr3.q(this.currentAccount).d(z77Var) && !ud4.H(this.currentAccount).U(s)) {
                            this.X.a0(null, null, iq5.f(x, z77Var.n0), "50_50", null, this.n, 0);
                        } else {
                            if (z77Var.D == 1 && x2 != null) {
                                i2 = x2.size;
                            } else {
                                i2 = 0;
                            }
                            this.X.Z(iq5.f(x2, z77Var.n0), "50_50", iq5.f(x, z77Var.n0), "50_50", null, i2, null, this.n, 0);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(z77Var.z)) {
                charSequence = z77Var.z;
            } else {
                boolean isEmpty = TextUtils.isEmpty(z77Var.k.message);
                CharSequence charSequence2 = z77Var.v;
                if (!isEmpty) {
                    if (charSequence2.length() > 150) {
                        charSequence2 = charSequence2.subSequence(0, 150);
                    }
                    charSequence = yw3.m(charSequence2, this.c0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = charSequence2;
                }
            }
            if (!z77.K4(z77Var.k) && !z77.R3(z77Var.k)) {
                this.c0.setSubtitle(charSequence);
            } else {
                ea7 ea7Var = this.c0;
                if (ea7Var.getSubtitleTextView() != null) {
                    ea7Var.getSubtitleTextView().setVisibility(8);
                }
            }
        }
        if (!this.Z && !z77Var.w4()) {
            i5 = 56;
        } else {
            this.c0.setRightAvatarPadding(-gl.M(3.0f));
        }
        a aVar = this.actionBar;
        ea7 ea7Var2 = this.c0;
        if (!this.inPreviewMode) {
            f = i5;
        }
        aVar.addView(ea7Var2, 0, vxe.d(-2, -1.0f, 51, f, 0.0f, 40.0f, 0.0f));
        k0();
        this.c0.i(etb.v0(i3, getResourceProvider()), etb.v0(i4, getResourceProvider()));
        View subtitleTextView = this.c0.getSubtitleTextView();
        if (subtitleTextView instanceof era) {
            ((era) subtitleTextView).setLinkTextColor(etb.v0(i4, getResourceProvider()));
        }
        cub.l(this.actionBar, 1, etb.G6, getResourceProvider());
        cub.l(this.actionBar, 3, etb.z8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new qd0(false));
        this.actionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 10));
        this.c0.setOnClickListener(new sd5(this, (byte) 28));
        l0();
        return this.fragmentView;
    }

    public final boolean d0(z77 z77Var) {
        if (z77Var.w4() && (z77Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            et2.u(null, 2131744247, p31.b0(this), 2131624232, 36);
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.T) {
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
                    tL_publicForwardStory.story.dialogId = bh3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    z77 z77Var = new z77(this.currentAccount, storyItem);
                    z77Var.r0(false);
                    arrayList2.add(z77Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new z77(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            j44 j44Var = this.e;
            if (j44Var != null) {
                j44Var.c();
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
                    tL_publicForwardStory.story.dialogId = bh3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    z77 z77Var = new z77(this.currentAccount, storyItem);
                    z77Var.r0(false);
                    arrayList2.add(z77Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new z77(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            j44 j44Var = this.e;
            if (j44Var != null) {
                j44Var.c();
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
        this.r = w6b.g0(statsGraph, ue6.M0(2131743169, null), 1, false);
        this.s = w6b.g0(statsGraph2, ue6.M0(2131746099, null), 2, false);
        i6b i6bVar = this.r;
        if (i6bVar != null && i6bVar.d.a.length <= 5) {
            this.E = false;
            TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
            i6b i6bVar2 = this.r;
            tL_loadAsyncGraph.token = i6bVar2.g;
            long[] jArr = i6bVar2.d.a;
            tL_loadAsyncGraph.x = jArr[jArr.length - 1];
            tL_loadAsyncGraph.flags |= 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_loadAsyncGraph, new k95(this, this.r.g + "_" + tL_loadAsyncGraph.x, tL_loadAsyncGraph, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        m0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        era eraVar;
        ArrayList arrayList = new ArrayList();
        e10 e10Var = new e10(this, (byte) 11);
        ea7 ea7Var = this.c0;
        View view = null;
        if (ea7Var != null) {
            eraVar = ea7Var.getTitleTextView();
        } else {
            eraVar = null;
        }
        arrayList.add(new eub(eraVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Fj));
        ea7 ea7Var2 = this.c0;
        if (ea7Var2 != null) {
            view = ea7Var2.getSubtitleTextView();
        }
        arrayList.add(new eub(etb.Gj, view));
        arrayList.add(new eub(this.f, 0, new Class[]{rm6.class}, new String[]{"statusColor"}, (Drawable[]) null, e10Var, etb.y6));
        arrayList.add(new eub(this.f, 0, new Class[]{rm6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, e10Var, etb.n6));
        arrayList.add(new eub(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.G8));
        arrayList.add(new eub(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.E8));
        arrayList.add(new eub(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.F8));
        w6b.n0(this.r, arrayList, e10Var);
        w6b.n0(this.s, arrayList, e10Var);
        return arrayList;
    }

    public final void h0() {
        if (this.F) {
            return;
        }
        this.F = true;
        ga7 ga7Var = this.d;
        if (ga7Var != null) {
            ga7Var.f();
        }
        z77 z77Var = this.n;
        String str = "";
        if (z77Var.w4()) {
            TL_stats.TL_getStoryPublicForwards tL_getStoryPublicForwards = new TL_stats.TL_getStoryPublicForwards();
            tL_getStoryPublicForwards.limit = 100;
            tL_getStoryPublicForwards.id = z77Var.l.id;
            tL_getStoryPublicForwards.peer = getMessagesController().j1(-this.b);
            String str2 = this.H;
            if (str2 != null) {
                str = str2;
            }
            tL_getStoryPublicForwards.offset = str;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getStoryPublicForwards, new ca7(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TL_stats.TL_getMessagePublicForwards tL_getMessagePublicForwards = new TL_stats.TL_getMessagePublicForwards();
        tL_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = z77Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tL_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-z77Var.Z0());
        } else {
            tL_getMessagePublicForwards.msg_id = z77Var.e1();
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-z77.B0(z77Var.k));
        }
        String str3 = this.H;
        if (str3 != null) {
            str = str3;
        }
        tL_getMessagePublicForwards.offset = str;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getMessagePublicForwards, new ca7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void i0() {
        TL_stats.TL_getMessageStats tL_getMessageStats;
        z77 z77Var = this.n;
        if (z77Var.w4()) {
            TL_stories.TL_stats_getStoryStats tL_stats_getStoryStats = new TL_stories.TL_stats_getStoryStats();
            tL_stats_getStoryStats.id = z77Var.l.id;
            tL_stats_getStoryStats.peer = getMessagesController().j1(-this.b);
            tL_getMessageStats = tL_stats_getStoryStats;
        } else {
            TL_stats.TL_getMessageStats tL_getMessageStats2 = new TL_stats.TL_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = z77Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tL_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tL_getMessageStats2.channel = getMessagesController().h1(-z77Var.Z0());
                tL_getMessageStats = tL_getMessageStats2;
            } else {
                tL_getMessageStats2.msg_id = z77Var.e1();
                tL_getMessageStats2.channel = getMessagesController().h1(-z77.B0(z77Var.k));
                tL_getMessageStats = tL_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tL_getMessageStats, new ca7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    @Override
    public boolean isLightStatusBar() {
        if (yn2.h(etb.v0(etb.d6, getResourceProvider())) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void j0(View view) {
        if (view instanceof rm6) {
            rm6 rm6Var = (rm6) view;
            int v0 = etb.v0(etb.y6, getResourceProvider());
            int v02 = etb.v0(etb.n6, getResourceProvider());
            rm6Var.P = true;
            rm6Var.I = v0;
            rm6Var.J = v02;
            rm6Var.d(0);
        } else if (view instanceof g6b) {
            ((g6b) view).d();
            cub.h(etb.d6, getResourceProvider(), view);
        } else {
            boolean z = view instanceof pha;
            if (z && (view.getBackground() instanceof co2) && (((co2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((co2) view.getBackground()).a).setColor(etb.v0(etb.a7, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                co2 co2Var = new co2(new ColorDrawable(etb.v0(etb.a7, getResourceProvider())), etb.W0(org.telegram.messenger.a.b, 2131231235, etb.b7), 0, 0);
                co2Var.x = true;
                view.setBackground(co2Var);
            } else if (view instanceof el1) {
                ((el1) view).a();
            } else if (view instanceof ha7) {
                int i = ha7.d;
                ((ha7) view).a();
                cub.h(etb.d6, getResourceProvider(), view);
            }
        }
        if (view instanceof b44) {
            cub.h(etb.d6, getResourceProvider(), view);
        }
    }

    public final void k0() {
        z77 z77Var = this.n;
        boolean w4 = z77Var.w4();
        ea7 ea7Var = this.c0;
        if (w4) {
            ea7Var.setTitle(ue6.M0(2131744099, null));
            ea7 ea7Var2 = this.c0;
            if (ea7Var2.getSubtitleTextView() != null) {
                ea7Var2.getSubtitleTextView().setVisibility(8);
            }
            ea7 ea7Var3 = this.c0;
            ea7Var3.b = true;
            ea7Var3.setStoriesForceState(1);
            ArrayList arrayList = z77Var.p0;
            if (arrayList != null) {
                this.c0.getAvatarImageView().j(iq5.f(ud4.x(arrayList, gl.Z0(false), false, null, false), z77Var.n0), "50_50", iq5.f(ud4.x(z77Var.p0, 50, false, null, false), z77Var.n0), "b1", 0, this.n);
                this.c0.setClipChildren(false);
                this.c0.getAvatarImageView().setScaleX(0.96f);
                this.c0.getAvatarImageView().setScaleY(0.96f);
                return;
            }
            return;
        }
        ea7Var.setTitle(ue6.M0(2131746811, null));
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.b));
        if (M0 != null && !this.Z) {
            this.c0.setChatAvatar(M0);
        }
    }

    public final void l0() {
        TLRPC.ChatFull chatFull;
        if (this.e0 && (chatFull = this.a) != null && chatFull.can_view_stats) {
            r6 x = this.actionBar.x();
            ArrayList arrayList = x.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            x.removeAllViews();
            x.a(0, 2131231250).e(1, 2131232386, ue6.M0(2131743198, null));
        }
    }

    public final void m0() {
        qs qsVar = this.S;
        qsVar.clear();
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
                this.U.animate().alpha(0.0f).setListener(new fd5(this, (byte) 19));
                this.b0.setVisibility(0);
                this.b0.setAlpha(0.0f);
                this.b0.animate().alpha(1.0f).start();
            }
            int i = this.R;
            this.P = i;
            this.O = i + 1;
            this.R = i + 3;
            qsVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.R;
                this.M = i2;
                this.R = i2 + 2;
                qsVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.R;
                this.N = i3;
                this.R = i3 + 2;
                qsVar.add(Integer.valueOf(i3 + 1));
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
                qsVar.add(Integer.valueOf(size + 1));
                if (!this.W) {
                    int i6 = this.R;
                    this.R = i6 + 1;
                    this.L = i6;
                }
            }
        }
        ga7 ga7Var = this.d;
        if (ga7Var != null) {
            ga7Var.f();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            i0();
            h0();
        } else {
            fg7.s1(this.currentAccount).e3(this.classGuid, this.b, true);
        }
        or7.f(this.currentAccount).b(this, or7.T);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        or7.f(this.currentAccount).n(this, or7.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        gl.W2(getParentActivity(), this.classGuid);
        ga7 ga7Var = this.d;
        if (ga7Var != null) {
            ga7Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ea7 ea7Var = this.c0;
            if (ea7Var != null) {
                ea7Var.i(etb.v0(etb.Fj, getResourceProvider()), etb.v0(etb.Gj, getResourceProvider()));
            }
            c0();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public ia7(long j, z77 z77Var, boolean z) {
        super(null);
        this.w = new hq(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new qs(0);
        this.a0 = new f87(this, (byte) 1);
        this.n = z77Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().N0(j);
        this.e0 = z;
    }
}
