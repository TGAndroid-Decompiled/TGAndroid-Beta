package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class gp2 extends e implements as7 {
    public y25 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public qfc f;
    public fp2 h;
    public ArrayList n;
    public hea r;

    public final void Z(String str, boolean z) {
        if (!ne2.T(this.c) && this.d == null) {
            pd pdVar = new pd(3, null, getParentActivity());
            pdVar.q(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new hg(this, pdVar, str, z, (byte) 2), null);
            return;
        }
        zg7 messagesController = getMessagesController();
        long j = this.b;
        bp2 bp2Var = new bp2(this, (byte) 1);
        messagesController.getClass();
        TL_communities.TL_communities_create tL_communities_create = new TL_communities.TL_communities_create();
        tL_communities_create.title = str;
        tL_communities_create.peer = messagesController.j1(j);
        tL_communities_create.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_communities_create, new pc((byte) 0), new zw4(bp2Var, (byte) 20));
    }

    public final void a0(long j, boolean z) {
        if (!ne2.T(this.c) && this.d == null) {
            pd pdVar = new pd(3, null, getParentActivity());
            pdVar.q(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new dp2(this, pdVar, j, z, (byte) 0), null);
            return;
        }
        int i = this.currentAccount;
        long j2 = -this.b;
        zg7.s1(i).Y2(-j2, j, false, z, new iz(this, j2, (byte) 1));
    }

    public final void b0(cec cecVar) {
        gp2 gp2Var;
        if (cecVar.d == 1) {
            gp2Var = this;
            qj.O(getParentActivity(), gp2Var, pf6.M0(2131751863, null), null, pf6.M0(2131751864, null), null, Integer.MAX_VALUE, pf6.M0(2131751710, null), this.resourceProvider, new cp2(this));
        } else {
            gp2Var = this;
        }
        Object obj = cecVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            gp2Var.getMessagesController().M0(Long.valueOf(-gp2Var.b));
            gp2Var.showDialog(new zo2(gp2Var.getParentActivity(), chat, gp2Var.b, new ty1(gp2Var, chat, (byte) 8)));
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new de0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 0));
        y25 y25Var = new y25();
        y25Var.a(getThemedColor(xtb.d6));
        this.a = y25Var;
        im0 im0Var = new im0(y25Var, y25Var, y25Var);
        this.actionBar.setBackground(null);
        this.actionBar.T(im0Var, i0e.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        vub.h(xtb.a7, null, frameLayout);
        fp2 fp2Var = new fp2(context, this.resourceProvider);
        this.h = fp2Var;
        fp2Var.setTitle(pf6.M0(2131751804, null));
        fp2 fp2Var2 = this.h;
        if (this.d != null) {
            i = 2131751890;
        } else if (ne2.V(this.c)) {
            i = 2131751889;
        } else {
            i = 2131751888;
        }
        fp2Var2.setSubtitle(pf6.M0(i, null));
        this.h.setTag(-33024);
        TLRPC.User user = this.d;
        if (user != null) {
            this.h.a.g(user, new oc0(0, this.d));
        } else {
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.h.a.g(chat, new oc0(this.c));
            }
        }
        qfc qfcVar = new qfc(this, new bp2(this, (byte) 0), new cp2(this), new k32(this, (byte) 27));
        this.f = qfcVar;
        qfcVar.setClipToPadding(false);
        qfc qfcVar2 = this.f;
        lfc lfcVar = qfcVar2.g3;
        lfcVar.r = false;
        lfcVar.s = true;
        qfcVar2.y1();
        this.e.addView(this.f, tye.c(-1.0f, -1));
        this.e.addView(this.actionBar, tye.e(-1, -2, 48));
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
            if (I1 instanceof l09) {
                l09 l09Var = (l09) I1;
                ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                l09Var.setSubLabel(pf6.G(i3, "Chats", new Object[0]));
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
        zg7 messagesController = getMessagesController();
        jg2 jg2Var = new jg2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new TL_communities.TL_communities_getJoinedCommunities(), new pc((byte) 0), new me7(messagesController, jg2Var, (byte) 0)), i);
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
            y25 y25Var = this.a;
            if (y25Var != null) {
                y25Var.a(getThemedColor(xtb.d6));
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
