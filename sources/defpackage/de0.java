package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class de0 extends e implements kp7 {
    public int E;
    public int F;
    public int G;
    public hoa a;
    public scc b;
    public u51 c;
    public boolean d;
    public boolean e;
    public int f;
    public TL_account.TL_businessAwayMessage h;
    public byte n;
    public boolean r;
    public boolean s;
    public boolean w;
    public byte x;
    public int y;

    public final void Z(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(b0(), z);
    }

    public final void a0(ArrayList arrayList, ncc nccVar) {
        boolean z;
        boolean z2;
        String M0 = nd6.M0(2131752787, null);
        String M02 = nd6.M0(2131752784, null);
        ebc ebcVar = new ebc(2);
        ebcVar.m = M0;
        ebcVar.p = M02;
        ebcVar.n = "RestrictedEmoji";
        ebcVar.o = "💤";
        arrayList.add(ebcVar);
        ebc i = ebc.i(1, nd6.M0(2131752770, null));
        i.L(this.r);
        arrayList.add(i);
        arrayList.add(ebc.C(null));
        if (this.r) {
            p39 d = q39.f(this.currentAccount).d("away");
            if (d != null) {
                ebc ebcVar2 = new ebc(17);
                ebcVar2.H = d;
                arrayList.add(ebcVar2);
            } else {
                ebc c = ebc.c(2, 2131232027, nd6.M0(2131752786, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(ebc.C(null));
            arrayList.add(ebc.u(nd6.M0(2131752779, null)));
            ebc x = ebc.x(3, nd6.M0(2131752778, null));
            boolean z3 = false;
            if (this.x == 0) {
                z = true;
            } else {
                z = false;
            }
            x.L(z);
            arrayList.add(x);
            if (this.d) {
                ebc x2 = ebc.x(4, nd6.M0(2131752771, null));
                if (this.x == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                x2.L(z2);
                arrayList.add(x2);
            }
            ebc x3 = ebc.x(5, nd6.M0(2131752777, null));
            if (this.x == 2) {
                z3 = true;
            }
            x3.L(z3);
            arrayList.add(x3);
            if (this.x == 2) {
                arrayList.add(ebc.C(null));
                arrayList.add(ebc.u(nd6.M0(2131752779, null)));
                arrayList.add(ebc.f(nd6.M0(2131752773, null), nd6.Q(this.F), 8));
                arrayList.add(ebc.f(nd6.M0(2131752776, null), nd6.Q(this.G), 9));
            }
            arrayList.add(ebc.C(null));
            ebc i2 = ebc.i(10, nd6.M0(2131752781, null));
            i2.L(this.w);
            arrayList.add(i2);
            arrayList.add(ebc.C(nd6.M0(2131752780, null)));
            arrayList.add(ebc.u(nd6.M0(2131752637, null)));
            ebc x4 = ebc.x(6, nd6.M0(2131752730, null));
            x4.L(this.s);
            arrayList.add(x4);
            ebc x5 = ebc.x(7, nd6.M0(2131752725, null));
            x5.L(!this.s);
            arrayList.add(x5);
            arrayList.add(ebc.C(null));
            this.c.a(arrayList, nccVar, true);
            arrayList.add(ebc.C(null));
        }
    }

    public final boolean b0() {
        boolean z;
        u51 u51Var;
        if (this.e) {
            boolean z2 = this.r;
            TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
            if (tL_businessAwayMessage != null) {
                z = true;
            } else {
                z = false;
            }
            if (z2 == z) {
                if (z2 && tL_businessAwayMessage != null) {
                    if (tL_businessAwayMessage.recipients.exclude_selected == this.s && ((u51Var = this.c) == null || !u51Var.g())) {
                        byte b = this.n;
                        byte b2 = this.x;
                        if (b != b2 || this.h.offline_only != this.w || (b2 == 2 && (this.y != this.F || this.E != this.G))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void c0() {
        if (!this.a.y.f) {
            if (!b0()) {
                finishFragment();
                return;
            }
            p39 d = q39.f(this.currentAccount).d("away");
            if (this.r) {
                if (d == null) {
                    xx0.APP_ERROR.a();
                    View D1 = this.b.D1(2);
                    int i = -this.f;
                    this.f = i;
                    hm.A3(i, D1, null);
                    scc sccVar = this.b;
                    sccVar.A0(sccVar.C1(2));
                    return;
                } else if (!this.c.k(this.b)) {
                    return;
                }
            }
            this.a.b(true);
            TLRPC.UserFull Z1 = getMessagesController().Z1(getUserConfig().e());
            TL_account.updateBusinessAwayMessage updatebusinessawaymessage = new TL_account.updateBusinessAwayMessage();
            if (this.r) {
                TL_account.TL_inputBusinessAwayMessage tL_inputBusinessAwayMessage = new TL_account.TL_inputBusinessAwayMessage();
                updatebusinessawaymessage.message = tL_inputBusinessAwayMessage;
                tL_inputBusinessAwayMessage.offline_only = this.w;
                tL_inputBusinessAwayMessage.shortcut_id = d.a;
                tL_inputBusinessAwayMessage.recipients = this.c.e();
                byte b = this.x;
                if (b == 0) {
                    updatebusinessawaymessage.message.schedule = new TL_account.TL_businessAwayMessageScheduleAlways();
                } else if (b == 1) {
                    updatebusinessawaymessage.message.schedule = new TL_account.TL_businessAwayMessageScheduleOutsideWorkHours();
                } else if (b == 2) {
                    TL_account.TL_businessAwayMessageScheduleCustom tL_businessAwayMessageScheduleCustom = new TL_account.TL_businessAwayMessageScheduleCustom();
                    tL_businessAwayMessageScheduleCustom.start_date = this.F;
                    tL_businessAwayMessageScheduleCustom.end_date = this.G;
                    updatebusinessawaymessage.message.schedule = tL_businessAwayMessageScheduleCustom;
                }
                updatebusinessawaymessage.flags |= 1;
                if (Z1 != null) {
                    Z1.flags2 |= 8;
                    TL_account.TL_businessAwayMessage tL_businessAwayMessage = new TL_account.TL_businessAwayMessage();
                    Z1.business_away_message = tL_businessAwayMessage;
                    tL_businessAwayMessage.offline_only = this.w;
                    tL_businessAwayMessage.shortcut_id = d.a;
                    tL_businessAwayMessage.recipients = this.c.f();
                    Z1.business_away_message.schedule = updatebusinessawaymessage.message.schedule;
                }
            } else if (Z1 != null) {
                Z1.flags2 &= -9;
                Z1.business_away_message = null;
            }
            getConnectionsManager().sendRequest(updatebusinessawaymessage, new zf(this, (byte) 2));
            getMessagesStorage().l2(Z1, false);
        }
    }

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231244);
        this.simpleActionBar.setTitle(nd6.M0(2131752787, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 6));
        this.a = this.simpleActionBar.u(nd6.M0(2131745642, null));
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        u51 u51Var = new u51(this, new f00(this, (byte) 8));
        this.c = u51Var;
        u51Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        if (tL_businessAwayMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessAwayMessage.recipients;
        }
        u51Var.j(tL_businessRecipients);
        scc sccVar = new scc(this, new c(this, (byte) 14), new be0(this, (byte) 0), null);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de0.d0():void");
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
                ieVar.U = nd6.M0(2131752769, null);
                alertDialog$Builder.j(nd6.M0(2131754177, null), new be0(this, (byte) 1));
                alertDialog$Builder.g(nd6.M0(2131747275, null), new be0(this, (byte) 2));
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
