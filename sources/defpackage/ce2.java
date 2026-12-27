package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ce2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ce2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        hf6 hf6Var = (hf6) this.b;
        ke9 ke9Var = (ke9) this.c;
        synchronized (hf6Var) {
            if (hf6Var.b == null) {
                hf6Var.a.add(ke9Var);
            } else {
                hf6Var.b.add(ke9Var.get());
            }
        }
    }

    @Override
    public final void run() {
        wj3 wj3Var;
        int i;
        int i2 = 4;
        f2f f2fVar = null;
        switch (this.a) {
            case 0:
                le2 le2Var = (le2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof glc) {
                    glc glcVar = (glc) tLObject;
                    le2Var.getMessagesController().j4(glcVar.chats, false);
                    ArrayList<TLRPC.Chat> arrayList = glcVar.chats;
                    le2Var.w = arrayList;
                    Iterator<TLRPC.Chat> it = arrayList.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (yg2.c0(next) || yg2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                le2Var.x = false;
                le2Var.y = true;
                le2Var.o0();
                return;
            case 1:
                ((he2) this.b).y.d.T = false;
                ((f96) this.c).run();
                return;
            case 2:
                ((he2) this.b).y.d.S = false;
                ((g96) this.c).run();
                return;
            case 3:
                le2 le2Var2 = ((he2) this.b).y.d;
                le2Var2.S = false;
                le2Var2.T = false;
                ((Runnable) this.c).run();
                return;
            case 4:
                he2 he2Var = (he2) this.b;
                ((TLRPC.Chat) this.c).join_request = true;
                he2Var.h = true;
                he2Var.c.setChecked(true);
                return;
            case 5:
                wf2 wf2Var = (wf2) this.b;
                vh7 vh7Var = (vh7) this.c;
                if (wf2Var.W5 == vh7Var && wf2Var.J8 && wf2Var.rb != null) {
                    if (((lv8) qv8.b.get(Long.valueOf(vh7Var.I0().id))) != null) {
                        wf2Var.O8 = wf2Var.N8;
                        wf2Var.M8 = true;
                        wf2Var.rb.l1(wf2Var, false);
                        return;
                    }
                    wf2Var.rb.B0(wf2Var, false);
                    return;
                }
                return;
            case 6:
                ((wf2) this.b).T0.draw((Canvas) this.c);
                return;
            case 7:
                ((wf2) this.b).post(new ef2((wf2) this.c, (byte) 8));
                return;
            case 8:
                ((gg2) this.b).a.getMessagesController().S1().k.j((ArrayList) this.c);
                return;
            case 9:
                ((oi2) this.b).b.H0((ArrayList) this.c);
                return;
            case 10:
                ((pi2) this.b).b.H0((ArrayList) this.c);
                return;
            case 11:
                ((ResultCallback) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 12:
                ((pi2) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 13:
                ej2 ej2Var = ((fj2) this.b).f;
                ej2Var.b = System.currentTimeMillis();
                ej2Var.c = true;
                ((pi2) this.c).onComplete(null);
                return;
            case 14:
                hw0 hw0Var = (hw0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    f2fVar = new f2f(bitmap, 0, null);
                }
                hw0Var.a(f2fVar);
                return;
            case 15:
                ((hk2) this.b).getMessagesController().j3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 16:
                TLRPC.User user = (TLRPC.User) this.c;
                hk2 hk2Var = ((xj2) this.b).a;
                if (x51.a(hk2Var)) {
                    x51.C(user.first_name, hk2Var).j();
                    return;
                }
                return;
            case 17:
                lk2 lk2Var = (lk2) this.b;
                s61.a(lk2Var.a).b();
                ((xr7) this.c).run();
                lk2Var.dismiss();
                return;
            case 18:
                ((uk2) this.b).k0((TLObject) this.c);
                return;
            case 19:
                ln2 ln2Var = (ln2) this.b;
                View view = (View) this.c;
                kn2 kn2Var = (kn2) ln2Var.d;
                if ((ln2Var.a & 2) != 0) {
                    boolean I = kn2Var.I(view, ln2Var.b, ln2Var.c);
                    int i3 = ln2Var.a;
                    if (I) {
                        ln2Var.a = i3 & (-3);
                        ln2Var.e = null;
                        view.performHapticFeedback(0);
                        ln2Var.a = (ln2Var.a | 4) & (-11);
                        ln2Var.e = null;
                        return;
                    }
                    ln2Var.a = i3 | 8;
                    return;
                }
                return;
            case 20:
                ((kt2) this.b).a((SpannableString) this.c);
                return;
            case 21:
                us2 us2Var = (us2) this.b;
                us2Var.getClass();
                us2Var.presentFragment(rx1.ra(((os2) this.c).b.id));
                return;
            case 22:
                ((it2) this.b).s1.presentFragment(rx1.ra(((os2) this.c).b.id));
                return;
            case 23:
                ma8 ma8Var = (ma8) this.b;
                ke9 ke9Var = (ke9) this.c;
                if (ma8Var.b == ma8.d) {
                    synchronized (ma8Var) {
                        wj3Var = ma8Var.a;
                        ma8Var.a = null;
                        ma8Var.b = ke9Var;
                    }
                    wj3Var.g(ke9Var);
                    return;
                }
                dld.b("provide() can be called only once.");
                return;
            case 24:
                a();
                return;
            case 25:
                ((ConferenceCall) this.b).lambda$processUpdates$4((TLRPC.Updates) this.c);
                return;
            case 26:
                ((ta7) this.b).D((lx2) this.c);
                return;
            case 27:
                ((b03) this.b).j(((Long) this.c).longValue());
                return;
            case 28:
                b03 b03Var = (b03) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    TLRPC.User user2 = (TLRPC.User) entry.getKey();
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) entry.getValue();
                    user2.contact = true;
                    b03Var.i0.add(tL_contact);
                    b03Var.j0.put(Long.valueOf(user2.id), tL_contact);
                }
                b03Var.d(true);
                e38 notificationCenter = b03Var.getNotificationCenter();
                int i4 = kq7.A5;
                notificationCenter.k(2, 1);
                b03Var.getNotificationCenter().k(25, new Object[0]);
                return;
            default:
                b03 b03Var2 = (b03) this.b;
                o49 o49Var = (o49) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    b03Var2.a = null;
                    int i5 = 0;
                    while (i5 < accountsByType.length) {
                        Account account = accountsByType[i5];
                        int i6 = 0;
                        while (true) {
                            if (i6 < i2) {
                                TLRPC.User f = mfe.h(i6).f();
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
                    Account account2 = new Account("" + b03Var2.getUserConfig().e(), "org.telegram.messenger");
                    b03Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                b03Var2.getMessagesStorage().e1(new HashMap(), false, true);
                b03Var2.getMessagesStorage().h1(new ArrayList(), true);
                b03Var2.e0.clear();
                b03Var2.i0.clear();
                b03Var2.j0.clear();
                b03Var2.k0.clear();
                b03Var2.m0.clear();
                b03Var2.l0.clear();
                b03Var2.f0.clear();
                b03Var2.g0.clear();
                b03Var2.h0.clear();
                b03Var2.x.clear();
                b03Var2.n0.clear();
                b03Var2.o0.clear();
                b03Var2.p0.clear();
                b03Var2.getNotificationCenter().k(25, new Object[0]);
                b03Var2.A(0L, false);
                o49Var.run();
                return;
        }
    }
}
