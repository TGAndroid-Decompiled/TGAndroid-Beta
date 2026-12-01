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
public class ja7 extends e implements jr7 {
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
    public u69 T;
    public LinearLayout U;
    public int V;
    public boolean W;
    public ImageReceiver X;
    public boolean Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public final g87 a0;
    public final long b;
    public FrameLayout b0;
    public final int c;
    public fa7 c0;
    public ha7 d;
    public yf0 d0;
    public k44 e;
    public final boolean e0;
    public tb9 f;
    public s6b f0;
    public b86 h;
    public final a87 n;
    public h6b r;
    public h6b s;
    public final hq w;
    public u6b x;
    public final ArrayList y;

    public ja7(a87 a87Var) {
        super(null);
        long j;
        this.w = new hq(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new qs(0);
        this.a0 = new g87(this, (byte) 1);
        this.n = a87Var;
        if (a87Var.k.fwd_from == null) {
            j = a87Var.x0();
            this.b = j;
            this.c = a87Var.e1();
        } else {
            j = -a87Var.Z0();
            this.b = j;
            this.c = a87Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().N0(j);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.b7));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.s8));
        hashSet.add(Integer.valueOf(ctb.ik));
    }

    public final void b0() {
        View subtitleTextView;
        tb9 tb9Var;
        tb9 tb9Var2;
        tb9 tb9Var3;
        tb9 tb9Var4;
        tb9 tb9Var5 = this.f;
        if (tb9Var5 != null) {
            int childCount = tb9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                tb9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                i0(tb9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = tb9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                tb9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                i0(tb9Var2.X(i3));
                i3++;
            }
            int cachedChildCount = tb9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                tb9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                i0(tb9Var3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = tb9Var3.getAttachedScrapChildCount();
            while (true) {
                tb9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                i0(tb9Var4.P(i));
                i++;
            }
            tb9Var4.getRecycledViewPool().a();
        }
        yf0 yf0Var = this.d0;
        if (yf0Var != null) {
            yf0Var.b = true;
        }
        fa7 fa7Var = this.c0;
        if (fa7Var == null) {
            subtitleTextView = null;
        } else {
            subtitleTextView = fa7Var.getSubtitleTextView();
        }
        if (subtitleTextView instanceof dra) {
            ((dra) subtitleTextView).setLinkTextColor(ctb.v0(ctb.Gj, getResourceProvider()));
        }
    }

    public final boolean c0(a87 a87Var) {
        if (a87Var.w4() && (a87Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            et2.u(null, 2131744252, p31.b0(this), 2131624232, 36);
            return true;
        }
        return false;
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
        aub.h(ctb.a7, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        k44 k44Var = new k44(context, null);
        this.e = k44Var;
        k44Var.setText(ve6.M0(2131747890, null));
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
        int i3 = ctb.Fj;
        aub.X(textView, i3, getResourceProvider());
        textView.setTag(Integer.valueOf(i3));
        textView.setText(ve6.M0(2131748523, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i4 = ctb.Gj;
        aub.X(textView2, i4, getResourceProvider());
        textView2.setTag(Integer.valueOf(i4));
        textView2.setText(ve6.M0(2131748522, null));
        textView2.setGravity(1);
        this.U.addView(this.T, uxe.t(120, 120, 1, 0, 0, 0, 20));
        this.U.addView(textView, uxe.t(-2, -2, 1, 0, 0, 0, 10));
        this.U.addView(textView2, uxe.r(-2, -2, 1));
        float f = 0.0f;
        this.U.setAlpha(0.0f);
        frameLayout2.addView(this.U, uxe.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        tb9 tb9Var = new tb9(context, getResourceProvider());
        this.f = tb9Var;
        tb9Var.x1();
        tb9 tb9Var2 = this.f;
        b86 b86Var = new b86(1, false);
        this.h = b86Var;
        tb9Var2.setLayoutManager(b86Var);
        ((bra) this.f.getItemAnimator()).m = false;
        tb9 tb9Var3 = this.f;
        ha7 ha7Var = new ha7(this, context);
        this.d = ha7Var;
        tb9Var3.setAdapter(ha7Var);
        tb9 tb9Var4 = this.f;
        if (ve6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        tb9Var4.setVerticalScrollbarPosition(i);
        this.actionBar.setAdaptiveBackground(this.f);
        this.f.setOnItemClickListener(new bj4(this, (byte) 13));
        this.f.setOnItemLongClickListener(new hp6(this, (byte) 11));
        this.f.setOnScrollListener(new tp2(this, (byte) 28));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b0 = frameLayout3;
        frameLayout3.addView(this.f, uxe.c(-1.0f, -1));
        this.b0.addView(this.e, uxe.c(-1.0f, -1));
        this.b0.setVisibility(8);
        frameLayout2.addView(this.b0, uxe.c(-1.0f, -1));
        gl.e3(this.a0, 300L);
        l0();
        this.f.setEmptyView(this.e);
        this.c0 = new fa7(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.X = imageReceiver;
        imageReceiver.p0(this.c0);
        this.X.q0(gl.M(9.0f));
        this.Z = false;
        a87 a87Var = this.n;
        int i5 = 50;
        if (!a87Var.w4()) {
            if (!a87Var.l5() && (a87.R3(a87Var.k) || a87Var.L3() || a87.K4(a87Var.k))) {
                if (a87Var.Y4()) {
                    str = a87Var.k.media.webpage.type;
                } else {
                    str = null;
                }
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    TLRPC.PhotoSize x = vd4.x(a87Var.p0, 50, false, null, false);
                    TLRPC.PhotoSize x2 = vd4.x(a87Var.p0, gl.Z0(false), false, null, false);
                    if (x == x2) {
                        x2 = null;
                    }
                    if (x != null) {
                        this.Z = true;
                        this.Y = a87.K4(a87Var.k);
                        String s = vd4.s(null, x2);
                        if (!a87Var.z0 && !tr3.q(this.currentAccount).d(a87Var) && !vd4.H(this.currentAccount).U(s)) {
                            this.X.a0(null, null, jq5.f(x, a87Var.n0), "50_50", null, this.n, 0);
                        } else {
                            if (a87Var.D == 1 && x2 != null) {
                                i2 = x2.size;
                            } else {
                                i2 = 0;
                            }
                            this.X.Z(jq5.f(x2, a87Var.n0), "50_50", jq5.f(x, a87Var.n0), "50_50", null, i2, null, this.n, 0);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(a87Var.z)) {
                charSequence = a87Var.z;
            } else {
                boolean isEmpty = TextUtils.isEmpty(a87Var.k.message);
                CharSequence charSequence2 = a87Var.v;
                if (!isEmpty) {
                    if (charSequence2.length() > 150) {
                        charSequence2 = charSequence2.subSequence(0, 150);
                    }
                    charSequence = zw3.m(charSequence2, this.c0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = charSequence2;
                }
            }
            if (!a87.K4(a87Var.k) && !a87.R3(a87Var.k)) {
                this.c0.setSubtitle(charSequence);
            } else {
                fa7 fa7Var = this.c0;
                if (fa7Var.getSubtitleTextView() != null) {
                    fa7Var.getSubtitleTextView().setVisibility(8);
                }
            }
        }
        if (!this.Z && !a87Var.w4()) {
            i5 = 56;
        } else {
            this.c0.setRightAvatarPadding(-gl.M(3.0f));
        }
        a aVar = this.actionBar;
        fa7 fa7Var2 = this.c0;
        if (!this.inPreviewMode) {
            f = i5;
        }
        aVar.addView(fa7Var2, 0, uxe.d(-2, -1.0f, 51, f, 0.0f, 40.0f, 0.0f));
        j0();
        this.c0.i(ctb.v0(i3, getResourceProvider()), ctb.v0(i4, getResourceProvider()));
        View subtitleTextView = this.c0.getSubtitleTextView();
        if (subtitleTextView instanceof dra) {
            ((dra) subtitleTextView).setLinkTextColor(ctb.v0(i4, getResourceProvider()));
        }
        aub.l(this.actionBar, 1, ctb.G6, getResourceProvider());
        aub.l(this.actionBar, 3, ctb.z8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new qd0(false));
        this.actionBar.setActionBarMenuOnItemClick(new ev5(this, (byte) 10));
        this.c0.setOnClickListener(new td5(this, (byte) 28));
        k0();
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
                    tL_publicForwardStory.story.dialogId = bh3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    a87 a87Var = new a87(this.currentAccount, storyItem);
                    a87Var.r0(false);
                    arrayList2.add(a87Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new a87(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            k44 k44Var = this.e;
            if (k44Var != null) {
                k44Var.c();
            }
        }
        this.G = true;
        this.F = false;
        l0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.a == null && chatFull.id == this.b) {
                j0();
                this.a = chatFull;
                h0();
                g0();
                k0();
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
                    a87 a87Var = new a87(this.currentAccount, storyItem);
                    a87Var.r0(false);
                    arrayList2.add(a87Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new a87(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            k44 k44Var = this.e;
            if (k44Var != null) {
                k44Var.c();
            }
        }
        this.G = true;
        this.F = false;
        l0();
    }

    public final void f0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TL_stats.StatsGraph statsGraph;
        TL_stats.StatsGraph statsGraph2;
        this.E = true;
        if (tL_error != null) {
            l0();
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
        this.r = v6b.f0(statsGraph, ve6.M0(2131743174, null), 1, false);
        this.s = v6b.f0(statsGraph2, ve6.M0(2131746104, null), 2, false);
        h6b h6bVar = this.r;
        if (h6bVar != null && h6bVar.d.a.length <= 5) {
            this.E = false;
            TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
            h6b h6bVar2 = this.r;
            tL_loadAsyncGraph.token = h6bVar2.g;
            long[] jArr = h6bVar2.d.a;
            tL_loadAsyncGraph.x = jArr[jArr.length - 1];
            tL_loadAsyncGraph.flags |= 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_loadAsyncGraph, new l95(this, this.r.g + "_" + tL_loadAsyncGraph.x, tL_loadAsyncGraph, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        l0();
    }

    public final void g0() {
        if (this.F) {
            return;
        }
        this.F = true;
        ha7 ha7Var = this.d;
        if (ha7Var != null) {
            ha7Var.f();
        }
        a87 a87Var = this.n;
        String str = "";
        if (a87Var.w4()) {
            TL_stats.TL_getStoryPublicForwards tL_getStoryPublicForwards = new TL_stats.TL_getStoryPublicForwards();
            tL_getStoryPublicForwards.limit = 100;
            tL_getStoryPublicForwards.id = a87Var.l.id;
            tL_getStoryPublicForwards.peer = getMessagesController().j1(-this.b);
            String str2 = this.H;
            if (str2 != null) {
                str = str2;
            }
            tL_getStoryPublicForwards.offset = str;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getStoryPublicForwards, new da7(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TL_stats.TL_getMessagePublicForwards tL_getMessagePublicForwards = new TL_stats.TL_getMessagePublicForwards();
        tL_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = a87Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tL_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-a87Var.Z0());
        } else {
            tL_getMessagePublicForwards.msg_id = a87Var.e1();
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-a87.B0(a87Var.k));
        }
        String str3 = this.H;
        if (str3 != null) {
            str = str3;
        }
        tL_getMessagePublicForwards.offset = str;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getMessagePublicForwards, new da7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        dra draVar;
        ArrayList arrayList = new ArrayList();
        e10 e10Var = new e10(this, (byte) 11);
        fa7 fa7Var = this.c0;
        View view = null;
        if (fa7Var != null) {
            draVar = fa7Var.getTitleTextView();
        } else {
            draVar = null;
        }
        arrayList.add(new cub(draVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Fj));
        fa7 fa7Var2 = this.c0;
        if (fa7Var2 != null) {
            view = fa7Var2.getSubtitleTextView();
        }
        arrayList.add(new cub(ctb.Gj, view));
        arrayList.add(new cub(this.f, 0, new Class[]{sm6.class}, new String[]{"statusColor"}, (Drawable[]) null, e10Var, ctb.y6));
        arrayList.add(new cub(this.f, 0, new Class[]{sm6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, e10Var, ctb.n6));
        arrayList.add(new cub(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.G8));
        arrayList.add(new cub(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.E8));
        arrayList.add(new cub(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.F8));
        v6b.m0(this.r, arrayList, e10Var);
        v6b.m0(this.s, arrayList, e10Var);
        return arrayList;
    }

    public final void h0() {
        TL_stats.TL_getMessageStats tL_getMessageStats;
        a87 a87Var = this.n;
        if (a87Var.w4()) {
            TL_stories.TL_stats_getStoryStats tL_stats_getStoryStats = new TL_stories.TL_stats_getStoryStats();
            tL_stats_getStoryStats.id = a87Var.l.id;
            tL_stats_getStoryStats.peer = getMessagesController().j1(-this.b);
            tL_getMessageStats = tL_stats_getStoryStats;
        } else {
            TL_stats.TL_getMessageStats tL_getMessageStats2 = new TL_stats.TL_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = a87Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tL_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tL_getMessageStats2.channel = getMessagesController().h1(-a87Var.Z0());
                tL_getMessageStats = tL_getMessageStats2;
            } else {
                tL_getMessageStats2.msg_id = a87Var.e1();
                tL_getMessageStats2.channel = getMessagesController().h1(-a87.B0(a87Var.k));
                tL_getMessageStats = tL_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tL_getMessageStats, new da7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    public final void i0(View view) {
        if (view instanceof sm6) {
            sm6 sm6Var = (sm6) view;
            int v0 = ctb.v0(ctb.y6, getResourceProvider());
            int v02 = ctb.v0(ctb.n6, getResourceProvider());
            sm6Var.P = true;
            sm6Var.I = v0;
            sm6Var.J = v02;
            sm6Var.d(0);
        } else if (view instanceof f6b) {
            ((f6b) view).d();
            aub.h(ctb.d6, getResourceProvider(), view);
        } else {
            boolean z = view instanceof oha;
            if (z && (view.getBackground() instanceof co2) && (((co2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((co2) view.getBackground()).a).setColor(ctb.v0(ctb.a7, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                co2 co2Var = new co2(new ColorDrawable(ctb.v0(ctb.a7, getResourceProvider())), ctb.W0(org.telegram.messenger.a.b, 2131231235, ctb.b7), 0, 0);
                co2Var.x = true;
                view.setBackground(co2Var);
            } else if (view instanceof el1) {
                ((el1) view).a();
            } else if (view instanceof ia7) {
                int i = ia7.d;
                ((ia7) view).a();
                aub.h(ctb.d6, getResourceProvider(), view);
            }
        }
        if (view instanceof c44) {
            aub.h(ctb.d6, getResourceProvider(), view);
        }
    }

    @Override
    public boolean isLightStatusBar() {
        if (yn2.h(ctb.v0(ctb.d6, getResourceProvider())) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void j0() {
        a87 a87Var = this.n;
        boolean w4 = a87Var.w4();
        fa7 fa7Var = this.c0;
        if (w4) {
            fa7Var.setTitle(ve6.M0(2131744104, null));
            fa7 fa7Var2 = this.c0;
            if (fa7Var2.getSubtitleTextView() != null) {
                fa7Var2.getSubtitleTextView().setVisibility(8);
            }
            fa7 fa7Var3 = this.c0;
            fa7Var3.b = true;
            fa7Var3.setStoriesForceState(1);
            ArrayList arrayList = a87Var.p0;
            if (arrayList != null) {
                this.c0.getAvatarImageView().j(jq5.f(vd4.x(arrayList, gl.Z0(false), false, null, false), a87Var.n0), "50_50", jq5.f(vd4.x(a87Var.p0, 50, false, null, false), a87Var.n0), "b1", 0, this.n);
                this.c0.setClipChildren(false);
                this.c0.getAvatarImageView().setScaleX(0.96f);
                this.c0.getAvatarImageView().setScaleY(0.96f);
                return;
            }
            return;
        }
        fa7Var.setTitle(ve6.M0(2131746816, null));
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.b));
        if (M0 != null && !this.Z) {
            this.c0.setChatAvatar(M0);
        }
    }

    public final void k0() {
        TLRPC.ChatFull chatFull;
        if (this.e0 && (chatFull = this.a) != null && chatFull.can_view_stats) {
            r6 x = this.actionBar.x();
            ArrayList arrayList = x.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            x.removeAllViews();
            x.a(0, 2131231250).e(1, 2131232386, ve6.M0(2131743203, null));
        }
    }

    public final void l0() {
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
                this.U.animate().alpha(0.0f).setListener(new gd5(this, (byte) 19));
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
        ha7 ha7Var = this.d;
        if (ha7Var != null) {
            ha7Var.f();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            h0();
            g0();
        } else {
            fg7.s1(this.currentAccount).e3(this.classGuid, this.b, true);
        }
        nr7.f(this.currentAccount).b(this, nr7.T);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nr7.f(this.currentAccount).n(this, nr7.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        gl.W2(getParentActivity(), this.classGuid);
        ha7 ha7Var = this.d;
        if (ha7Var != null) {
            ha7Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            fa7 fa7Var = this.c0;
            if (fa7Var != null) {
                fa7Var.i(ctb.v0(ctb.Fj, getResourceProvider()), ctb.v0(ctb.Gj, getResourceProvider()));
            }
            b0();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public ja7(long j, a87 a87Var, boolean z) {
        super(null);
        this.w = new hq(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new qs(0);
        this.a0 = new g87(this, (byte) 1);
        this.n = a87Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().N0(j);
        this.e0 = z;
    }
}
