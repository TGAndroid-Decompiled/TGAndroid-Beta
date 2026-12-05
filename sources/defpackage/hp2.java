package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class hp2 extends e implements nt7 {
    public h35 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public fhc f;
    public gp2 h;
    public ArrayList n;
    public ofa r;

    public final void Z(String str, boolean z) {
        if (!ne2.T(this.c) && this.d == null) {
            qd qdVar = new qd(3, null, getParentActivity());
            qdVar.q(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new ig(this, qdVar, str, z, (byte) 2), null);
            return;
        }
        kh7 messagesController = getMessagesController();
        long j = this.b;
        cp2 cp2Var = new cp2(this, (byte) 1);
        messagesController.getClass();
        TL_communities.TL_communities_create tL_communities_create = new TL_communities.TL_communities_create();
        tL_communities_create.title = str;
        tL_communities_create.peer = messagesController.j1(j);
        tL_communities_create.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_communities_create, new qc((byte) 0), new ix4(cp2Var, (byte) 20));
    }

    public final void a0(long j, boolean z) {
        if (!ne2.T(this.c) && this.d == null) {
            qd qdVar = new qd(3, null, getParentActivity());
            qdVar.q(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new ep2(this, qdVar, j, z, (byte) 0), null);
            return;
        }
        int i = this.currentAccount;
        long j2 = -this.b;
        kh7.s1(i).Z2(-j2, j, false, z, new jz(this, j2, (byte) 1));
    }

    public final void b0(rfc rfcVar) {
        hp2 hp2Var;
        if (rfcVar.d == 1) {
            hp2Var = this;
            rj.O(getParentActivity(), hp2Var, ag6.M0(2131751863, null), null, ag6.M0(2131751864, null), null, Integer.MAX_VALUE, ag6.M0(2131751710, null), this.resourceProvider, new dp2(this));
        } else {
            hp2Var = this;
        }
        Object obj = rfcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            hp2Var.getMessagesController().M0(Long.valueOf(-hp2Var.b));
            hp2Var.showDialog(new ap2(hp2Var.getParentActivity(), chat, hp2Var.b, new ty1(hp2Var, chat, (byte) 8)));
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
        h35 h35Var = new h35();
        h35Var.a(getThemedColor(lvb.d6));
        this.a = h35Var;
        jm0 jm0Var = new jm0(h35Var, h35Var, h35Var);
        this.actionBar.setBackground(null);
        this.actionBar.T(jm0Var, x1e.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        jwb.h(lvb.a7, null, frameLayout);
        gp2 gp2Var = new gp2(context, this.resourceProvider);
        this.h = gp2Var;
        gp2Var.setTitle(ag6.M0(2131751804, null));
        gp2 gp2Var2 = this.h;
        if (this.d != null) {
            i = 2131751890;
        } else if (ne2.V(this.c)) {
            i = 2131751889;
        } else {
            i = 2131751888;
        }
        gp2Var2.setSubtitle(ag6.M0(i, null));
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
        fhc fhcVar = new fhc(this, new cp2(this, (byte) 0), new dp2(this), new k32(this, (byte) 27));
        this.f = fhcVar;
        fhcVar.setClipToPadding(false);
        fhc fhcVar2 = this.f;
        ahc ahcVar = fhcVar2.g3;
        ahcVar.r = false;
        ahcVar.s = true;
        fhcVar2.x1();
        this.e.addView(this.f, j0f.c(-1.0f, -1));
        this.e.addView(this.actionBar, j0f.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == rt7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View H1 = this.f.H1((int) (j ^ (j >>> 32)));
            if (H1 instanceof t19) {
                t19 t19Var = (t19) H1;
                ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                t19Var.setSubLabel(ag6.G(i3, "Chats", new Object[0]));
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
        kh7 messagesController = getMessagesController();
        jg2 jg2Var = new jg2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new TL_communities.TL_communities_getJoinedCommunities(), new qc((byte) 0), new xe7(messagesController, jg2Var, (byte) 0)), i);
        rt7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        ofa ofaVar = new ofa(notificationCenter, this);
        ofaVar.b(rt7.V);
        this.r = ofaVar;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ofa ofaVar = this.r;
        if (ofaVar != null) {
            ofaVar.a();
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
            h35 h35Var = this.a;
            if (h35Var != null) {
                h35Var.a(getThemedColor(lvb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
