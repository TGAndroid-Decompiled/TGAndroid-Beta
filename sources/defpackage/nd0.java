package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class nd0 extends e implements gr7 {
    public int E;
    public int F;
    public int G;
    public kqa a;
    public qec b;
    public g51 c;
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

    public final void Y(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(a0(), z);
    }

    public final void Z(ArrayList arrayList, lec lecVar) {
        boolean z;
        boolean z2;
        String M0 = ue6.M0(2131752811, null);
        String M02 = ue6.M0(2131752808, null);
        cdc cdcVar = new cdc(2);
        cdcVar.m = M0;
        cdcVar.p = M02;
        cdcVar.n = "RestrictedEmoji";
        cdcVar.o = "💤";
        arrayList.add(cdcVar);
        cdc i = cdc.i(1, ue6.M0(2131752794, null));
        i.L(this.r);
        arrayList.add(i);
        arrayList.add(cdc.C(null));
        if (this.r) {
            n59 d = o59.f(this.currentAccount).d("away");
            if (d != null) {
                cdc cdcVar2 = new cdc(17);
                cdcVar2.H = d;
                arrayList.add(cdcVar2);
            } else {
                cdc c = cdc.c(2, 2131232029, ue6.M0(2131752810, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(cdc.C(null));
            arrayList.add(cdc.u(ue6.M0(2131752803, null)));
            cdc x = cdc.x(3, ue6.M0(2131752802, null));
            boolean z3 = false;
            if (this.x == 0) {
                z = true;
            } else {
                z = false;
            }
            x.L(z);
            arrayList.add(x);
            if (this.d) {
                cdc x2 = cdc.x(4, ue6.M0(2131752795, null));
                if (this.x == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                x2.L(z2);
                arrayList.add(x2);
            }
            cdc x3 = cdc.x(5, ue6.M0(2131752801, null));
            if (this.x == 2) {
                z3 = true;
            }
            x3.L(z3);
            arrayList.add(x3);
            if (this.x == 2) {
                arrayList.add(cdc.C(null));
                arrayList.add(cdc.u(ue6.M0(2131752803, null)));
                arrayList.add(cdc.f(ue6.M0(2131752797, null), ue6.Q(this.F), 8));
                arrayList.add(cdc.f(ue6.M0(2131752800, null), ue6.Q(this.G), 9));
            }
            arrayList.add(cdc.C(null));
            cdc i2 = cdc.i(10, ue6.M0(2131752805, null));
            i2.L(this.w);
            arrayList.add(i2);
            arrayList.add(cdc.C(ue6.M0(2131752804, null)));
            arrayList.add(cdc.u(ue6.M0(2131752661, null)));
            cdc x4 = cdc.x(6, ue6.M0(2131752754, null));
            x4.L(this.s);
            arrayList.add(x4);
            cdc x5 = cdc.x(7, ue6.M0(2131752749, null));
            x5.L(!this.s);
            arrayList.add(x5);
            arrayList.add(cdc.C(null));
            this.c.a(arrayList, lecVar, true);
            arrayList.add(cdc.C(null));
        }
    }

    public final boolean a0() {
        boolean z;
        g51 g51Var;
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
                    if (tL_businessAwayMessage.recipients.exclude_selected == this.s && ((g51Var = this.c) == null || !g51Var.g())) {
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

    public final void b0() {
        if (!this.a.y.f) {
            if (!a0()) {
                finishFragment();
                return;
            }
            n59 d = o59.f(this.currentAccount).d("away");
            if (this.r) {
                if (d == null) {
                    jx0.APP_ERROR.a();
                    View H1 = this.b.H1(2);
                    int i = -this.f;
                    this.f = i;
                    gl.B3(i, H1, null);
                    qec qecVar = this.b;
                    qecVar.C0(qecVar.G1(2));
                    return;
                } else if (!this.c.k(this.b)) {
                    return;
                }
            }
            this.a.b(true);
            TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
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
                if (Y1 != null) {
                    Y1.flags2 |= 8;
                    TL_account.TL_businessAwayMessage tL_businessAwayMessage = new TL_account.TL_businessAwayMessage();
                    Y1.business_away_message = tL_businessAwayMessage;
                    tL_businessAwayMessage.offline_only = this.w;
                    tL_businessAwayMessage.shortcut_id = d.a;
                    tL_businessAwayMessage.recipients = this.c.f();
                    Y1.business_away_message.schedule = updatebusinessawaymessage.message.schedule;
                }
            } else if (Y1 != null) {
                Y1.flags2 &= -9;
                Y1.business_away_message = null;
            }
            getConnectionsManager().sendRequest(updatebusinessawaymessage, new xe(this, (byte) 2));
            getMessagesStorage().l2(Y1, false);
        }
    }

    public final void c0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd0.c0():void");
    }

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ue6.M0(2131752811, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 6));
        this.a = this.simpleActionBar.C(1, ue6.M0(2131745666, null), null, null);
        Y(false);
        FrameLayout frameLayout = new FrameLayout(context);
        g51 g51Var = new g51(this, new rz(this, (byte) 8));
        this.c = g51Var;
        g51Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        if (tL_businessAwayMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessAwayMessage.recipients;
        }
        g51Var.j(tL_businessRecipients);
        qec qecVar = new qec(this, new c(this, (byte) 14), new ld0(this, (byte) 0), null);
        this.b = qecVar;
        qecVar.x1();
        this.b.setSectionsDrawBackground(true);
        qec qecVar2 = this.b;
        qecVar2.g3.r = false;
        frameLayout.addView(qecVar2, rxe.c(-1.0f, -1));
        c0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lec lecVar;
        if (i == kr7.F1) {
            qec qecVar = this.b;
            if (qecVar != null && (lecVar = qecVar.g3) != null) {
                lecVar.O(true);
            }
            Y(true);
        } else if (i == kr7.E0) {
            c0();
        }
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (a0()) {
            if (z) {
                if (!this.r) {
                    b0();
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ue6.M0(2131743482, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131752793, null);
                alertDialog$Builder.j(ue6.M0(2131754201, null), new ld0(this, (byte) 1));
                alertDialog$Builder.g(ue6.M0(2131747299, null), new ld0(this, (byte) 2));
                showDialog(hdVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, kr7.F1);
        getNotificationCenter().b(this, kr7.E0);
        o59.f(this.currentAccount).h();
        c0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, kr7.F1);
        getNotificationCenter().n(this, kr7.E0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
