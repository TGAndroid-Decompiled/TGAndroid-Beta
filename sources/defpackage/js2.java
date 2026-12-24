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
public final class js2 extends e implements f38 {
    public hb5 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public yuc f;
    public is2 h;
    public ArrayList n;
    public qra r;

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new ag0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 1));
        hb5 hb5Var = new hb5();
        hb5Var.a(getThemedColor(l8c.X5));
        this.a = hb5Var;
        ko0 ko0Var = new ko0(hb5Var, hb5Var, hb5Var);
        this.actionBar.setBackground(null);
        this.actionBar.T(ko0Var, fie.p(this.resourceProvider), false);
        this.actionBar.U0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        n9c.h(l8c.U6, null, frameLayout);
        is2 is2Var = new is2(context, this.resourceProvider);
        this.h = is2Var;
        is2Var.setTitle(xo6.M0(2131751770, null));
        is2 is2Var2 = this.h;
        if (this.d != null) {
            i = 2131751856;
        } else if (hh2.V(this.c)) {
            i = 2131751855;
        } else {
            i = 2131751854;
        }
        is2Var2.setSubtitle(xo6.M0(i, null));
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
        yuc yucVar = new yuc(this, new es2(this, (byte) 0), new fs2(this), new gs2(this, (byte) 0));
        this.f = yucVar;
        yucVar.setClipToPadding(false);
        yuc yucVar2 = this.f;
        suc sucVar = yucVar2.j3;
        sucVar.r = false;
        sucVar.s = true;
        yucVar2.z1();
        this.e.addView(this.f, mgf.c(-1.0f, -1));
        this.e.addView(this.actionBar, mgf.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == j38.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View J1 = this.f.J1((int) (j ^ (j >>> 32)));
            if (J1 instanceof tc9) {
                tc9 tc9Var = (tc9) J1;
                ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                tc9Var.setSubLabel(xo6.G(i3, "Chats", new Object[0]));
                return;
            }
            this.f.j3.O(false);
        }
    }

    public final void g0(String str, boolean z) {
        if (!hh2.T(this.c) && this.d == null) {
            ef efVar = new ef(3, null, getParentActivity());
            efVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new vh(this, efVar, str, z, (byte) 2), null);
            return;
        }
        pq7 messagesController = getMessagesController();
        long j = this.b;
        es2 es2Var = new es2(this, (byte) 1);
        messagesController.getClass();
        TLMethod_communities_create tLMethod_communities_create = new TLMethod_communities_create();
        tLMethod_communities_create.title = str;
        tLMethod_communities_create.peer = messagesController.m1(j);
        tLMethod_communities_create.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod_communities_create, new oc((byte) 0), new o35(es2Var, (byte) 20));
    }

    public final void h0(long j, boolean z) {
        if (!hh2.T(this.c) && this.d == null) {
            ef efVar = new ef(3, null, getParentActivity());
            efVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new hs2(this, efVar, j, z, (byte) 0), null);
            return;
        }
        int i = this.currentAccount;
        long j2 = -this.b;
        pq7.v1(i).c3(-j2, j, false, z, new a10(this, j2, (byte) 1));
    }

    public final void i0(htc htcVar) {
        js2 js2Var;
        if (htcVar.d == 1) {
            js2Var = this;
            el.O(getParentActivity(), js2Var, xo6.M0(2131751829, null), null, xo6.M0(2131751830, null), null, Integer.MAX_VALUE, xo6.M0(2131751676, null), this.resourceProvider, new fs2(this));
        } else {
            js2Var = this;
        }
        Object obj = htcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            js2Var.getMessagesController().N0(Long.valueOf(-js2Var.b));
            js2Var.showDialog(new cs2(js2Var.getParentActivity(), chat, js2Var.b, new ww1(js2Var, chat, (byte) 10)));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("dialog_id", 0L);
        this.c = getMessagesController().N0(Long.valueOf(-this.b));
        this.d = getMessagesController().a2(Long.valueOf(this.b));
        this.n = getMessagesController().O4;
        pq7 messagesController = getMessagesController();
        hj2 hj2Var = new hj2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new TLMethod_communities_getJoinedCommunities(), new oc((byte) 0), new nn7(messagesController, hj2Var, (byte) 1)), i);
        j38 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        qra qraVar = new qra(notificationCenter, this);
        qraVar.b(j38.V);
        this.r = qraVar;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        qra qraVar = this.r;
        if (qraVar != null) {
            qraVar.a();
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
            hb5 hb5Var = this.a;
            if (hb5Var != null) {
                hb5Var.a(getThemedColor(l8c.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
