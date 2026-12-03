package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class hp2 extends e implements as7 {
    public z25 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public qfc f;
    public gp2 h;
    public ArrayList n;
    public hea r;

    public final void Z(String str, boolean z) {
        if (!oe2.T(this.c) && this.d == null) {
            qd qdVar = new qd(3, null, getParentActivity());
            qdVar.q(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new ig(this, qdVar, str, z, (byte) 2), null);
            return;
        }
        ah7 messagesController = getMessagesController();
        long j = this.b;
        cp2 cp2Var = new cp2(this, (byte) 1);
        messagesController.getClass();
        TL_communities.TL_communities_create tL_communities_create = new TL_communities.TL_communities_create();
        tL_communities_create.title = str;
        tL_communities_create.peer = messagesController.j1(j);
        tL_communities_create.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_communities_create, new qc((byte) 0), new ax4(cp2Var, (byte) 20));
    }

    public final void a0(long j, boolean z) {
        if (!oe2.T(this.c) && this.d == null) {
            qd qdVar = new qd(3, null, getParentActivity());
            qdVar.q(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new ep2(this, qdVar, j, z, (byte) 0), null);
            return;
        }
        int i = this.currentAccount;
        long j2 = -this.b;
        ah7.s1(i).Z2(-j2, j, false, z, new jz(this, j2, (byte) 1));
    }

    public final void b0(cec cecVar) {
        hp2 hp2Var;
        if (cecVar.d == 1) {
            hp2Var = this;
            rj.O(getParentActivity(), hp2Var, qf6.M0(2131751863, null), null, qf6.M0(2131751864, null), null, Integer.MAX_VALUE, qf6.M0(2131751710, null), this.resourceProvider, new dp2(this));
        } else {
            hp2Var = this;
        }
        Object obj = cecVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            hp2Var.getMessagesController().M0(Long.valueOf(-hp2Var.b));
            hp2Var.showDialog(new ap2(hp2Var.getParentActivity(), chat, hp2Var.b, new uy1(hp2Var, chat, (byte) 8)));
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new ee0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 0));
        z25 z25Var = new z25();
        z25Var.a(getThemedColor(wtb.d6));
        this.a = z25Var;
        jm0 jm0Var = new jm0(z25Var, z25Var, z25Var);
        this.actionBar.setBackground(null);
        this.actionBar.T(jm0Var, h0e.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        uub.h(wtb.a7, null, frameLayout);
        gp2 gp2Var = new gp2(context, this.resourceProvider);
        this.h = gp2Var;
        gp2Var.setTitle(qf6.M0(2131751804, null));
        gp2 gp2Var2 = this.h;
        if (this.d != null) {
            i = 2131751890;
        } else if (oe2.V(this.c)) {
            i = 2131751889;
        } else {
            i = 2131751888;
        }
        gp2Var2.setSubtitle(qf6.M0(i, null));
        this.h.setTag(-33024);
        TLRPC.User user = this.d;
        if (user != null) {
            this.h.a.g(user, new pc0(0, this.d));
        } else {
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.h.a.g(chat, new pc0(this.c));
            }
        }
        qfc qfcVar = new qfc(this, new cp2(this, (byte) 0), new dp2(this), new l32(this, (byte) 27));
        this.f = qfcVar;
        qfcVar.setClipToPadding(false);
        qfc qfcVar2 = this.f;
        lfc lfcVar = qfcVar2.g3;
        lfcVar.r = false;
        lfcVar.s = true;
        qfcVar2.y1();
        this.e.addView(this.f, sye.c(-1.0f, -1));
        this.e.addView(this.actionBar, sye.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == es7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View I1 = this.f.I1((int) (j ^ (j >>> 32)));
            if (I1 instanceof m09) {
                m09 m09Var = (m09) I1;
                ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                m09Var.setSubLabel(qf6.G(i3, "Chats", new Object[0]));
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
        this.n = getMessagesController().I4;
        ah7 messagesController = getMessagesController();
        kg2 kg2Var = new kg2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new TL_communities.TL_communities_getJoinedCommunities(), new qc((byte) 0), new ne7(messagesController, kg2Var, (byte) 0)), i);
        es7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        hea heaVar = new hea(notificationCenter, this);
        heaVar.b(es7.T);
        this.r = heaVar;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        hea heaVar = this.r;
        if (heaVar != null) {
            heaVar.a();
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
            z25 z25Var = this.a;
            if (z25Var != null) {
                z25Var.a(getThemedColor(wtb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
