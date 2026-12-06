package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class lp2 extends e implements ut7 {
    public n35 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public mhc f;
    public kp2 h;
    public ArrayList n;
    public zfa r;

    public final void Z(String str, boolean z) {
        if (!se2.T(this.c) && this.d == null) {
            wd wdVar = new wd(3, null, getParentActivity());
            wdVar.t(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new og(this, wdVar, str, z, (byte) 2), null);
            return;
        }
        qh7 messagesController = getMessagesController();
        long j = this.b;
        gp2 gp2Var = new gp2(this, (byte) 1);
        messagesController.getClass();
        TL_communities.TL_communities_create tL_communities_create = new TL_communities.TL_communities_create();
        tL_communities_create.title = str;
        tL_communities_create.peer = messagesController.j1(j);
        tL_communities_create.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_communities_create, new sc((byte) 0), new ox4(gp2Var, (byte) 20));
    }

    public final void a0(long j, boolean z) {
        if (!se2.T(this.c) && this.d == null) {
            wd wdVar = new wd(3, null, getParentActivity());
            wdVar.t(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new ip2(this, wdVar, j, z, (byte) 0), null);
            return;
        }
        int i = this.currentAccount;
        long j2 = -this.b;
        qh7.s1(i).Z2(-j2, j, false, z, new oz(this, j2, (byte) 1));
    }

    public final void b0(yfc yfcVar) {
        lp2 lp2Var;
        if (yfcVar.d == 1) {
            lp2Var = this;
            xj.O(getParentActivity(), lp2Var, fg6.M0(2131751864, null), null, fg6.M0(2131751865, null), null, Integer.MAX_VALUE, fg6.M0(2131751711, null), this.resourceProvider, new hp2(this));
        } else {
            lp2Var = this;
        }
        Object obj = yfcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            lp2Var.getMessagesController().M0(Long.valueOf(-lp2Var.b));
            lp2Var.showDialog(new ep2(lp2Var.getParentActivity(), chat, lp2Var.b, new yy1(lp2Var, chat, (byte) 8)));
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new je0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new jp2(this, (byte) 0));
        n35 n35Var = new n35();
        n35Var.a(getThemedColor(svb.d6));
        this.a = n35Var;
        nm0 nm0Var = new nm0(n35Var, n35Var, n35Var);
        this.actionBar.setBackground(null);
        this.actionBar.T(nm0Var, c2e.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        qwb.h(svb.a7, null, frameLayout);
        kp2 kp2Var = new kp2(context, this.resourceProvider);
        this.h = kp2Var;
        kp2Var.setTitle(fg6.M0(2131751805, null));
        kp2 kp2Var2 = this.h;
        if (this.d != null) {
            i = 2131751891;
        } else if (se2.V(this.c)) {
            i = 2131751890;
        } else {
            i = 2131751889;
        }
        kp2Var2.setSubtitle(fg6.M0(i, null));
        this.h.setTag(-33024);
        TLRPC.User user = this.d;
        if (user != null) {
            this.h.a.g(user, new uc0(0, this.d));
        } else {
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.h.a.g(chat, new uc0(this.c));
            }
        }
        mhc mhcVar = new mhc(this, new gp2(this, (byte) 0), new hp2(this), new p32(this, (byte) 27));
        this.f = mhcVar;
        mhcVar.setClipToPadding(false);
        mhc mhcVar2 = this.f;
        hhc hhcVar = mhcVar2.h3;
        hhcVar.r = false;
        hhcVar.s = true;
        mhcVar2.y1();
        this.e.addView(this.f, n0f.c(-1.0f, -1));
        this.e.addView(this.actionBar, n0f.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == yt7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View I1 = this.f.I1((int) (j ^ (j >>> 32)));
            if (I1 instanceof c29) {
                c29 c29Var = (c29) I1;
                ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                c29Var.setSubLabel(fg6.G(i3, "Chats", new Object[0]));
                return;
            }
            this.f.h3.O(false);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("dialog_id", 0L);
        this.c = getMessagesController().M0(Long.valueOf(-this.b));
        this.d = getMessagesController().X1(Long.valueOf(this.b));
        this.n = getMessagesController().K4;
        qh7 messagesController = getMessagesController();
        og2 og2Var = new og2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new TL_communities.TL_communities_getJoinedCommunities(), new sc((byte) 0), new ff7(messagesController, og2Var, (byte) 0)), i);
        yt7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zfa zfaVar = new zfa(notificationCenter, this);
        zfaVar.b(yt7.V);
        this.r = zfaVar;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        zfa zfaVar = this.r;
        if (zfaVar != null) {
            zfaVar.a();
            this.r = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        this.f.setPadding(0, i2, 0, i4);
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            n35 n35Var = this.a;
            if (n35Var != null) {
                n35Var.a(getThemedColor(svb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
