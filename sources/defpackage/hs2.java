package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tlgen.TLMethod_communities_create;
import org.telegram.tlgen.TLMethod_communities_getJoinedCommunities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class hs2 extends e implements r28 {
    public fb5 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public ptc f;
    public gs2 h;
    public ArrayList n;
    public qqa r;

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new ag0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 1));
        fb5 fb5Var = new fb5();
        fb5Var.a(getThemedColor(d7c.X5));
        this.a = fb5Var;
        jo0 jo0Var = new jo0(fb5Var, fb5Var, fb5Var);
        this.actionBar.setBackground(null);
        this.actionBar.U(jo0Var, che.p(this.resourceProvider), false);
        this.actionBar.U0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        f8c.h(d7c.U6, null, frameLayout);
        gs2 gs2Var = new gs2(context, this.resourceProvider);
        this.h = gs2Var;
        gs2Var.setTitle(uo6.M0(2131751770, null));
        gs2 gs2Var2 = this.h;
        if (this.d != null) {
            i = 2131751856;
        } else if (fh2.V(this.c)) {
            i = 2131751855;
        } else {
            i = 2131751854;
        }
        gs2Var2.setSubtitle(uo6.M0(i, null));
        this.h.setTag(-33024);
        TLRPC.User user = this.d;
        if (user != null) {
            this.h.a.g(user, new le0(0, this.d));
        } else {
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.h.a.g(chat, new le0(this.c));
            }
        }
        ptc ptcVar = new ptc(this, new cs2(this, (byte) 0), new ds2(this), new es2(this, (byte) 0));
        this.f = ptcVar;
        ptcVar.setClipToPadding(false);
        ptc ptcVar2 = this.f;
        jtc jtcVar = ptcVar2.j3;
        jtcVar.r = false;
        jtcVar.s = true;
        ptcVar2.z1();
        this.e.addView(this.f, eff.c(-1.0f, -1));
        this.e.addView(this.actionBar, eff.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == v28.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View K1 = this.f.K1((int) (j ^ (j >>> 32)));
            if (K1 instanceof ub9) {
                ub9 ub9Var = (ub9) K1;
                ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                ub9Var.setSubLabel(uo6.G(i3, "Chats", new Object[0]));
                return;
            }
            this.f.j3.O(false);
        }
    }

    public final void g0(String str, boolean z) {
        if (!fh2.T(this.c) && this.d == null) {
            ef efVar = new ef(3, null, getParentActivity());
            efVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new vh(this, efVar, str, z, (byte) 2), null);
            return;
        }
        cq7 messagesController = getMessagesController();
        long j = this.b;
        cs2 cs2Var = new cs2(this, (byte) 1);
        messagesController.getClass();
        TLMethod_communities_create tLMethod_communities_create = new TLMethod_communities_create();
        tLMethod_communities_create.title = str;
        tLMethod_communities_create.peer = messagesController.n1(j);
        tLMethod_communities_create.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod_communities_create, new oc((byte) 0), new m35(cs2Var, (byte) 20));
    }

    public final void h0(long j, boolean z) {
        if (!fh2.T(this.c) && this.d == null) {
            ef efVar = new ef(3, null, getParentActivity());
            efVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new fs2(this, efVar, j, z, (byte) 0), null);
            return;
        }
        int i = this.currentAccount;
        long j2 = -this.b;
        cq7.w1(i).d3(-j2, j, false, z, new a10(this, j2, (byte) 1));
    }

    public final void i0(yrc yrcVar) {
        hs2 hs2Var;
        if (yrcVar.d == 1) {
            hs2Var = this;
            el.O(getParentActivity(), hs2Var, uo6.M0(2131751829, null), null, uo6.M0(2131751830, null), null, Integer.MAX_VALUE, uo6.M0(2131751676, null), this.resourceProvider, new ds2(this));
        } else {
            hs2Var = this;
        }
        Object obj = yrcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            hs2Var.getMessagesController().O0(Long.valueOf(-hs2Var.b));
            hs2Var.showDialog(new as2(hs2Var.getParentActivity(), chat, hs2Var.b, new uw1(hs2Var, chat, (byte) 10)));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("dialog_id", 0L);
        this.c = getMessagesController().O0(Long.valueOf(-this.b));
        this.d = getMessagesController().b2(Long.valueOf(this.b));
        this.n = getMessagesController().O4;
        cq7 messagesController = getMessagesController();
        fj2 fj2Var = new fj2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new TLMethod_communities_getJoinedCommunities(), new oc((byte) 0), new ym7(messagesController, fj2Var, (byte) 1)), i);
        v28 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        qqa qqaVar = new qqa(notificationCenter, this);
        qqaVar.b(v28.V);
        this.r = qqaVar;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        qqa qqaVar = this.r;
        if (qqaVar != null) {
            qqaVar.a();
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
            fb5 fb5Var = this.a;
            if (fb5Var != null) {
                fb5Var.a(getThemedColor(d7c.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
