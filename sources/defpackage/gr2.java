package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class gr2 extends e implements r18 {
    public y95 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public qsc f;
    public fr2 h;
    public ArrayList n;
    public zpa r;

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new af0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 1));
        y95 y95Var = new y95();
        y95Var.a(getThemedColor(j6c.X5));
        this.a = y95Var;
        jn0 jn0Var = new jn0(y95Var, y95Var, y95Var);
        this.actionBar.setBackground(null);
        this.actionBar.S(jn0Var, pfe.o(this.resourceProvider), false);
        this.actionBar.U0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        m7c.h(j6c.U6, null, frameLayout);
        fr2 fr2Var = new fr2(context, this.resourceProvider);
        this.h = fr2Var;
        fr2Var.setTitle(on6.M0(2131751806, null));
        fr2 fr2Var2 = this.h;
        if (this.d != null) {
            i = 2131751892;
        } else if (dg2.V(this.c)) {
            i = 2131751891;
        } else {
            i = 2131751890;
        }
        fr2Var2.setSubtitle(on6.M0(i, null));
        this.h.setTag(-33024);
        TLRPC.User user = this.d;
        if (user != null) {
            this.h.a.g(user, new ld0(0, this.d));
        } else {
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.h.a.g(chat, new ld0(this.c));
            }
        }
        qsc qscVar = new qsc(this, new br2(this, (byte) 0), new cr2(this), new dr2(this, (byte) 0));
        this.f = qscVar;
        qscVar.setClipToPadding(false);
        qsc qscVar2 = this.f;
        ksc kscVar = qscVar2.k3;
        kscVar.r = false;
        kscVar.s = true;
        qscVar2.y1();
        this.e.addView(this.f, zdf.c(-1.0f, -1));
        this.e.addView(this.actionBar, zdf.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == v18.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View I1 = this.f.I1((int) (j ^ (j >>> 32)));
            if (I1 instanceof cb9) {
                cb9 cb9Var = (cb9) I1;
                ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                cb9Var.setSubLabel(on6.G(i3, "Chats", new Object[0]));
                return;
            }
            this.f.k3.O(false);
        }
    }

    public final void g0(String str, boolean z) {
        if (!dg2.T(this.c) && this.d == null) {
            ee eeVar = new ee(3, null, getParentActivity());
            eeVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new vg(this, eeVar, str, z, (byte) 2), null);
            return;
        }
        ep7 messagesController = getMessagesController();
        long j = this.b;
        br2 br2Var = new br2(this, (byte) 1);
        messagesController.getClass();
        TL_communities.TL_communities_create tL_communities_create = new TL_communities.TL_communities_create();
        tL_communities_create.title = str;
        tL_communities_create.peer = messagesController.j1(j);
        tL_communities_create.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_communities_create, new tc((byte) 0), new k25(br2Var, (byte) 20));
    }

    public final void h0(long j, boolean z) {
        if (!dg2.T(this.c) && this.d == null) {
            ee eeVar = new ee(3, null, getParentActivity());
            eeVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new er2(this, eeVar, j, z, (byte) 0), null);
            return;
        }
        int i = this.currentAccount;
        long j2 = -this.b;
        ep7.s1(i).Z2(-j2, j, false, z, new zz(this, j2, (byte) 1));
    }

    public final void i0(zqc zqcVar) {
        gr2 gr2Var;
        if (zqcVar.d == 1) {
            gr2Var = this;
            ek.O(getParentActivity(), gr2Var, on6.M0(2131751865, null), null, on6.M0(2131751866, null), null, Integer.MAX_VALUE, on6.M0(2131751712, null), this.resourceProvider, new cr2(this));
        } else {
            gr2Var = this;
        }
        Object obj = zqcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            gr2Var.getMessagesController().M0(Long.valueOf(-gr2Var.b));
            gr2Var.showDialog(new zq2(gr2Var.getParentActivity(), chat, gr2Var.b, new py1(gr2Var, chat, (byte) 9)));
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
        this.n = getMessagesController().N4;
        ep7 messagesController = getMessagesController();
        di2 di2Var = new di2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new TL_communities.TL_communities_getJoinedCommunities(), new tc((byte) 0), new ai2(messagesController, di2Var, (byte) 29)), i);
        v18 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zpa zpaVar = new zpa(notificationCenter, this);
        zpaVar.c(v18.V);
        this.r = zpaVar;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        zpa zpaVar = this.r;
        if (zpaVar != null) {
            zpaVar.a();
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
            y95 y95Var = this.a;
            if (y95Var != null) {
                y95Var.a(getThemedColor(j6c.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
