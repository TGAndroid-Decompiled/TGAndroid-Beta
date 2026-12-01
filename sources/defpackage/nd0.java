package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class nd0 extends e implements jr7 {
    public int E;
    public int F;
    public int G;
    public nqa a;
    public tec b;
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

    public final void Z(ArrayList arrayList, oec oecVar) {
        boolean z;
        boolean z2;
        String M0 = ve6.M0(2131752811, null);
        String M02 = ve6.M0(2131752808, null);
        fdc fdcVar = new fdc(2);
        fdcVar.m = M0;
        fdcVar.p = M02;
        fdcVar.n = "RestrictedEmoji";
        fdcVar.o = "💤";
        arrayList.add(fdcVar);
        fdc i = fdc.i(1, ve6.M0(2131752794, null));
        i.M(this.r);
        arrayList.add(i);
        arrayList.add(fdc.D(null));
        if (this.r) {
            q59 d = r59.f(this.currentAccount).d("away");
            if (d != null) {
                fdc fdcVar2 = new fdc(17);
                fdcVar2.H = d;
                arrayList.add(fdcVar2);
            } else {
                fdc c = fdc.c(2, 2131232029, ve6.M0(2131752810, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(fdc.D(null));
            arrayList.add(fdc.v(ve6.M0(2131752803, null)));
            fdc y = fdc.y(3, ve6.M0(2131752802, null));
            boolean z3 = false;
            if (this.x == 0) {
                z = true;
            } else {
                z = false;
            }
            y.M(z);
            arrayList.add(y);
            if (this.d) {
                fdc y2 = fdc.y(4, ve6.M0(2131752795, null));
                if (this.x == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y2.M(z2);
                arrayList.add(y2);
            }
            fdc y3 = fdc.y(5, ve6.M0(2131752801, null));
            if (this.x == 2) {
                z3 = true;
            }
            y3.M(z3);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(fdc.D(null));
                arrayList.add(fdc.v(ve6.M0(2131752803, null)));
                arrayList.add(fdc.f(ve6.M0(2131752797, null), ve6.Q(this.F), 8));
                arrayList.add(fdc.f(ve6.M0(2131752800, null), ve6.Q(this.G), 9));
            }
            arrayList.add(fdc.D(null));
            fdc i2 = fdc.i(10, ve6.M0(2131752805, null));
            i2.M(this.w);
            arrayList.add(i2);
            arrayList.add(fdc.D(ve6.M0(2131752804, null)));
            arrayList.add(fdc.v(ve6.M0(2131752661, null)));
            fdc y4 = fdc.y(6, ve6.M0(2131752754, null));
            y4.M(this.s);
            arrayList.add(y4);
            fdc y5 = fdc.y(7, ve6.M0(2131752749, null));
            y5.M(!this.s);
            arrayList.add(y5);
            arrayList.add(fdc.D(null));
            this.c.a(arrayList, oecVar, true);
            arrayList.add(fdc.D(null));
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
            q59 d = r59.f(this.currentAccount).d("away");
            if (this.r) {
                if (d == null) {
                    jx0.APP_ERROR.a();
                    View H1 = this.b.H1(2);
                    int i = -this.f;
                    this.f = i;
                    gl.B3(i, H1, null);
                    tec tecVar = this.b;
                    tecVar.C0(tecVar.G1(2));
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
        this.simpleActionBar.setTitle(ve6.M0(2131752811, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 6));
        this.a = this.simpleActionBar.C(1, ve6.M0(2131745666, null), null, null);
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
        tec tecVar = new tec(this, new c(this, (byte) 14), new ld0(this, (byte) 0), null);
        this.b = tecVar;
        tecVar.x1();
        this.b.setSectionsDrawBackground(true);
        tec tecVar2 = this.b;
        tecVar2.g3.r = false;
        frameLayout.addView(tecVar2, uxe.c(-1.0f, -1));
        c0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oec oecVar;
        if (i == nr7.F1) {
            tec tecVar = this.b;
            if (tecVar != null && (oecVar = tecVar.g3) != null) {
                oecVar.O(true);
            }
            Y(true);
        } else if (i == nr7.E0) {
            c0();
        }
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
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
                String M0 = ve6.M0(2131743482, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ve6.M0(2131752793, null);
                alertDialog$Builder.j(ve6.M0(2131754201, null), new ld0(this, (byte) 1));
                alertDialog$Builder.g(ve6.M0(2131747299, null), new ld0(this, (byte) 2));
                showDialog(hdVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, nr7.F1);
        getNotificationCenter().b(this, nr7.E0);
        r59.f(this.currentAccount).h();
        c0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, nr7.F1);
        getNotificationCenter().n(this, nr7.E0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
