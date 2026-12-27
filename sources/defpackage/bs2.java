package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class bs2 extends e implements a38 {
    public bb5 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public cee f;
    public as2 h;
    public ArrayList n;
    public t5f r;

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new yf0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 1));
        bb5 bb5Var = new bb5();
        bb5Var.a(getThemedColor(ord.X5));
        this.a = bb5Var;
        go0 go0Var = new go0(bb5Var, bb5Var, bb5Var);
        this.actionBar.setBackground(null);
        this.actionBar.U(go0Var, r1g.p(this.resourceProvider), false);
        this.actionBar.U0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        qsd.h(ord.U6, null, frameLayout);
        as2 as2Var = new as2(context, this.resourceProvider);
        this.h = as2Var;
        as2Var.setTitle(qo6.M0(2131751770, null));
        as2 as2Var2 = this.h;
        if (this.d != null) {
            i = 2131751856;
        } else if (yg2.V(this.c)) {
            i = 2131751855;
        } else {
            i = 2131751854;
        }
        as2Var2.setSubtitle(qo6.M0(i, null));
        this.h.setTag(-33024);
        TLRPC.User user = this.d;
        if (user != null) {
            this.h.a.g(user, new je0(0, this.d));
        } else {
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.h.a.g(chat, new je0(this.c));
            }
        }
        cee ceeVar = new cee(this, new wr2(this, (byte) 0), new xr2(this), new yr2(this, (byte) 0));
        this.f = ceeVar;
        ceeVar.setClipToPadding(false);
        cee ceeVar2 = this.f;
        wde wdeVar = ceeVar2.j3;
        wdeVar.r = false;
        wdeVar.s = true;
        ceeVar2.z1();
        this.e.addView(this.f, tzg.c(-1.0f, -1));
        this.e.addView(this.actionBar, tzg.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == e38.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View K1 = this.f.K1((int) (j ^ (j >>> 32)));
            if (K1 instanceof pc9) {
                pc9 pc9Var = (pc9) K1;
                ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                pc9Var.setSubLabel(qo6.G(i3, "Chats", new Object[0]));
                return;
            }
            this.f.j3.O(false);
        }
    }

    public final void h0(String str, boolean z) {
        if (!yg2.T(this.c) && this.d == null) {
            df dfVar = new df(3, null, getParentActivity());
            dfVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new uh(this, dfVar, str, z, (byte) 2), null);
            return;
        }
        kq7 messagesController = getMessagesController();
        long j = this.b;
        wr2 wr2Var = new wr2(this, (byte) 1);
        messagesController.getClass();
        ?? tLMethod = new TLMethod();
        tLMethod.title = str;
        tLMethod.peer = messagesController.n1(j);
        tLMethod.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod, new oc((byte) 0), new j35(wr2Var, (byte) 20));
    }

    public final void i0(long j, boolean z) {
        if (!yg2.T(this.c) && this.d == null) {
            df dfVar = new df(3, null, getParentActivity());
            dfVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new zr2(this, dfVar, j, z, (byte) 0), null);
            return;
        }
        int i = this.currentAccount;
        long j2 = -this.b;
        kq7.w1(i).d3(-j2, j, false, z, new y00(this, j2, (byte) 1));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(lce lceVar) {
        bs2 bs2Var;
        if (lceVar.d == 1) {
            bs2Var = this;
            dl.O(getParentActivity(), bs2Var, qo6.M0(2131751829, null), null, qo6.M0(2131751830, null), null, Integer.MAX_VALUE, qo6.M0(2131751676, null), this.resourceProvider, new xr2(this));
        } else {
            bs2Var = this;
        }
        Object obj = lceVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            bs2Var.getMessagesController().O0(Long.valueOf(-bs2Var.b));
            bs2Var.showDialog(new ur2(bs2Var.getParentActivity(), chat, bs2Var.b, new pw1(bs2Var, chat, (byte) 10)));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("dialog_id", 0L);
        this.c = getMessagesController().O0(Long.valueOf(-this.b));
        this.d = getMessagesController().b2(Long.valueOf(this.b));
        this.n = getMessagesController().O4;
        kq7 messagesController = getMessagesController();
        yi2 yi2Var = new yi2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new asc((byte) 13), new oc((byte) 0), new en7(messagesController, yi2Var, (byte) 1)), i);
        e38 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        t5f t5fVar = new t5f(notificationCenter, this);
        t5fVar.b(e38.V);
        this.r = t5fVar;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        t5f t5fVar = this.r;
        if (t5fVar != null) {
            t5fVar.a();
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
            bb5 bb5Var = this.a;
            if (bb5Var != null) {
                bb5Var.a(getThemedColor(ord.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
