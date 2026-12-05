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
public class nb7 extends e implements nt7 {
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
    public final et S;
    public x89 T;
    public LinearLayout U;
    public int V;
    public boolean W;
    public ImageReceiver X;
    public boolean Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public final k97 a0;
    public final long b;
    public FrameLayout b0;
    public final int c;
    public jb7 c0;
    public lb7 d;
    public mg0 d0;
    public f54 e;
    public final boolean e0;
    public td9 f;
    public z8b f0;
    public g96 h;
    public final e97 n;
    public o8b r;
    public o8b s;
    public final vq w;
    public b9b x;
    public final ArrayList y;

    public nb7(e97 e97Var) {
        super(null);
        long j;
        this.w = new vq(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new et(0);
        this.a0 = new k97(this, (byte) 1);
        this.n = e97Var;
        if (e97Var.k.fwd_from == null) {
            j = e97Var.x0();
            this.b = j;
            this.c = e97Var.f1();
        } else {
            j = -e97Var.a1();
            this.b = j;
            this.c = e97Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().N0(j);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.b7));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.s8));
        hashSet.add(Integer.valueOf(lvb.ik));
    }

    public final void c0() {
        View subtitleTextView;
        td9 td9Var;
        td9 td9Var2;
        td9 td9Var3;
        td9 td9Var4;
        td9 td9Var5 = this.f;
        if (td9Var5 != null) {
            int childCount = td9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                td9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                j0(td9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = td9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                td9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                j0(td9Var2.X(i3));
                i3++;
            }
            int cachedChildCount = td9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                td9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                j0(td9Var3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = td9Var3.getAttachedScrapChildCount();
            while (true) {
                td9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                j0(td9Var4.P(i));
                i++;
            }
            td9Var4.getRecycledViewPool().a();
        }
        mg0 mg0Var = this.d0;
        if (mg0Var != null) {
            mg0Var.b = true;
        }
        jb7 jb7Var = this.c0;
        if (jb7Var == null) {
            subtitleTextView = null;
        } else {
            subtitleTextView = jb7Var.getSubtitleTextView();
        }
        if (subtitleTextView instanceof gta) {
            ((gta) subtitleTextView).setLinkTextColor(lvb.v0(lvb.Gj, getResourceProvider()));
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
        jwb.h(lvb.a7, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        f54 f54Var = new f54(context, null);
        this.e = f54Var;
        f54Var.setText(ag6.M0(2131747845, null));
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
        textView.setTypeface(pl.o());
        int i3 = lvb.Fj;
        jwb.X(textView, i3, getResourceProvider());
        textView.setTag(Integer.valueOf(i3));
        textView.setText(ag6.M0(2131748520, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i4 = lvb.Gj;
        jwb.X(textView2, i4, getResourceProvider());
        textView2.setTag(Integer.valueOf(i4));
        textView2.setText(ag6.M0(2131748519, null));
        textView2.setGravity(1);
        this.U.addView(this.T, j0f.t(120, 120, 1, 0, 0, 0, 20));
        this.U.addView(textView, j0f.t(-2, -2, 1, 0, 0, 0, 10));
        this.U.addView(textView2, j0f.r(-2, -2, 1));
        float f = 0.0f;
        this.U.setAlpha(0.0f);
        frameLayout2.addView(this.U, j0f.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        td9 td9Var = new td9(context, getResourceProvider());
        this.f = td9Var;
        td9Var.x1();
        td9 td9Var2 = this.f;
        g96 g96Var = new g96(1, false);
        this.h = g96Var;
        td9Var2.setLayoutManager(g96Var);
        ((eta) this.f.getItemAnimator()).m = false;
        td9 td9Var3 = this.f;
        lb7 lb7Var = new lb7(this, context);
        this.d = lb7Var;
        td9Var3.setAdapter(lb7Var);
        td9 td9Var4 = this.f;
        if (ag6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        td9Var4.setVerticalScrollbarPosition(i);
        this.actionBar.setAdaptiveBackground(this.f);
        this.f.setOnItemClickListener(new fk4(this, (byte) 13));
        this.f.setOnItemLongClickListener(new mq6(this, (byte) 11));
        this.f.setOnScrollListener(new hq2(this, (byte) 28));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b0 = frameLayout3;
        frameLayout3.addView(this.f, j0f.c(-1.0f, -1));
        this.b0.addView(this.e, j0f.c(-1.0f, -1));
        this.b0.setVisibility(8);
        frameLayout2.addView(this.b0, j0f.c(-1.0f, -1));
        pl.f3(this.a0, 300L);
        m0();
        this.f.setEmptyView(this.e);
        this.c0 = new jb7(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.X = imageReceiver;
        imageReceiver.p0(this.c0);
        this.X.q0(pl.M(9.0f));
        this.Z = false;
        e97 e97Var = this.n;
        int i5 = 50;
        if (!e97Var.x4()) {
            if (!e97Var.n5() && (e97.S3(e97Var.k) || e97Var.M3() || e97.L4(e97Var.k))) {
                if (e97Var.Z4()) {
                    str = e97Var.k.media.webpage.type;
                } else {
                    str = null;
                }
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    TLRPC.PhotoSize x = ze4.x(e97Var.p0, 50, false, null, false);
                    TLRPC.PhotoSize x2 = ze4.x(e97Var.p0, pl.Z0(false), false, null, false);
                    if (x == x2) {
                        x2 = null;
                    }
                    if (x != null) {
                        this.Z = true;
                        this.Y = e97.L4(e97Var.k);
                        String s = ze4.s(null, x2);
                        if (!e97Var.z0 && !os3.q(this.currentAccount).d(e97Var) && !ze4.H(this.currentAccount).U(s)) {
                            this.X.a0(null, null, lr5.f(x, e97Var.n0), "50_50", null, this.n, 0);
                        } else {
                            if (e97Var.D == 1 && x2 != null) {
                                i2 = x2.size;
                            } else {
                                i2 = 0;
                            }
                            this.X.Z(lr5.f(x2, e97Var.n0), "50_50", lr5.f(x, e97Var.n0), "50_50", null, i2, null, this.n, 0);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(e97Var.z)) {
                charSequence = e97Var.z;
            } else {
                boolean isEmpty = TextUtils.isEmpty(e97Var.k.message);
                CharSequence charSequence2 = e97Var.v;
                if (!isEmpty) {
                    if (charSequence2.length() > 150) {
                        charSequence2 = charSequence2.subSequence(0, 150);
                    }
                    charSequence = ux3.m(charSequence2, this.c0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = charSequence2;
                }
            }
            if (!e97.L4(e97Var.k) && !e97.S3(e97Var.k)) {
                this.c0.setSubtitle(charSequence);
            } else {
                jb7 jb7Var = this.c0;
                if (jb7Var.getSubtitleTextView() != null) {
                    jb7Var.getSubtitleTextView().setVisibility(8);
                }
            }
        }
        if (!this.Z && !e97Var.x4()) {
            i5 = 56;
        } else {
            this.c0.setRightAvatarPadding(-pl.M(3.0f));
        }
        a aVar = this.actionBar;
        jb7 jb7Var2 = this.c0;
        if (!this.inPreviewMode) {
            f = i5;
        }
        aVar.addView(jb7Var2, 0, j0f.d(-2, -1.0f, 51, f, 0.0f, 40.0f, 0.0f));
        k0();
        this.c0.i(lvb.v0(i3, getResourceProvider()), lvb.v0(i4, getResourceProvider()));
        View subtitleTextView = this.c0.getSubtitleTextView();
        if (subtitleTextView instanceof gta) {
            ((gta) subtitleTextView).setLinkTextColor(lvb.v0(i4, getResourceProvider()));
        }
        jwb.l(this.actionBar, 1, lvb.G6, getResourceProvider());
        jwb.l(this.actionBar, 3, lvb.z8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new ee0(false));
        this.actionBar.setActionBarMenuOnItemClick(new hw5(this, (byte) 10));
        this.c0.setOnClickListener(new ve5(this, (byte) 28));
        l0();
        return this.fragmentView;
    }

    public final boolean d0(e97 e97Var) {
        if (e97Var.x4() && (e97Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            zt2.u(null, 2131744201, c41.b0(this), 2131624232, 36);
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.V) {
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
                    tL_publicForwardStory.story.dialogId = uh3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    e97 e97Var = new e97(this.currentAccount, storyItem);
                    e97Var.r0(false);
                    arrayList2.add(e97Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new e97(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            f54 f54Var = this.e;
            if (f54Var != null) {
                f54Var.c();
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
                    tL_publicForwardStory.story.dialogId = uh3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    e97 e97Var = new e97(this.currentAccount, storyItem);
                    e97Var.r0(false);
                    arrayList2.add(e97Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new e97(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            f54 f54Var = this.e;
            if (f54Var != null) {
                f54Var.c();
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
        this.r = c9b.g0(statsGraph, ag6.M0(2131743123, null), 1, false);
        this.s = c9b.g0(statsGraph2, ag6.M0(2131746059, null), 2, false);
        o8b o8bVar = this.r;
        if (o8bVar != null && o8bVar.d.a.length <= 5) {
            this.E = false;
            TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
            o8b o8bVar2 = this.r;
            tL_loadAsyncGraph.token = o8bVar2.g;
            long[] jArr = o8bVar2.d.a;
            tL_loadAsyncGraph.x = jArr[jArr.length - 1];
            tL_loadAsyncGraph.flags |= 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_loadAsyncGraph, new oa5(this, this.r.g + "_" + tL_loadAsyncGraph.x, tL_loadAsyncGraph, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        m0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        gta gtaVar;
        ArrayList arrayList = new ArrayList();
        s10 s10Var = new s10(this, (byte) 11);
        jb7 jb7Var = this.c0;
        View view = null;
        if (jb7Var != null) {
            gtaVar = jb7Var.getTitleTextView();
        } else {
            gtaVar = null;
        }
        arrayList.add(new lwb(gtaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Fj));
        jb7 jb7Var2 = this.c0;
        if (jb7Var2 != null) {
            view = jb7Var2.getSubtitleTextView();
        }
        arrayList.add(new lwb(lvb.Gj, view));
        arrayList.add(new lwb(this.f, 0, new Class[]{wn6.class}, new String[]{"statusColor"}, (Drawable[]) null, s10Var, lvb.y6));
        arrayList.add(new lwb(this.f, 0, new Class[]{wn6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, s10Var, lvb.n6));
        arrayList.add(new lwb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.G8));
        arrayList.add(new lwb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.E8));
        arrayList.add(new lwb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.F8));
        c9b.n0(this.r, arrayList, s10Var);
        c9b.n0(this.s, arrayList, s10Var);
        return arrayList;
    }

    public final void h0() {
        if (this.F) {
            return;
        }
        this.F = true;
        lb7 lb7Var = this.d;
        if (lb7Var != null) {
            lb7Var.f();
        }
        e97 e97Var = this.n;
        String str = "";
        if (e97Var.x4()) {
            TL_stats.TL_getStoryPublicForwards tL_getStoryPublicForwards = new TL_stats.TL_getStoryPublicForwards();
            tL_getStoryPublicForwards.limit = 100;
            tL_getStoryPublicForwards.id = e97Var.l.id;
            tL_getStoryPublicForwards.peer = getMessagesController().j1(-this.b);
            String str2 = this.H;
            if (str2 != null) {
                str = str2;
            }
            tL_getStoryPublicForwards.offset = str;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getStoryPublicForwards, new hb7(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TL_stats.TL_getMessagePublicForwards tL_getMessagePublicForwards = new TL_stats.TL_getMessagePublicForwards();
        tL_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = e97Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tL_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-e97Var.a1());
        } else {
            tL_getMessagePublicForwards.msg_id = e97Var.f1();
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-e97.B0(e97Var.k));
        }
        String str3 = this.H;
        if (str3 != null) {
            str = str3;
        }
        tL_getMessagePublicForwards.offset = str;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getMessagePublicForwards, new hb7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void i0() {
        TL_stats.TL_getMessageStats tL_getMessageStats;
        e97 e97Var = this.n;
        if (e97Var.x4()) {
            TL_stories.TL_stats_getStoryStats tL_stats_getStoryStats = new TL_stories.TL_stats_getStoryStats();
            tL_stats_getStoryStats.id = e97Var.l.id;
            tL_stats_getStoryStats.peer = getMessagesController().j1(-this.b);
            tL_getMessageStats = tL_stats_getStoryStats;
        } else {
            TL_stats.TL_getMessageStats tL_getMessageStats2 = new TL_stats.TL_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = e97Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tL_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tL_getMessageStats2.channel = getMessagesController().h1(-e97Var.a1());
                tL_getMessageStats = tL_getMessageStats2;
            } else {
                tL_getMessageStats2.msg_id = e97Var.f1();
                tL_getMessageStats2.channel = getMessagesController().h1(-e97.B0(e97Var.k));
                tL_getMessageStats = tL_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tL_getMessageStats, new hb7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    @Override
    public boolean isLightStatusBar() {
        if (mo2.h(lvb.v0(lvb.d6, getResourceProvider())) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void j0(View view) {
        if (view instanceof wn6) {
            wn6 wn6Var = (wn6) view;
            int v0 = lvb.v0(lvb.y6, getResourceProvider());
            int v02 = lvb.v0(lvb.n6, getResourceProvider());
            wn6Var.P = true;
            wn6Var.I = v0;
            wn6Var.J = v02;
            wn6Var.d(0);
        } else if (view instanceof m8b) {
            ((m8b) view).d();
            jwb.h(lvb.d6, getResourceProvider(), view);
        } else {
            boolean z = view instanceof mja;
            if (z && (view.getBackground() instanceof qo2) && (((qo2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((qo2) view.getBackground()).a).setColor(lvb.v0(lvb.a7, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                qo2 qo2Var = new qo2(new ColorDrawable(lvb.v0(lvb.a7, getResourceProvider())), lvb.W0(org.telegram.messenger.a.b, 2131231235, lvb.b7), 0, 0);
                qo2Var.x = true;
                view.setBackground(qo2Var);
            } else if (view instanceof rl1) {
                ((rl1) view).a();
            } else if (view instanceof mb7) {
                int i = mb7.d;
                ((mb7) view).a();
                jwb.h(lvb.d6, getResourceProvider(), view);
            }
        }
        if (view instanceof x44) {
            jwb.h(lvb.d6, getResourceProvider(), view);
        }
    }

    public final void k0() {
        e97 e97Var = this.n;
        boolean x4 = e97Var.x4();
        jb7 jb7Var = this.c0;
        if (x4) {
            jb7Var.setTitle(ag6.M0(2131744053, null));
            jb7 jb7Var2 = this.c0;
            if (jb7Var2.getSubtitleTextView() != null) {
                jb7Var2.getSubtitleTextView().setVisibility(8);
            }
            jb7 jb7Var3 = this.c0;
            jb7Var3.b = true;
            jb7Var3.setStoriesForceState(1);
            ArrayList arrayList = e97Var.p0;
            if (arrayList != null) {
                this.c0.getAvatarImageView().j(lr5.f(ze4.x(arrayList, pl.Z0(false), false, null, false), e97Var.n0), "50_50", lr5.f(ze4.x(e97Var.p0, 50, false, null, false), e97Var.n0), "b1", 0, this.n);
                this.c0.setClipChildren(false);
                this.c0.getAvatarImageView().setScaleX(0.96f);
                this.c0.getAvatarImageView().setScaleY(0.96f);
                return;
            }
            return;
        }
        jb7Var.setTitle(ag6.M0(2131746771, null));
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
            w.a(0, 2131231250).e(1, 2131232386, ag6.M0(2131743152, null));
        }
    }

    public final void m0() {
        et etVar = this.S;
        etVar.clear();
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
            pl.r(this.a0);
            if (this.b0.getVisibility() == 8) {
                this.U.animate().alpha(0.0f).setListener(new sw4(this, (byte) 23));
                this.b0.setVisibility(0);
                this.b0.setAlpha(0.0f);
                this.b0.animate().alpha(1.0f).start();
            }
            int i = this.R;
            this.P = i;
            this.O = i + 1;
            this.R = i + 3;
            etVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.R;
                this.M = i2;
                this.R = i2 + 2;
                etVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.R;
                this.N = i3;
                this.R = i3 + 2;
                etVar.add(Integer.valueOf(i3 + 1));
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
                etVar.add(Integer.valueOf(size + 1));
                if (!this.W) {
                    int i6 = this.R;
                    this.R = i6 + 1;
                    this.L = i6;
                }
            }
        }
        lb7 lb7Var = this.d;
        if (lb7Var != null) {
            lb7Var.f();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            i0();
            h0();
        } else {
            kh7.s1(this.currentAccount).e3(this.classGuid, this.b, true);
        }
        rt7.f(this.currentAccount).b(this, rt7.V);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rt7.f(this.currentAccount).n(this, rt7.V);
    }

    @Override
    public final void onResume() {
        super.onResume();
        pl.X2(getParentActivity(), this.classGuid);
        lb7 lb7Var = this.d;
        if (lb7Var != null) {
            lb7Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            jb7 jb7Var = this.c0;
            if (jb7Var != null) {
                jb7Var.i(lvb.v0(lvb.Fj, getResourceProvider()), lvb.v0(lvb.Gj, getResourceProvider()));
            }
            c0();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public nb7(long j, e97 e97Var, boolean z) {
        super(null);
        this.w = new vq(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new et(0);
        this.a0 = new k97(this, (byte) 1);
        this.n = e97Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().N0(j);
        this.e0 = z;
    }
}
