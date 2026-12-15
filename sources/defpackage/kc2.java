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
public final class kc2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public kc2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        x86 x86Var = (x86) this.b;
        x59 x59Var = (x59) this.c;
        synchronized (x86Var) {
            if (x86Var.b == null) {
                x86Var.a.add(x59Var);
            } else {
                x86Var.b.add(x59Var.get());
            }
        }
    }

    @Override
    public final void run() {
        mg3 mg3Var;
        int i;
        TLRPC.User f;
        int i2 = 4;
        n5d n5dVar = null;
        int i3 = 0;
        switch (this.a) {
            case 0:
                ((lc2) this.b).y.d.P = false;
                ((w26) this.c).run();
                return;
            case 1:
                pc2 pc2Var = ((lc2) this.b).y.d;
                pc2Var.P = false;
                pc2Var.Q = false;
                ((Runnable) this.c).run();
                return;
            case 2:
                lc2 lc2Var = (lc2) this.b;
                ((TLRPC.Chat) this.c).join_request = true;
                lc2Var.h = true;
                lc2Var.c.setChecked(true);
                return;
            case 3:
                yd2 yd2Var = (yd2) this.b;
                xa7 xa7Var = (xa7) this.c;
                if (yd2Var.T5 == xa7Var && yd2Var.G8 && yd2Var.kb != null) {
                    if (((hn8) mn8.b.get(Long.valueOf(xa7Var.F0().id))) != null) {
                        yd2Var.L8 = yd2Var.K8;
                        yd2Var.J8 = true;
                        yd2Var.kb.D1(yd2Var, false);
                        return;
                    }
                    yd2Var.kb.Q0(yd2Var, false);
                    return;
                }
                return;
            case 4:
                ((yd2) this.b).Q0.draw((Canvas) this.c);
                return;
            case 5:
                ((yd2) this.b).post(new id2((yd2) this.c, (byte) 6));
                return;
            case 6:
                ((ie2) this.b).a.getMessagesController().O1().k.j((ArrayList) this.c);
                return;
            case 7:
                ((rg2) this.b).b.G0((ArrayList) this.c);
                return;
            case 8:
                ((sg2) this.b).b.G0((ArrayList) this.c);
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
                zu0 zu0Var = (zu0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    n5dVar = new n5d(bitmap, 0, null);
                }
                zu0Var.a(n5dVar);
                return;
            case 13:
                ((ji2) this.b).getMessagesController().e3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 14:
                TLRPC.User user = (TLRPC.User) this.c;
                ji2 ji2Var = ((zh2) this.b).a;
                if (m41.a(ji2Var)) {
                    m41.C(user.first_name, ji2Var).j();
                    return;
                }
                return;
            case 15:
                ni2 ni2Var = (ni2) this.b;
                h51.a(ni2Var.a).b();
                ((gi7) this.c).run();
                ni2Var.dismiss();
                return;
            case 16:
                ((wi2) this.b).d0((TLObject) this.c);
                return;
            case 17:
                nl2 nl2Var = (nl2) this.b;
                View view = (View) this.c;
                ml2 ml2Var = (ml2) nl2Var.d;
                if ((nl2Var.a & 2) != 0) {
                    boolean T0 = ml2Var.T0(view, nl2Var.b, nl2Var.c);
                    int i4 = nl2Var.a;
                    if (T0) {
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
                ((kr2) this.b).a((SpannableString) this.c);
                return;
            case 19:
                tq2 tq2Var = (tq2) this.b;
                tq2Var.getClass();
                tq2Var.presentFragment(gw1.da(((oq2) this.c).b.id));
                return;
            case 20:
                ((ir2) this.b).p1.presentFragment(gw1.da(((oq2) this.c).b.id));
                return;
            case 21:
                j28 j28Var = (j28) this.b;
                x59 x59Var = (x59) this.c;
                if (j28Var.b == j28.d) {
                    synchronized (j28Var) {
                        mg3Var = j28Var.a;
                        j28Var.a = null;
                        j28Var.b = x59Var;
                    }
                    mg3Var.d(x59Var);
                    return;
                }
                irb.b("provide() can be called only once.");
                return;
            case 22:
                a();
                return;
            case 23:
                ((ConferenceCall) this.b).lambda$processUpdates$4((TLRPC.Updates) this.c);
                return;
            case 24:
                ((s37) this.b).E((kv2) this.c);
                return;
            case 25:
                ((by2) this.b).j(((Long) this.c).longValue());
                return;
            case 26:
                by2 by2Var = (by2) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    TLRPC.User user2 = (TLRPC.User) entry.getKey();
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) entry.getValue();
                    user2.contact = true;
                    by2Var.f0.add(tL_contact);
                    by2Var.g0.put(Long.valueOf(user2.id), tL_contact);
                }
                by2Var.d(true);
                ov7 notificationCenter = by2Var.getNotificationCenter();
                int i5 = ij7.w5;
                notificationCenter.k(2, 1);
                by2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            case 27:
                by2 by2Var2 = (by2) this.b;
                hw8 hw8Var = (hw8) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    by2Var2.a = null;
                    int i6 = 0;
                    while (i6 < accountsByType.length) {
                        Account account = accountsByType[i6];
                        int i7 = i3;
                        while (true) {
                            if (i7 < i2) {
                                if (wkc.h(i7).f() != null) {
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
                    Account account2 = new Account("" + by2Var2.getUserConfig().e(), "org.telegram.messenger");
                    by2Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                by2Var2.getMessagesStorage().c1(new HashMap(), false, true);
                by2Var2.getMessagesStorage().f1(new ArrayList(), true);
                by2Var2.b0.clear();
                by2Var2.f0.clear();
                by2Var2.g0.clear();
                by2Var2.h0.clear();
                by2Var2.j0.clear();
                by2Var2.i0.clear();
                by2Var2.c0.clear();
                by2Var2.d0.clear();
                by2Var2.e0.clear();
                by2Var2.x.clear();
                by2Var2.k0.clear();
                by2Var2.l0.clear();
                by2Var2.m0.clear();
                by2Var2.getNotificationCenter().k(25, new Object[0]);
                by2Var2.A(0L, false);
                hw8Var.run();
                return;
            case 28:
                ((by2) this.b).a((TLRPC.User) this.c);
                return;
            default:
                by2 by2Var3 = (by2) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (!by2Var3.s) {
                    by2Var3.s = true;
                    HashMap hashMap = new HashMap();
                    HashMap H = by2Var3.H();
                    HashMap hashMap2 = new HashMap();
                    for (Map.Entry entry2 : H.entrySet()) {
                        yx2 yx2Var = (yx2) entry2.getValue();
                        for (int i8 = 0; i8 < yx2Var.g.size(); i8++) {
                            hashMap2.put((String) yx2Var.g.get(i8), yx2Var.b);
                        }
                    }
                    for (int i9 = 0; i9 < sparseArray.size(); i9++) {
                        yx2 yx2Var2 = (yx2) sparseArray.valueAt(i9);
                        int i10 = 0;
                        while (true) {
                            if (i10 >= yx2Var2.g.size()) {
                                break;
                            }
                            String str = (String) hashMap2.get((String) yx2Var2.g.get(i10));
                            if (str != null) {
                                yx2Var2.b = str;
                                hashMap.put(str, yx2Var2);
                            } else {
                                i10++;
                            }
                        }
                    }
                    if (o21.a) {
                        zf4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                    }
                    by2Var3.getMessagesStorage().c1(hashMap, true, false);
                    return;
                }
                return;
        }
    }
}
