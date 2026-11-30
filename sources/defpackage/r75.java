package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class r75 extends e implements hq7 {
    public fpa a;
    public odc b;
    public v41 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public TL_account.TL_businessGreetingMessage n;
    public boolean r;
    public boolean s;
    public int w;

    public r75() {
        super(null);
        int[] iArr = {7, 14, 21, 28};
        this.d = iArr;
        this.h = -4;
        this.w = 7;
        this.e = new String[iArr.length];
        int i = 0;
        while (true) {
            int[] iArr2 = this.d;
            if (i < iArr2.length) {
                this.e[i] = xd6.G(iArr2[i], "DaysSchedule", new Object[0]);
                i++;
            } else {
                return;
            }
        }
    }

    public final void Y(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(a0(), z);
    }

    public final void Z(ArrayList arrayList, jdc jdcVar) {
        String M0 = xd6.M0(2131752748, null);
        String M02 = xd6.M0(2131752746, null);
        acc accVar = new acc(2);
        accVar.m = M0;
        accVar.p = M02;
        accVar.n = "RestrictedEmoji";
        accVar.o = "👋";
        arrayList.add(accVar);
        acc i = acc.i(1, xd6.M0(2131752742, null));
        i.L(this.r);
        arrayList.add(i);
        arrayList.add(acc.C(null));
        if (this.r) {
            o49 d = p49.f(this.currentAccount).d("hello");
            if (d != null) {
                acc accVar2 = new acc(17);
                accVar2.H = d;
                arrayList.add(accVar2);
            } else {
                acc c = acc.c(2, 2131232029, xd6.M0(2131752747, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(acc.C(null));
            arrayList.add(acc.u(xd6.M0(2131752661, null)));
            acc x = acc.x(3, xd6.M0(2131752754, null));
            x.L(this.s);
            arrayList.add(x);
            acc x2 = acc.x(4, xd6.M0(2131752749, null));
            x2.L(!this.s);
            arrayList.add(x2);
            arrayList.add(acc.C(null));
            this.c.a(arrayList, jdcVar, true);
            arrayList.add(acc.C(xd6.M0(2131752743, null)));
            arrayList.add(acc.u(xd6.M0(2131752745, null)));
            int i2 = 0;
            while (true) {
                int[] iArr = this.d;
                if (i2 < iArr.length) {
                    if (iArr[i2] == this.w) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            lk3 lk3Var = new lk3(this, (byte) 15);
            acc accVar3 = new acc(14);
            accVar3.q = this.e;
            accVar3.A = i2;
            accVar3.D = lk3Var;
            accVar3.C = -1L;
            arrayList.add(accVar3);
            arrayList.add(acc.C(xd6.M0(2131752744, null)));
        }
    }

    public final boolean a0() {
        boolean z;
        v41 v41Var;
        if (this.f) {
            boolean z2 = this.r;
            TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
            if (tL_businessGreetingMessage != null) {
                z = true;
            } else {
                z = false;
            }
            if (z2 != z || (z2 && tL_businessGreetingMessage != null && (tL_businessGreetingMessage.no_activity_days != this.w || tL_businessGreetingMessage.recipients.exclude_selected != this.s || ((v41Var = this.c) != null && v41Var.g())))) {
                return true;
            }
        }
        return false;
    }

    public final void b0() {
        if (!this.a.y.f) {
            if (!a0()) {
                finishFragment();
                return;
            }
            o49 d = p49.f(this.currentAccount).d("hello");
            if (this.r) {
                if (d == null) {
                    yw0.APP_ERROR.a();
                    View E1 = this.b.E1(2);
                    int i = -this.h;
                    this.h = i;
                    hl.B3(i, E1, null);
                    return;
                } else if (!this.c.k(this.b)) {
                    return;
                }
            }
            this.a.b(true);
            TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
            TL_account.updateBusinessGreetingMessage updatebusinessgreetingmessage = new TL_account.updateBusinessGreetingMessage();
            if (this.r) {
                TL_account.TL_inputBusinessGreetingMessage tL_inputBusinessGreetingMessage = new TL_account.TL_inputBusinessGreetingMessage();
                updatebusinessgreetingmessage.message = tL_inputBusinessGreetingMessage;
                tL_inputBusinessGreetingMessage.shortcut_id = d.a;
                tL_inputBusinessGreetingMessage.recipients = this.c.e();
                updatebusinessgreetingmessage.message.no_activity_days = this.w;
                updatebusinessgreetingmessage.flags |= 1;
                if (Y1 != null) {
                    Y1.flags2 |= 4;
                    TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = new TL_account.TL_businessGreetingMessage();
                    Y1.business_greeting_message = tL_businessGreetingMessage;
                    tL_businessGreetingMessage.shortcut_id = d.a;
                    tL_businessGreetingMessage.recipients = this.c.f();
                    Y1.business_greeting_message.no_activity_days = this.w;
                }
            } else if (Y1 != null) {
                Y1.flags2 &= -5;
                Y1.business_greeting_message = null;
            }
            getConnectionsManager().sendRequest(updatebusinessgreetingmessage, new o35(this, (byte) 1));
            getMessagesStorage().l2(Y1, false);
        }
    }

    public final void c0() {
        boolean z;
        int i;
        boolean z2;
        jdc jdcVar;
        TL_account.TL_businessRecipients tL_businessRecipients;
        if (this.f) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = Y1.business_greeting_message;
        this.n = tL_businessGreetingMessage;
        if (tL_businessGreetingMessage != null) {
            z = true;
        } else {
            z = false;
        }
        this.r = z;
        if (tL_businessGreetingMessage != null) {
            i = tL_businessGreetingMessage.no_activity_days;
        } else {
            i = 7;
        }
        this.w = i;
        if (tL_businessGreetingMessage != null) {
            z2 = tL_businessGreetingMessage.recipients.exclude_selected;
        } else {
            z2 = true;
        }
        this.s = z2;
        v41 v41Var = this.c;
        if (v41Var != null) {
            if (tL_businessGreetingMessage == null) {
                tL_businessRecipients = null;
            } else {
                tL_businessRecipients = tL_businessGreetingMessage.recipients;
            }
            v41Var.j(tL_businessRecipients);
        }
        odc odcVar = this.b;
        if (odcVar != null && (jdcVar = odcVar.g3) != null) {
            jdcVar.O(true);
        }
        Y(true);
        this.f = true;
    }

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(xd6.M0(2131752748, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ug2(this, (byte) 23));
        this.a = this.simpleActionBar.t(xd6.M0(2131745666, null));
        Y(false);
        FrameLayout frameLayout = new FrameLayout(context);
        v41 v41Var = new v41(this, new qm4(this, (byte) 26));
        this.c = v41Var;
        v41Var.n = true;
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
        if (tL_businessGreetingMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessGreetingMessage.recipients;
        }
        v41Var.j(tL_businessRecipients);
        odc odcVar = new odc(this, new iv4(this, (byte) 9), new q75(this, (byte) 2), null);
        this.b = odcVar;
        odcVar.u1();
        this.b.setSectionsDrawBackground(true);
        odc odcVar2 = this.b;
        odcVar2.g3.r = false;
        frameLayout.addView(odcVar2, rwe.c(-1.0f, -1));
        c0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jdc jdcVar;
        if (i == lq7.F1) {
            odc odcVar = this.b;
            if (odcVar != null && (jdcVar = odcVar.g3) != null) {
                jdcVar.O(true);
            }
            Y(true);
        } else if (i == lq7.E0) {
            c0();
        }
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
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
                String M0 = xd6.M0(2131743482, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131752741, null);
                alertDialog$Builder.j(xd6.M0(2131754201, null), new q75(this, (byte) 0));
                alertDialog$Builder.g(xd6.M0(2131747299, null), new q75(this, (byte) 1));
                showDialog(idVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, lq7.F1);
        getNotificationCenter().b(this, lq7.E0);
        p49.f(this.currentAccount).h();
        c0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, lq7.F1);
        getNotificationCenter().n(this, lq7.E0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
