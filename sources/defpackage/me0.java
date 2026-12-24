package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBusinessAwayMessage;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class me0 extends e implements tw7 {
    public int E;
    public int F;
    public int G;
    public gxa a;
    public pmc b;
    public a61 c;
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

    public final void a0(ArrayList arrayList, jmc jmcVar) {
        boolean z;
        boolean z2;
        String M0 = wi6.M0(2131752813, null);
        String M02 = wi6.M0(2131752810, null);
        ykc ykcVar = new ykc(2);
        ykcVar.m = M0;
        ykcVar.p = M02;
        ykcVar.n = "RestrictedEmoji";
        ykcVar.o = "💤";
        arrayList.add(ykcVar);
        ykc i = ykc.i(1, wi6.M0(2131752796, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(ykc.E(null));
        if (this.r) {
            ac9 d = bc9.f(this.currentAccount).d("away");
            if (d != null) {
                ykc ykcVar2 = new ykc(17);
                ykcVar2.H = d;
                arrayList.add(ykcVar2);
            } else {
                ykc c = ykc.c(2, 2131232035, wi6.M0(2131752812, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(ykc.E(null));
            arrayList.add(ykc.v(wi6.M0(2131752805, null)));
            ykc y = ykc.y(3, wi6.M0(2131752804, null));
            boolean z3 = false;
            if (this.x == 0) {
                z = true;
            } else {
                z = false;
            }
            y.N(z);
            arrayList.add(y);
            if (this.d) {
                ykc y2 = ykc.y(4, wi6.M0(2131752797, null));
                if (this.x == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y2.N(z2);
                arrayList.add(y2);
            }
            ykc y3 = ykc.y(5, wi6.M0(2131752803, null));
            if (this.x == 2) {
                z3 = true;
            }
            y3.N(z3);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(ykc.E(null));
                arrayList.add(ykc.v(wi6.M0(2131752805, null)));
                arrayList.add(ykc.f(wi6.M0(2131752799, null), wi6.Q(this.F), 8));
                arrayList.add(ykc.f(wi6.M0(2131752802, null), wi6.Q(this.G), 9));
            }
            arrayList.add(ykc.E(null));
            ykc i2 = ykc.i(10, wi6.M0(2131752807, null));
            i2.N(this.w);
            arrayList.add(i2);
            arrayList.add(ykc.E(wi6.M0(2131752806, null)));
            arrayList.add(ykc.v(wi6.M0(2131752663, null)));
            ykc y4 = ykc.y(6, wi6.M0(2131752756, null));
            y4.N(this.s);
            arrayList.add(y4);
            ykc y5 = ykc.y(7, wi6.M0(2131752751, null));
            y5.N(!this.s);
            arrayList.add(y5);
            arrayList.add(ykc.E(null));
            this.c.a(arrayList, jmcVar, true);
            arrayList.add(ykc.E(null));
        }
    }

    public final boolean b0() {
        boolean z;
        a61 a61Var;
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
                    if (tL_businessAwayMessage.recipients.exclude_selected == this.s && ((a61Var = this.c) == null || !a61Var.g())) {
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
            ac9 d = bc9.f(this.currentAccount).d("away");
            if (this.r) {
                if (d == null) {
                    cy0.APP_ERROR.a();
                    View J1 = this.b.J1(2);
                    int i = -this.f;
                    this.f = i;
                    bm.E3(i, J1, null);
                    pmc pmcVar = this.b;
                    pmcVar.E0(pmcVar.I1(2));
                    return;
                } else if (!this.c.k(this.b)) {
                    return;
                }
            }
            this.a.b(true);
            TLRPC.UserFull a2 = getMessagesController().a2(getUserConfig().e());
            TLMethod_account_updateBusinessAwayMessage tLMethod_account_updateBusinessAwayMessage = new TLMethod_account_updateBusinessAwayMessage();
            if (this.r) {
                TL_account.TL_inputBusinessAwayMessage tL_inputBusinessAwayMessage = new TL_account.TL_inputBusinessAwayMessage();
                tLMethod_account_updateBusinessAwayMessage.message = tL_inputBusinessAwayMessage;
                tL_inputBusinessAwayMessage.offline_only = this.w;
                tL_inputBusinessAwayMessage.shortcut_id = d.a;
                tL_inputBusinessAwayMessage.recipients = this.c.e();
                byte b = this.x;
                if (b == 0) {
                    tLMethod_account_updateBusinessAwayMessage.message.schedule = new TL_account.TL_businessAwayMessageScheduleAlways();
                } else if (b == 1) {
                    tLMethod_account_updateBusinessAwayMessage.message.schedule = new TL_account.TL_businessAwayMessageScheduleOutsideWorkHours();
                } else if (b == 2) {
                    TL_account.TL_businessAwayMessageScheduleCustom tL_businessAwayMessageScheduleCustom = new TL_account.TL_businessAwayMessageScheduleCustom();
                    tL_businessAwayMessageScheduleCustom.start_date = this.F;
                    tL_businessAwayMessageScheduleCustom.end_date = this.G;
                    tLMethod_account_updateBusinessAwayMessage.message.schedule = tL_businessAwayMessageScheduleCustom;
                }
                if (a2 != null) {
                    a2.flags2 |= 8;
                    TL_account.TL_businessAwayMessage tL_businessAwayMessage = new TL_account.TL_businessAwayMessage();
                    a2.business_away_message = tL_businessAwayMessage;
                    tL_businessAwayMessage.offline_only = this.w;
                    tL_businessAwayMessage.shortcut_id = d.a;
                    tL_businessAwayMessage.recipients = this.c.f();
                    a2.business_away_message.schedule = tLMethod_account_updateBusinessAwayMessage.message.schedule;
                }
            } else if (a2 != null) {
                a2.flags2 &= -9;
                a2.business_away_message = null;
            }
            getConnectionsManager().sendRequest(tLMethod_account_updateBusinessAwayMessage, new tf(this, (byte) 2));
            getMessagesStorage().p2(a2, false);
        }
    }

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131752813, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 7));
        this.a = this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        a61 a61Var = new a61(this, new vz(this, (byte) 9));
        this.c = a61Var;
        a61Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        if (tL_businessAwayMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessAwayMessage.recipients;
        }
        a61Var.j(tL_businessRecipients);
        pmc pmcVar = new pmc(this, new c(this, (byte) 14), new ke0(this, (byte) 0), null);
        this.b = pmcVar;
        pmcVar.z1();
        this.b.setSectionsDrawBackground(true);
        pmc pmcVar2 = this.b;
        pmcVar2.g3.r = false;
        frameLayout.addView(pmcVar2, o6f.c(-1.0f, -1));
        d0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me0.d0():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jmc jmcVar;
        if (i == xw7.H1) {
            pmc pmcVar = this.b;
            if (pmcVar != null && (jmcVar = pmcVar.g3) != null) {
                jmcVar.O(true);
            }
            Z(true);
        } else if (i == xw7.G0) {
            d0();
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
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
                String M0 = wi6.M0(2131743312, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131752795, null);
                alertDialog$Builder.j(wi6.M0(2131754201, null), new ke0(this, (byte) 1));
                alertDialog$Builder.g(wi6.M0(2131747173, null), new ke0(this, (byte) 2));
                showDialog(deVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, xw7.H1);
        getNotificationCenter().b(this, xw7.G0);
        bc9.f(this.currentAccount).h();
        d0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, xw7.H1);
        getNotificationCenter().n(this, xw7.G0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
