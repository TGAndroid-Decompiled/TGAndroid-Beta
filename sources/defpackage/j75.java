package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class j75 extends e implements kp7 {
    public hoa a;
    public scc b;
    public u51 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public TL_account.TL_businessGreetingMessage n;
    public boolean r;
    public boolean s;
    public int w;

    public j75() {
        super(null);
        int[] iArr = {7, 14, 21, 28};
        this.d = iArr;
        this.h = -4;
        this.w = 7;
        this.e = new String[iArr.length];
        int i = 0;
        while (true) {
            int[] iArr2 = this.d;
            if (i < iArr2.length) {
                this.e[i] = nd6.G(iArr2[i], "DaysSchedule", new Object[0]);
                i++;
            } else {
                return;
            }
        }
    }

    public final void Z(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(b0(), z);
    }

    public final void a0(ArrayList arrayList, ncc nccVar) {
        String M0 = nd6.M0(2131752724, null);
        String M02 = nd6.M0(2131752722, null);
        ebc ebcVar = new ebc(2);
        ebcVar.m = M0;
        ebcVar.p = M02;
        ebcVar.n = "RestrictedEmoji";
        ebcVar.o = "👋";
        arrayList.add(ebcVar);
        ebc i = ebc.i(1, nd6.M0(2131752718, null));
        i.L(this.r);
        arrayList.add(i);
        arrayList.add(ebc.C(null));
        if (this.r) {
            p39 d = q39.f(this.currentAccount).d("hello");
            if (d != null) {
                ebc ebcVar2 = new ebc(17);
                ebcVar2.H = d;
                arrayList.add(ebcVar2);
            } else {
                ebc c = ebc.c(2, 2131232027, nd6.M0(2131752723, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(ebc.C(null));
            arrayList.add(ebc.u(nd6.M0(2131752637, null)));
            ebc x = ebc.x(3, nd6.M0(2131752730, null));
            x.L(this.s);
            arrayList.add(x);
            ebc x2 = ebc.x(4, nd6.M0(2131752725, null));
            x2.L(!this.s);
            arrayList.add(x2);
            arrayList.add(ebc.C(null));
            this.c.a(arrayList, nccVar, true);
            arrayList.add(ebc.C(nd6.M0(2131752719, null)));
            arrayList.add(ebc.u(nd6.M0(2131752721, null)));
            int i2 = 0;
            while (true) {
                int[] iArr = this.d;
                if (i2 < iArr.length) {
                    if (iArr[i2] == this.w) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            gl3 gl3Var = new gl3(this, (byte) 15);
            ebc ebcVar3 = new ebc(14);
            ebcVar3.q = this.e;
            ebcVar3.A = i2;
            ebcVar3.D = gl3Var;
            ebcVar3.C = -1L;
            arrayList.add(ebcVar3);
            arrayList.add(ebc.C(nd6.M0(2131752720, null)));
        }
    }

    public final boolean b0() {
        boolean z;
        u51 u51Var;
        if (this.f) {
            boolean z2 = this.r;
            TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
            if (tL_businessGreetingMessage != null) {
                z = true;
            } else {
                z = false;
            }
            if (z2 != z || (z2 && tL_businessGreetingMessage != null && (tL_businessGreetingMessage.no_activity_days != this.w || tL_businessGreetingMessage.recipients.exclude_selected != this.s || ((u51Var = this.c) != null && u51Var.g())))) {
                return true;
            }
        }
        return false;
    }

    public final void c0() {
        if (!this.a.y.f) {
            if (!b0()) {
                finishFragment();
                return;
            }
            p39 d = q39.f(this.currentAccount).d("hello");
            if (this.r) {
                if (d == null) {
                    xx0.APP_ERROR.a();
                    View D1 = this.b.D1(2);
                    int i = -this.h;
                    this.h = i;
                    hm.A3(i, D1, null);
                    return;
                } else if (!this.c.k(this.b)) {
                    return;
                }
            }
            this.a.b(true);
            TLRPC.UserFull Z1 = getMessagesController().Z1(getUserConfig().e());
            TL_account.updateBusinessGreetingMessage updatebusinessgreetingmessage = new TL_account.updateBusinessGreetingMessage();
            if (this.r) {
                TL_account.TL_inputBusinessGreetingMessage tL_inputBusinessGreetingMessage = new TL_account.TL_inputBusinessGreetingMessage();
                updatebusinessgreetingmessage.message = tL_inputBusinessGreetingMessage;
                tL_inputBusinessGreetingMessage.shortcut_id = d.a;
                tL_inputBusinessGreetingMessage.recipients = this.c.e();
                updatebusinessgreetingmessage.message.no_activity_days = this.w;
                updatebusinessgreetingmessage.flags |= 1;
                if (Z1 != null) {
                    Z1.flags2 |= 4;
                    TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = new TL_account.TL_businessGreetingMessage();
                    Z1.business_greeting_message = tL_businessGreetingMessage;
                    tL_businessGreetingMessage.shortcut_id = d.a;
                    tL_businessGreetingMessage.recipients = this.c.f();
                    Z1.business_greeting_message.no_activity_days = this.w;
                }
            } else if (Z1 != null) {
                Z1.flags2 &= -5;
                Z1.business_greeting_message = null;
            }
            getConnectionsManager().sendRequest(updatebusinessgreetingmessage, new o35(this, (byte) 1));
            getMessagesStorage().l2(Z1, false);
        }
    }

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231244);
        this.simpleActionBar.setTitle(nd6.M0(2131752724, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 23));
        this.a = this.simpleActionBar.u(nd6.M0(2131745642, null));
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        u51 u51Var = new u51(this, new qi4(this, (byte) 29));
        this.c = u51Var;
        u51Var.n = true;
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
        if (tL_businessGreetingMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessGreetingMessage.recipients;
        }
        u51Var.j(tL_businessRecipients);
        scc sccVar = new scc(this, new iv4(this, (byte) 8), new i75(this, (byte) 2), null);
        this.b = sccVar;
        sccVar.t1();
        this.b.setSectionsDrawBackground(true);
        scc sccVar2 = this.b;
        sccVar2.g3.r = false;
        frameLayout.addView(sccVar2, dve.c(-1.0f, -1));
        d0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0() {
        boolean z;
        int i;
        boolean z2;
        ncc nccVar;
        TL_account.TL_businessRecipients tL_businessRecipients;
        if (this.f) {
            return;
        }
        TLRPC.UserFull Z1 = getMessagesController().Z1(getUserConfig().e());
        if (Z1 == null) {
            getMessagesController().p3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = Z1.business_greeting_message;
        this.n = tL_businessGreetingMessage;
        if (tL_businessGreetingMessage != null) {
            z = true;
        } else {
            z = false;
        }
        this.r = z;
        if (tL_businessGreetingMessage != null) {
            i = tL_businessGreetingMessage.no_activity_days;
        } else {
            i = 7;
        }
        this.w = i;
        if (tL_businessGreetingMessage != null) {
            z2 = tL_businessGreetingMessage.recipients.exclude_selected;
        } else {
            z2 = true;
        }
        this.s = z2;
        u51 u51Var = this.c;
        if (u51Var != null) {
            if (tL_businessGreetingMessage == null) {
                tL_businessRecipients = null;
            } else {
                tL_businessRecipients = tL_businessGreetingMessage.recipients;
            }
            u51Var.j(tL_businessRecipients);
        }
        scc sccVar = this.b;
        if (sccVar != null && (nccVar = sccVar.g3) != null) {
            nccVar.O(true);
        }
        Z(true);
        this.f = true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ncc nccVar;
        if (i == op7.F1) {
            scc sccVar = this.b;
            if (sccVar != null && (nccVar = sccVar.g3) != null) {
                nccVar.O(true);
            }
            Z(true);
        } else if (i == op7.E0) {
            d0();
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (b0()) {
            if (z) {
                if (!this.r) {
                    c0();
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = nd6.M0(2131743458, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131752717, null);
                alertDialog$Builder.j(nd6.M0(2131754177, null), new i75(this, (byte) 0));
                alertDialog$Builder.g(nd6.M0(2131747275, null), new i75(this, (byte) 1));
                showDialog(ieVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, op7.F1);
        getNotificationCenter().b(this, op7.E0);
        q39.f(this.currentAccount).h();
        d0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, op7.F1);
        getNotificationCenter().n(this, op7.E0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
