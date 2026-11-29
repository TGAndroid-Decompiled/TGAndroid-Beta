package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hb2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public hb2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        h46 h46Var = (h46) this.b;
        kz8 kz8Var = (kz8) this.c;
        synchronized (h46Var) {
            if (h46Var.b == null) {
                h46Var.a.add(kz8Var);
            } else {
                h46Var.b.add(kz8Var.get());
            }
        }
    }

    @Override
    public final void run() {
        af3 af3Var;
        fyc fycVar = null;
        switch (this.a) {
            case 0:
                ((rb2) this.b).Z((ie[]) this.c);
                return;
            case 1:
                rb2 rb2Var = (rb2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    rb2Var.getMessagesController().d4(messages_chats.chats, false);
                    ArrayList<TLRPC.Chat> arrayList = messages_chats.chats;
                    rb2Var.w = arrayList;
                    Iterator<TLRPC.Chat> it = arrayList.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (de2.c0(next) || de2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                rb2Var.x = false;
                rb2Var.y = true;
                rb2Var.g0();
                return;
            case 2:
                ((nb2) this.b).y.d.Q = false;
                ((hy5) this.c).run();
                return;
            case 3:
                ((nb2) this.b).y.d.P = false;
                ((iy5) this.c).run();
                return;
            case 4:
                rb2 rb2Var2 = ((nb2) this.b).y.d;
                rb2Var2.P = false;
                rb2Var2.Q = false;
                ((Runnable) this.c).run();
                return;
            case 5:
                nb2 nb2Var = (nb2) this.b;
                ((TLRPC.Chat) this.c).join_request = true;
                nb2Var.h = true;
                nb2Var.c.setChecked(true);
                return;
            case 6:
                bd2 bd2Var = (bd2) this.b;
                s67 s67Var = (s67) this.c;
                if (bd2Var.Q5 == s67Var && bd2Var.B8 && bd2Var.fb != null) {
                    if (((bh8) gh8.b.get(Long.valueOf(s67Var.F0().id))) != null) {
                        bd2Var.G8 = bd2Var.F8;
                        bd2Var.E8 = true;
                        bd2Var.fb.l1(bd2Var, false);
                        return;
                    }
                    bd2Var.fb.A0(bd2Var, false);
                    return;
                }
                return;
            case 7:
                ((bd2) this.b).Q0.draw((Canvas) this.c);
                return;
            case 8:
                ((bd2) this.b).post(new mc2((bd2) this.c, (byte) 6));
                return;
            case 9:
                ((ld2) this.b).a.getMessagesController().P1().k.j((ArrayList) this.c);
                return;
            case 10:
                ((qf2) this.b).b.M0((ArrayList) this.c);
                return;
            case 11:
                ((rf2) this.b).b.M0((ArrayList) this.c);
                return;
            case 12:
                ((ResultCallback) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 13:
                ((rf2) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 14:
                fg2 fg2Var = ((gg2) this.b).f;
                fg2Var.b = System.currentTimeMillis();
                fg2Var.c = true;
                ((rf2) this.c).onComplete(null);
                return;
            case 15:
                qu0 qu0Var = (qu0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    fycVar = new fyc(bitmap, 0, null);
                }
                qu0Var.a(fycVar);
                return;
            case 16:
                ((hh2) this.b).getMessagesController().f3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 17:
                TLRPC.User user = (TLRPC.User) this.c;
                hh2 hh2Var = ((xg2) this.b).a;
                if (d41.a(hh2Var)) {
                    d41.C(user.first_name, hh2Var).j();
                    return;
                }
                return;
            case 18:
                jh2 jh2Var = (jh2) this.b;
                y41.a(jh2Var.a).b();
                ((rg7) this.c).run();
                jh2Var.dismiss();
                return;
            case 19:
                ((sh2) this.b).c0((TLObject) this.c);
                return;
            case 20:
                kk2 kk2Var = (kk2) this.b;
                View view = (View) this.c;
                jk2 jk2Var = (jk2) kk2Var.d;
                if ((kk2Var.a & 2) != 0) {
                    boolean W0 = jk2Var.W0(view, kk2Var.b, kk2Var.c);
                    int i = kk2Var.a;
                    if (W0) {
                        kk2Var.a = i & (-3);
                        kk2Var.e = null;
                        view.performHapticFeedback(0);
                        kk2Var.a = (kk2Var.a | 4) & (-11);
                        kk2Var.e = null;
                        return;
                    }
                    kk2Var.a = i | 8;
                    return;
                }
                return;
            case 21:
                ((fq2) this.b).a((SpannableString) this.c);
                return;
            case 22:
                op2 op2Var = (op2) this.b;
                op2Var.getClass();
                op2Var.presentFragment(zv1.ha(((jp2) this.c).b.id));
                return;
            case 23:
                ((dq2) this.b).t1.presentFragment(zv1.ha(((jp2) this.c).b.id));
                return;
            case 24:
                fw7 fw7Var = (fw7) this.b;
                kz8 kz8Var = (kz8) this.c;
                if (fw7Var.b == fw7.d) {
                    synchronized (fw7Var) {
                        af3Var = fw7Var.a;
                        fw7Var.a = null;
                        fw7Var.b = kz8Var;
                    }
                    af3Var.g(kz8Var);
                    return;
                }
                okb.g("provide() can be called only once.");
                return;
            case 25:
                a();
                return;
            case 26:
                ((ConferenceCall) this.b).lambda$processUpdates$4((TLRPC.Updates) this.c);
                return;
            case 27:
                ((oz6) this.b).D((au2) this.c);
                return;
            case 28:
                ((rw2) this.b).j(((Long) this.c).longValue());
                return;
            default:
                rw2 rw2Var = (rw2) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    TLRPC.User user2 = (TLRPC.User) entry.getKey();
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) entry.getValue();
                    user2.contact = true;
                    rw2Var.f0.add(tL_contact);
                    rw2Var.g0.put(Long.valueOf(user2.id), tL_contact);
                }
                rw2Var.d(true);
                op7 notificationCenter = rw2Var.getNotificationCenter();
                int i2 = ye7.t5;
                notificationCenter.k(2, 1);
                rw2Var.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
