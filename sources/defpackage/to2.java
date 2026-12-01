package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class to2 extends e implements kr7 {
    public d25 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public vec f;
    public so2 h;
    public ArrayList n;
    public sda r;

    public final void Z(String str, boolean z) {
        if (!ae2.T(this.c) && this.d == null) {
            hd hdVar = new hd(3, null, getParentActivity());
            hdVar.q(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new zf(this, hdVar, str, z, (byte) 2), null);
            return;
        }
        fg7 messagesController = getMessagesController();
        long j = this.b;
        oo2 oo2Var = new oo2(this, (byte) 1);
        messagesController.getClass();
        TL_communities.TL_communities_create tL_communities_create = new TL_communities.TL_communities_create();
        tL_communities_create.title = str;
        tL_communities_create.peer = messagesController.j1(j);
        tL_communities_create.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_communities_create, new hc((byte) 0), new ew4(oo2Var, (byte) 20));
    }

    public final void a0(long j, boolean z) {
        if (!ae2.T(this.c) && this.d == null) {
            hd hdVar = new hd(3, null, getParentActivity());
            hdVar.q(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new qo2(this, hdVar, j, z, (byte) 0), null);
            return;
        }
        int i = this.currentAccount;
        long j2 = -this.b;
        fg7.s1(i).Z2(-j2, j, false, z, new vy(this, j2, (byte) 1));
    }

    public final void b0(hdc hdcVar) {
        to2 to2Var;
        if (hdcVar.d == 1) {
            to2Var = this;
            ij.O(getParentActivity(), to2Var, ue6.M0(2131751863, null), null, ue6.M0(2131751864, null), null, Integer.MAX_VALUE, ue6.M0(2131751710, null), this.resourceProvider, new po2(this));
        } else {
            to2Var = this;
        }
        Object obj = hdcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            to2Var.getMessagesController().M0(Long.valueOf(-to2Var.b));
            to2Var.showDialog(new mo2(to2Var.getParentActivity(), chat, to2Var.b, new gy1(to2Var, chat, (byte) 8)));
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new qd0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 0));
        d25 d25Var = new d25();
        d25Var.a(getThemedColor(etb.d6));
        this.a = d25Var;
        wl0 wl0Var = new wl0(d25Var, d25Var, d25Var);
        this.actionBar.setBackground(null);
        this.actionBar.T(wl0Var, izd.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        cub.h(etb.a7, null, frameLayout);
        so2 so2Var = new so2(context, this.resourceProvider);
        this.h = so2Var;
        so2Var.setTitle(ue6.M0(2131751804, null));
        so2 so2Var2 = this.h;
        if (this.d != null) {
            i = 2131751890;
        } else if (ae2.V(this.c)) {
            i = 2131751889;
        } else {
            i = 2131751888;
        }
        so2Var2.setSubtitle(ue6.M0(i, null));
        this.h.setTag(-33024);
        TLRPC.User user = this.d;
        if (user != null) {
            this.h.a.g(user, new bc0(0, this.d));
        } else {
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.h.a.g(chat, new bc0(this.c));
            }
        }
        vec vecVar = new vec(this, new oo2(this, (byte) 0), new po2(this), new x22(this, (byte) 27));
        this.f = vecVar;
        vecVar.setClipToPadding(false);
        vec vecVar2 = this.f;
        qec qecVar = vecVar2.g3;
        qecVar.r = false;
        qecVar.s = true;
        vecVar2.x1();
        this.e.addView(this.f, vxe.c(-1.0f, -1));
        this.e.addView(this.actionBar, vxe.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == or7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View H1 = this.f.H1((int) (j ^ (j >>> 32)));
            if (H1 instanceof uz8) {
                uz8 uz8Var = (uz8) H1;
                ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                uz8Var.setSubLabel(ue6.G(i3, "Chats", new Object[0]));
                return;
            }
            this.f.g3.O(false);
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
        this.n = getMessagesController().G4;
        fg7 messagesController = getMessagesController();
        wf2 wf2Var = new wf2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new TL_communities.TL_communities_getJoinedCommunities(), new hc((byte) 0), new td7(messagesController, wf2Var, (byte) 0)), i);
        or7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        sda sdaVar = new sda(notificationCenter, this);
        sdaVar.b(or7.T);
        this.r = sdaVar;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        sda sdaVar = this.r;
        if (sdaVar != null) {
            sdaVar.a();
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
            d25 d25Var = this.a;
            if (d25Var != null) {
                d25Var.a(getThemedColor(etb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
