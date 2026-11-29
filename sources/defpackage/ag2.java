package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class ag2 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public ag2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        ArrayList arrayList = (ArrayList) this.d;
        zv1 zv1Var = ((jv1) this.c).a;
        jk.q0(jaa.B(zv1.G2(zv1Var)).p0(arrayList, this.b, false, false, true, 0, 0, null, -1, 0L, zv1Var.k7(), zv1Var.y5), null, zv1Var);
    }

    private final void b() {
        int i = ChatActivityEnterView.f8;
        ((kz1) this.d).run();
        f2f.c(((ChatActivityEnterView) this.c).R, this.b);
    }

    private final void c() {
        o22 o22Var = (o22) this.c;
        Context context = o22Var.getContext();
        w02 w02Var = new w02(o22Var, (byte) 15);
        jk.J(context, this.b, w02Var, (wqb) this.d);
    }

    private final void d() {
        c72 c72Var;
        e72 e72Var = (e72) this.c;
        c72 c72Var2 = (c72) this.d;
        f72 f72Var = e72Var.Q;
        if (!f72Var.r.J1 && e72Var.E == this.b && (c72Var = e72Var.G) == c72Var2) {
            f72Var.K = c72Var;
            f72Var.N = c72Var.a.a;
            f72Var.L = false;
            e72Var.H = 0.0f;
            e72Var.invalidate();
            ValueAnimator valueAnimator = f72Var.M;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            f72Var.M = ofFloat;
            ofFloat.addUpdateListener(new a72(e72Var, (byte) 1));
            f72Var.M.setDuration(200L);
            f72Var.M.start();
            c72 c72Var3 = f72Var.K;
            RectF e = c72Var3.e(c72Var3.c());
            RectF b = f72Var.K.b();
            f72Var.H = (((f72Var.E - e.left) / e.width()) + 0.5f) / 2.0f;
            f72Var.G = (f72Var.F - e.top) / e.height();
            f72Var.I = b.width();
            f72Var.J = b.height();
            try {
                f72Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void e() {
        hh2 hh2Var = (hh2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        hh2Var.getMessagesController().d0(hh2Var.N, user);
        hh2Var.z0(this.b);
        if (hh2Var.n != null && user != null && d41.a(hh2Var)) {
            d41.D(hh2Var, user, hh2Var.n.title).j();
        }
    }

    private final void f() {
        boolean z;
        boolean z2;
        boolean z3;
        yh3 yh3Var = (yh3) this.c;
        xh3 xh3Var = (xh3) this.d;
        z8b z8bVar = yh3Var.s;
        ArrayList arrayList = yh3Var.y;
        bl3 bl3Var = yh3Var.f0;
        if (bl3Var != null && bl3Var.getParentActivity() != null) {
            int i = xh3Var.b;
            ArrayList arrayList2 = new ArrayList();
            boolean z4 = false;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    long j = ((vh3) arrayList.get(i2)).c;
                    if (j != aec.h(yh3Var.f).n && z8bVar.K(j)) {
                        z = false;
                        break;
                    }
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
            if (xh3Var.G && (!z || arrayList.size() == 1)) {
                arrayList2.add(Long.valueOf(xh3Var.F));
                z3 = false;
                z2 = true;
            } else if (!xh3Var.G && z8bVar.K(xh3Var.F)) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long j2 = ((vh3) arrayList.get(i3)).c;
                    if (!xh3Var.G && z8bVar.K(j2)) {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    if (j2 == xh3Var.F) {
                        i = arrayList2.size() - 1;
                    }
                }
                z2 = false;
                z3 = true;
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (z8bVar.J(((vh3) arrayList.get(i4)).c)) {
                        arrayList2.add(Long.valueOf(((vh3) arrayList.get(i4)).c));
                    } else if (i4 <= i) {
                        i--;
                    }
                }
                z2 = false;
                z3 = false;
            }
            lfb orCreateStoryViewer = bl3Var.getOrCreateStoryViewer();
            orCreateStoryViewer.u(new ju(yh3Var, this.b, (byte) 13));
            Context context = yh3Var.getContext();
            i9b a = i9b.a(yh3Var.h);
            a.e = new t51((byte) 4, yh3Var, z2);
            if (yh3Var.b == 1) {
                z4 = true;
            }
            a.f = z4;
            a.h = z3;
            a.n = z2;
            a.r = true;
            orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
        }
    }

    private final void g() {
        bl3 bl3Var = (bl3) this.c;
        n40 n40Var = (n40) this.d;
        if (bl3Var.H.bot_admin_rights != null) {
            bl3Var.getMessagesController().e5(-this.b, bl3Var.getMessagesController().Y1(Long.valueOf(bl3Var.I)), bl3Var.H.bot_admin_rights, null, false, bl3Var, true, true, null, n40Var, new uh2(n40Var, (byte) 26));
            return;
        }
        n40Var.run();
    }

    private final void h() {
        rz4 rz4Var = (rz4) this.c;
        rfc rfcVar = (rfc) this.d;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        rz4Var.dismiss();
        if (rfcVar != null) {
            rfcVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        db5 db5Var = (db5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        db5Var.getClass();
        TLRPC.Update update = updates.update;
        int i = 0;
        if (update instanceof TL_update.TL_updateNewMessage) {
            TLRPC.Message message = ((TL_update.TL_updateNewMessage) update).message;
            if (message != null && (message.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                i = message.id;
            }
        } else if (update instanceof TL_update.TL_updateMessageID) {
            i = ((TL_update.TL_updateMessageID) update).id;
        } else if (updates.updates != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= updates.updates.size()) {
                    break;
                }
                TLRPC.Update update2 = updates.updates.get(i2);
                if (update2 instanceof TL_update.TL_updateNewMessage) {
                    TLRPC.Message message2 = ((TL_update.TL_updateNewMessage) update2).message;
                    if (message2 != null && (message2.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                        i = message2.id;
                        break;
                    }
                    i2++;
                } else if (update2 instanceof TL_update.TL_updateMessageID) {
                    i = ((TL_update.TL_updateMessageID) update2).id;
                    break;
                } else {
                    i2++;
                }
            }
        }
        be2 be2Var = db5Var.T2;
        if (be2Var != null && i != 0) {
            HashMap hashMap = be2Var.k;
            Long valueOf = Long.valueOf(this.b);
            ?? obj = new Object();
            obj.a = i;
            obj.b = true;
            obj.c = System.currentTimeMillis();
            hashMap.put(valueOf, obj);
            db5Var.E0(true);
        }
    }

    private final void j() {
        ((ey5) this.c).Id(this.b, (TLRPC.Chat) this.d);
    }

    private final void k() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            zv1 ha = zv1.ha(l.longValue());
            S.presentFragment(ha);
            TLRPC.Chat N0 = ye7.t1(launchActivity.P).N0(Long.valueOf(-l.longValue()));
            if (N0 != null) {
                hm.d3(new v26(ha, this.b, N0, (byte) 0), 250L);
            }
        }
    }

    private final void l() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = LaunchActivity.C1;
        hm.c3(new gu5(launchActivity, nh7.a0(launchActivity.P).i0(this.b), (g36) this.d, (byte) 10));
    }

    private final void m() {
        te6 te6Var = (te6) this.c;
        TLObject tLObject = (TLObject) this.d;
        if (te6Var.F != null) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int i = 0;
            while (i < messages_messages.messages.size()) {
                if (!(messages_messages.messages.get(i).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                    messages_messages.messages.remove(i);
                    i--;
                }
                i++;
            }
            te6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
            te6Var.getMessagesController().k4(messages_messages.users, false);
            te6Var.getMessagesController().d4(messages_messages.chats, false);
            zj6 zj6Var = te6Var.getLocationController().c;
            ArrayList<TLRPC.Message> arrayList = messages_messages.messages;
            long j = this.b;
            zj6Var.k(j, arrayList);
            te6Var.getNotificationCenter().k(op7.I4, Long.valueOf(j));
            te6Var.k0(messages_messages.messages);
            te6Var.getLocationController().j(te6Var.m0);
            if (te6Var.Q0 == null) {
                ce6 ce6Var = new ce6(te6Var, (byte) 0);
                te6Var.Q0 = ce6Var;
                hm.d3(ce6Var, 5000L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag2.run():void");
    }

    public ag2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
