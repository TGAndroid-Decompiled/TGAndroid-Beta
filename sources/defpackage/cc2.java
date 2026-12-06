package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cc2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public cc2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        w66 w66Var = (w66) this.b;
        v39 v39Var = (v39) this.c;
        synchronized (w66Var) {
            if (w66Var.b == null) {
                w66Var.a.add(v39Var);
            } else {
                w66Var.b.add(v39Var.get());
            }
        }
    }

    @Override
    public final void run() {
        wf3 wf3Var;
        int i;
        int i2 = 4;
        j3d j3dVar = null;
        switch (this.a) {
            case 0:
                ((dc2) this.b).y.d.Q = false;
                ((x06) this.c).run();
                return;
            case 1:
                ((dc2) this.b).y.d.P = false;
                ((y06) this.c).run();
                return;
            case 2:
                hc2 hc2Var = ((dc2) this.b).y.d;
                hc2Var.P = false;
                hc2Var.Q = false;
                ((Runnable) this.c).run();
                return;
            case 3:
                dc2 dc2Var = (dc2) this.b;
                ((TLRPC.Chat) this.c).join_request = true;
                dc2Var.h = true;
                dc2Var.c.setChecked(true);
                return;
            case 4:
                qd2 qd2Var = (qd2) this.b;
                k97 k97Var = (k97) this.c;
                if (qd2Var.S5 == k97Var && qd2Var.D8 && qd2Var.hb != null) {
                    if (((kl8) pl8.b.get(Long.valueOf(k97Var.F0().id))) != null) {
                        qd2Var.I8 = qd2Var.H8;
                        qd2Var.G8 = true;
                        qd2Var.hb.o1(qd2Var, false);
                        return;
                    }
                    qd2Var.hb.z0(qd2Var, false);
                    return;
                }
                return;
            case 5:
                ((qd2) this.b).P0.draw((Canvas) this.c);
                return;
            case 6:
                ((qd2) this.b).post(new ad2((qd2) this.c, (byte) 6));
                return;
            case 7:
                ((ae2) this.b).a.getMessagesController().O1().k.j((ArrayList) this.c);
                return;
            case 8:
                ((fg2) this.b).b.G0((ArrayList) this.c);
                return;
            case 9:
                ((gg2) this.b).b.G0((ArrayList) this.c);
                return;
            case 10:
                ((ResultCallback) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 11:
                ((gg2) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 12:
                ug2 ug2Var = ((vg2) this.b).f;
                ug2Var.b = System.currentTimeMillis();
                ug2Var.c = true;
                ((gg2) this.c).onComplete(null);
                return;
            case 13:
                uu0 uu0Var = (uu0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    j3dVar = new j3d(bitmap, 0, null);
                }
                uu0Var.a(j3dVar);
                return;
            case 14:
                ((wh2) this.b).getMessagesController().e3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 15:
                TLRPC.User user = (TLRPC.User) this.c;
                wh2 wh2Var = ((mh2) this.b).a;
                if (h41.a(wh2Var)) {
                    h41.C(user.first_name, wh2Var).j();
                    return;
                }
                return;
            case 16:
                yh2 yh2Var = (yh2) this.b;
                c51.a(yh2Var.a).b();
                ((ej7) this.c).run();
                yh2Var.dismiss();
                return;
            case 17:
                ((gi2) this.b).c0((TLObject) this.c);
                return;
            case 18:
                xk2 xk2Var = (xk2) this.b;
                View view = (View) this.c;
                wk2 wk2Var = (wk2) xk2Var.d;
                if ((xk2Var.a & 2) != 0) {
                    boolean T0 = wk2Var.T0(view, xk2Var.b, xk2Var.c);
                    int i3 = xk2Var.a;
                    if (T0) {
                        xk2Var.a = i3 & (-3);
                        xk2Var.e = null;
                        view.performHapticFeedback(0);
                        xk2Var.a = (xk2Var.a | 4) & (-11);
                        xk2Var.e = null;
                        return;
                    }
                    xk2Var.a = i3 | 8;
                    return;
                }
                return;
            case 19:
                ((uq2) this.b).a((SpannableString) this.c);
                return;
            case 20:
                dq2 dq2Var = (dq2) this.b;
                dq2Var.getClass();
                dq2Var.presentFragment(gw1.ga(((yp2) this.c).b.id));
                return;
            case 21:
                ((sq2) this.b).p1.presentFragment(gw1.ga(((yp2) this.c).b.id));
                return;
            case 22:
                n08 n08Var = (n08) this.b;
                v39 v39Var = (v39) this.c;
                if (n08Var.b == n08.d) {
                    synchronized (n08Var) {
                        wf3Var = n08Var.a;
                        n08Var.a = null;
                        n08Var.b = v39Var;
                    }
                    wf3Var.g(v39Var);
                    return;
                }
                fpb.c("provide() can be called only once.");
                return;
            case 23:
                a();
                return;
            case 24:
                ((ConferenceCall) this.b).lambda$processUpdates$4((TLRPC.Updates) this.c);
                return;
            case 25:
                ((f27) this.b).F((uu2) this.c);
                return;
            case 26:
                ((nx2) this.b).j(((Long) this.c).longValue());
                return;
            case 27:
                nx2 nx2Var = (nx2) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    TLRPC.User user2 = (TLRPC.User) entry.getKey();
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) entry.getValue();
                    user2.contact = true;
                    nx2Var.f0.add(tL_contact);
                    nx2Var.g0.put(Long.valueOf(user2.id), tL_contact);
                }
                nx2Var.d(true);
                yt7 notificationCenter = nx2Var.getNotificationCenter();
                int i4 = qh7.w5;
                notificationCenter.k(2, 1);
                nx2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            case 28:
                nx2 nx2Var2 = (nx2) this.b;
                mu8 mu8Var = (mu8) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    nx2Var2.a = null;
                    int i5 = 0;
                    while (i5 < accountsByType.length) {
                        Account account = accountsByType[i5];
                        int i6 = 0;
                        while (true) {
                            if (i6 < i2) {
                                TLRPC.User f = uic.h(i6).f();
                                if (f != null) {
                                    String str = account.name;
                                    i = i2;
                                    if (str.equals("" + f.id)) {
                                        accountManager.removeAccount(account, null, null);
                                    }
                                } else {
                                    i = i2;
                                }
                                i6++;
                                i2 = i;
                            } else {
                                i = i2;
                            }
                        }
                        i5++;
                        i2 = i;
                    }
                } catch (Throwable unused) {
                }
                try {
                    Account account2 = new Account("" + nx2Var2.getUserConfig().e(), "org.telegram.messenger");
                    nx2Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                nx2Var2.getMessagesStorage().b1(new HashMap(), false, true);
                nx2Var2.getMessagesStorage().e1(new ArrayList(), true);
                nx2Var2.b0.clear();
                nx2Var2.f0.clear();
                nx2Var2.g0.clear();
                nx2Var2.h0.clear();
                nx2Var2.j0.clear();
                nx2Var2.i0.clear();
                nx2Var2.c0.clear();
                nx2Var2.d0.clear();
                nx2Var2.e0.clear();
                nx2Var2.x.clear();
                nx2Var2.k0.clear();
                nx2Var2.l0.clear();
                nx2Var2.m0.clear();
                nx2Var2.getNotificationCenter().k(25, new Object[0]);
                nx2Var2.A(0L, false);
                mu8Var.run();
                return;
            default:
                ((nx2) this.b).a((TLRPC.User) this.c);
                return;
        }
    }
}
