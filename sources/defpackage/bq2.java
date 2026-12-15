package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class bq2 extends e implements ov7 {
    public j55 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public yjc f;
    public aq2 h;
    public ArrayList n;
    public q9d r;

    public final void a0(String str, boolean z) {
        if (!bf2.T(this.c) && this.d == null) {
            de deVar = new de(3, null, getParentActivity());
            deVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new ug(this, deVar, str, z, (byte) 2), null);
            return;
        }
        mj7 messagesController = getMessagesController();
        long j = this.b;
        xp2 xp2Var = new xp2(this, (byte) 1);
        messagesController.getClass();
        TL_communities.TL_communities_create tL_communities_create = new TL_communities.TL_communities_create();
        tL_communities_create.title = str;
        tL_communities_create.peer = messagesController.j1(j);
        tL_communities_create.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_communities_create, new tc((byte) 0), new hy4(xp2Var, (byte) 20));
    }

    public final void b0(long j, boolean z) {
        if (!bf2.T(this.c) && this.d == null) {
            de deVar = new de(3, null, getParentActivity());
            deVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new zp2(this, deVar, j, z, (byte) 0), null);
            return;
        }
        int i = this.currentAccount;
        long j2 = -this.b;
        mj7.s1(i).Z2(-j2, j, false, z, new tz(this, j2, (byte) 1));
    }

    public final void c0(iic iicVar) {
        bq2 bq2Var;
        if (iicVar.d == 1) {
            bq2Var = this;
            dk.O(getParentActivity(), bq2Var, ii6.M0(2131751865, null), null, ii6.M0(2131751866, null), null, Integer.MAX_VALUE, ii6.M0(2131751712, null), this.resourceProvider, new yp2(this));
        } else {
            bq2Var = this;
        }
        Object obj = iicVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            bq2Var.getMessagesController().M0(Long.valueOf(-bq2Var.b));
            bq2Var.showDialog(new vp2(bq2Var.getParentActivity(), chat, bq2Var.b, new ux1(bq2Var, chat, (byte) 9)));
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new pe0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 1));
        j55 j55Var = new j55();
        j55Var.a(getThemedColor(eyb.X5));
        this.a = j55Var;
        tm0 tm0Var = new tm0(j55Var, j55Var, j55Var);
        this.actionBar.setBackground(null);
        this.actionBar.T(tm0Var, s4e.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        gzb.h(eyb.U6, null, frameLayout);
        aq2 aq2Var = new aq2(context, this.resourceProvider);
        this.h = aq2Var;
        aq2Var.setTitle(ii6.M0(2131751806, null));
        aq2 aq2Var2 = this.h;
        if (this.d != null) {
            i = 2131751892;
        } else if (bf2.V(this.c)) {
            i = 2131751891;
        } else {
            i = 2131751890;
        }
        aq2Var2.setSubtitle(ii6.M0(i, null));
        this.h.setTag(-33024);
        TLRPC.User user = this.d;
        if (user != null) {
            this.h.a.g(user, new ad0(0, this.d));
        } else {
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.h.a.g(chat, new ad0(this.c));
            }
        }
        yjc yjcVar = new yjc(this, new xp2(this, (byte) 0), new yp2(this), new p32(this, (byte) 27));
        this.f = yjcVar;
        yjcVar.setClipToPadding(false);
        yjc yjcVar2 = this.f;
        tjc tjcVar = yjcVar2.h3;
        tjcVar.r = false;
        tjcVar.s = true;
        yjcVar2.y1();
        this.e.addView(this.f, j3f.c(-1.0f, -1));
        this.e.addView(this.actionBar, j3f.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == sv7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View I1 = this.f.I1((int) (j ^ (j >>> 32)));
            if (I1 instanceof h49) {
                h49 h49Var = (h49) I1;
                ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                h49Var.setSubLabel(ii6.G(i3, "Chats", new Object[0]));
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
        mj7 messagesController = getMessagesController();
        ah2 ah2Var = new ah2(this, (byte) 27);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new TL_communities.TL_communities_getJoinedCommunities(), new tc((byte) 0), new xg2(messagesController, ah2Var, (byte) 29)), i);
        sv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        q9d q9dVar = new q9d(notificationCenter, this);
        q9dVar.b(sv7.V);
        this.r = q9dVar;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        q9d q9dVar = this.r;
        if (q9dVar != null) {
            q9dVar.a();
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
            j55 j55Var = this.a;
            if (j55Var != null) {
                j55Var.a(getThemedColor(eyb.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
