package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class me0 extends e implements kv7 {
    public int E;
    public int F;
    public int G;
    public bva a;
    public pjc b;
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

    public final void a0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(c0(), z);
    }

    public final void b0(ArrayList arrayList, kjc kjcVar) {
        boolean z;
        boolean z2;
        String M0 = fi6.M0(2131752813, null);
        String M02 = fi6.M0(2131752810, null);
        zhc zhcVar = new zhc(2);
        zhcVar.m = M0;
        zhcVar.p = M02;
        zhcVar.n = "RestrictedEmoji";
        zhcVar.o = "💤";
        arrayList.add(zhcVar);
        zhc i = zhc.i(1, fi6.M0(2131752796, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(zhc.E(null));
        if (this.r) {
            z99 d = aa9.f(this.currentAccount).d("away");
            if (d != null) {
                zhc zhcVar2 = new zhc(17);
                zhcVar2.H = d;
                arrayList.add(zhcVar2);
            } else {
                zhc c = zhc.c(2, 2131232031, fi6.M0(2131752812, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(zhc.E(null));
            arrayList.add(zhc.v(fi6.M0(2131752805, null)));
            zhc y = zhc.y(3, fi6.M0(2131752804, null));
            boolean z3 = false;
            if (this.x == 0) {
                z = true;
            } else {
                z = false;
            }
            y.N(z);
            arrayList.add(y);
            if (this.d) {
                zhc y2 = zhc.y(4, fi6.M0(2131752797, null));
                if (this.x == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y2.N(z2);
                arrayList.add(y2);
            }
            zhc y3 = zhc.y(5, fi6.M0(2131752803, null));
            if (this.x == 2) {
                z3 = true;
            }
            y3.N(z3);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(zhc.E(null));
                arrayList.add(zhc.v(fi6.M0(2131752805, null)));
                arrayList.add(zhc.f(fi6.M0(2131752799, null), fi6.Q(this.F), 8));
                arrayList.add(zhc.f(fi6.M0(2131752802, null), fi6.Q(this.G), 9));
            }
            arrayList.add(zhc.E(null));
            zhc i2 = zhc.i(10, fi6.M0(2131752807, null));
            i2.N(this.w);
            arrayList.add(i2);
            arrayList.add(zhc.E(fi6.M0(2131752806, null)));
            arrayList.add(zhc.v(fi6.M0(2131752663, null)));
            zhc y4 = zhc.y(6, fi6.M0(2131752756, null));
            y4.N(this.s);
            arrayList.add(y4);
            zhc y5 = zhc.y(7, fi6.M0(2131752751, null));
            y5.N(!this.s);
            arrayList.add(y5);
            arrayList.add(zhc.E(null));
            this.c.a(arrayList, kjcVar, true);
            arrayList.add(zhc.E(null));
        }
    }

    public final boolean c0() {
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

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(fi6.M0(2131752813, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 7));
        this.a = this.simpleActionBar.C(1, fi6.M0(2131745586, null), null, null);
        a0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        d61 d61Var = new d61(this, new uz(this, (byte) 9));
        this.c = d61Var;
        d61Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        if (tL_businessAwayMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessAwayMessage.recipients;
        }
        d61Var.j(tL_businessRecipients);
        pjc pjcVar = new pjc(this, new c(this, (byte) 14), new ke0(this, (byte) 0), null);
        this.b = pjcVar;
        pjcVar.y1();
        this.b.setSectionsDrawBackground(true);
        pjc pjcVar2 = this.b;
        pjcVar2.h3.r = false;
        frameLayout.addView(pjcVar2, x2f.c(-1.0f, -1));
        e0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0() {
        if (!this.a.y.f) {
            if (!c0()) {
                finishFragment();
                return;
            }
            z99 d = aa9.f(this.currentAccount).d("away");
            if (this.r) {
                if (d == null) {
                    gy0.APP_ERROR.a();
                    View I1 = this.b.I1(2);
                    int i = -this.f;
                    this.f = i;
                    bm.D3(i, I1, null);
                    pjc pjcVar = this.b;
                    pjcVar.D0(pjcVar.H1(2));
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
            getMessagesStorage().o2(Y1, false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kjc kjcVar;
        if (i == ov7.H1) {
            pjc pjcVar = this.b;
            if (pjcVar != null && (kjcVar = pjcVar.h3) != null) {
                kjcVar.O(true);
            }
            a0(true);
        } else if (i == ov7.G0) {
            e0();
        }
    }

    public final void e0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me0.e0():void");
    }

    @Override
    public final ag9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (c0()) {
            if (z) {
                if (!this.r) {
                    d0();
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = fi6.M0(2131743393, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = fi6.M0(2131752795, null);
                alertDialog$Builder.j(fi6.M0(2131754201, null), new ke0(this, (byte) 1));
                alertDialog$Builder.g(fi6.M0(2131747222, null), new ke0(this, (byte) 2));
                showDialog(deVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ov7.H1);
        getNotificationCenter().b(this, ov7.G0);
        aa9.f(this.currentAccount).h();
        e0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ov7.H1);
        getNotificationCenter().n(this, ov7.G0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
