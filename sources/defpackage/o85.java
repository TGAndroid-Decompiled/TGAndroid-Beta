package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class o85 extends e implements gr7 {
    public kqa a;
    public qec b;
    public g51 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public TL_account.TL_businessGreetingMessage n;
    public boolean r;
    public boolean s;
    public int w;

    public o85() {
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
                this.e[i] = ue6.G(iArr2[i], "DaysSchedule", new Object[0]);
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

    public final void Z(ArrayList arrayList, lec lecVar) {
        String M0 = ue6.M0(2131752748, null);
        String M02 = ue6.M0(2131752746, null);
        cdc cdcVar = new cdc(2);
        cdcVar.m = M0;
        cdcVar.p = M02;
        cdcVar.n = "RestrictedEmoji";
        cdcVar.o = "👋";
        arrayList.add(cdcVar);
        cdc i = cdc.i(1, ue6.M0(2131752742, null));
        i.L(this.r);
        arrayList.add(i);
        arrayList.add(cdc.C(null));
        if (this.r) {
            n59 d = o59.f(this.currentAccount).d("hello");
            if (d != null) {
                cdc cdcVar2 = new cdc(17);
                cdcVar2.H = d;
                arrayList.add(cdcVar2);
            } else {
                cdc c = cdc.c(2, 2131232029, ue6.M0(2131752747, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(cdc.C(null));
            arrayList.add(cdc.u(ue6.M0(2131752661, null)));
            cdc x = cdc.x(3, ue6.M0(2131752754, null));
            x.L(this.s);
            arrayList.add(x);
            cdc x2 = cdc.x(4, ue6.M0(2131752749, null));
            x2.L(!this.s);
            arrayList.add(x2);
            arrayList.add(cdc.C(null));
            this.c.a(arrayList, lecVar, true);
            arrayList.add(cdc.C(ue6.M0(2131752743, null)));
            arrayList.add(cdc.u(ue6.M0(2131752745, null)));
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
            dl3 dl3Var = new dl3(this, (byte) 15);
            cdc cdcVar3 = new cdc(14);
            cdcVar3.q = this.e;
            cdcVar3.A = i2;
            cdcVar3.D = dl3Var;
            cdcVar3.C = -1L;
            arrayList.add(cdcVar3);
            arrayList.add(cdc.C(ue6.M0(2131752744, null)));
        }
    }

    public final boolean a0() {
        boolean z;
        g51 g51Var;
        if (this.f) {
            boolean z2 = this.r;
            TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
            if (tL_businessGreetingMessage != null) {
                z = true;
            } else {
                z = false;
            }
            if (z2 != z || (z2 && tL_businessGreetingMessage != null && (tL_businessGreetingMessage.no_activity_days != this.w || tL_businessGreetingMessage.recipients.exclude_selected != this.s || ((g51Var = this.c) != null && g51Var.g())))) {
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
            n59 d = o59.f(this.currentAccount).d("hello");
            if (this.r) {
                if (d == null) {
                    jx0.APP_ERROR.a();
                    View H1 = this.b.H1(2);
                    int i = -this.h;
                    this.h = i;
                    gl.B3(i, H1, null);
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
            getConnectionsManager().sendRequest(updatebusinessgreetingmessage, new l45(this, (byte) 1));
            getMessagesStorage().l2(Y1, false);
        }
    }

    public final void c0() {
        boolean z;
        int i;
        boolean z2;
        lec lecVar;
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
        g51 g51Var = this.c;
        if (g51Var != null) {
            if (tL_businessGreetingMessage == null) {
                tL_businessRecipients = null;
            } else {
                tL_businessRecipients = tL_businessGreetingMessage.recipients;
            }
            g51Var.j(tL_businessRecipients);
        }
        qec qecVar = this.b;
        if (qecVar != null && (lecVar = qecVar.g3) != null) {
            lecVar.O(true);
        }
        Y(true);
        this.f = true;
    }

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ue6.M0(2131752748, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 22));
        this.a = this.simpleActionBar.C(1, ue6.M0(2131745666, null), null, null);
        Y(false);
        FrameLayout frameLayout = new FrameLayout(context);
        g51 g51Var = new g51(this, new lj4(this, (byte) 29));
        this.c = g51Var;
        g51Var.n = true;
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
        if (tL_businessGreetingMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessGreetingMessage.recipients;
        }
        g51Var.j(tL_businessRecipients);
        qec qecVar = new qec(this, new ew4(this, (byte) 9), new n85(this, (byte) 2), null);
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
                hdVar.U = ue6.M0(2131752741, null);
                alertDialog$Builder.j(ue6.M0(2131754201, null), new n85(this, (byte) 0));
                alertDialog$Builder.g(ue6.M0(2131747299, null), new n85(this, (byte) 1));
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
