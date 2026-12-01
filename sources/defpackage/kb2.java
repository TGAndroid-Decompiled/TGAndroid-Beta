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
public final class kb2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public kb2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        m56 m56Var = (m56) this.b;
        o19 o19Var = (o19) this.c;
        synchronized (m56Var) {
            if (m56Var.b == null) {
                m56Var.a.add(o19Var);
            } else {
                m56Var.b.add(o19Var.get());
            }
        }
    }

    @Override
    public final void run() {
        xe3 xe3Var;
        int i;
        int i2 = 4;
        r0d r0dVar = null;
        switch (this.a) {
            case 0:
                ((lb2) this.b).y.d.Q = false;
                ((nz5) this.c).run();
                return;
            case 1:
                ((lb2) this.b).y.d.P = false;
                ((oz5) this.c).run();
                return;
            case 2:
                pb2 pb2Var = ((lb2) this.b).y.d;
                pb2Var.P = false;
                pb2Var.Q = false;
                ((Runnable) this.c).run();
                return;
            case 3:
                lb2 lb2Var = (lb2) this.b;
                ((TLRPC.Chat) this.c).join_request = true;
                lb2Var.h = true;
                lb2Var.c.setChecked(true);
                return;
            case 4:
                yc2 yc2Var = (yc2) this.b;
                z77 z77Var = (z77) this.c;
                if (yc2Var.Q5 == z77Var && yc2Var.B8 && yc2Var.fb != null) {
                    if (((gj8) lj8.b.get(Long.valueOf(z77Var.F0().id))) != null) {
                        yc2Var.G8 = yc2Var.F8;
                        yc2Var.E8 = true;
                        yc2Var.fb.o1(yc2Var, false);
                        return;
                    }
                    yc2Var.fb.D0(yc2Var, false);
                    return;
                }
                return;
            case 5:
                ((yc2) this.b).Q0.draw((Canvas) this.c);
                return;
            case 6:
                ((yc2) this.b).post(new jc2((yc2) this.c, (byte) 6));
                return;
            case 7:
                ((id2) this.b).a.getMessagesController().O1().k.j((ArrayList) this.c);
                return;
            case 8:
                ((nf2) this.b).b.G0((ArrayList) this.c);
                return;
            case 9:
                ((of2) this.b).b.G0((ArrayList) this.c);
                return;
            case 10:
                ((ResultCallback) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 11:
                ((of2) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 12:
                cg2 cg2Var = ((dg2) this.b).f;
                cg2Var.b = System.currentTimeMillis();
                cg2Var.c = true;
                ((of2) this.c).onComplete(null);
                return;
            case 13:
                cu0 cu0Var = (cu0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    r0dVar = new r0d(bitmap, 0, null);
                }
                cu0Var.a(r0dVar);
                return;
            case 14:
                ((eh2) this.b).getMessagesController().e3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 15:
                TLRPC.User user = (TLRPC.User) this.c;
                eh2 eh2Var = ((ug2) this.b).a;
                if (p31.a(eh2Var)) {
                    p31.C(user.first_name, eh2Var).j();
                    return;
                }
                return;
            case 16:
                gh2 gh2Var = (gh2) this.b;
                k41.a(gh2Var.a).b();
                ((xh7) this.c).run();
                gh2Var.dismiss();
                return;
            case 17:
                ((oh2) this.b).c0((TLObject) this.c);
                return;
            case 18:
                fk2 fk2Var = (fk2) this.b;
                View view = (View) this.c;
                ek2 ek2Var = (ek2) fk2Var.d;
                if ((fk2Var.a & 2) != 0) {
                    boolean c1 = ek2Var.c1(view, fk2Var.b, fk2Var.c);
                    int i3 = fk2Var.a;
                    if (c1) {
                        fk2Var.a = i3 & (-3);
                        fk2Var.e = null;
                        view.performHapticFeedback(0);
                        fk2Var.a = (fk2Var.a | 4) & (-11);
                        fk2Var.e = null;
                        return;
                    }
                    fk2Var.a = i3 | 8;
                    return;
                }
                return;
            case 19:
                ((cq2) this.b).a((SpannableString) this.c);
                return;
            case 20:
                lp2 lp2Var = (lp2) this.b;
                lp2Var.getClass();
                lp2Var.presentFragment(ov1.ga(((gp2) this.c).b.id));
                return;
            case 21:
                ((aq2) this.b).p1.presentFragment(ov1.ga(((gp2) this.c).b.id));
                return;
            case 22:
                iy7 iy7Var = (iy7) this.b;
                o19 o19Var = (o19) this.c;
                if (iy7Var.b == iy7.d) {
                    synchronized (iy7Var) {
                        xe3Var = iy7Var.a;
                        iy7Var.a = null;
                        iy7Var.b = o19Var;
                    }
                    xe3Var.i(o19Var);
                    return;
                }
                rmb.g("provide() can be called only once.");
                return;
            case 23:
                a();
                return;
            case 24:
                ((ConferenceCall) this.b).lambda$processUpdates$4((TLRPC.Updates) this.c);
                return;
            case 25:
                ((u07) this.b).F((xt2) this.c);
                return;
            case 26:
                ((pw2) this.b).j(((Long) this.c).longValue());
                return;
            case 27:
                pw2 pw2Var = (pw2) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    TLRPC.User user2 = (TLRPC.User) entry.getKey();
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) entry.getValue();
                    user2.contact = true;
                    pw2Var.f0.add(tL_contact);
                    pw2Var.g0.put(Long.valueOf(user2.id), tL_contact);
                }
                pw2Var.d(true);
                or7 notificationCenter = pw2Var.getNotificationCenter();
                int i4 = fg7.s5;
                notificationCenter.k(2, 1);
                pw2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            case 28:
                pw2 pw2Var2 = (pw2) this.b;
                hs8 hs8Var = (hs8) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    pw2Var2.a = null;
                    int i5 = 0;
                    while (i5 < accountsByType.length) {
                        Account account = accountsByType[i5];
                        int i6 = 0;
                        while (true) {
                            if (i6 < i2) {
                                TLRPC.User f = dgc.h(i6).f();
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
                    Account account2 = new Account("" + pw2Var2.getUserConfig().e(), "org.telegram.messenger");
                    pw2Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                pw2Var2.getMessagesStorage().a1(new HashMap(), false, true);
                pw2Var2.getMessagesStorage().d1(new ArrayList(), true);
                pw2Var2.b0.clear();
                pw2Var2.f0.clear();
                pw2Var2.g0.clear();
                pw2Var2.h0.clear();
                pw2Var2.j0.clear();
                pw2Var2.i0.clear();
                pw2Var2.c0.clear();
                pw2Var2.d0.clear();
                pw2Var2.e0.clear();
                pw2Var2.x.clear();
                pw2Var2.k0.clear();
                pw2Var2.l0.clear();
                pw2Var2.m0.clear();
                pw2Var2.getNotificationCenter().k(25, new Object[0]);
                pw2Var2.A(0L, false);
                hs8Var.run();
                return;
            default:
                ((pw2) this.b).a((TLRPC.User) this.c);
                return;
        }
    }
}
