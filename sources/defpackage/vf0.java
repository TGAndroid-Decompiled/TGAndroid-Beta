package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class vf0 extends e implements a38 {
    public int H;
    public int I;
    public int J;
    public q4b a;
    public cee b;
    public o71 c;
    public boolean d;
    public boolean e;
    public int f;
    public r1c h;
    public byte n;
    public boolean r;
    public boolean s;
    public boolean w;
    public byte x;
    public int y;

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(qo6.M0(2131752781, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 7));
        this.a = this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null);
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        o71 o71Var = new o71(this, new f00(this, (byte) 11));
        this.c = o71Var;
        o71Var.h = this.s;
        r1c r1cVar = this.h;
        if (r1cVar == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = r1cVar.recipients;
        }
        o71Var.j(tL_businessRecipients);
        cee ceeVar = new cee(this, new d(this, (byte) 14), new tf0(this, (byte) 0), null);
        this.b = ceeVar;
        ceeVar.z1();
        this.b.setSectionsDrawBackground(true);
        cee ceeVar2 = this.b;
        ceeVar2.j3.r = false;
        frameLayout.addView(ceeVar2, tzg.c(-1.0f, -1));
        l0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wde wdeVar;
        if (i == e38.H1) {
            cee ceeVar = this.b;
            if (ceeVar != null && (wdeVar = ceeVar.j3) != null) {
                wdeVar.O(true);
            }
            h0(true);
        } else if (i == e38.G0) {
            l0();
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(j0(), z);
    }

    public final void i0(ArrayList arrayList, wde wdeVar) {
        boolean z;
        boolean z2;
        String M0 = qo6.M0(2131752781, null);
        String M02 = qo6.M0(2131752778, null);
        lce lceVar = new lce(2);
        lceVar.m = M0;
        lceVar.p = M02;
        lceVar.n = "RestrictedEmoji";
        lceVar.o = "💤";
        arrayList.add(lceVar);
        lce i = lce.i(1, qo6.M0(2131752764, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(lce.E(null));
        if (this.r) {
            oi9 d = pi9.f(this.currentAccount).d("away");
            if (d != null) {
                lce lceVar2 = new lce(17);
                lceVar2.H = d;
                arrayList.add(lceVar2);
            } else {
                lce c = lce.c(2, 2131232036, qo6.M0(2131752780, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(lce.E(null));
            arrayList.add(lce.v(qo6.M0(2131752773, null)));
            lce y = lce.y(3, qo6.M0(2131752772, null));
            boolean z3 = false;
            if (this.x == 0) {
                z = true;
            } else {
                z = false;
            }
            y.N(z);
            arrayList.add(y);
            if (this.d) {
                lce y2 = lce.y(4, qo6.M0(2131752765, null));
                if (this.x == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y2.N(z2);
                arrayList.add(y2);
            }
            lce y3 = lce.y(5, qo6.M0(2131752771, null));
            if (this.x == 2) {
                z3 = true;
            }
            y3.N(z3);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(lce.E(null));
                arrayList.add(lce.v(qo6.M0(2131752773, null)));
                arrayList.add(lce.f(qo6.M0(2131752767, null), qo6.Q(this.I), 8));
                arrayList.add(lce.f(qo6.M0(2131752770, null), qo6.Q(this.J), 9));
            }
            arrayList.add(lce.E(null));
            lce i2 = lce.i(10, qo6.M0(2131752775, null));
            i2.N(this.w);
            arrayList.add(i2);
            arrayList.add(lce.E(qo6.M0(2131752774, null)));
            arrayList.add(lce.v(qo6.M0(2131752631, null)));
            lce y4 = lce.y(6, qo6.M0(2131752724, null));
            y4.N(this.s);
            arrayList.add(y4);
            lce y5 = lce.y(7, qo6.M0(2131752719, null));
            y5.N(!this.s);
            arrayList.add(y5);
            arrayList.add(lce.E(null));
            this.c.a(arrayList, wdeVar, true);
            arrayList.add(lce.E(null));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0() {
        boolean z;
        o71 o71Var;
        if (this.e) {
            boolean z2 = this.r;
            r1c r1cVar = this.h;
            if (r1cVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z2 == z) {
                if (z2 && r1cVar != null) {
                    if (r1cVar.recipients.exclude_selected == this.s && ((o71Var = this.c) == null || !o71Var.g())) {
                        byte b = this.n;
                        byte b2 = this.x;
                        if (b != b2 || this.h.offline_only != this.w || (b2 == 2 && (this.y != this.I || this.H != this.J))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void k0() {
        if (!this.a.y.f) {
            if (!j0()) {
                finishFragment();
                return;
            }
            oi9 d = pi9.f(this.currentAccount).d("away");
            if (this.r) {
                if (d == null) {
                    oz0.APP_ERROR.a();
                    View K1 = this.b.K1(2);
                    int i = -this.f;
                    this.f = i;
                    an.F3(i, K1, null);
                    cee ceeVar = this.b;
                    ceeVar.E0(ceeVar.J1(2));
                    return;
                } else if (!this.c.k(this.b)) {
                    return;
                }
            }
            this.a.b(true);
            TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
            ?? tLMethod = new TLMethod();
            if (this.r) {
                TL_account.TL_inputBusinessAwayMessage tL_inputBusinessAwayMessage = new TL_account.TL_inputBusinessAwayMessage();
                tLMethod.message = tL_inputBusinessAwayMessage;
                tL_inputBusinessAwayMessage.offline_only = this.w;
                tL_inputBusinessAwayMessage.shortcut_id = d.a;
                tL_inputBusinessAwayMessage.recipients = this.c.e();
                byte b = this.x;
                if (b == 0) {
                    tLMethod.message.schedule = new TLObject();
                } else if (b == 1) {
                    tLMethod.message.schedule = new TLObject();
                } else if (b == 2) {
                    ?? tLObject = new TLObject();
                    tLObject.start_date = this.I;
                    tLObject.end_date = this.J;
                    tLMethod.message.schedule = tLObject;
                }
                if (c2 != null) {
                    c2.flags2 |= 8;
                    ?? tLObject2 = new TLObject();
                    c2.business_away_message = tLObject2;
                    tLObject2.offline_only = this.w;
                    tLObject2.shortcut_id = d.a;
                    tLObject2.recipients = this.c.f();
                    c2.business_away_message.schedule = tLMethod.message.schedule;
                }
            } else if (c2 != null) {
                c2.flags2 &= -9;
                c2.business_away_message = null;
            }
            getConnectionsManager().sendRequest(tLMethod, new sg(this, (byte) 2));
            getMessagesStorage().q2(c2, false);
        }
    }

    public final void l0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf0.l0():void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (j0()) {
            if (z) {
                if (!this.r) {
                    k0();
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = qo6.M0(2131743284, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131752763, null);
                alertDialog$Builder.j(qo6.M0(2131754169, null), new tf0(this, (byte) 1));
                alertDialog$Builder.g(qo6.M0(2131747145, null), new tf0(this, (byte) 2));
                showDialog(dfVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, e38.H1);
        getNotificationCenter().b(this, e38.G0);
        pi9.f(this.currentAccount).h();
        l0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.H1);
        getNotificationCenter().n(this, e38.G0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
