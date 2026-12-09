package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class qp2 extends e implements zu7 {
    public s45 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public gic f;
    public pp2 h;
    public ArrayList n;
    public t7d r;

    public final void Z(String str, boolean z) {
        if (!we2.T(this.c) && this.d == null) {
            de deVar = new de(3, null, getParentActivity());
            deVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new ug(this, deVar, str, z, (byte) 2), null);
            return;
        }
        xi7 messagesController = getMessagesController();
        long j = this.b;
        lp2 lp2Var = new lp2(this, (byte) 1);
        messagesController.getClass();
        TL_communities.TL_communities_create tL_communities_create = new TL_communities.TL_communities_create();
        tL_communities_create.title = str;
        tL_communities_create.peer = messagesController.j1(j);
        tL_communities_create.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_communities_create, new tc((byte) 0), new sx4(lp2Var, (byte) 20));
    }

    public final void a0(long j, boolean z) {
        if (!we2.T(this.c) && this.d == null) {
            de deVar = new de(3, null, getParentActivity());
            deVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new np2(this, deVar, j, z, (byte) 0), null);
            return;
        }
        int i = this.currentAccount;
        long j2 = -this.b;
        xi7.s1(i).Z2(-j2, j, false, z, new uz(this, j2, (byte) 1));
    }

    public final void b0(sgc sgcVar) {
        qp2 qp2Var;
        if (sgcVar.d == 1) {
            qp2Var = this;
            dk.O(getParentActivity(), qp2Var, kh6.M0(2131751864, null), null, kh6.M0(2131751865, null), null, Integer.MAX_VALUE, kh6.M0(2131751711, null), this.resourceProvider, new mp2(this));
        } else {
            qp2Var = this;
        }
        Object obj = sgcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            qp2Var.getMessagesController().M0(Long.valueOf(-qp2Var.b));
            qp2Var.showDialog(new jp2(qp2Var.getParentActivity(), chat, qp2Var.b, new xx1(qp2Var, chat, (byte) 9)));
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new oe0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 0));
        s45 s45Var = new s45();
        s45Var.a(getThemedColor(nwb.d6));
        this.a = s45Var;
        sm0 sm0Var = new sm0(s45Var, s45Var, s45Var);
        this.actionBar.setBackground(null);
        this.actionBar.T(sm0Var, v2e.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        lxb.h(nwb.a7, null, frameLayout);
        pp2 pp2Var = new pp2(context, this.resourceProvider);
        this.h = pp2Var;
        pp2Var.setTitle(kh6.M0(2131751805, null));
        pp2 pp2Var2 = this.h;
        if (this.d != null) {
            i = 2131751891;
        } else if (we2.V(this.c)) {
            i = 2131751890;
        } else {
            i = 2131751889;
        }
        pp2Var2.setSubtitle(kh6.M0(i, null));
        this.h.setTag(-33024);
        TLRPC.User user = this.d;
        if (user != null) {
            this.h.a.g(user, new zc0(0, this.d));
        } else {
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.h.a.g(chat, new zc0(this.c));
            }
        }
        gic gicVar = new gic(this, new lp2(this, (byte) 0), new mp2(this), new t32(this, (byte) 27));
        this.f = gicVar;
        gicVar.setClipToPadding(false);
        gic gicVar2 = this.f;
        bic bicVar = gicVar2.h3;
        bicVar.r = false;
        bicVar.s = true;
        gicVar2.y1();
        this.e.addView(this.f, k1f.c(-1.0f, -1));
        this.e.addView(this.actionBar, k1f.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == dv7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View I1 = this.f.I1((int) (j ^ (j >>> 32)));
            if (I1 instanceof m39) {
                m39 m39Var = (m39) I1;
                ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                m39Var.setSubLabel(kh6.G(i3, "Chats", new Object[0]));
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
        xi7 messagesController = getMessagesController();
        sg2 sg2Var = new sg2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new TL_communities.TL_communities_getJoinedCommunities(), new tc((byte) 0), new lg7(messagesController, sg2Var, (byte) 0)), i);
        dv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        t7d t7dVar = new t7d(notificationCenter, this);
        t7dVar.b(dv7.V);
        this.r = t7dVar;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        t7d t7dVar = this.r;
        if (t7dVar != null) {
            t7dVar.a();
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
            s45 s45Var = this.a;
            if (s45Var != null) {
                s45Var.a(getThemedColor(nwb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
