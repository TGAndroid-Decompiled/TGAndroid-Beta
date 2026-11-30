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
public final class la2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public la2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        m36 m36Var = (m36) this.b;
        bz8 bz8Var = (bz8) this.c;
        synchronized (m36Var) {
            if (m36Var.b == null) {
                m36Var.a.add(bz8Var);
            } else {
                m36Var.b.add(bz8Var.get());
            }
        }
    }

    @Override
    public final void run() {
        zd3 zd3Var;
        int i;
        int i2 = 4;
        vxc vxcVar = null;
        switch (this.a) {
            case 0:
                ua2 ua2Var = (ua2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    ua2Var.getMessagesController().c4(messages_chats.chats, false);
                    ArrayList<TLRPC.Chat> arrayList = messages_chats.chats;
                    ua2Var.w = arrayList;
                    Iterator<TLRPC.Chat> it = arrayList.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (fd2.c0(next) || fd2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                ua2Var.x = false;
                ua2Var.y = true;
                ua2Var.e0();
                return;
            case 1:
                ((qa2) this.b).y.d.Q = false;
                ((mx5) this.c).run();
                return;
            case 2:
                ((qa2) this.b).y.d.P = false;
                ((nx5) this.c).run();
                return;
            case 3:
                ua2 ua2Var2 = ((qa2) this.b).y.d;
                ua2Var2.P = false;
                ua2Var2.Q = false;
                ((Runnable) this.c).run();
                return;
            case 4:
                qa2 qa2Var = (qa2) this.b;
                ((TLRPC.Chat) this.c).join_request = true;
                qa2Var.h = true;
                qa2Var.c.setChecked(true);
                return;
            case 5:
                ec2 ec2Var = (ec2) this.b;
                y57 y57Var = (y57) this.c;
                if (ec2Var.Q5 == y57Var && ec2Var.B8 && ec2Var.fb != null) {
                    if (((sg8) xg8.b.get(Long.valueOf(y57Var.F0().id))) != null) {
                        ec2Var.G8 = ec2Var.F8;
                        ec2Var.E8 = true;
                        ec2Var.fb.l1(ec2Var, false);
                        return;
                    }
                    ec2Var.fb.A0(ec2Var, false);
                    return;
                }
                return;
            case 6:
                ((ec2) this.b).Q0.draw((Canvas) this.c);
                return;
            case 7:
                ((ec2) this.b).post(new pb2((ec2) this.c, (byte) 6));
                return;
            case 8:
                ((oc2) this.b).a.getMessagesController().O1().k.j((ArrayList) this.c);
                return;
            case 9:
                ((te2) this.b).b.M0((ArrayList) this.c);
                return;
            case 10:
                ((ue2) this.b).b.M0((ArrayList) this.c);
                return;
            case 11:
                ((ResultCallback) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 12:
                ((ue2) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 13:
                if2 if2Var = ((jf2) this.b).f;
                if2Var.b = System.currentTimeMillis();
                if2Var.c = true;
                ((ue2) this.c).onComplete(null);
                return;
            case 14:
                qt0 qt0Var = (qt0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    vxcVar = new vxc(bitmap, 0, null);
                }
                qt0Var.a(vxcVar);
                return;
            case 15:
                ((kg2) this.b).getMessagesController().e3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 16:
                TLRPC.User user = (TLRPC.User) this.c;
                kg2 kg2Var = ((ag2) this.b).a;
                if (e31.a(kg2Var)) {
                    e31.C(user.first_name, kg2Var).j();
                    return;
                }
                return;
            case 17:
                mg2 mg2Var = (mg2) this.b;
                z31.a(mg2Var.a).b();
                ((vf7) this.c).run();
                mg2Var.dismiss();
                return;
            case 18:
                ((vg2) this.b).a0((TLObject) this.c);
                return;
            case 19:
                lj2 lj2Var = (lj2) this.b;
                View view = (View) this.c;
                kj2 kj2Var = (kj2) lj2Var.d;
                if ((lj2Var.a & 2) != 0) {
                    boolean W0 = kj2Var.W0(view, lj2Var.b, lj2Var.c);
                    int i3 = lj2Var.a;
                    if (W0) {
                        lj2Var.a = i3 & (-3);
                        lj2Var.e = null;
                        view.performHapticFeedback(0);
                        lj2Var.a = (lj2Var.a | 4) & (-11);
                        lj2Var.e = null;
                        return;
                    }
                    lj2Var.a = i3 | 8;
                    return;
                }
                return;
            case 20:
                ((ip2) this.b).a((SpannableString) this.c);
                return;
            case 21:
                ro2 ro2Var = (ro2) this.b;
                ro2Var.getClass();
                ro2Var.presentFragment(cv1.ga(((mo2) this.c).b.id));
                return;
            case 22:
                ((gp2) this.b).t1.presentFragment(cv1.ga(((mo2) this.c).b.id));
                return;
            case 23:
                wv7 wv7Var = (wv7) this.b;
                bz8 bz8Var = (bz8) this.c;
                if (wv7Var.b == wv7.d) {
                    synchronized (wv7Var) {
                        zd3Var = wv7Var.a;
                        wv7Var.a = null;
                        wv7Var.b = bz8Var;
                    }
                    zd3Var.g(bz8Var);
                    return;
                }
                wtb.i("provide() can be called only once.");
                return;
            case 24:
                a();
                return;
            case 25:
                ((ConferenceCall) this.b).lambda$processUpdates$4((TLRPC.Updates) this.c);
                return;
            case 26:
                ((vy6) this.b).E((dt2) this.c);
                return;
            case 27:
                ((uv2) this.b).j(((Long) this.c).longValue());
                return;
            case 28:
                uv2 uv2Var = (uv2) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    TLRPC.User user2 = (TLRPC.User) entry.getKey();
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) entry.getValue();
                    user2.contact = true;
                    uv2Var.f0.add(tL_contact);
                    uv2Var.g0.put(Long.valueOf(user2.id), tL_contact);
                }
                uv2Var.d(true);
                ep7 notificationCenter = uv2Var.getNotificationCenter();
                int i4 = ce7.s5;
                notificationCenter.k(2, 1);
                uv2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            default:
                uv2 uv2Var2 = (uv2) this.b;
                tp8 tp8Var = (tp8) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    uv2Var2.a = null;
                    int i5 = 0;
                    while (i5 < accountsByType.length) {
                        Account account = accountsByType[i5];
                        int i6 = 0;
                        while (true) {
                            if (i6 < i2) {
                                TLRPC.User f = pdc.h(i6).f();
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
                    Account account2 = new Account("" + uv2Var2.getUserConfig().e(), "org.telegram.messenger");
                    uv2Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                uv2Var2.getMessagesStorage().a1(new HashMap(), false, true);
                uv2Var2.getMessagesStorage().d1(new ArrayList(), true);
                uv2Var2.b0.clear();
                uv2Var2.f0.clear();
                uv2Var2.g0.clear();
                uv2Var2.h0.clear();
                uv2Var2.j0.clear();
                uv2Var2.i0.clear();
                uv2Var2.c0.clear();
                uv2Var2.d0.clear();
                uv2Var2.e0.clear();
                uv2Var2.x.clear();
                uv2Var2.k0.clear();
                uv2Var2.l0.clear();
                uv2Var2.m0.clear();
                uv2Var2.getNotificationCenter().k(25, new Object[0]);
                uv2Var2.A(0L, false);
                tp8Var.run();
                return;
        }
    }
}
