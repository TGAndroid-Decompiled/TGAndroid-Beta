package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class le0 extends e implements zu7 {
    public int E;
    public int F;
    public int G;
    public aua a;
    public gic b;
    public d61 c;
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

    public final void a0(ArrayList arrayList, bic bicVar) {
        boolean z;
        boolean z2;
        String M0 = kh6.M0(2131752812, null);
        String M02 = kh6.M0(2131752809, null);
        sgc sgcVar = new sgc(2);
        sgcVar.m = M0;
        sgcVar.p = M02;
        sgcVar.n = "RestrictedEmoji";
        sgcVar.o = "💤";
        arrayList.add(sgcVar);
        sgc i = sgc.i(1, kh6.M0(2131752795, null));
        i.M(this.r);
        arrayList.add(i);
        arrayList.add(sgc.D(null));
        if (this.r) {
            h99 d = i99.f(this.currentAccount).d("away");
            if (d != null) {
                sgc sgcVar2 = new sgc(17);
                sgcVar2.H = d;
                arrayList.add(sgcVar2);
            } else {
                sgc c = sgc.c(2, 2131232031, kh6.M0(2131752811, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(sgc.D(null));
            arrayList.add(sgc.v(kh6.M0(2131752804, null)));
            sgc y = sgc.y(3, kh6.M0(2131752803, null));
            boolean z3 = false;
            if (this.x == 0) {
                z = true;
            } else {
                z = false;
            }
            y.M(z);
            arrayList.add(y);
            if (this.d) {
                sgc y2 = sgc.y(4, kh6.M0(2131752796, null));
                if (this.x == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y2.M(z2);
                arrayList.add(y2);
            }
            sgc y3 = sgc.y(5, kh6.M0(2131752802, null));
            if (this.x == 2) {
                z3 = true;
            }
            y3.M(z3);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(sgc.D(null));
                arrayList.add(sgc.v(kh6.M0(2131752804, null)));
                arrayList.add(sgc.f(kh6.M0(2131752798, null), kh6.Q(this.F), 8));
                arrayList.add(sgc.f(kh6.M0(2131752801, null), kh6.Q(this.G), 9));
            }
            arrayList.add(sgc.D(null));
            sgc i2 = sgc.i(10, kh6.M0(2131752806, null));
            i2.M(this.w);
            arrayList.add(i2);
            arrayList.add(sgc.D(kh6.M0(2131752805, null)));
            arrayList.add(sgc.v(kh6.M0(2131752662, null)));
            sgc y4 = sgc.y(6, kh6.M0(2131752755, null));
            y4.M(this.s);
            arrayList.add(y4);
            sgc y5 = sgc.y(7, kh6.M0(2131752750, null));
            y5.M(!this.s);
            arrayList.add(y5);
            arrayList.add(sgc.D(null));
            this.c.a(arrayList, bicVar, true);
            arrayList.add(sgc.D(null));
        }
    }

    public final boolean b0() {
        boolean z;
        d61 d61Var;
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
                    if (tL_businessAwayMessage.recipients.exclude_selected == this.s && ((d61Var = this.c) == null || !d61Var.g())) {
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
            h99 d = i99.f(this.currentAccount).d("away");
            if (this.r) {
                if (d == null) {
                    gy0.APP_ERROR.a();
                    View I1 = this.b.I1(2);
                    int i = -this.f;
                    this.f = i;
                    bm.D3(i, I1, null);
                    gic gicVar = this.b;
                    gicVar.C0(gicVar.H1(2));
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
            getConnectionsManager().sendRequest(updatebusinessawaymessage, new tf(this, (byte) 2));
            getMessagesStorage().m2(Y1, false);
        }
    }

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(kh6.M0(2131752812, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 6));
        this.a = this.simpleActionBar.C(1, kh6.M0(2131745610, null), null, null);
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        d61 d61Var = new d61(this, new bz(this, (byte) 10));
        this.c = d61Var;
        d61Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        if (tL_businessAwayMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessAwayMessage.recipients;
        }
        d61Var.j(tL_businessRecipients);
        gic gicVar = new gic(this, new c(this, (byte) 14), new je0(this, (byte) 0), null);
        this.b = gicVar;
        gicVar.y1();
        this.b.setSectionsDrawBackground(true);
        gic gicVar2 = this.b;
        gicVar2.h3.r = false;
        frameLayout.addView(gicVar2, k1f.c(-1.0f, -1));
        d0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le0.d0():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bic bicVar;
        if (i == dv7.H1) {
            gic gicVar = this.b;
            if (gicVar != null && (bicVar = gicVar.h3) != null) {
                bicVar.O(true);
            }
            Z(true);
        } else if (i == dv7.G0) {
            d0();
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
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
                String M0 = kh6.M0(2131743423, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131752794, null);
                alertDialog$Builder.j(kh6.M0(2131754201, null), new je0(this, (byte) 1));
                alertDialog$Builder.g(kh6.M0(2131747246, null), new je0(this, (byte) 2));
                showDialog(deVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, dv7.H1);
        getNotificationCenter().b(this, dv7.G0);
        i99.f(this.currentAccount).h();
        d0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, dv7.H1);
        getNotificationCenter().n(this, dv7.G0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
