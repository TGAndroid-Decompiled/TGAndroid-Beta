package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ae0 extends e implements zr7 {
    public int E;
    public int F;
    public int G;
    public dra a;
    public pfc b;
    public s51 c;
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

    public final void a0(ArrayList arrayList, kfc kfcVar) {
        boolean z;
        boolean z2;
        String M0 = of6.M0(2131752811, null);
        String M02 = of6.M0(2131752808, null);
        bec becVar = new bec(2);
        becVar.m = M0;
        becVar.p = M02;
        becVar.n = "RestrictedEmoji";
        becVar.o = "💤";
        arrayList.add(becVar);
        bec i = bec.i(1, of6.M0(2131752794, null));
        i.M(this.r);
        arrayList.add(i);
        arrayList.add(bec.D(null));
        if (this.r) {
            j69 d = k69.f(this.currentAccount).d("away");
            if (d != null) {
                bec becVar2 = new bec(17);
                becVar2.H = d;
                arrayList.add(becVar2);
            } else {
                bec c = bec.c(2, 2131232029, of6.M0(2131752810, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(bec.D(null));
            arrayList.add(bec.v(of6.M0(2131752803, null)));
            bec y = bec.y(3, of6.M0(2131752802, null));
            boolean z3 = false;
            if (this.x == 0) {
                z = true;
            } else {
                z = false;
            }
            y.M(z);
            arrayList.add(y);
            if (this.d) {
                bec y2 = bec.y(4, of6.M0(2131752795, null));
                if (this.x == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y2.M(z2);
                arrayList.add(y2);
            }
            bec y3 = bec.y(5, of6.M0(2131752801, null));
            if (this.x == 2) {
                z3 = true;
            }
            y3.M(z3);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(bec.D(null));
                arrayList.add(bec.v(of6.M0(2131752803, null)));
                arrayList.add(bec.f(of6.M0(2131752797, null), of6.Q(this.F), 8));
                arrayList.add(bec.f(of6.M0(2131752800, null), of6.Q(this.G), 9));
            }
            arrayList.add(bec.D(null));
            bec i2 = bec.i(10, of6.M0(2131752805, null));
            i2.M(this.w);
            arrayList.add(i2);
            arrayList.add(bec.D(of6.M0(2131752804, null)));
            arrayList.add(bec.v(of6.M0(2131752661, null)));
            bec y4 = bec.y(6, of6.M0(2131752754, null));
            y4.M(this.s);
            arrayList.add(y4);
            bec y5 = bec.y(7, of6.M0(2131752749, null));
            y5.M(!this.s);
            arrayList.add(y5);
            arrayList.add(bec.D(null));
            this.c.a(arrayList, kfcVar, true);
            arrayList.add(bec.D(null));
        }
    }

    public final boolean b0() {
        boolean z;
        s51 s51Var;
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
                    if (tL_businessAwayMessage.recipients.exclude_selected == this.s && ((s51Var = this.c) == null || !s51Var.g())) {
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
            j69 d = k69.f(this.currentAccount).d("away");
            if (this.r) {
                if (d == null) {
                    vx0.APP_ERROR.a();
                    View I1 = this.b.I1(2);
                    int i = -this.f;
                    this.f = i;
                    ol.B3(i, I1, null);
                    pfc pfcVar = this.b;
                    pfcVar.C0(pfcVar.H1(2));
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
            getConnectionsManager().sendRequest(updatebusinessawaymessage, new ff(this, (byte) 2));
            getMessagesStorage().l2(Y1, false);
        }
    }

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(of6.M0(2131752811, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 6));
        this.a = this.simpleActionBar.B(1, of6.M0(2131745661, null), null, null);
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        s51 s51Var = new s51(this, new e00(this, (byte) 8));
        this.c = s51Var;
        s51Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        if (tL_businessAwayMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessAwayMessage.recipients;
        }
        s51Var.j(tL_businessRecipients);
        pfc pfcVar = new pfc(this, new c(this, (byte) 14), new yd0(this, (byte) 0), null);
        this.b = pfcVar;
        pfcVar.y1();
        this.b.setSectionsDrawBackground(true);
        pfc pfcVar2 = this.b;
        pfcVar2.g3.r = false;
        frameLayout.addView(pfcVar2, sye.c(-1.0f, -1));
        d0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae0.d0():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kfc kfcVar;
        if (i == ds7.F1) {
            pfc pfcVar = this.b;
            if (pfcVar != null && (kfcVar = pfcVar.g3) != null) {
                kfcVar.O(true);
            }
            Z(true);
        } else if (i == ds7.E0) {
            d0();
        }
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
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
                String M0 = of6.M0(2131743476, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = of6.M0(2131752793, null);
                alertDialog$Builder.j(of6.M0(2131754201, null), new yd0(this, (byte) 1));
                alertDialog$Builder.g(of6.M0(2131747294, null), new yd0(this, (byte) 2));
                showDialog(pdVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ds7.F1);
        getNotificationCenter().b(this, ds7.E0);
        k69.f(this.currentAccount).h();
        d0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ds7.F1);
        getNotificationCenter().n(this, ds7.E0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
