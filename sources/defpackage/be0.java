package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class be0 extends e implements as7 {
    public int E;
    public int F;
    public int G;
    public era a;
    public qfc b;
    public t51 c;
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

    public final void a0(ArrayList arrayList, lfc lfcVar) {
        boolean z;
        boolean z2;
        String M0 = qf6.M0(2131752811, null);
        String M02 = qf6.M0(2131752808, null);
        cec cecVar = new cec(2);
        cecVar.m = M0;
        cecVar.p = M02;
        cecVar.n = "RestrictedEmoji";
        cecVar.o = "💤";
        arrayList.add(cecVar);
        cec i = cec.i(1, qf6.M0(2131752794, null));
        i.M(this.r);
        arrayList.add(i);
        arrayList.add(cec.D(null));
        if (this.r) {
            k69 d = l69.f(this.currentAccount).d("away");
            if (d != null) {
                cec cecVar2 = new cec(17);
                cecVar2.H = d;
                arrayList.add(cecVar2);
            } else {
                cec c = cec.c(2, 2131232029, qf6.M0(2131752810, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(cec.D(null));
            arrayList.add(cec.v(qf6.M0(2131752803, null)));
            cec y = cec.y(3, qf6.M0(2131752802, null));
            boolean z3 = false;
            if (this.x == 0) {
                z = true;
            } else {
                z = false;
            }
            y.M(z);
            arrayList.add(y);
            if (this.d) {
                cec y2 = cec.y(4, qf6.M0(2131752795, null));
                if (this.x == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y2.M(z2);
                arrayList.add(y2);
            }
            cec y3 = cec.y(5, qf6.M0(2131752801, null));
            if (this.x == 2) {
                z3 = true;
            }
            y3.M(z3);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(cec.D(null));
                arrayList.add(cec.v(qf6.M0(2131752803, null)));
                arrayList.add(cec.f(qf6.M0(2131752797, null), qf6.Q(this.F), 8));
                arrayList.add(cec.f(qf6.M0(2131752800, null), qf6.Q(this.G), 9));
            }
            arrayList.add(cec.D(null));
            cec i2 = cec.i(10, qf6.M0(2131752805, null));
            i2.M(this.w);
            arrayList.add(i2);
            arrayList.add(cec.D(qf6.M0(2131752804, null)));
            arrayList.add(cec.v(qf6.M0(2131752661, null)));
            cec y4 = cec.y(6, qf6.M0(2131752754, null));
            y4.M(this.s);
            arrayList.add(y4);
            cec y5 = cec.y(7, qf6.M0(2131752749, null));
            y5.M(!this.s);
            arrayList.add(y5);
            arrayList.add(cec.D(null));
            this.c.a(arrayList, lfcVar, true);
            arrayList.add(cec.D(null));
        }
    }

    public final boolean b0() {
        boolean z;
        t51 t51Var;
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
                    if (tL_businessAwayMessage.recipients.exclude_selected == this.s && ((t51Var = this.c) == null || !t51Var.g())) {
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
            k69 d = l69.f(this.currentAccount).d("away");
            if (this.r) {
                if (d == null) {
                    wx0.APP_ERROR.a();
                    View I1 = this.b.I1(2);
                    int i = -this.f;
                    this.f = i;
                    pl.C3(i, I1, null);
                    qfc qfcVar = this.b;
                    qfcVar.C0(qfcVar.H1(2));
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
            getConnectionsManager().sendRequest(updatebusinessawaymessage, new gf(this, (byte) 2));
            getMessagesStorage().m2(Y1, false);
        }
    }

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(qf6.M0(2131752811, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 6));
        this.a = this.simpleActionBar.B(1, qf6.M0(2131745658, null), null, null);
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        t51 t51Var = new t51(this, new f00(this, (byte) 8));
        this.c = t51Var;
        t51Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        if (tL_businessAwayMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessAwayMessage.recipients;
        }
        t51Var.j(tL_businessRecipients);
        qfc qfcVar = new qfc(this, new c(this, (byte) 14), new zd0(this, (byte) 0), null);
        this.b = qfcVar;
        qfcVar.y1();
        this.b.setSectionsDrawBackground(true);
        qfc qfcVar2 = this.b;
        qfcVar2.g3.r = false;
        frameLayout.addView(qfcVar2, sye.c(-1.0f, -1));
        d0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be0.d0():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lfc lfcVar;
        if (i == es7.F1) {
            qfc qfcVar = this.b;
            if (qfcVar != null && (lfcVar = qfcVar.g3) != null) {
                lfcVar.O(true);
            }
            Z(true);
        } else if (i == es7.E0) {
            d0();
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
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
                String M0 = qf6.M0(2131743473, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131752793, null);
                alertDialog$Builder.j(qf6.M0(2131754201, null), new zd0(this, (byte) 1));
                alertDialog$Builder.g(qf6.M0(2131747294, null), new zd0(this, (byte) 2));
                showDialog(qdVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, es7.F1);
        getNotificationCenter().b(this, es7.E0);
        l69.f(this.currentAccount).h();
        d0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, es7.F1);
        getNotificationCenter().n(this, es7.E0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
