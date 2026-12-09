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
public final class dc2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public dc2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        d86 d86Var = (d86) this.b;
        g59 g59Var = (g59) this.c;
        synchronized (d86Var) {
            if (d86Var.b == null) {
                d86Var.a.add(g59Var);
            } else {
                d86Var.b.add(g59Var.get());
            }
        }
    }

    @Override
    public final void run() {
        ag3 ag3Var;
        int i;
        int i2 = 4;
        e4d e4dVar = null;
        switch (this.a) {
            case 0:
                mc2 mc2Var = (mc2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    mc2Var.getMessagesController().d4(messages_chats.chats, false);
                    ArrayList<TLRPC.Chat> arrayList = messages_chats.chats;
                    mc2Var.w = arrayList;
                    Iterator<TLRPC.Chat> it = arrayList.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (we2.c0(next) || we2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                mc2Var.x = false;
                mc2Var.y = true;
                mc2Var.g0();
                return;
            case 1:
                ((ic2) this.b).y.d.Q = false;
                ((b26) this.c).run();
                return;
            case 2:
                ((ic2) this.b).y.d.P = false;
                ((c26) this.c).run();
                return;
            case 3:
                mc2 mc2Var2 = ((ic2) this.b).y.d;
                mc2Var2.P = false;
                mc2Var2.Q = false;
                ((Runnable) this.c).run();
                return;
            case 4:
                ic2 ic2Var = (ic2) this.b;
                ((TLRPC.Chat) this.c).join_request = true;
                ic2Var.h = true;
                ic2Var.c.setChecked(true);
                return;
            case 5:
                vd2 vd2Var = (vd2) this.b;
                pa7 pa7Var = (pa7) this.c;
                if (vd2Var.S5 == pa7Var && vd2Var.D8 && vd2Var.hb != null) {
                    if (((rm8) wm8.b.get(Long.valueOf(pa7Var.F0().id))) != null) {
                        vd2Var.I8 = vd2Var.H8;
                        vd2Var.G8 = true;
                        vd2Var.hb.o1(vd2Var, false);
                        return;
                    }
                    vd2Var.hb.B0(vd2Var, false);
                    return;
                }
                return;
            case 6:
                ((vd2) this.b).P0.draw((Canvas) this.c);
                return;
            case 7:
                ((vd2) this.b).post(new fd2((vd2) this.c, (byte) 6));
                return;
            case 8:
                ((fe2) this.b).a.getMessagesController().O1().k.j((ArrayList) this.c);
                return;
            case 9:
                ((jg2) this.b).b.G0((ArrayList) this.c);
                return;
            case 10:
                ((kg2) this.b).b.G0((ArrayList) this.c);
                return;
            case 11:
                ((ResultCallback) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 12:
                ((kg2) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 13:
                yg2 yg2Var = ((zg2) this.b).f;
                yg2Var.b = System.currentTimeMillis();
                yg2Var.c = true;
                ((kg2) this.c).onComplete(null);
                return;
            case 14:
                zu0 zu0Var = (zu0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    e4dVar = new e4d(bitmap, 0, null);
                }
                zu0Var.a(e4dVar);
                return;
            case 15:
                ((ai2) this.b).getMessagesController().e3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 16:
                TLRPC.User user = (TLRPC.User) this.c;
                ai2 ai2Var = ((qh2) this.b).a;
                if (m41.a(ai2Var)) {
                    m41.C(user.first_name, ai2Var).j();
                    return;
                }
                return;
            case 17:
                ci2 ci2Var = (ci2) this.b;
                h51.a(ci2Var.a).b();
                ((xh7) this.c).run();
                ci2Var.dismiss();
                return;
            case 18:
                ((ki2) this.b).c0((TLObject) this.c);
                return;
            case 19:
                bl2 bl2Var = (bl2) this.b;
                View view = (View) this.c;
                al2 al2Var = (al2) bl2Var.d;
                if ((bl2Var.a & 2) != 0) {
                    boolean V0 = al2Var.V0(view, bl2Var.b, bl2Var.c);
                    int i3 = bl2Var.a;
                    if (V0) {
                        bl2Var.a = i3 & (-3);
                        bl2Var.e = null;
                        view.performHapticFeedback(0);
                        bl2Var.a = (bl2Var.a | 4) & (-11);
                        bl2Var.e = null;
                        return;
                    }
                    bl2Var.a = i3 | 8;
                    return;
                }
                return;
            case 20:
                ((zq2) this.b).a((SpannableString) this.c);
                return;
            case 21:
                iq2 iq2Var = (iq2) this.b;
                iq2Var.getClass();
                iq2Var.presentFragment(kw1.ga(((dq2) this.c).b.id));
                return;
            case 22:
                ((xq2) this.b).p1.presentFragment(kw1.ga(((dq2) this.c).b.id));
                return;
            case 23:
                s18 s18Var = (s18) this.b;
                g59 g59Var = (g59) this.c;
                if (s18Var.b == s18.d) {
                    synchronized (s18Var) {
                        ag3Var = s18Var.a;
                        s18Var.a = null;
                        s18Var.b = g59Var;
                    }
                    ag3Var.e(g59Var);
                    return;
                }
                bqb.d("provide() can be called only once.");
                return;
            case 24:
                a();
                return;
            case 25:
                ((ConferenceCall) this.b).lambda$processUpdates$4((TLRPC.Updates) this.c);
                return;
            case 26:
                ((j37) this.b).F((zu2) this.c);
                return;
            case 27:
                ((sx2) this.b).j(((Long) this.c).longValue());
                return;
            case 28:
                sx2 sx2Var = (sx2) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    TLRPC.User user2 = (TLRPC.User) entry.getKey();
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) entry.getValue();
                    user2.contact = true;
                    sx2Var.f0.add(tL_contact);
                    sx2Var.g0.put(Long.valueOf(user2.id), tL_contact);
                }
                sx2Var.d(true);
                dv7 notificationCenter = sx2Var.getNotificationCenter();
                int i4 = xi7.w5;
                notificationCenter.k(2, 1);
                sx2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            default:
                sx2 sx2Var2 = (sx2) this.b;
                rv8 rv8Var = (rv8) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    sx2Var2.a = null;
                    int i5 = 0;
                    while (i5 < accountsByType.length) {
                        Account account = accountsByType[i5];
                        int i6 = 0;
                        while (true) {
                            if (i6 < i2) {
                                TLRPC.User f = njc.h(i6).f();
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
                    Account account2 = new Account("" + sx2Var2.getUserConfig().e(), "org.telegram.messenger");
                    sx2Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                sx2Var2.getMessagesStorage().b1(new HashMap(), false, true);
                sx2Var2.getMessagesStorage().e1(new ArrayList(), true);
                sx2Var2.b0.clear();
                sx2Var2.f0.clear();
                sx2Var2.g0.clear();
                sx2Var2.h0.clear();
                sx2Var2.j0.clear();
                sx2Var2.i0.clear();
                sx2Var2.c0.clear();
                sx2Var2.d0.clear();
                sx2Var2.e0.clear();
                sx2Var2.x.clear();
                sx2Var2.k0.clear();
                sx2Var2.l0.clear();
                sx2Var2.m0.clear();
                sx2Var2.getNotificationCenter().k(25, new Object[0]);
                sx2Var2.A(0L, false);
                rv8Var.run();
                return;
        }
    }
}
