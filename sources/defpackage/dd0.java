package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class dd0 extends e implements ap7 {
    public int E;
    public int F;
    public int G;
    public yna a;
    public hcc b;
    public v41 c;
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

    public final void X(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(Z(), z);
    }

    public final void Y(ArrayList arrayList, ccc cccVar) {
        boolean z;
        boolean z2;
        String M0 = sc6.M0(2131752811, null);
        String M02 = sc6.M0(2131752808, null);
        tac tacVar = new tac(2);
        tacVar.m = M0;
        tacVar.p = M02;
        tacVar.n = "RestrictedEmoji";
        tacVar.o = "💤";
        arrayList.add(tacVar);
        tac i = tac.i(1, sc6.M0(2131752794, null));
        i.L(this.r);
        arrayList.add(i);
        arrayList.add(tac.C(null));
        if (this.r) {
            i39 d = j39.f(this.currentAccount).d("away");
            if (d != null) {
                tac tacVar2 = new tac(17);
                tacVar2.H = d;
                arrayList.add(tacVar2);
            } else {
                tac c = tac.c(2, 2131232029, sc6.M0(2131752810, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(tac.C(null));
            arrayList.add(tac.u(sc6.M0(2131752803, null)));
            tac x = tac.x(3, sc6.M0(2131752802, null));
            boolean z3 = false;
            if (this.x == 0) {
                z = true;
            } else {
                z = false;
            }
            x.L(z);
            arrayList.add(x);
            if (this.d) {
                tac x2 = tac.x(4, sc6.M0(2131752795, null));
                if (this.x == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                x2.L(z2);
                arrayList.add(x2);
            }
            tac x3 = tac.x(5, sc6.M0(2131752801, null));
            if (this.x == 2) {
                z3 = true;
            }
            x3.L(z3);
            arrayList.add(x3);
            if (this.x == 2) {
                arrayList.add(tac.C(null));
                arrayList.add(tac.u(sc6.M0(2131752803, null)));
                arrayList.add(tac.f(sc6.M0(2131752797, null), sc6.Q(this.F), 8));
                arrayList.add(tac.f(sc6.M0(2131752800, null), sc6.Q(this.G), 9));
            }
            arrayList.add(tac.C(null));
            tac i2 = tac.i(10, sc6.M0(2131752805, null));
            i2.L(this.w);
            arrayList.add(i2);
            arrayList.add(tac.C(sc6.M0(2131752804, null)));
            arrayList.add(tac.u(sc6.M0(2131752661, null)));
            tac x4 = tac.x(6, sc6.M0(2131752754, null));
            x4.L(this.s);
            arrayList.add(x4);
            tac x5 = tac.x(7, sc6.M0(2131752749, null));
            x5.L(!this.s);
            arrayList.add(x5);
            arrayList.add(tac.C(null));
            this.c.a(arrayList, cccVar, true);
            arrayList.add(tac.C(null));
        }
    }

    public final boolean Z() {
        boolean z;
        v41 v41Var;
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
                    if (tL_businessAwayMessage.recipients.exclude_selected == this.s && ((v41Var = this.c) == null || !v41Var.g())) {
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

    public final void a0() {
        if (!this.a.y.f) {
            if (!Z()) {
                finishFragment();
                return;
            }
            i39 d = j39.f(this.currentAccount).d("away");
            if (this.r) {
                if (d == null) {
                    yw0.APP_ERROR.a();
                    View E1 = this.b.E1(2);
                    int i = -this.f;
                    this.f = i;
                    gl.B3(i, E1, null);
                    hcc hccVar = this.b;
                    hccVar.B0(hccVar.D1(2));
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

    public final void b0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd0.b0():void");
    }

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(sc6.M0(2131752811, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 6));
        this.a = this.simpleActionBar.u(sc6.M0(2131745666, null));
        X(false);
        FrameLayout frameLayout = new FrameLayout(context);
        v41 v41Var = new v41(this, new oz(this, (byte) 6));
        this.c = v41Var;
        v41Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        if (tL_businessAwayMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessAwayMessage.recipients;
        }
        v41Var.j(tL_businessRecipients);
        hcc hccVar = new hcc(this, new c(this, (byte) 14), new bd0(this, (byte) 0), null);
        this.b = hccVar;
        hccVar.u1();
        this.b.setSectionsDrawBackground(true);
        hcc hccVar2 = this.b;
        hccVar2.g3.r = false;
        frameLayout.addView(hccVar2, que.c(-1.0f, -1));
        b0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ccc cccVar;
        if (i == ep7.F1) {
            hcc hccVar = this.b;
            if (hccVar != null && (cccVar = hccVar.g3) != null) {
                cccVar.O(true);
            }
            X(true);
        } else if (i == ep7.E0) {
            b0();
        }
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (Z()) {
            if (z) {
                if (!this.r) {
                    a0();
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = sc6.M0(2131743482, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131752793, null);
                alertDialog$Builder.j(sc6.M0(2131754201, null), new bd0(this, (byte) 1));
                alertDialog$Builder.g(sc6.M0(2131747299, null), new bd0(this, (byte) 2));
                showDialog(hdVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ep7.F1);
        getNotificationCenter().b(this, ep7.E0);
        j39.f(this.currentAccount).h();
        b0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ep7.F1);
        getNotificationCenter().n(this, ep7.E0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
