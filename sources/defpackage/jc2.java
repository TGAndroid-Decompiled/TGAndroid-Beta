package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jc2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public jc2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        o96 o96Var = (o96) this.b;
        x79 x79Var = (x79) this.c;
        synchronized (o96Var) {
            if (o96Var.b == null) {
                o96Var.a.add(x79Var);
            } else {
                o96Var.b.add(x79Var.get());
            }
        }
    }

    @Override
    public final void run() {
        jg3 jg3Var;
        int i;
        TLRPC.User f;
        int i2 = 4;
        i9d i9dVar = null;
        int i3 = 0;
        switch (this.a) {
            case 0:
                ((kc2) this.b).y.d.P = false;
                ((m36) this.c).run();
                return;
            case 1:
                oc2 oc2Var = ((kc2) this.b).y.d;
                oc2Var.P = false;
                oc2Var.Q = false;
                ((Runnable) this.c).run();
                return;
            case 2:
                kc2 kc2Var = (kc2) this.b;
                ((TLRPC.Chat) this.c).join_request = true;
                kc2Var.h = true;
                kc2Var.c.setChecked(true);
                return;
            case 3:
                yd2 yd2Var = (yd2) this.b;
                fc7 fc7Var = (fc7) this.c;
                if (yd2Var.T5 == fc7Var && yd2Var.G8 && yd2Var.kb != null) {
                    if (((dp8) ip8.b.get(Long.valueOf(fc7Var.I0().id))) != null) {
                        yd2Var.L8 = yd2Var.K8;
                        yd2Var.J8 = true;
                        yd2Var.kb.t1(yd2Var, false);
                        return;
                    }
                    yd2Var.kb.J0(yd2Var, false);
                    return;
                }
                return;
            case 4:
                ((yd2) this.b).Q0.draw((Canvas) this.c);
                return;
            case 5:
                ((yd2) this.b).post(new hd2((yd2) this.c, (byte) 6));
                return;
            case 6:
                ((ie2) this.b).a.getMessagesController().Q1().k.j((ArrayList) this.c);
                return;
            case 7:
                ((rg2) this.b).b.H0((ArrayList) this.c);
                return;
            case 8:
                ((sg2) this.b).b.H0((ArrayList) this.c);
                return;
            case 9:
                ((ResultCallback) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 10:
                ((sg2) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 11:
                gh2 gh2Var = ((hh2) this.b).f;
                gh2Var.b = System.currentTimeMillis();
                gh2Var.c = true;
                ((sg2) this.c).onComplete(null);
                return;
            case 12:
                vu0 vu0Var = (vu0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    i9dVar = new i9d(bitmap, 0, null);
                }
                vu0Var.a(i9dVar);
                return;
            case 13:
                ((ji2) this.b).getMessagesController().g3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 14:
                TLRPC.User user = (TLRPC.User) this.c;
                ji2 ji2Var = ((zh2) this.b).a;
                if (j41.a(ji2Var)) {
                    j41.C(user.first_name, ji2Var).j();
                    return;
                }
                return;
            case 15:
                ni2 ni2Var = (ni2) this.b;
                e51.a(ni2Var.a).b();
                ((cm7) this.c).run();
                ni2Var.dismiss();
                return;
            case 16:
                ((wi2) this.b).c0((TLObject) this.c);
                return;
            case 17:
                nl2 nl2Var = (nl2) this.b;
                View view = (View) this.c;
                ml2 ml2Var = (ml2) nl2Var.d;
                if ((nl2Var.a & 2) != 0) {
                    boolean k1 = ml2Var.k1(view, nl2Var.b, nl2Var.c);
                    int i4 = nl2Var.a;
                    if (k1) {
                        nl2Var.a = i4 & (-3);
                        nl2Var.e = null;
                        view.performHapticFeedback(0);
                        nl2Var.a = (nl2Var.a | 4) & (-11);
                        nl2Var.e = null;
                        return;
                    }
                    nl2Var.a = i4 | 8;
                    return;
                }
                return;
            case 18:
                ((ir2) this.b).a((SpannableString) this.c);
                return;
            case 19:
                rq2 rq2Var = (rq2) this.b;
                rq2Var.getClass();
                rq2Var.presentFragment(zv1.fa(((mq2) this.c).b.id));
                return;
            case 20:
                ((gr2) this.b).p1.presentFragment(zv1.fa(((mq2) this.c).b.id));
                return;
            case 21:
                d48 d48Var = (d48) this.b;
                x79 x79Var = (x79) this.c;
                if (d48Var.b == d48.d) {
                    synchronized (d48Var) {
                        jg3Var = d48Var.a;
                        d48Var.a = null;
                        d48Var.b = x79Var;
                    }
                    jg3Var.g(x79Var);
                    return;
                }
                cub.b("provide() can be called only once.");
                return;
            case 22:
                a();
                return;
            case 23:
                ((ConferenceCall) this.b).lambda$processUpdates$4((TLRPC.Updates) this.c);
                return;
            case 24:
                ((b57) this.b).E((iv2) this.c);
                return;
            case 25:
                ((yx2) this.b).j(((Long) this.c).longValue());
                return;
            case 26:
                yx2 yx2Var = (yx2) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    TLRPC.User user2 = (TLRPC.User) entry.getKey();
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) entry.getValue();
                    user2.contact = true;
                    yx2Var.f0.add(tL_contact);
                    yx2Var.g0.put(Long.valueOf(user2.id), tL_contact);
                }
                yx2Var.d(true);
                xw7 notificationCenter = yx2Var.getNotificationCenter();
                int i5 = pk7.w5;
                notificationCenter.k(2, 1);
                yx2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            case 27:
                yx2 yx2Var2 = (yx2) this.b;
                cy8 cy8Var = (cy8) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    yx2Var2.a = null;
                    int i6 = 0;
                    while (i6 < accountsByType.length) {
                        Account account = accountsByType[i6];
                        int i7 = i3;
                        while (true) {
                            if (i7 < i2) {
                                if (znc.h(i7).f() != null) {
                                    i = i2;
                                    if (account.name.equals("" + f.id)) {
                                        accountManager.removeAccount(account, null, null);
                                    }
                                } else {
                                    i = i2;
                                }
                                i7++;
                                i2 = i;
                            } else {
                                i = i2;
                            }
                        }
                        i6++;
                        i2 = i;
                        i3 = 0;
                    }
                } catch (Throwable unused) {
                }
                try {
                    Account account2 = new Account("" + yx2Var2.getUserConfig().e(), "org.telegram.messenger");
                    yx2Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                yx2Var2.getMessagesStorage().d1(new HashMap(), false, true);
                yx2Var2.getMessagesStorage().g1(new ArrayList(), true);
                yx2Var2.b0.clear();
                yx2Var2.f0.clear();
                yx2Var2.g0.clear();
                yx2Var2.h0.clear();
                yx2Var2.j0.clear();
                yx2Var2.i0.clear();
                yx2Var2.c0.clear();
                yx2Var2.d0.clear();
                yx2Var2.e0.clear();
                yx2Var2.x.clear();
                yx2Var2.k0.clear();
                yx2Var2.l0.clear();
                yx2Var2.m0.clear();
                yx2Var2.getNotificationCenter().k(25, new Object[0]);
                yx2Var2.A(0L, false);
                cy8Var.run();
                return;
            case 28:
                ((yx2) this.b).a((TLRPC.User) this.c);
                return;
            default:
                yx2 yx2Var3 = (yx2) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (!yx2Var3.s) {
                    yx2Var3.s = true;
                    HashMap hashMap = new HashMap();
                    HashMap H = yx2Var3.H();
                    HashMap hashMap2 = new HashMap();
                    for (Map.Entry entry2 : H.entrySet()) {
                        vx2 vx2Var = (vx2) entry2.getValue();
                        for (int i8 = 0; i8 < vx2Var.g.size(); i8++) {
                            hashMap2.put((String) vx2Var.g.get(i8), vx2Var.b);
                        }
                    }
                    for (int i9 = 0; i9 < sparseArray.size(); i9++) {
                        vx2 vx2Var2 = (vx2) sparseArray.valueAt(i9);
                        int i10 = 0;
                        while (true) {
                            if (i10 >= vx2Var2.g.size()) {
                                break;
                            }
                            String str = (String) hashMap2.get((String) vx2Var2.g.get(i10));
                            if (str != null) {
                                vx2Var2.b = str;
                                hashMap.put(str, vx2Var2);
                            } else {
                                i10++;
                            }
                        }
                    }
                    if (l21.a) {
                        zf4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                    }
                    yx2Var3.getMessagesStorage().d1(hashMap, true, false);
                    return;
                }
                return;
        }
    }
}
