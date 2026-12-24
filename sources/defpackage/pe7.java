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
import org.telegram.tlgen.TLMethod_stats_getMessagePublicForwards;
import org.telegram.tlgen.TLMethod_stats_getMessageStats;
import org.telegram.tlgen.TLMethod_stats_getStoryPublicForwards;
import org.telegram.tlgen.TLMethod_stats_getStoryStats;
import org.telegram.tlgen.TLMethod_stats_loadAsyncGraph;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public class pe7 extends e implements tw7 {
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
    public final rt S;
    public fd9 T;
    public LinearLayout U;
    public int V;
    public boolean W;
    public ImageReceiver X;
    public boolean Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public final ke7 a0;
    public final long b;
    public FrameLayout b0;
    public final int c;
    public le7 c0;
    public ne7 d;
    public wg0 d0;
    public a64 e;
    public final boolean e0;
    public bi9 f;
    public mdb f0;
    public cc6 h;
    public final fc7 n;
    public bdb r;
    public bdb s;
    public final ir w;
    public odb x;
    public final ArrayList y;

    public pe7(fc7 fc7Var) {
        super(null);
        long j;
        this.w = new ir(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new rt(0);
        this.a0 = new ke7(this, (byte) 0);
        this.n = fc7Var;
        if (fc7Var.k.fwd_from == null) {
            j = fc7Var.y0();
            this.b = j;
            this.c = fc7Var.i1();
        } else {
            j = -fc7Var.d1();
            this.b = j;
            this.c = fc7Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().N0(j);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.ak));
    }

    public final void c0() {
        View subtitleTextView;
        bi9 bi9Var;
        bi9 bi9Var2;
        bi9 bi9Var3;
        bi9 bi9Var4;
        bi9 bi9Var5 = this.f;
        if (bi9Var5 != null) {
            int childCount = bi9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                bi9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                j0(bi9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = bi9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                bi9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                j0(bi9Var2.Z(i3));
                i3++;
            }
            int cachedChildCount = bi9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                bi9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                j0(bi9Var3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = bi9Var3.getAttachedScrapChildCount();
            while (true) {
                bi9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                j0(bi9Var4.R(i));
                i++;
            }
            bi9Var4.getRecycledViewPool().a();
        }
        wg0 wg0Var = this.d0;
        if (wg0Var != null) {
            wg0Var.b = true;
        }
        le7 le7Var = this.c0;
        if (le7Var == null) {
            subtitleTextView = null;
        } else {
            subtitleTextView = le7Var.getSubtitleTextView();
        }
        if (subtitleTextView instanceof xxa) {
            ((xxa) subtitleTextView).setLinkTextColor(p0c.u0(p0c.yj, getResourceProvider()));
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        CharSequence charSequence;
        String str;
        int i2;
        this.actionBar.setBackButtonImage(2131231248);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        r1c.h(p0c.U6, getResourceProvider(), frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        a64 a64Var = new a64(context, null);
        this.e = a64Var;
        a64Var.setText(wi6.M0(2131747764, null));
        this.e.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.U = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        this.T = imageView;
        imageView.setAutoRepeat(true);
        this.T.f(2131624227, 120, 120, null);
        this.T.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i3 = p0c.xj;
        r1c.X(textView, i3, getResourceProvider());
        textView.setTag(Integer.valueOf(i3));
        textView.setText(wi6.M0(2131748446, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i4 = p0c.yj;
        r1c.X(textView2, i4, getResourceProvider());
        textView2.setTag(Integer.valueOf(i4));
        textView2.setText(wi6.M0(2131748445, null));
        textView2.setGravity(1);
        this.U.addView(this.T, n6f.t(120, 120, 1, 0, 0, 0, 20));
        this.U.addView(textView, n6f.t(-2, -2, 1, 0, 0, 0, 10));
        this.U.addView(textView2, n6f.r(-2, -2, 1));
        float f = 0.0f;
        this.U.setAlpha(0.0f);
        frameLayout2.addView(this.U, n6f.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        bi9 bi9Var = new bi9(context, getResourceProvider());
        this.f = bi9Var;
        bi9Var.z1();
        bi9 bi9Var2 = this.f;
        cc6 cc6Var = new cc6(1, false);
        this.h = cc6Var;
        bi9Var2.setLayoutManager(cc6Var);
        ((vxa) this.f.getItemAnimator()).m = false;
        bi9 bi9Var3 = this.f;
        ne7 ne7Var = new ne7(this, context);
        this.d = ne7Var;
        bi9Var3.setAdapter(ne7Var);
        bi9 bi9Var4 = this.f;
        if (wi6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        bi9Var4.setVerticalScrollbarPosition(i);
        this.actionBar.setAdaptiveBackground(this.f);
        this.f.setOnItemClickListener(new wk4(this, (byte) 14));
        this.f.setOnItemLongClickListener(new rq6(this, (byte) 13));
        this.f.setOnScrollListener(new zq2(this, (byte) 29));
        this.e.c();
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b0 = frameLayout3;
        frameLayout3.addView(this.f, n6f.c(-1.0f, -1));
        this.b0.addView(this.e, n6f.c(-1.0f, -1));
        this.b0.setVisibility(8);
        frameLayout2.addView(this.b0, n6f.c(-1.0f, -1));
        bm.h3(this.a0, 300L);
        m0();
        this.f.setEmptyView(this.e);
        this.c0 = new le7(this, context);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.X = imageReceiver;
        imageReceiver.n0(this.c0);
        this.X.o0(bm.M(9.0f));
        this.Z = false;
        fc7 fc7Var = this.n;
        int i5 = 50;
        if (!fc7Var.G4()) {
            if (!fc7Var.y5() && (fc7.b4(fc7Var.k) || fc7Var.V3() || fc7.V4(fc7Var.k))) {
                if (fc7Var.j5()) {
                    str = fc7Var.k.media.webpage.type;
                } else {
                    str = null;
                }
                if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                    TLRPC.PhotoSize y = uf4.y(fc7Var.p0, 50, false, null, false);
                    TLRPC.PhotoSize y2 = uf4.y(fc7Var.p0, bm.b1(false), false, null, false);
                    if (y == y2) {
                        y2 = null;
                    }
                    if (y != null) {
                        this.Z = true;
                        this.Y = fc7.V4(fc7Var.k);
                        String t = uf4.t(null, y2);
                        if (!fc7Var.z0 && !ot3.q(this.currentAccount).d(fc7Var) && !uf4.I(this.currentAccount).V(t)) {
                            this.X.Y(null, null, gu5.f(y, fc7Var.n0), "50_50", null, this.n, 0);
                        } else {
                            if (fc7Var.D == 1 && y2 != null) {
                                i2 = y2.size;
                            } else {
                                i2 = 0;
                            }
                            this.X.X(gu5.f(y2, fc7Var.n0), "50_50", gu5.f(y, fc7Var.n0), "50_50", null, i2, null, this.n, 0);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(fc7Var.z)) {
                charSequence = fc7Var.z;
            } else {
                boolean isEmpty = TextUtils.isEmpty(fc7Var.k.message);
                CharSequence charSequence2 = fc7Var.v;
                if (!isEmpty) {
                    if (charSequence2.length() > 150) {
                        charSequence2 = charSequence2.subSequence(0, 150);
                    }
                    charSequence = sy3.m(charSequence2, this.c0.getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = charSequence2;
                }
            }
            if (!fc7.V4(fc7Var.k) && !fc7.b4(fc7Var.k)) {
                this.c0.setSubtitle(charSequence);
            } else {
                le7 le7Var = this.c0;
                if (le7Var.getSubtitleTextView() != null) {
                    le7Var.getSubtitleTextView().setVisibility(8);
                }
            }
        }
        if (!this.Z && !fc7Var.G4()) {
            i5 = 56;
        } else {
            this.c0.setRightAvatarPadding(-bm.M(3.0f));
        }
        a aVar = this.actionBar;
        le7 le7Var2 = this.c0;
        if (!this.inPreviewMode) {
            f = i5;
        }
        aVar.addView(le7Var2, 0, n6f.d(-2, -1.0f, 51, f, 0.0f, 40.0f, 0.0f));
        k0();
        this.c0.i(p0c.u0(i3, getResourceProvider()), p0c.u0(i4, getResourceProvider()));
        View subtitleTextView = this.c0.getSubtitleTextView();
        if (subtitleTextView instanceof xxa) {
            ((xxa) subtitleTextView).setLinkTextColor(p0c.u0(i4, getResourceProvider()));
        }
        r1c.l(this.actionBar, 1, p0c.A6, getResourceProvider());
        r1c.l(this.actionBar, 3, p0c.t8, getResourceProvider());
        this.actionBar.setBackButtonDrawable(new pe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 10));
        this.c0.setOnClickListener(new v17(this, (byte) 2));
        l0();
        return this.fragmentView;
    }

    public final boolean d0(fc7 fc7Var) {
        if (fc7Var.G4() && (fc7Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            xu2.u(null, 2131744084, j41.b0(this), 2131624234, 36);
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.V) {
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
            getMessagesController().f4(tL_publicForwards.chats, false);
            getMessagesController().m4(tL_publicForwards.users, false);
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
                    tL_publicForwardStory.story.dialogId = qi3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    fc7 fc7Var = new fc7(this.currentAccount, storyItem);
                    fc7Var.s0(false);
                    arrayList2.add(fc7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new fc7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            a64 a64Var = this.e;
            if (a64Var != null) {
                a64Var.c();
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
            getMessagesController().f4(tL_publicForwards.chats, false);
            getMessagesController().m4(tL_publicForwards.users, false);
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
                    tL_publicForwardStory.story.dialogId = qi3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    fc7 fc7Var = new fc7(this.currentAccount, storyItem);
                    fc7Var.s0(false);
                    arrayList2.add(fc7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new fc7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            a64 a64Var = this.e;
            if (a64Var != null) {
                a64Var.c();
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
        this.r = pdb.g0(statsGraph, wi6.M0(2131743004, null), 1, false);
        this.s = pdb.g0(statsGraph2, wi6.M0(2131745977, null), 2, false);
        bdb bdbVar = this.r;
        if (bdbVar != null && bdbVar.d.a.length <= 5) {
            this.E = false;
            TLMethod_stats_loadAsyncGraph tLMethod_stats_loadAsyncGraph = new TLMethod_stats_loadAsyncGraph();
            bdb bdbVar2 = this.r;
            tLMethod_stats_loadAsyncGraph.token = bdbVar2.g;
            long[] jArr = bdbVar2.d.a;
            tLMethod_stats_loadAsyncGraph.x = jArr[jArr.length - 1];
            tLMethod_stats_loadAsyncGraph.flags |= 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_stats_loadAsyncGraph, new jd5(this, this.r.g + "_" + tLMethod_stats_loadAsyncGraph.x, tLMethod_stats_loadAsyncGraph, (byte) 17), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        m0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        xxa xxaVar;
        ArrayList arrayList = new ArrayList();
        b20 b20Var = new b20(this, (byte) 11);
        le7 le7Var = this.c0;
        View view = null;
        if (le7Var != null) {
            xxaVar = le7Var.getTitleTextView();
        } else {
            xxaVar = null;
        }
        arrayList.add(new t1c(xxaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.xj));
        le7 le7Var2 = this.c0;
        if (le7Var2 != null) {
            view = le7Var2.getSubtitleTextView();
        }
        arrayList.add(new t1c(p0c.yj, view));
        arrayList.add(new t1c(this.f, 0, new Class[]{xq6.class}, new String[]{"statusColor"}, (Drawable[]) null, b20Var, p0c.s6));
        arrayList.add(new t1c(this.f, 0, new Class[]{xq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, b20Var, p0c.h6));
        arrayList.add(new t1c(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.A8));
        arrayList.add(new t1c(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.y8));
        arrayList.add(new t1c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.z8));
        pdb.n0(this.r, arrayList, b20Var);
        pdb.n0(this.s, arrayList, b20Var);
        return arrayList;
    }

    public final void h0() {
        if (this.F) {
            return;
        }
        this.F = true;
        ne7 ne7Var = this.d;
        if (ne7Var != null) {
            ne7Var.f();
        }
        fc7 fc7Var = this.n;
        String str = "";
        if (fc7Var.G4()) {
            TLMethod_stats_getStoryPublicForwards tLMethod_stats_getStoryPublicForwards = new TLMethod_stats_getStoryPublicForwards();
            tLMethod_stats_getStoryPublicForwards.limit = 100;
            tLMethod_stats_getStoryPublicForwards.id = fc7Var.l.id;
            tLMethod_stats_getStoryPublicForwards.peer = getMessagesController().l1(-this.b);
            String str2 = this.H;
            if (str2 != null) {
                str = str2;
            }
            tLMethod_stats_getStoryPublicForwards.offset = str;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_stats_getStoryPublicForwards, new ie7(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TLMethod_stats_getMessagePublicForwards tLMethod_stats_getMessagePublicForwards = new TLMethod_stats_getMessagePublicForwards();
        tLMethod_stats_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = fc7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tLMethod_stats_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tLMethod_stats_getMessagePublicForwards.channel = getMessagesController().h1(-fc7Var.d1());
        } else {
            tLMethod_stats_getMessagePublicForwards.msg_id = fc7Var.i1();
            tLMethod_stats_getMessagePublicForwards.channel = getMessagesController().h1(-fc7.E0(fc7Var.k));
        }
        String str3 = this.H;
        if (str3 != null) {
            str = str3;
        }
        tLMethod_stats_getMessagePublicForwards.offset = str;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_stats_getMessagePublicForwards, new ie7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void i0() {
        TLMethod_stats_getMessageStats tLMethod_stats_getMessageStats;
        fc7 fc7Var = this.n;
        if (fc7Var.G4()) {
            TLMethod_stats_getStoryStats tLMethod_stats_getStoryStats = new TLMethod_stats_getStoryStats();
            tLMethod_stats_getStoryStats.id = fc7Var.l.id;
            tLMethod_stats_getStoryStats.peer = getMessagesController().l1(-this.b);
            tLMethod_stats_getMessageStats = tLMethod_stats_getStoryStats;
        } else {
            TLMethod_stats_getMessageStats tLMethod_stats_getMessageStats2 = new TLMethod_stats_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = fc7Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tLMethod_stats_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tLMethod_stats_getMessageStats2.channel = getMessagesController().h1(-fc7Var.d1());
                tLMethod_stats_getMessageStats = tLMethod_stats_getMessageStats2;
            } else {
                tLMethod_stats_getMessageStats2.msg_id = fc7Var.i1();
                tLMethod_stats_getMessageStats2.channel = getMessagesController().h1(-fc7.E0(fc7Var.k));
                tLMethod_stats_getMessageStats = tLMethod_stats_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tLMethod_stats_getMessageStats, new ie7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    @Override
    public boolean isLightStatusBar() {
        if (fp2.h(p0c.u0(p0c.X5, getResourceProvider())) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void j0(View view) {
        if (view instanceof xq6) {
            xq6 xq6Var = (xq6) view;
            int u0 = p0c.u0(p0c.s6, getResourceProvider());
            int u02 = p0c.u0(p0c.h6, getResourceProvider());
            xq6Var.P = true;
            xq6Var.I = u0;
            xq6Var.J = u02;
            xq6Var.d(0);
        } else if (view instanceof zcb) {
            ((zcb) view).d();
            r1c.h(p0c.X5, getResourceProvider(), view);
        } else {
            boolean z = view instanceof aoa;
            if (z && (view.getBackground() instanceof jp2) && (((jp2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((jp2) view.getBackground()).a).setColor(p0c.u0(p0c.U6, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                jp2 jp2Var = new jp2(new ColorDrawable(p0c.u0(p0c.U6, getResourceProvider())), p0c.X0(org.telegram.messenger.a.b, 2131231237, p0c.V6), 0, 0);
                jp2Var.x = true;
                view.setBackground(jp2Var);
            } else if (view instanceof zl1) {
                ((zl1) view).a();
            } else if (view instanceof oe7) {
                int i = oe7.d;
                ((oe7) view).a();
                r1c.h(p0c.X5, getResourceProvider(), view);
            }
        }
        if (view instanceof s54) {
            r1c.h(p0c.X5, getResourceProvider(), view);
        }
    }

    public final void k0() {
        fc7 fc7Var = this.n;
        boolean G4 = fc7Var.G4();
        le7 le7Var = this.c0;
        if (G4) {
            le7Var.setTitle(wi6.M0(2131743936, null));
            le7 le7Var2 = this.c0;
            if (le7Var2.getSubtitleTextView() != null) {
                le7Var2.getSubtitleTextView().setVisibility(8);
            }
            le7 le7Var3 = this.c0;
            le7Var3.b = true;
            le7Var3.setStoriesForceState(1);
            ArrayList arrayList = fc7Var.p0;
            if (arrayList != null) {
                this.c0.getAvatarImageView().j(gu5.f(uf4.y(arrayList, bm.b1(false), false, null, false), fc7Var.n0), "50_50", gu5.f(uf4.y(fc7Var.p0, 50, false, null, false), fc7Var.n0), "b1", 0, this.n);
                this.c0.setClipChildren(false);
                this.c0.getAvatarImageView().setScaleX(0.96f);
                this.c0.getAvatarImageView().setScaleY(0.96f);
                return;
            }
            return;
        }
        le7Var.setTitle(wi6.M0(2131746689, null));
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.b));
        if (M0 != null && !this.Z) {
            this.c0.setChatAvatar(M0);
        }
    }

    public final void l0() {
        TLRPC.ChatFull chatFull;
        if (this.e0 && (chatFull = this.a) != null && chatFull.can_view_stats) {
            s6 w = this.actionBar.w();
            ArrayList arrayList = w.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            w.removeAllViews();
            w.a(0, 2131231252).e(1, 2131232392, wi6.M0(2131743033, null));
        }
    }

    public final void m0() {
        rt rtVar = this.S;
        rtVar.clear();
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
            bm.r(this.a0);
            if (this.b0.getVisibility() == 8) {
                this.U.animate().alpha(0.0f).setListener(new xx4(this, (byte) 26));
                this.b0.setVisibility(0);
                this.b0.setAlpha(0.0f);
                this.b0.animate().alpha(1.0f).start();
            }
            int i = this.R;
            this.P = i;
            this.O = i + 1;
            this.R = i + 3;
            rtVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.R;
                this.M = i2;
                this.R = i2 + 2;
                rtVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.R;
                this.N = i3;
                this.R = i3 + 2;
                rtVar.add(Integer.valueOf(i3 + 1));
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
                rtVar.add(Integer.valueOf(size + 1));
                if (!this.W) {
                    int i6 = this.R;
                    this.R = i6 + 1;
                    this.L = i6;
                }
            }
        }
        ne7 ne7Var = this.d;
        if (ne7Var != null) {
            ne7Var.f();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            i0();
            h0();
        } else {
            pk7.u1(this.currentAccount).g3(this.classGuid, this.b, true);
        }
        xw7.f(this.currentAccount).b(this, xw7.V);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xw7.f(this.currentAccount).n(this, xw7.V);
    }

    @Override
    public final void onResume() {
        super.onResume();
        bm.Z2(getParentActivity(), this.classGuid);
        ne7 ne7Var = this.d;
        if (ne7Var != null) {
            ne7Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            le7 le7Var = this.c0;
            if (le7Var != null) {
                le7Var.i(p0c.u0(p0c.xj, getResourceProvider()), p0c.u0(p0c.yj, getResourceProvider()));
            }
            c0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public pe7(long j, fc7 fc7Var, boolean z) {
        super(null);
        this.w = new ir(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new rt(0);
        this.a0 = new ke7(this, (byte) 0);
        this.n = fc7Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().N0(j);
        this.e0 = z;
    }
}
