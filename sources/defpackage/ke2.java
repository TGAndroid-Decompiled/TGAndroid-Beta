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
public final class ke2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ke2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        pf6 pf6Var = (pf6) this.b;
        ne9 ne9Var = (ne9) this.c;
        synchronized (pf6Var) {
            if (pf6Var.b == null) {
                pf6Var.a.add(ne9Var);
            } else {
                pf6Var.b.add(ne9Var.get());
            }
        }
    }

    @Override
    public final void run() {
        fk3 fk3Var;
        int i;
        int i2 = 4;
        xid xidVar = null;
        switch (this.a) {
            case 0:
                te2 te2Var = (te2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    te2Var.getMessagesController().h4(messages_chats.chats, false);
                    ArrayList<TLRPC.Chat> arrayList = messages_chats.chats;
                    te2Var.w = arrayList;
                    Iterator<TLRPC.Chat> it = arrayList.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (hh2.c0(next) || hh2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                te2Var.x = false;
                te2Var.y = true;
                te2Var.n0();
                return;
            case 1:
                ((pe2) this.b).y.d.T = false;
                ((n96) this.c).run();
                return;
            case 2:
                ((pe2) this.b).y.d.S = false;
                ((o96) this.c).run();
                return;
            case 3:
                te2 te2Var2 = ((pe2) this.b).y.d;
                te2Var2.S = false;
                te2Var2.T = false;
                ((Runnable) this.c).run();
                return;
            case 4:
                pe2 pe2Var = (pe2) this.b;
                ((TLRPC.Chat) this.c).join_request = true;
                pe2Var.h = true;
                pe2Var.c.setChecked(true);
                return;
            case 5:
                eg2 eg2Var = (eg2) this.b;
                fi7 fi7Var = (fi7) this.c;
                if (eg2Var.W5 == fi7Var && eg2Var.J8 && eg2Var.rb != null) {
                    if (((pv8) uv8.b.get(Long.valueOf(fi7Var.I0().id))) != null) {
                        eg2Var.O8 = eg2Var.N8;
                        eg2Var.M8 = true;
                        eg2Var.rb.h1(eg2Var, false);
                        return;
                    }
                    eg2Var.rb.A0(eg2Var, false);
                    return;
                }
                return;
            case 6:
                ((eg2) this.b).T0.draw((Canvas) this.c);
                return;
            case 7:
                ((eg2) this.b).post(new mf2((eg2) this.c, (byte) 8));
                return;
            case 8:
                ((pg2) this.b).a.getMessagesController().R1().k.j((ArrayList) this.c);
                return;
            case 9:
                ((xi2) this.b).b.H0((ArrayList) this.c);
                return;
            case 10:
                ((yi2) this.b).b.H0((ArrayList) this.c);
                return;
            case 11:
                ((ResultCallback) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 12:
                ((yi2) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 13:
                nj2 nj2Var = ((oj2) this.b).f;
                nj2Var.b = System.currentTimeMillis();
                nj2Var.c = true;
                ((yi2) this.c).onComplete(null);
                return;
            case 14:
                mw0 mw0Var = (mw0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    xidVar = new xid(bitmap, 0, null);
                }
                mw0Var.a(xidVar);
                return;
            case 15:
                ((qk2) this.b).getMessagesController().i3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 16:
                TLRPC.User user = (TLRPC.User) this.c;
                qk2 qk2Var = ((gk2) this.b).a;
                if (d61.a(qk2Var)) {
                    d61.C(user.first_name, qk2Var).j();
                    return;
                }
                return;
            case 17:
                uk2 uk2Var = (uk2) this.b;
                y61.a(uk2Var.a).b();
                ((ds7) this.c).run();
                uk2Var.dismiss();
                return;
            case 18:
                ((dl2) this.b).j0((TLObject) this.c);
                return;
            case 19:
                tn2 tn2Var = (tn2) this.b;
                View view = (View) this.c;
                sn2 sn2Var = (sn2) tn2Var.d;
                if ((tn2Var.a & 2) != 0) {
                    boolean i0 = sn2Var.i0(view, tn2Var.b, tn2Var.c);
                    int i3 = tn2Var.a;
                    if (i0) {
                        tn2Var.a = i3 & (-3);
                        tn2Var.e = null;
                        view.performHapticFeedback(0);
                        tn2Var.a = (tn2Var.a | 4) & (-11);
                        tn2Var.e = null;
                        return;
                    }
                    tn2Var.a = i3 | 8;
                    return;
                }
                return;
            case 20:
                ((st2) this.b).a((SpannableString) this.c);
                return;
            case 21:
                ct2 ct2Var = (ct2) this.b;
                ct2Var.getClass();
                ct2Var.presentFragment(yx1.na(((ws2) this.c).b.id));
                return;
            case 22:
                ((qt2) this.b).s1.presentFragment(yx1.na(((ws2) this.c).b.id));
                return;
            case 23:
                qa8 qa8Var = (qa8) this.b;
                ne9 ne9Var = (ne9) this.c;
                if (qa8Var.b == qa8.d) {
                    synchronized (qa8Var) {
                        fk3Var = qa8Var.a;
                        qa8Var.a = null;
                        qa8Var.b = ne9Var;
                    }
                    fk3Var.k(ne9Var);
                    return;
                }
                w5c.h("provide() can be called only once.");
                return;
            case 24:
                a();
                return;
            case 25:
                ((ConferenceCall) this.b).lambda$processUpdates$4((TLRPC.Updates) this.c);
                return;
            case 26:
                ((bb7) this.b).D((tx2) this.c);
                return;
            case 27:
                ((j03) this.b).j(((Long) this.c).longValue());
                return;
            case 28:
                j03 j03Var = (j03) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    TLRPC.User user2 = (TLRPC.User) entry.getKey();
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) entry.getValue();
                    user2.contact = true;
                    j03Var.i0.add(tL_contact);
                    j03Var.j0.put(Long.valueOf(user2.id), tL_contact);
                }
                j03Var.d(true);
                j38 notificationCenter = j03Var.getNotificationCenter();
                int i4 = pq7.A5;
                notificationCenter.k(2, 1);
                j03Var.getNotificationCenter().k(25, new Object[0]);
                return;
            default:
                j03 j03Var2 = (j03) this.b;
                t49 t49Var = (t49) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    j03Var2.a = null;
                    int i5 = 0;
                    while (i5 < accountsByType.length) {
                        Account account = accountsByType[i5];
                        int i6 = 0;
                        while (true) {
                            if (i6 < i2) {
                                TLRPC.User f = hwc.h(i6).f();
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
                    Account account2 = new Account("" + j03Var2.getUserConfig().e(), "org.telegram.messenger");
                    j03Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                j03Var2.getMessagesStorage().d1(new HashMap(), false, true);
                j03Var2.getMessagesStorage().g1(new ArrayList(), true);
                j03Var2.e0.clear();
                j03Var2.i0.clear();
                j03Var2.j0.clear();
                j03Var2.k0.clear();
                j03Var2.m0.clear();
                j03Var2.l0.clear();
                j03Var2.f0.clear();
                j03Var2.g0.clear();
                j03Var2.h0.clear();
                j03Var2.x.clear();
                j03Var2.n0.clear();
                j03Var2.o0.clear();
                j03Var2.p0.clear();
                j03Var2.getNotificationCenter().k(25, new Object[0]);
                j03Var2.A(0L, false);
                t49Var.run();
                return;
        }
    }
}
