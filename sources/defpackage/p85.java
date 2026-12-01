package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class p85 extends e implements jr7 {
    public nqa a;
    public tec b;
    public g51 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public TL_account.TL_businessGreetingMessage n;
    public boolean r;
    public boolean s;
    public int w;

    public p85() {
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
                this.e[i] = ve6.G(iArr2[i], "DaysSchedule", new Object[0]);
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

    public final void Z(ArrayList arrayList, oec oecVar) {
        String M0 = ve6.M0(2131752748, null);
        String M02 = ve6.M0(2131752746, null);
        fdc fdcVar = new fdc(2);
        fdcVar.m = M0;
        fdcVar.p = M02;
        fdcVar.n = "RestrictedEmoji";
        fdcVar.o = "👋";
        arrayList.add(fdcVar);
        fdc i = fdc.i(1, ve6.M0(2131752742, null));
        i.M(this.r);
        arrayList.add(i);
        arrayList.add(fdc.D(null));
        if (this.r) {
            q59 d = r59.f(this.currentAccount).d("hello");
            if (d != null) {
                fdc fdcVar2 = new fdc(17);
                fdcVar2.H = d;
                arrayList.add(fdcVar2);
            } else {
                fdc c = fdc.c(2, 2131232029, ve6.M0(2131752747, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(fdc.D(null));
            arrayList.add(fdc.v(ve6.M0(2131752661, null)));
            fdc y = fdc.y(3, ve6.M0(2131752754, null));
            y.M(this.s);
            arrayList.add(y);
            fdc y2 = fdc.y(4, ve6.M0(2131752749, null));
            y2.M(!this.s);
            arrayList.add(y2);
            arrayList.add(fdc.D(null));
            this.c.a(arrayList, oecVar, true);
            arrayList.add(fdc.D(ve6.M0(2131752743, null)));
            arrayList.add(fdc.v(ve6.M0(2131752745, null)));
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
            fdc fdcVar3 = new fdc(14);
            fdcVar3.q = this.e;
            fdcVar3.A = i2;
            fdcVar3.D = dl3Var;
            fdcVar3.C = -1L;
            arrayList.add(fdcVar3);
            arrayList.add(fdc.D(ve6.M0(2131752744, null)));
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
            q59 d = r59.f(this.currentAccount).d("hello");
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
            getConnectionsManager().sendRequest(updatebusinessgreetingmessage, new m45(this, (byte) 1));
            getMessagesStorage().l2(Y1, false);
        }
    }

    public final void c0() {
        boolean z;
        int i;
        boolean z2;
        oec oecVar;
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
        tec tecVar = this.b;
        if (tecVar != null && (oecVar = tecVar.g3) != null) {
            oecVar.O(true);
        }
        Y(true);
        this.f = true;
    }

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ve6.M0(2131752748, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 22));
        this.a = this.simpleActionBar.C(1, ve6.M0(2131745666, null), null, null);
        Y(false);
        FrameLayout frameLayout = new FrameLayout(context);
        g51 g51Var = new g51(this, new ql4(this, (byte) 27));
        this.c = g51Var;
        g51Var.n = true;
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
        if (tL_businessGreetingMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessGreetingMessage.recipients;
        }
        g51Var.j(tL_businessRecipients);
        tec tecVar = new tec(this, new fw4(this, (byte) 9), new o85(this, (byte) 2), null);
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
                hdVar.U = ve6.M0(2131752741, null);
                alertDialog$Builder.j(ve6.M0(2131754201, null), new o85(this, (byte) 0));
                alertDialog$Builder.g(ve6.M0(2131747299, null), new o85(this, (byte) 1));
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
