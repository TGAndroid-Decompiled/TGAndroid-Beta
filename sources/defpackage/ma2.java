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
public final class ma2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ma2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        p46 p46Var = (p46) this.b;
        k09 k09Var = (k09) this.c;
        synchronized (p46Var) {
            if (p46Var.b == null) {
                p46Var.a.add(k09Var);
            } else {
                p46Var.b.add(k09Var.get());
            }
        }
    }

    @Override
    public final void run() {
        ce3 ce3Var;
        int i;
        int i2 = 4;
        nzc nzcVar = null;
        switch (this.a) {
            case 0:
                va2 va2Var = (va2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    va2Var.getMessagesController().c4(messages_chats.chats, false);
                    ArrayList<TLRPC.Chat> arrayList = messages_chats.chats;
                    va2Var.w = arrayList;
                    Iterator<TLRPC.Chat> it = arrayList.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (gd2.c0(next) || gd2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                va2Var.x = false;
                va2Var.y = true;
                va2Var.f0();
                return;
            case 1:
                ((ra2) this.b).y.d.Q = false;
                ((py5) this.c).run();
                return;
            case 2:
                ((ra2) this.b).y.d.P = false;
                ((qy5) this.c).run();
                return;
            case 3:
                va2 va2Var2 = ((ra2) this.b).y.d;
                va2Var2.P = false;
                va2Var2.Q = false;
                ((Runnable) this.c).run();
                return;
            case 4:
                ra2 ra2Var = (ra2) this.b;
                ((TLRPC.Chat) this.c).join_request = true;
                ra2Var.h = true;
                ra2Var.c.setChecked(true);
                return;
            case 5:
                fc2 fc2Var = (fc2) this.b;
                a77 a77Var = (a77) this.c;
                if (fc2Var.Q5 == a77Var && fc2Var.B8 && fc2Var.fb != null) {
                    if (((ai8) fi8.b.get(Long.valueOf(a77Var.F0().id))) != null) {
                        fc2Var.G8 = fc2Var.F8;
                        fc2Var.E8 = true;
                        fc2Var.fb.l1(fc2Var, false);
                        return;
                    }
                    fc2Var.fb.A0(fc2Var, false);
                    return;
                }
                return;
            case 6:
                ((fc2) this.b).Q0.draw((Canvas) this.c);
                return;
            case 7:
                ((fc2) this.b).post(new qb2((fc2) this.c, (byte) 6));
                return;
            case 8:
                ((pc2) this.b).a.getMessagesController().O1().k.j((ArrayList) this.c);
                return;
            case 9:
                ((ue2) this.b).b.M0((ArrayList) this.c);
                return;
            case 10:
                ((ve2) this.b).b.M0((ArrayList) this.c);
                return;
            case 11:
                ((ResultCallback) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 12:
                ((ve2) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 13:
                jf2 jf2Var = ((kf2) this.b).f;
                jf2Var.b = System.currentTimeMillis();
                jf2Var.c = true;
                ((ve2) this.c).onComplete(null);
                return;
            case 14:
                qt0 qt0Var = (qt0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    nzcVar = new nzc(bitmap, 0, null);
                }
                qt0Var.a(nzcVar);
                return;
            case 15:
                ((lg2) this.b).getMessagesController().e3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 16:
                TLRPC.User user = (TLRPC.User) this.c;
                lg2 lg2Var = ((bg2) this.b).a;
                if (e31.a(lg2Var)) {
                    e31.C(user.first_name, lg2Var).j();
                    return;
                }
                return;
            case 17:
                ng2 ng2Var = (ng2) this.b;
                z31.a(ng2Var.a).b();
                ((yg7) this.c).run();
                ng2Var.dismiss();
                return;
            case 18:
                ((wg2) this.b).b0((TLObject) this.c);
                return;
            case 19:
                mj2 mj2Var = (mj2) this.b;
                View view = (View) this.c;
                lj2 lj2Var = (lj2) mj2Var.d;
                if ((mj2Var.a & 2) != 0) {
                    boolean W0 = lj2Var.W0(view, mj2Var.b, mj2Var.c);
                    int i3 = mj2Var.a;
                    if (W0) {
                        mj2Var.a = i3 & (-3);
                        mj2Var.e = null;
                        view.performHapticFeedback(0);
                        mj2Var.a = (mj2Var.a | 4) & (-11);
                        mj2Var.e = null;
                        return;
                    }
                    mj2Var.a = i3 | 8;
                    return;
                }
                return;
            case 20:
                ((jp2) this.b).a((SpannableString) this.c);
                return;
            case 21:
                so2 so2Var = (so2) this.b;
                so2Var.getClass();
                so2Var.presentFragment(cv1.fa(((no2) this.c).b.id));
                return;
            case 22:
                ((hp2) this.b).t1.presentFragment(cv1.fa(((no2) this.c).b.id));
                return;
            case 23:
                dx7 dx7Var = (dx7) this.b;
                k09 k09Var = (k09) this.c;
                if (dx7Var.b == dx7.d) {
                    synchronized (dx7Var) {
                        ce3Var = dx7Var.a;
                        dx7Var.a = null;
                        dx7Var.b = k09Var;
                    }
                    ce3Var.i(k09Var);
                    return;
                }
                llb.g("provide() can be called only once.");
                return;
            case 24:
                a();
                return;
            case 25:
                ((ConferenceCall) this.b).lambda$processUpdates$4((TLRPC.Updates) this.c);
                return;
            case 26:
                ((wz6) this.b).D((et2) this.c);
                return;
            case 27:
                ((wv2) this.b).j(((Long) this.c).longValue());
                return;
            case 28:
                wv2 wv2Var = (wv2) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    TLRPC.User user2 = (TLRPC.User) entry.getKey();
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) entry.getValue();
                    user2.contact = true;
                    wv2Var.f0.add(tL_contact);
                    wv2Var.g0.put(Long.valueOf(user2.id), tL_contact);
                }
                wv2Var.d(true);
                lq7 notificationCenter = wv2Var.getNotificationCenter();
                int i4 = ef7.s5;
                notificationCenter.k(2, 1);
                wv2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            default:
                wv2 wv2Var2 = (wv2) this.b;
                br8 br8Var = (br8) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    wv2Var2.a = null;
                    int i5 = 0;
                    while (i5 < accountsByType.length) {
                        Account account = accountsByType[i5];
                        int i6 = 0;
                        while (true) {
                            if (i6 < i2) {
                                TLRPC.User f = wec.h(i6).f();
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
                    Account account2 = new Account("" + wv2Var2.getUserConfig().e(), "org.telegram.messenger");
                    wv2Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                wv2Var2.getMessagesStorage().a1(new HashMap(), false, true);
                wv2Var2.getMessagesStorage().d1(new ArrayList(), true);
                wv2Var2.b0.clear();
                wv2Var2.f0.clear();
                wv2Var2.g0.clear();
                wv2Var2.h0.clear();
                wv2Var2.j0.clear();
                wv2Var2.i0.clear();
                wv2Var2.c0.clear();
                wv2Var2.d0.clear();
                wv2Var2.e0.clear();
                wv2Var2.x.clear();
                wv2Var2.k0.clear();
                wv2Var2.l0.clear();
                wv2Var2.m0.clear();
                wv2Var2.getNotificationCenter().k(25, new Object[0]);
                wv2Var2.A(0L, false);
                br8Var.run();
                return;
        }
    }
}
