package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class k95 extends e implements as7 {
    public era a;
    public qfc b;
    public t51 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public TL_account.TL_businessGreetingMessage n;
    public boolean r;
    public boolean s;
    public int w;

    public k95() {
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
                this.e[i] = qf6.G(iArr2[i], "DaysSchedule", new Object[0]);
                i++;
            } else {
                return;
            }
        }
    }

    public final void Z(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(b0(), z);
    }

    public final void a0(ArrayList arrayList, lfc lfcVar) {
        String M0 = qf6.M0(2131752748, null);
        String M02 = qf6.M0(2131752746, null);
        cec cecVar = new cec(2);
        cecVar.m = M0;
        cecVar.p = M02;
        cecVar.n = "RestrictedEmoji";
        cecVar.o = "👋";
        arrayList.add(cecVar);
        cec i = cec.i(1, qf6.M0(2131752742, null));
        i.M(this.r);
        arrayList.add(i);
        arrayList.add(cec.D(null));
        if (this.r) {
            k69 d = l69.f(this.currentAccount).d("hello");
            if (d != null) {
                cec cecVar2 = new cec(17);
                cecVar2.H = d;
                arrayList.add(cecVar2);
            } else {
                cec c = cec.c(2, 2131232029, qf6.M0(2131752747, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(cec.D(null));
            arrayList.add(cec.v(qf6.M0(2131752661, null)));
            cec y = cec.y(3, qf6.M0(2131752754, null));
            y.M(this.s);
            arrayList.add(y);
            cec y2 = cec.y(4, qf6.M0(2131752749, null));
            y2.M(!this.s);
            arrayList.add(y2);
            arrayList.add(cec.D(null));
            this.c.a(arrayList, lfcVar, true);
            arrayList.add(cec.D(qf6.M0(2131752743, null)));
            arrayList.add(cec.v(qf6.M0(2131752745, null)));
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
            xl3 xl3Var = new xl3(this, (byte) 15);
            cec cecVar3 = new cec(14);
            cecVar3.q = this.e;
            cecVar3.A = i2;
            cecVar3.D = xl3Var;
            cecVar3.C = -1L;
            arrayList.add(cecVar3);
            arrayList.add(cec.D(qf6.M0(2131752744, null)));
        }
    }

    public final boolean b0() {
        boolean z;
        t51 t51Var;
        if (this.f) {
            boolean z2 = this.r;
            TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
            if (tL_businessGreetingMessage != null) {
                z = true;
            } else {
                z = false;
            }
            if (z2 != z || (z2 && tL_businessGreetingMessage != null && (tL_businessGreetingMessage.no_activity_days != this.w || tL_businessGreetingMessage.recipients.exclude_selected != this.s || ((t51Var = this.c) != null && t51Var.g())))) {
                return true;
            }
        }
        return false;
    }

    public final void c0() {
        if (!this.a.y.f) {
            if (!b0()) {
                finishFragment();
                return;
            }
            k69 d = l69.f(this.currentAccount).d("hello");
            if (this.r) {
                if (d == null) {
                    wx0.APP_ERROR.a();
                    View I1 = this.b.I1(2);
                    int i = -this.h;
                    this.h = i;
                    pl.C3(i, I1, null);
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
            getConnectionsManager().sendRequest(updatebusinessgreetingmessage, new h55(this, (byte) 1));
            getMessagesStorage().m2(Y1, false);
        }
    }

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(qf6.M0(2131752748, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 22));
        this.a = this.simpleActionBar.B(1, qf6.M0(2131745659, null), null, null);
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        t51 t51Var = new t51(this, new vl4(this, (byte) 28));
        this.c = t51Var;
        t51Var.n = true;
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
        if (tL_businessGreetingMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessGreetingMessage.recipients;
        }
        t51Var.j(tL_businessRecipients);
        qfc qfcVar = new qfc(this, new ax4(this, (byte) 9), new j95(this, (byte) 2), null);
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
        boolean z;
        int i;
        boolean z2;
        lfc lfcVar;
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
        t51 t51Var = this.c;
        if (t51Var != null) {
            if (tL_businessGreetingMessage == null) {
                tL_businessRecipients = null;
            } else {
                tL_businessRecipients = tL_businessGreetingMessage.recipients;
            }
            t51Var.j(tL_businessRecipients);
        }
        qfc qfcVar = this.b;
        if (qfcVar != null && (lfcVar = qfcVar.g3) != null) {
            lfcVar.O(true);
        }
        Z(true);
        this.f = true;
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
                String M0 = qf6.M0(2131743474, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131752741, null);
                alertDialog$Builder.j(qf6.M0(2131754201, null), new j95(this, (byte) 0));
                alertDialog$Builder.g(qf6.M0(2131747294, null), new j95(this, (byte) 1));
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
