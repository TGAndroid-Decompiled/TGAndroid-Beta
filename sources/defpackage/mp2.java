package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class mp2 extends e implements uv7 {
    public z65 a;
    public long b;
    public tub c;
    public qzc d;
    public FrameLayout e;
    public t4f f;
    public lp2 h;
    public ArrayList n;
    public fha r;

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new ff0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 1));
        z65 z65Var = new z65();
        z65Var.a(getThemedColor(aje.X5));
        this.a = z65Var;
        kn0 kn0Var = new kn0(z65Var, z65Var, z65Var);
        this.actionBar.setBackground(null);
        this.actionBar.U(kn0Var, ksg.p(this.resourceProvider), false);
        this.actionBar.U0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        cke.h(aje.U6, null, frameLayout);
        lp2 lp2Var = new lp2(context, this.resourceProvider);
        this.h = lp2Var;
        lp2Var.setTitle(ki6.M0(2131751770, null));
        lp2 lp2Var2 = this.h;
        if (this.d != null) {
            i = 2131751856;
        } else if (pe2.V(this.c)) {
            i = 2131751855;
        } else {
            i = 2131751854;
        }
        lp2Var2.setSubtitle(ki6.M0(i, null));
        this.h.setTag(-33024);
        qzc qzcVar = this.d;
        if (qzcVar != null) {
            this.h.a.g(qzcVar, new sd0(0, this.d));
        } else {
            tub tubVar = this.c;
            if (tubVar != null) {
                this.h.a.g(tubVar, new sd0(this.c));
            }
        }
        t4f t4fVar = new t4f(this, new hp2(this, (byte) 0), new ip2(this), new jp2(this, (byte) 0));
        this.f = t4fVar;
        t4fVar.setClipToPadding(false);
        t4f t4fVar2 = this.f;
        o4f o4fVar = t4fVar2.j3;
        o4fVar.r = false;
        o4fVar.s = true;
        t4fVar2.z1();
        this.e.addView(this.f, nqh.c(-1.0f, -1));
        this.e.addView(this.actionBar, nqh.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == yv7.V) {
            vub vubVar = (vub) objArr[0];
            long j = vubVar.id;
            View K1 = this.f.K1((int) (j ^ (j >>> 32)));
            if (K1 instanceof t39) {
                t39 t39Var = (t39) K1;
                ArrayList<mxb> arrayList = vubVar.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                t39Var.setSubLabel(ki6.G(i3, "Chats", new Object[0]));
                return;
            }
            this.f.j3.O(false);
        }
    }

    public final void h0(String str, boolean z) {
        if (!pe2.T(this.c) && this.d == null) {
            ze zeVar = new ze(3, null, getParentActivity());
            zeVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new rh(this, zeVar, str, z, (byte) 2), null);
            return;
        }
        gj7 messagesController = getMessagesController();
        long j = this.b;
        hp2 hp2Var = new hp2(this, (byte) 1);
        messagesController.getClass();
        ?? tLMethod = new TLMethod();
        tLMethod.title = str;
        tLMethod.peer = messagesController.n1(j);
        tLMethod.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod, new lc((byte) 0), new iz4(hp2Var, (byte) 20));
    }

    public final void i0(long j, boolean z) {
        if (!pe2.T(this.c) && this.d == null) {
            ze zeVar = new ze(3, null, getParentActivity());
            zeVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new kp2(this, zeVar, j, z, (byte) 0), null);
            return;
        }
        int i = this.currentAccount;
        long j2 = -this.b;
        gj7.w1(i).d3(-j2, j, false, z, new j00(this, j2, (byte) 1));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(d3f d3fVar) {
        mp2 mp2Var;
        if (d3fVar.d == 1) {
            mp2Var = this;
            qk.O(getParentActivity(), mp2Var, ki6.M0(2131751829, null), null, ki6.M0(2131751830, null), null, Integer.MAX_VALUE, ki6.M0(2131751676, null), this.resourceProvider, new ip2(this));
        } else {
            mp2Var = this;
        }
        Object obj = d3fVar.H;
        if (obj instanceof tub) {
            tub tubVar = (tub) obj;
            mp2Var.getMessagesController().O0(Long.valueOf(-mp2Var.b));
            mp2Var.showDialog(new fp2(mp2Var.getParentActivity(), tubVar, mp2Var.b, new av1(mp2Var, tubVar, (byte) 10)));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("dialog_id", 0L);
        this.c = getMessagesController().O0(Long.valueOf(-this.b));
        this.d = getMessagesController().b2(Long.valueOf(this.b));
        this.n = getMessagesController().O4;
        gj7 messagesController = getMessagesController();
        mg2 mg2Var = new mg2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new hkd((byte) 20), new lc((byte) 0), new yf7(messagesController, mg2Var, (byte) 1)), i);
        yv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        fha fhaVar = new fha(notificationCenter, this);
        fhaVar.b(yv7.V);
        this.r = fhaVar;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        fha fhaVar = this.r;
        if (fhaVar != null) {
            fhaVar.a();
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
            z65 z65Var = this.a;
            if (z65Var != null) {
                z65Var.a(getThemedColor(aje.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
