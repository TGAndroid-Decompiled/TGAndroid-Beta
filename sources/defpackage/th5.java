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
public final class th5 extends e implements r28 {
    public y3b a;
    public ptc b;
    public s71 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public TL_account.TL_businessGreetingMessage n;
    public boolean r;
    public boolean s;
    public int w;

    public th5() {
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
                this.e[i] = uo6.G(iArr2[i], "DaysSchedule", new Object[0]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(uo6.M0(2131752718, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 23));
        this.a = this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
        g0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        s71 s71Var = new s71(this, new w85(this, (byte) 9));
        this.c = s71Var;
        s71Var.n = true;
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
        if (tL_businessGreetingMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessGreetingMessage.recipients;
        }
        s71Var.j(tL_businessRecipients);
        ptc ptcVar = new ptc(this, new m35(this, (byte) 9), new sh5(this, (byte) 2), null);
        this.b = ptcVar;
        ptcVar.z1();
        this.b.setSectionsDrawBackground(true);
        ptc ptcVar2 = this.b;
        ptcVar2.j3.r = false;
        frameLayout.addView(ptcVar2, eff.c(-1.0f, -1));
        k0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jtc jtcVar;
        if (i == v28.H1) {
            ptc ptcVar = this.b;
            if (ptcVar != null && (jtcVar = ptcVar.j3) != null) {
                jtcVar.O(true);
            }
            g0(true);
        } else if (i == v28.G0) {
            k0();
        }
    }

    public final void g0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(i0(), z);
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(ArrayList arrayList, jtc jtcVar) {
        String M0 = uo6.M0(2131752718, null);
        String M02 = uo6.M0(2131752716, null);
        yrc yrcVar = new yrc(2);
        yrcVar.m = M0;
        yrcVar.p = M02;
        yrcVar.n = "RestrictedEmoji";
        yrcVar.o = "👋";
        arrayList.add(yrcVar);
        yrc i = yrc.i(1, uo6.M0(2131752712, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(yrc.E(null));
        if (this.r) {
            uh9 d = vh9.f(this.currentAccount).d("hello");
            if (d != null) {
                yrc yrcVar2 = new yrc(17);
                yrcVar2.H = d;
                arrayList.add(yrcVar2);
            } else {
                yrc c = yrc.c(2, 2131232036, uo6.M0(2131752717, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(yrc.E(null));
            arrayList.add(yrc.v(uo6.M0(2131752631, null)));
            yrc y = yrc.y(3, uo6.M0(2131752724, null));
            y.N(this.s);
            arrayList.add(y);
            yrc y2 = yrc.y(4, uo6.M0(2131752719, null));
            y2.N(!this.s);
            arrayList.add(y2);
            arrayList.add(yrc.E(null));
            this.c.a(arrayList, jtcVar, true);
            arrayList.add(yrc.E(uo6.M0(2131752713, null)));
            arrayList.add(yrc.v(uo6.M0(2131752715, null)));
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
            jq3 jq3Var = new jq3(this, (byte) 16);
            yrc yrcVar3 = new yrc(14);
            yrcVar3.q = this.e;
            yrcVar3.A = i2;
            yrcVar3.D = jq3Var;
            yrcVar3.C = -1L;
            arrayList.add(yrcVar3);
            arrayList.add(yrc.E(uo6.M0(2131752714, null)));
        }
    }

    public final boolean i0() {
        boolean z;
        s71 s71Var;
        if (this.f) {
            boolean z2 = this.r;
            TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
            if (tL_businessGreetingMessage != null) {
                z = true;
            } else {
                z = false;
            }
            if (z2 != z || (z2 && tL_businessGreetingMessage != null && (tL_businessGreetingMessage.no_activity_days != this.w || tL_businessGreetingMessage.recipients.exclude_selected != this.s || ((s71Var = this.c) != null && s71Var.g())))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (!this.a.y.f) {
            if (!i0()) {
                finishFragment();
                return;
            }
            uh9 d = vh9.f(this.currentAccount).d("hello");
            if (this.r) {
                if (d == null) {
                    sz0.APP_ERROR.a();
                    View K1 = this.b.K1(2);
                    int i = -this.h;
                    this.h = i;
                    cn.E3(i, K1, null);
                    return;
                } else if (!this.c.k(this.b)) {
                    return;
                }
            }
            this.a.b(true);
            TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
            TLMethod_account_updateBusinessGreetingMessage tLMethod_account_updateBusinessGreetingMessage = new TLMethod_account_updateBusinessGreetingMessage();
            if (this.r) {
                TL_account.TL_inputBusinessGreetingMessage tL_inputBusinessGreetingMessage = new TL_account.TL_inputBusinessGreetingMessage();
                tLMethod_account_updateBusinessGreetingMessage.message = tL_inputBusinessGreetingMessage;
                tL_inputBusinessGreetingMessage.shortcut_id = d.a;
                tL_inputBusinessGreetingMessage.recipients = this.c.e();
                tLMethod_account_updateBusinessGreetingMessage.message.no_activity_days = this.w;
                if (c2 != null) {
                    c2.flags2 |= 4;
                    TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = new TL_account.TL_businessGreetingMessage();
                    c2.business_greeting_message = tL_businessGreetingMessage;
                    tL_businessGreetingMessage.shortcut_id = d.a;
                    tL_businessGreetingMessage.recipients = this.c.f();
                    c2.business_greeting_message.no_activity_days = this.w;
                }
            } else if (c2 != null) {
                c2.flags2 &= -5;
                c2.business_greeting_message = null;
            }
            getConnectionsManager().sendRequest(tLMethod_account_updateBusinessGreetingMessage, new ug(this, (byte) 29));
            getMessagesStorage().p2(c2, false);
        }
    }

    public final void k0() {
        boolean z;
        int i;
        boolean z2;
        jtc jtcVar;
        TL_account.TL_businessRecipients tL_businessRecipients;
        if (this.f) {
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = c2.business_greeting_message;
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
        s71 s71Var = this.c;
        if (s71Var != null) {
            if (tL_businessGreetingMessage == null) {
                tL_businessRecipients = null;
            } else {
                tL_businessRecipients = tL_businessGreetingMessage.recipients;
            }
            s71Var.j(tL_businessRecipients);
        }
        ptc ptcVar = this.b;
        if (ptcVar != null && (jtcVar = ptcVar.j3) != null) {
            jtcVar.O(true);
        }
        g0(true);
        this.f = true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (i0()) {
            if (z) {
                if (!this.r) {
                    j0();
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = uo6.M0(2131743284, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131752711, null);
                alertDialog$Builder.j(uo6.M0(2131754169, null), new sh5(this, (byte) 0));
                alertDialog$Builder.g(uo6.M0(2131747145, null), new sh5(this, (byte) 1));
                showDialog(efVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v28.H1);
        getNotificationCenter().b(this, v28.G0);
        vh9.f(this.currentAccount).h();
        k0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.H1);
        getNotificationCenter().n(this, v28.G0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
