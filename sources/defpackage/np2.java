package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class np2 extends e implements ax7 {
    public a75 a;
    public long b;
    public bxb c;
    public k2d d;
    public FrameLayout e;
    public l8f f;
    public mp2 h;
    public ArrayList n;
    public zia r;

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new ff0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 1));
        a75 a75Var = new a75();
        a75Var.a(getThemedColor(yle.X5));
        this.a = a75Var;
        kn0 kn0Var = new kn0(a75Var, a75Var, a75Var);
        this.actionBar.setBackground(null);
        this.actionBar.U(kn0Var, awg.p(this.resourceProvider), false);
        this.actionBar.U0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        ane.h(yle.U6, null, frameLayout);
        mp2 mp2Var = new mp2(context, this.resourceProvider);
        this.h = mp2Var;
        mp2Var.setTitle(fj6.M0(2131751770, null));
        mp2 mp2Var2 = this.h;
        if (this.d != null) {
            i = 2131751856;
        } else if (qe2.V(this.c)) {
            i = 2131751855;
        } else {
            i = 2131751854;
        }
        mp2Var2.setSubtitle(fj6.M0(i, null));
        this.h.setTag(-33024);
        k2d k2dVar = this.d;
        if (k2dVar != null) {
            this.h.a.g(k2dVar, new sd0(0, this.d));
        } else {
            bxb bxbVar = this.c;
            if (bxbVar != null) {
                this.h.a.g(bxbVar, new sd0(this.c));
            }
        }
        l8f l8fVar = new l8f(this, new ip2(this, (byte) 0), new jp2(this), new kp2(this, (byte) 0));
        this.f = l8fVar;
        l8fVar.setClipToPadding(false);
        l8f l8fVar2 = this.f;
        f8f f8fVar = l8fVar2.j3;
        f8fVar.r = false;
        f8fVar.s = true;
        l8fVar2.z1();
        this.e.addView(this.f, euh.c(-1.0f, -1));
        this.e.addView(this.actionBar, euh.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == ex7.V) {
            dxb dxbVar = (dxb) objArr[0];
            long j = dxbVar.id;
            View K1 = this.f.K1((int) (j ^ (j >>> 32)));
            if (K1 instanceof l59) {
                l59 l59Var = (l59) K1;
                ArrayList<uzb> arrayList = dxbVar.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                l59Var.setSubLabel(fj6.G(i3, "Chats", new Object[0]));
                return;
            }
            this.f.j3.O(false);
        }
    }

    public final void h0(String str, boolean z) {
        if (!qe2.T(this.c) && this.d == null) {
            ze zeVar = new ze(3, null, getParentActivity());
            zeVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new rh(this, zeVar, str, z, (byte) 2), null);
            return;
        }
        mk7 messagesController = getMessagesController();
        long j = this.b;
        ip2 ip2Var = new ip2(this, (byte) 1);
        messagesController.getClass();
        ?? tLMethod = new TLMethod();
        tLMethod.title = str;
        tLMethod.peer = messagesController.n1(j);
        tLMethod.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod, new lc((byte) 0), new jz4(ip2Var, (byte) 20));
    }

    public final void i0(long j, boolean z) {
        if (!qe2.T(this.c) && this.d == null) {
            ze zeVar = new ze(3, null, getParentActivity());
            zeVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new lp2(this, zeVar, j, z, (byte) 0), null);
            return;
        }
        int i = this.currentAccount;
        long j2 = -this.b;
        mk7.w1(i).b3(-j2, j, false, z, new j00(this, j2, (byte) 1));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(v6f v6fVar) {
        np2 np2Var;
        if (v6fVar.d == 1) {
            np2Var = this;
            qk.O(getParentActivity(), np2Var, fj6.M0(2131751829, null), null, fj6.M0(2131751830, null), null, Integer.MAX_VALUE, fj6.M0(2131751676, null), this.resourceProvider, new jp2(this));
        } else {
            np2Var = this;
        }
        Object obj = v6fVar.H;
        if (obj instanceof bxb) {
            bxb bxbVar = (bxb) obj;
            np2Var.getMessagesController().O0(Long.valueOf(-np2Var.b));
            np2Var.showDialog(new gp2(np2Var.getParentActivity(), bxbVar, np2Var.b, new ox1(np2Var, bxbVar, (byte) 9)));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("dialog_id", 0L);
        this.c = getMessagesController().O0(Long.valueOf(-this.b));
        this.d = getMessagesController().b2(Long.valueOf(this.b));
        this.n = getMessagesController().O4;
        mk7 messagesController = getMessagesController();
        ng2 ng2Var = new ng2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new cnd((byte) 20), new lc((byte) 0), new fh7(messagesController, ng2Var, (byte) 1)), i);
        ex7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zia ziaVar = new zia(notificationCenter, this);
        ziaVar.b(ex7.V);
        this.r = ziaVar;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        zia ziaVar = this.r;
        if (ziaVar != null) {
            ziaVar.a();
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
            a75 a75Var = this.a;
            if (a75Var != null) {
                a75Var.a(getThemedColor(yle.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
