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
public final class bc2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public bc2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        b86 b86Var = (b86) this.b;
        v49 v49Var = (v49) this.c;
        synchronized (b86Var) {
            if (b86Var.b == null) {
                b86Var.a.add(v49Var);
            } else {
                b86Var.b.add(v49Var.get());
            }
        }
    }

    @Override
    public final void run() {
        zf3 zf3Var;
        int i;
        int i2 = 4;
        u3d u3dVar = null;
        switch (this.a) {
            case 0:
                kc2 kc2Var = (kc2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    kc2Var.getMessagesController().d4(messages_chats.chats, false);
                    ArrayList<TLRPC.Chat> arrayList = messages_chats.chats;
                    kc2Var.w = arrayList;
                    Iterator<TLRPC.Chat> it = arrayList.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (ve2.c0(next) || ve2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                kc2Var.x = false;
                kc2Var.y = true;
                kc2Var.h0();
                return;
            case 1:
                ((gc2) this.b).y.d.Q = false;
                ((z16) this.c).run();
                return;
            case 2:
                ((gc2) this.b).y.d.P = false;
                ((a26) this.c).run();
                return;
            case 3:
                kc2 kc2Var2 = ((gc2) this.b).y.d;
                kc2Var2.P = false;
                kc2Var2.Q = false;
                ((Runnable) this.c).run();
                return;
            case 4:
                gc2 gc2Var = (gc2) this.b;
                ((TLRPC.Chat) this.c).join_request = true;
                gc2Var.h = true;
                gc2Var.c.setChecked(true);
                return;
            case 5:
                td2 td2Var = (td2) this.b;
                ca7 ca7Var = (ca7) this.c;
                if (td2Var.S5 == ca7Var && td2Var.D8 && td2Var.hb != null) {
                    if (((hm8) mm8.b.get(Long.valueOf(ca7Var.F0().id))) != null) {
                        td2Var.I8 = td2Var.H8;
                        td2Var.G8 = true;
                        td2Var.hb.p1(td2Var, false);
                        return;
                    }
                    td2Var.hb.A0(td2Var, false);
                    return;
                }
                return;
            case 6:
                ((td2) this.b).P0.draw((Canvas) this.c);
                return;
            case 7:
                ((td2) this.b).post(new dd2((td2) this.c, (byte) 6));
                return;
            case 8:
                ((de2) this.b).a.getMessagesController().O1().k.j((ArrayList) this.c);
                return;
            case 9:
                ((ig2) this.b).b.G0((ArrayList) this.c);
                return;
            case 10:
                ((jg2) this.b).b.G0((ArrayList) this.c);
                return;
            case 11:
                ((ResultCallback) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 12:
                ((jg2) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 13:
                xg2 xg2Var = ((yg2) this.b).f;
                xg2Var.b = System.currentTimeMillis();
                xg2Var.c = true;
                ((jg2) this.c).onComplete(null);
                return;
            case 14:
                zu0 zu0Var = (zu0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    u3dVar = new u3d(bitmap, 0, null);
                }
                zu0Var.a(u3dVar);
                return;
            case 15:
                ((zh2) this.b).getMessagesController().e3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 16:
                TLRPC.User user = (TLRPC.User) this.c;
                zh2 zh2Var = ((ph2) this.b).a;
                if (m41.a(zh2Var)) {
                    m41.C(user.first_name, zh2Var).j();
                    return;
                }
                return;
            case 17:
                bi2 bi2Var = (bi2) this.b;
                h51.a(bi2Var.a).b();
                ((jh7) this.c).run();
                bi2Var.dismiss();
                return;
            case 18:
                ((ki2) this.b).d0((TLObject) this.c);
                return;
            case 19:
                bl2 bl2Var = (bl2) this.b;
                View view = (View) this.c;
                al2 al2Var = (al2) bl2Var.d;
                if ((bl2Var.a & 2) != 0) {
                    boolean U0 = al2Var.U0(view, bl2Var.b, bl2Var.c);
                    int i3 = bl2Var.a;
                    if (U0) {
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
                ((yq2) this.b).a((SpannableString) this.c);
                return;
            case 21:
                hq2 hq2Var = (hq2) this.b;
                hq2Var.getClass();
                hq2Var.presentFragment(hw1.ha(((cq2) this.c).b.id));
                return;
            case 22:
                ((wq2) this.b).p1.presentFragment(hw1.ha(((cq2) this.c).b.id));
                return;
            case 23:
                h18 h18Var = (h18) this.b;
                v49 v49Var = (v49) this.c;
                if (h18Var.b == h18.d) {
                    synchronized (h18Var) {
                        zf3Var = h18Var.a;
                        h18Var.a = null;
                        h18Var.b = v49Var;
                    }
                    zf3Var.e(v49Var);
                    return;
                }
                xpb.d("provide() can be called only once.");
                return;
            case 24:
                a();
                return;
            case 25:
                ((ConferenceCall) this.b).lambda$processUpdates$4((TLRPC.Updates) this.c);
                return;
            case 26:
                ((x27) this.b).F((yu2) this.c);
                return;
            case 27:
                ((px2) this.b).j(((Long) this.c).longValue());
                return;
            case 28:
                px2 px2Var = (px2) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    TLRPC.User user2 = (TLRPC.User) entry.getKey();
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) entry.getValue();
                    user2.contact = true;
                    px2Var.f0.add(tL_contact);
                    px2Var.g0.put(Long.valueOf(user2.id), tL_contact);
                }
                px2Var.d(true);
                ru7 notificationCenter = px2Var.getNotificationCenter();
                int i4 = li7.w5;
                notificationCenter.k(2, 1);
                px2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            default:
                px2 px2Var2 = (px2) this.b;
                iv8 iv8Var = (iv8) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    px2Var2.a = null;
                    int i5 = 0;
                    while (i5 < accountsByType.length) {
                        Account account = accountsByType[i5];
                        int i6 = 0;
                        while (true) {
                            if (i6 < i2) {
                                TLRPC.User f = djc.h(i6).f();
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
                    Account account2 = new Account("" + px2Var2.getUserConfig().e(), "org.telegram.messenger");
                    px2Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                px2Var2.getMessagesStorage().b1(new HashMap(), false, true);
                px2Var2.getMessagesStorage().e1(new ArrayList(), true);
                px2Var2.b0.clear();
                px2Var2.f0.clear();
                px2Var2.g0.clear();
                px2Var2.h0.clear();
                px2Var2.j0.clear();
                px2Var2.i0.clear();
                px2Var2.c0.clear();
                px2Var2.d0.clear();
                px2Var2.e0.clear();
                px2Var2.x.clear();
                px2Var2.k0.clear();
                px2Var2.l0.clear();
                px2Var2.m0.clear();
                px2Var2.getNotificationCenter().k(25, new Object[0]);
                px2Var2.A(0L, false);
                iv8Var.run();
                return;
        }
    }
}
