package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class gp2 extends e implements zr7 {
    public x25 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public pfc f;
    public fp2 h;
    public ArrayList n;
    public gea r;

    public final void Z(String str, boolean z) {
        if (!ne2.T(this.c) && this.d == null) {
            pd pdVar = new pd(3, null, getParentActivity());
            pdVar.q(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new hg(this, pdVar, str, z, (byte) 2), null);
            return;
        }
        yg7 messagesController = getMessagesController();
        long j = this.b;
        bp2 bp2Var = new bp2(this, (byte) 1);
        messagesController.getClass();
        TL_communities.TL_communities_create tL_communities_create = new TL_communities.TL_communities_create();
        tL_communities_create.title = str;
        tL_communities_create.peer = messagesController.j1(j);
        tL_communities_create.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_communities_create, new pc((byte) 0), new yw4(bp2Var, (byte) 20));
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
        yg7.s1(i).Y2(-j2, j, false, z, new iz(this, j2, (byte) 1));
    }

    public final void b0(bec becVar) {
        gp2 gp2Var;
        if (becVar.d == 1) {
            gp2Var = this;
            qj.O(getParentActivity(), gp2Var, of6.M0(2131751863, null), null, of6.M0(2131751864, null), null, Integer.MAX_VALUE, of6.M0(2131751710, null), this.resourceProvider, new cp2(this));
        } else {
            gp2Var = this;
        }
        Object obj = becVar.H;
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
        x25 x25Var = new x25();
        x25Var.a(getThemedColor(wtb.d6));
        this.a = x25Var;
        im0 im0Var = new im0(x25Var, x25Var, x25Var);
        this.actionBar.setBackground(null);
        this.actionBar.T(im0Var, h0e.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        uub.h(wtb.a7, null, frameLayout);
        fp2 fp2Var = new fp2(context, this.resourceProvider);
        this.h = fp2Var;
        fp2Var.setTitle(of6.M0(2131751804, null));
        fp2 fp2Var2 = this.h;
        if (this.d != null) {
            i = 2131751890;
        } else if (ne2.V(this.c)) {
            i = 2131751889;
        } else {
            i = 2131751888;
        }
        fp2Var2.setSubtitle(of6.M0(i, null));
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
        pfc pfcVar = new pfc(this, new bp2(this, (byte) 0), new cp2(this), new k32(this, (byte) 27));
        this.f = pfcVar;
        pfcVar.setClipToPadding(false);
        pfc pfcVar2 = this.f;
        kfc kfcVar = pfcVar2.g3;
        kfcVar.r = false;
        kfcVar.s = true;
        pfcVar2.y1();
        this.e.addView(this.f, sye.c(-1.0f, -1));
        this.e.addView(this.actionBar, sye.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == ds7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View I1 = this.f.I1((int) (j ^ (j >>> 32)));
            if (I1 instanceof k09) {
                k09 k09Var = (k09) I1;
                ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                k09Var.setSubLabel(of6.G(i3, "Chats", new Object[0]));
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
        yg7 messagesController = getMessagesController();
        jg2 jg2Var = new jg2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new TL_communities.TL_communities_getJoinedCommunities(), new pc((byte) 0), new le7(messagesController, jg2Var, (byte) 0)), i);
        ds7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        gea geaVar = new gea(notificationCenter, this);
        geaVar.b(ds7.T);
        this.r = geaVar;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        gea geaVar = this.r;
        if (geaVar != null) {
            geaVar.a();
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
            x25 x25Var = this.a;
            if (x25Var != null) {
                x25Var.a(getThemedColor(wtb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
