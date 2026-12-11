package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class pp2 extends e implements nu7 {
    public s45 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public whc f;
    public op2 h;
    public ArrayList n;
    public k7d r;

    public final void a0(String str, boolean z) {
        if (!ve2.T(this.c) && this.d == null) {
            ce ceVar = new ce(3, null, getParentActivity());
            ceVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new tg(this, ceVar, str, z, (byte) 2), null);
            return;
        }
        li7 messagesController = getMessagesController();
        long j = this.b;
        lp2 lp2Var = new lp2(this, (byte) 1);
        messagesController.getClass();
        TL_communities.TL_communities_create tL_communities_create = new TL_communities.TL_communities_create();
        tL_communities_create.title = str;
        tL_communities_create.peer = messagesController.j1(j);
        tL_communities_create.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_communities_create, new sc((byte) 0), new qx4(lp2Var, (byte) 20));
    }

    public final void b0(long j, boolean z) {
        if (!ve2.T(this.c) && this.d == null) {
            ce ceVar = new ce(3, null, getParentActivity());
            ceVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new np2(this, ceVar, j, z, (byte) 0), null);
            return;
        }
        int i = this.currentAccount;
        long j2 = -this.b;
        li7.s1(i).Z2(-j2, j, false, z, new sz(this, j2, (byte) 1));
    }

    public final void c0(ggc ggcVar) {
        pp2 pp2Var;
        if (ggcVar.d == 1) {
            pp2Var = this;
            ck.O(getParentActivity(), pp2Var, jh6.M0(2131751865, null), null, jh6.M0(2131751866, null), null, Integer.MAX_VALUE, jh6.M0(2131751712, null), this.resourceProvider, new mp2(this));
        } else {
            pp2Var = this;
        }
        Object obj = ggcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            pp2Var.getMessagesController().M0(Long.valueOf(-pp2Var.b));
            pp2Var.showDialog(new jp2(pp2Var.getParentActivity(), chat, pp2Var.b, new tx1(pp2Var, chat, (byte) 9)));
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
        this.actionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 1));
        s45 s45Var = new s45();
        s45Var.a(getThemedColor(jwb.d6));
        this.a = s45Var;
        tm0 tm0Var = new tm0(s45Var, s45Var, s45Var);
        this.actionBar.setBackground(null);
        this.actionBar.T(tm0Var, o2e.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        hxb.h(jwb.a7, null, frameLayout);
        op2 op2Var = new op2(context, this.resourceProvider);
        this.h = op2Var;
        op2Var.setTitle(jh6.M0(2131751806, null));
        op2 op2Var2 = this.h;
        if (this.d != null) {
            i = 2131751892;
        } else if (ve2.V(this.c)) {
            i = 2131751891;
        } else {
            i = 2131751890;
        }
        op2Var2.setSubtitle(jh6.M0(i, null));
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
        whc whcVar = new whc(this, new lp2(this, (byte) 0), new mp2(this), new p32(this, (byte) 27));
        this.f = whcVar;
        whcVar.setClipToPadding(false);
        whc whcVar2 = this.f;
        rhc rhcVar = whcVar2.h3;
        rhcVar.r = false;
        rhcVar.s = true;
        whcVar2.y1();
        this.e.addView(this.f, b1f.c(-1.0f, -1));
        this.e.addView(this.actionBar, b1f.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == ru7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View I1 = this.f.I1((int) (j ^ (j >>> 32)));
            if (I1 instanceof b39) {
                b39 b39Var = (b39) I1;
                ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                b39Var.setSubLabel(jh6.G(i3, "Chats", new Object[0]));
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
        li7 messagesController = getMessagesController();
        rg2 rg2Var = new rg2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new TL_communities.TL_communities_getJoinedCommunities(), new sc((byte) 0), new yf7(messagesController, rg2Var, (byte) 0)), i);
        ru7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        k7d k7dVar = new k7d(notificationCenter, this);
        k7dVar.b(ru7.V);
        this.r = k7dVar;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        k7d k7dVar = this.r;
        if (k7dVar != null) {
            k7dVar.a();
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
                s45Var.a(getThemedColor(jwb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
