package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBusinessGreetingMessage;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class gc5 extends e implements tw7 {
    public gxa a;
    public pmc b;
    public a61 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public TL_account.TL_businessGreetingMessage n;
    public boolean r;
    public boolean s;
    public int w;

    public gc5() {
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
                this.e[i] = wi6.G(iArr2[i], "DaysSchedule", new Object[0]);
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

    public final void a0(ArrayList arrayList, jmc jmcVar) {
        String M0 = wi6.M0(2131752750, null);
        String M02 = wi6.M0(2131752748, null);
        ykc ykcVar = new ykc(2);
        ykcVar.m = M0;
        ykcVar.p = M02;
        ykcVar.n = "RestrictedEmoji";
        ykcVar.o = "👋";
        arrayList.add(ykcVar);
        ykc i = ykc.i(1, wi6.M0(2131752744, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(ykc.E(null));
        if (this.r) {
            ac9 d = bc9.f(this.currentAccount).d("hello");
            if (d != null) {
                ykc ykcVar2 = new ykc(17);
                ykcVar2.H = d;
                arrayList.add(ykcVar2);
            } else {
                ykc c = ykc.c(2, 2131232035, wi6.M0(2131752749, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(ykc.E(null));
            arrayList.add(ykc.v(wi6.M0(2131752663, null)));
            ykc y = ykc.y(3, wi6.M0(2131752756, null));
            y.N(this.s);
            arrayList.add(y);
            ykc y2 = ykc.y(4, wi6.M0(2131752751, null));
            y2.N(!this.s);
            arrayList.add(y2);
            arrayList.add(ykc.E(null));
            this.c.a(arrayList, jmcVar, true);
            arrayList.add(ykc.E(wi6.M0(2131752745, null)));
            arrayList.add(ykc.v(wi6.M0(2131752747, null)));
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
            zh3 zh3Var = new zh3(this, (byte) 17);
            ykc ykcVar3 = new ykc(14);
            ykcVar3.q = this.e;
            ykcVar3.A = i2;
            ykcVar3.D = zh3Var;
            ykcVar3.C = -1L;
            arrayList.add(ykcVar3);
            arrayList.add(ykc.E(wi6.M0(2131752746, null)));
        }
    }

    public final boolean b0() {
        boolean z;
        a61 a61Var;
        if (this.f) {
            boolean z2 = this.r;
            TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
            if (tL_businessGreetingMessage != null) {
                z = true;
            } else {
                z = false;
            }
            if (z2 != z || (z2 && tL_businessGreetingMessage != null && (tL_businessGreetingMessage.no_activity_days != this.w || tL_businessGreetingMessage.recipients.exclude_selected != this.s || ((a61Var = this.c) != null && a61Var.g())))) {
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
            ac9 d = bc9.f(this.currentAccount).d("hello");
            if (this.r) {
                if (d == null) {
                    cy0.APP_ERROR.a();
                    View J1 = this.b.J1(2);
                    int i = -this.h;
                    this.h = i;
                    bm.E3(i, J1, null);
                    return;
                } else if (!this.c.k(this.b)) {
                    return;
                }
            }
            this.a.b(true);
            TLRPC.UserFull a2 = getMessagesController().a2(getUserConfig().e());
            TLMethod_account_updateBusinessGreetingMessage tLMethod_account_updateBusinessGreetingMessage = new TLMethod_account_updateBusinessGreetingMessage();
            if (this.r) {
                TL_account.TL_inputBusinessGreetingMessage tL_inputBusinessGreetingMessage = new TL_account.TL_inputBusinessGreetingMessage();
                tLMethod_account_updateBusinessGreetingMessage.message = tL_inputBusinessGreetingMessage;
                tL_inputBusinessGreetingMessage.shortcut_id = d.a;
                tL_inputBusinessGreetingMessage.recipients = this.c.e();
                tLMethod_account_updateBusinessGreetingMessage.message.no_activity_days = this.w;
                if (a2 != null) {
                    a2.flags2 |= 4;
                    TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = new TL_account.TL_businessGreetingMessage();
                    a2.business_greeting_message = tL_businessGreetingMessage;
                    tL_businessGreetingMessage.shortcut_id = d.a;
                    tL_businessGreetingMessage.recipients = this.c.f();
                    a2.business_greeting_message.no_activity_days = this.w;
                }
            } else if (a2 != null) {
                a2.flags2 &= -5;
                a2.business_greeting_message = null;
            }
            getConnectionsManager().sendRequest(tLMethod_account_updateBusinessGreetingMessage, new tf(this, (byte) 29));
            getMessagesStorage().p2(a2, false);
        }
    }

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131752750, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 23));
        this.a = this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        a61 a61Var = new a61(this, new ya5(this, (byte) 1));
        this.c = a61Var;
        a61Var.n = true;
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
        if (tL_businessGreetingMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessGreetingMessage.recipients;
        }
        a61Var.j(tL_businessRecipients);
        pmc pmcVar = new pmc(this, new ny4(this, (byte) 9), new fc5(this, (byte) 2), null);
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
        boolean z;
        int i;
        boolean z2;
        jmc jmcVar;
        TL_account.TL_businessRecipients tL_businessRecipients;
        if (this.f) {
            return;
        }
        TLRPC.UserFull a2 = getMessagesController().a2(getUserConfig().e());
        if (a2 == null) {
            getMessagesController().q3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = a2.business_greeting_message;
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
        a61 a61Var = this.c;
        if (a61Var != null) {
            if (tL_businessGreetingMessage == null) {
                tL_businessRecipients = null;
            } else {
                tL_businessRecipients = tL_businessGreetingMessage.recipients;
            }
            a61Var.j(tL_businessRecipients);
        }
        pmc pmcVar = this.b;
        if (pmcVar != null && (jmcVar = pmcVar.g3) != null) {
            jmcVar.O(true);
        }
        Z(true);
        this.f = true;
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
                deVar.U = wi6.M0(2131752743, null);
                alertDialog$Builder.j(wi6.M0(2131754201, null), new fc5(this, (byte) 0));
                alertDialog$Builder.g(wi6.M0(2131747173, null), new fc5(this, (byte) 1));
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
