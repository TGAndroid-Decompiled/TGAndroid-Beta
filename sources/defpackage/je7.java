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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public class je7 extends e implements ax7 {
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
    public final du V;
    public lc9 W;
    public LinearLayout X;
    public int Y;
    public boolean Z;
    public dxb a;
    public ImageReceiver a0;
    public final long b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public he7 d;
    public final hw6 d0;
    public h64 e;
    public FrameLayout e0;
    public ch9 f;
    public zr1 f0;
    public mh0 g0;
    public xb6 h;
    public final boolean h0;
    public qbb i0;
    public final dc7 n;
    public fbb r;
    public fbb s;
    public final ur w;
    public uy x;
    public final ArrayList y;

    public je7(dc7 dc7Var) {
        super(null);
        long j;
        this.w = new ur(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new du(0);
        this.d0 = new hw6(this, (byte) 4);
        this.n = dc7Var;
        if (dc7Var.k.fwd_from == null) {
            j = dc7Var.y0();
            this.b = j;
            this.c = dc7Var.j1();
        } else {
            j = -dc7Var.d1();
            this.b = j;
            this.c = dc7Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().P0(j);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.ak));
    }

    @Override
    public final android.view.View createView(android.content.Context r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.je7.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.V) {
            dxb dxbVar = (dxb) objArr[0];
            if (this.a == null && dxbVar.id == this.b) {
                s0();
                this.a = dxbVar;
                q0();
                p0();
                t0();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        bwa bwaVar;
        ArrayList arrayList = new ArrayList();
        v20 v20Var = new v20(this, (byte) 11);
        zr1 zr1Var = this.f0;
        View view = null;
        if (zr1Var != null) {
            bwaVar = zr1Var.getTitleTextView();
        } else {
            bwaVar = null;
        }
        arrayList.add(new cne(bwaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.xj));
        zr1 zr1Var2 = this.f0;
        if (zr1Var2 != null) {
            view = zr1Var2.getSubtitleTextView();
        }
        arrayList.add(new cne(yle.yj, view));
        arrayList.add(new cne(this.f, 0, new Class[]{fr6.class}, new String[]{"statusColor"}, (Drawable[]) null, v20Var, yle.s6));
        arrayList.add(new cne(this.f, 0, new Class[]{fr6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, v20Var, yle.h6));
        arrayList.add(new cne(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A8));
        arrayList.add(new cne(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.y8));
        arrayList.add(new cne(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.z8));
        sbb.v0(this.r, arrayList, v20Var);
        sbb.v0(this.s, arrayList, v20Var);
        return arrayList;
    }

    @Override
    public boolean isLightStatusBar() {
        if (so2.h(yle.u0(yle.X5, getResourceProvider())) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void k0() {
        View subtitleTextView;
        ch9 ch9Var;
        ch9 ch9Var2;
        ch9 ch9Var3;
        ch9 ch9Var4;
        ch9 ch9Var5 = this.f;
        if (ch9Var5 != null) {
            int childCount = ch9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                ch9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                r0(ch9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = ch9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                ch9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                r0(ch9Var2.Z(i3));
                i3++;
            }
            int cachedChildCount = ch9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                ch9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                r0(ch9Var3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = ch9Var3.getAttachedScrapChildCount();
            while (true) {
                ch9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                r0(ch9Var4.R(i));
                i++;
            }
            ch9Var4.getRecycledViewPool().a();
        }
        mh0 mh0Var = this.g0;
        if (mh0Var != null) {
            mh0Var.b = true;
        }
        zr1 zr1Var = this.f0;
        if (zr1Var == null) {
            subtitleTextView = null;
        } else {
            subtitleTextView = zr1Var.getSubtitleTextView();
        }
        if (subtitleTextView instanceof bwa) {
            ((bwa) subtitleTextView).setLinkTextColor(yle.u0(yle.yj, getResourceProvider()));
        }
    }

    public final boolean l0(dc7 dc7Var) {
        if (dc7Var.K4() && (dc7Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            eu2.v(null, 2131744022, v41.b0(this), 2131624247, 36);
            return true;
        }
        return false;
    }

    public final void m0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        if (tL_error == null) {
            bkd bkdVar = (bkd) tLObject;
            this.K = bkdVar.next_offset;
            int i = bkdVar.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = bkdVar.forwards.size();
            }
            if (this.K == null) {
                z = true;
            } else {
                z = false;
            }
            this.Z = z;
            getMessagesController().h4(bkdVar.chats, false);
            getMessagesController().o4(bkdVar.users, false);
            ArrayList<qnc> arrayList = bkdVar.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                qnc qncVar = arrayList.get(i2);
                i2++;
                qnc qncVar2 = qncVar;
                boolean z2 = qncVar2 instanceof snc;
                ArrayList arrayList2 = this.y;
                if (z2) {
                    snc sncVar = (snc) qncVar2;
                    sncVar.story.dialogId = gj3.n(sncVar.peer);
                    TL_stories.StoryItem storyItem = sncVar.story;
                    storyItem.messageId = storyItem.id;
                    dc7 dc7Var = new dc7(this.currentAccount, storyItem);
                    dc7Var.s0(false);
                    arrayList2.add(dc7Var);
                } else if (qncVar2 instanceof rnc) {
                    arrayList2.add(new dc7(this.currentAccount, ((rnc) qncVar2).message, false, true));
                }
            }
            h64 h64Var = this.e;
            if (h64Var != null) {
                h64Var.c();
            }
        }
        this.J = true;
        this.I = false;
        u0();
    }

    public final void n0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        if (tL_error == null) {
            bkd bkdVar = (bkd) tLObject;
            this.K = bkdVar.next_offset;
            int i = bkdVar.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = bkdVar.forwards.size();
            }
            if (this.K == null) {
                z = true;
            } else {
                z = false;
            }
            this.Z = z;
            getMessagesController().h4(bkdVar.chats, false);
            getMessagesController().o4(bkdVar.users, false);
            ArrayList<qnc> arrayList = bkdVar.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                qnc qncVar = arrayList.get(i2);
                i2++;
                qnc qncVar2 = qncVar;
                boolean z2 = qncVar2 instanceof snc;
                ArrayList arrayList2 = this.y;
                if (z2) {
                    snc sncVar = (snc) qncVar2;
                    sncVar.story.dialogId = gj3.n(sncVar.peer);
                    TL_stories.StoryItem storyItem = sncVar.story;
                    storyItem.messageId = storyItem.id;
                    dc7 dc7Var = new dc7(this.currentAccount, storyItem);
                    dc7Var.s0(false);
                    arrayList2.add(dc7Var);
                } else if (qncVar2 instanceof rnc) {
                    arrayList2.add(new dc7(this.currentAccount, ((rnc) qncVar2).message, false, true));
                }
            }
            h64 h64Var = this.e;
            if (h64Var != null) {
                h64Var.c();
            }
        }
        this.J = true;
        this.I = false;
        u0();
    }

    public final void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        ytc ytcVar;
        ytc ytcVar2;
        this.H = true;
        if (tL_error != null) {
            u0();
            return;
        }
        if (tLObject instanceof ckd) {
            ckd ckdVar = (ckd) tLObject;
            ytcVar = ckdVar.views_graph;
            ytcVar2 = ckdVar.reactions_by_emotion_graph;
        } else {
            yjd yjdVar = (yjd) tLObject;
            ytcVar = yjdVar.views_graph;
            ytcVar2 = yjdVar.reactions_by_emotion_graph;
        }
        this.r = sbb.o0(ytcVar, fj6.M0(2131742941, null), 1, false);
        this.s = sbb.o0(ytcVar2, fj6.M0(2131745916, null), 2, false);
        fbb fbbVar = this.r;
        if (fbbVar != null && fbbVar.d.a.length <= 5) {
            this.H = false;
            ?? tLMethod = new TLMethod();
            fbb fbbVar2 = this.r;
            tLMethod.token = fbbVar2.g;
            long[] jArr = fbbVar2.d.a;
            tLMethod.x = jArr[jArr.length - 1];
            tLMethod.flags |= 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new oe5(this, this.r.g + "_" + tLMethod.x, tLMethod, (byte) 17), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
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
            mk7.w1(this.currentAccount).h3(this.classGuid, this.b, true);
        }
        ex7.f(this.currentAccount).b(this, ex7.V);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.V);
    }

    @Override
    public final void onResume() {
        super.onResume();
        nm.a3(getParentActivity(), this.classGuid);
        he7 he7Var = this.d;
        if (he7Var != null) {
            he7Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            zr1 zr1Var = this.f0;
            if (zr1Var != null) {
                zr1Var.i(yle.u0(yle.xj, getResourceProvider()), yle.u0(yle.yj, getResourceProvider()));
            }
            k0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void p0() {
        if (this.I) {
            return;
        }
        this.I = true;
        he7 he7Var = this.d;
        if (he7Var != null) {
            he7Var.f();
        }
        dc7 dc7Var = this.n;
        String str = "";
        if (dc7Var.K4()) {
            ?? tLMethod = new TLMethod();
            tLMethod.limit = 100;
            tLMethod.id = dc7Var.l.id;
            tLMethod.peer = getMessagesController().n1(-this.b);
            String str2 = this.K;
            if (str2 != null) {
                str = str2;
            }
            tLMethod.offset = str;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new ee7(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        ?? tLMethod2 = new TLMethod();
        tLMethod2.limit = 100;
        zhc zhcVar = dc7Var.k.fwd_from;
        if (zhcVar != null) {
            tLMethod2.msg_id = zhcVar.saved_from_msg_id;
            tLMethod2.channel = getMessagesController().j1(-dc7Var.d1());
        } else {
            tLMethod2.msg_id = dc7Var.j1();
            tLMethod2.channel = getMessagesController().j1(-dc7.E0(dc7Var.k));
        }
        String str3 = this.K;
        if (str3 != null) {
            str = str3;
        }
        tLMethod2.offset = str;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod2, new ee7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void q0() {
        TLMethod<?> tLMethod;
        dc7 dc7Var = this.n;
        if (dc7Var.K4()) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.id = dc7Var.l.id;
            tLMethod2.peer = getMessagesController().n1(-this.b);
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            zhc zhcVar = dc7Var.k.fwd_from;
            if (zhcVar != null) {
                tLMethod3.msg_id = zhcVar.saved_from_msg_id;
                tLMethod3.channel = getMessagesController().j1(-dc7Var.d1());
                tLMethod = tLMethod3;
            } else {
                tLMethod3.msg_id = dc7Var.j1();
                tLMethod3.channel = getMessagesController().j1(-dc7.E0(dc7Var.k));
                tLMethod = tLMethod3;
            }
        }
        getConnectionsManager().sendRequest(tLMethod, new ee7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    public final void r0(View view) {
        if (view instanceof fr6) {
            fr6 fr6Var = (fr6) view;
            int u0 = yle.u0(yle.s6, getResourceProvider());
            int u02 = yle.u0(yle.h6, getResourceProvider());
            fr6Var.S = true;
            fr6Var.L = u0;
            fr6Var.M = u02;
            fr6Var.d(0);
        } else if (view instanceof dbb) {
            ((dbb) view).d();
            ane.h(yle.X5, getResourceProvider(), view);
        } else {
            boolean z = view instanceof tma;
            if (z && (view.getBackground() instanceof wo2) && (((wo2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((wo2) view.getBackground()).a).setColor(yle.u0(yle.U6, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                wo2 wo2Var = new wo2(new ColorDrawable(yle.u0(yle.U6, getResourceProvider())), yle.Y0(a.b, 2131231238, yle.V6), 0, 0);
                wo2Var.x = true;
                view.setBackground(wo2Var);
            } else if (view instanceof gm1) {
                ((gm1) view).a();
            } else if (view instanceof ie7) {
                int i = ie7.d;
                ((ie7) view).a();
                ane.h(yle.X5, getResourceProvider(), view);
            }
        }
        if (view instanceof z54) {
            ane.h(yle.X5, getResourceProvider(), view);
        }
    }

    public final void s0() {
        dc7 dc7Var = this.n;
        boolean K4 = dc7Var.K4();
        zr1 zr1Var = this.f0;
        if (K4) {
            zr1Var.setTitle(fj6.M0(2131743874, null));
            zr1 zr1Var2 = this.f0;
            if (zr1Var2.getSubtitleTextView() != null) {
                zr1Var2.getSubtitleTextView().setVisibility(8);
            }
            zr1 zr1Var3 = this.f0;
            zr1Var3.b = true;
            zr1Var3.setStoriesForceState(1);
            ArrayList arrayList = dc7Var.p0;
            if (arrayList != null) {
                this.f0.getAvatarImageView().i(au5.f(pg4.y(arrayList, nm.b1(false), false, null, false), dc7Var.n0), "50_50", au5.f(pg4.y(dc7Var.p0, 50, false, null, false), dc7Var.n0), "b1", 0, this.n);
                this.f0.setClipChildren(false);
                this.f0.getAvatarImageView().setScaleX(0.96f);
                this.f0.getAvatarImageView().setScaleY(0.96f);
                return;
            }
            return;
        }
        zr1Var.setTitle(fj6.M0(2131746628, null));
        bxb O0 = getMessagesController().O0(Long.valueOf(this.b));
        if (O0 != null && !this.c0) {
            this.f0.setChatAvatar(O0);
        }
    }

    public final void t0() {
        dxb dxbVar;
        if (this.h0 && (dxbVar = this.a) != null && dxbVar.can_view_stats) {
            r6 y = this.actionBar.y();
            ArrayList arrayList = y.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            y.removeAllViews();
            y.a(0, 2131231253).e(1, 2131232393, fj6.M0(2131742970, null));
        }
    }

    public final void u0() {
        du duVar = this.V;
        duVar.clear();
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
            nm.r(this.d0);
            if (this.e0.getVisibility() == 8) {
                this.X.animate().alpha(0.0f).setListener(new ui4(this, (byte) 29));
                this.e0.setVisibility(0);
                this.e0.setAlpha(0.0f);
                this.e0.animate().alpha(1.0f).start();
            }
            int i = this.U;
            this.S = i;
            this.R = i + 1;
            this.U = i + 3;
            duVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.U;
                this.P = i2;
                this.U = i2 + 2;
                duVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.U;
                this.Q = i3;
                this.U = i3 + 2;
                duVar.add(Integer.valueOf(i3 + 1));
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
                duVar.add(Integer.valueOf(size + 1));
                if (!this.Z) {
                    int i6 = this.U;
                    this.U = i6 + 1;
                    this.O = i6;
                }
            }
        }
        he7 he7Var = this.d;
        if (he7Var != null) {
            he7Var.f();
        }
    }

    public je7(long j, dc7 dc7Var, boolean z) {
        super(null);
        this.w = new ur(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new du(0);
        this.d0 = new hw6(this, (byte) 4);
        this.n = dc7Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().P0(j);
        this.h0 = z;
    }
}
