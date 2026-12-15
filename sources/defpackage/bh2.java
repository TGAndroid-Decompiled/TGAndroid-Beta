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
public final class bh2 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public bh2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        gw1 gw1Var = ((qv1) this.c).a;
        i = ((e) gw1Var).currentAccount;
        dk.q0(rga.B(i).p0(arrayList, this.b, false, false, true, 0, 0, null, -1, 0L, gw1Var.i7(), gw1Var.y5), null, gw1Var);
    }

    private final void b() {
        int i = ChatActivityEnterView.U7;
        ((rz1) this.d).run();
        gaf.c(((ChatActivityEnterView) this.c).R, this.b);
    }

    private final void c() {
        vy0 vy0Var;
        b32 b32Var = (b32) this.c;
        Context context = b32Var.getContext();
        e12 e12Var = new e12(b32Var, (byte) 17);
        ckd I = dk.I(context, this.b, e12Var, (ayb) this.d);
        if (I != null) {
            vy0Var = (vy0) I.a;
        } else {
            vy0Var = null;
        }
        b32Var.n1 = vy0Var;
    }

    private final void d() {
        s72 s72Var;
        u72 u72Var = (u72) this.c;
        s72 s72Var2 = (s72) this.d;
        v72 v72Var = u72Var.Q;
        if (!v72Var.K.J1 && u72Var.E == this.b && (s72Var = u72Var.G) == s72Var2) {
            v72Var.V = s72Var;
            v72Var.b0 = s72Var.a.a;
            v72Var.W = false;
            u72Var.H = 0.0f;
            u72Var.invalidate();
            ValueAnimator valueAnimator = v72Var.a0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            v72Var.a0 = ofFloat;
            ofFloat.addUpdateListener(new q72(u72Var, (byte) 1));
            v72Var.a0.setDuration(200L);
            v72Var.a0.start();
            s72 s72Var3 = v72Var.V;
            RectF e = s72Var3.e(s72Var3.c());
            RectF b = v72Var.V.b();
            v72Var.S = (((v72Var.P - e.left) / e.width()) + 0.5f) / 2.0f;
            v72Var.R = (v72Var.Q - e.top) / e.height();
            v72Var.T = b.width();
            v72Var.U = b.height();
            try {
                v72Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void e() {
        ji2 ji2Var = (ji2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        ji2Var.getMessagesController().d0(ji2Var.N, user);
        ji2Var.A0(this.b);
        if (ji2Var.n != null && user != null && m41.a(ji2Var)) {
            m41.D(ji2Var, user, ji2Var.n.title).j();
        }
    }

    private final void f() {
        boolean z;
        boolean z2;
        boolean z3;
        lj3 lj3Var = (lj3) this.c;
        kj3 kj3Var = (kj3) this.d;
        cgb cgbVar = lj3Var.s;
        ArrayList arrayList = lj3Var.y;
        om3 om3Var = lj3Var.f0;
        if (om3Var != null && om3Var.getParentActivity() != null) {
            int i = kj3Var.b;
            ArrayList arrayList2 = new ArrayList();
            boolean z4 = false;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    long j = ((ij3) arrayList.get(i2)).c;
                    if (j != glc.h(lj3Var.f).n && cgbVar.K(j)) {
                        z = false;
                        break;
                    }
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
            if (kj3Var.G && (!z || arrayList.size() == 1)) {
                arrayList2.add(Long.valueOf(kj3Var.F));
                z3 = false;
                z2 = true;
            } else if (!kj3Var.G && cgbVar.K(kj3Var.F)) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long j2 = ((ij3) arrayList.get(i3)).c;
                    if (!kj3Var.G && cgbVar.K(j2)) {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    if (j2 == kj3Var.F) {
                        i = arrayList2.size() - 1;
                    }
                }
                z2 = false;
                z3 = true;
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (cgbVar.J(((ij3) arrayList.get(i4)).c)) {
                        arrayList2.add(Long.valueOf(((ij3) arrayList.get(i4)).c));
                    } else if (i4 <= i) {
                        i--;
                    }
                }
                z2 = false;
                z3 = false;
            }
            qmb orCreateStoryViewer = om3Var.getOrCreateStoryViewer();
            orCreateStoryViewer.u(new hu(lj3Var, this.b, (byte) 13));
            Context context = lj3Var.getContext();
            kgb a = kgb.a(lj3Var.h);
            a.e = new c61((byte) 4, lj3Var, z2);
            if (lj3Var.b == 1) {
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
        om3 om3Var = (om3) this.c;
        w40 w40Var = (w40) this.d;
        if (om3Var.H.bot_admin_rights != null) {
            om3Var.getMessagesController().e5(-this.b, om3Var.getMessagesController().X1(Long.valueOf(om3Var.I)), om3Var.H.bot_admin_rights, null, false, om3Var, true, true, null, w40Var, new ow2(w40Var, (byte) 23));
            return;
        }
        w40Var.run();
    }

    private final void h() {
        q35 q35Var = (q35) this.c;
        zmc zmcVar = (zmc) this.d;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        q35Var.dismiss();
        if (zmcVar != null) {
            zmcVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        vf5 vf5Var = (vf5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        vf5Var.getClass();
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
        ze2 ze2Var = vf5Var.P2;
        if (ze2Var != null && i != 0) {
            HashMap hashMap = ze2Var.k;
            Long valueOf = Long.valueOf(this.b);
            ?? obj = new Object();
            obj.a = i;
            obj.b = true;
            obj.c = System.currentTimeMillis();
            hashMap.put(valueOf, obj);
            vf5Var.y0(true);
        }
    }

    private final void j() {
        ((v26) this.c).Id(this.b, (TLRPC.Chat) this.d);
    }

    private final void k() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            gw1 da = gw1.da(l.longValue());
            S.presentFragment(da);
            TLRPC.Chat M0 = mj7.s1(launchActivity.P).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                bm.g3(new j76(da, this.b, M0, (byte) 0), 250L);
            }
        }
    }

    private final void l() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = LaunchActivity.D1;
        bm.f3(new sz5(launchActivity, am7.a0(launchActivity.P).i0(this.b), (w76) this.d, (byte) 5));
    }

    private final void m() {
        oj6 oj6Var = (oj6) this.c;
        TLObject tLObject = (TLObject) this.d;
        if (oj6Var.F != null) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int i = 0;
            while (i < messages_messages.messages.size()) {
                if (!(messages_messages.messages.get(i).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                    messages_messages.messages.remove(i);
                    i--;
                }
                i++;
            }
            oj6Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
            oj6Var.getMessagesController().k4(messages_messages.users, false);
            oj6Var.getMessagesController().d4(messages_messages.chats, false);
            uo6 uo6Var = oj6Var.getLocationController().c;
            ArrayList<TLRPC.Message> arrayList = messages_messages.messages;
            long j = this.b;
            uo6Var.k(j, arrayList);
            oj6Var.getNotificationCenter().k(sv7.K4, Long.valueOf(j));
            oj6Var.l0(messages_messages.messages);
            oj6Var.getLocationController().j(oj6Var.m0);
            if (oj6Var.Q0 == null) {
                xi6 xi6Var = new xi6(oj6Var, (byte) 0);
                oj6Var.Q0 = xi6Var;
                bm.g3(xi6Var, 5000L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh2.run():void");
    }

    public bh2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
