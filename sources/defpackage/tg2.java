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
public final class tg2 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public tg2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        kw1 kw1Var = ((uv1) this.c).a;
        i = ((e) kw1Var).currentAccount;
        dk.q0(qfa.B(i).p0(arrayList, this.b, false, false, true, 0, 0, null, -1, 0L, kw1Var.j7(), kw1Var.y5), null, kw1Var);
    }

    private final void b() {
        int i = ChatActivityEnterView.W7;
        ((vz1) this.d).run();
        j8f.c(((ChatActivityEnterView) this.c).R, this.b);
    }

    private final void c() {
        vy0 vy0Var;
        f32 f32Var = (f32) this.c;
        Context context = f32Var.getContext();
        h12 h12Var = new h12(f32Var, (byte) 17);
        oo6 I = dk.I(context, this.b, h12Var, (iwb) this.d);
        if (I != null) {
            vy0Var = (vy0) I.a;
        } else {
            vy0Var = null;
        }
        f32Var.n1 = vy0Var;
    }

    private final void d() {
        v72 v72Var;
        x72 x72Var = (x72) this.c;
        v72 v72Var2 = (v72) this.d;
        y72 y72Var = x72Var.Q;
        if (!y72Var.K.J1 && x72Var.E == this.b && (v72Var = x72Var.G) == v72Var2) {
            y72Var.V = v72Var;
            y72Var.b0 = v72Var.a.a;
            y72Var.W = false;
            x72Var.H = 0.0f;
            x72Var.invalidate();
            ValueAnimator valueAnimator = y72Var.a0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            y72Var.a0 = ofFloat;
            ofFloat.addUpdateListener(new t72(x72Var, (byte) 1));
            y72Var.a0.setDuration(200L);
            y72Var.a0.start();
            v72 v72Var3 = y72Var.V;
            RectF e = v72Var3.e(v72Var3.c());
            RectF b = y72Var.V.b();
            y72Var.S = (((y72Var.P - e.left) / e.width()) + 0.5f) / 2.0f;
            y72Var.R = (y72Var.Q - e.top) / e.height();
            y72Var.T = b.width();
            y72Var.U = b.height();
            try {
                y72Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void e() {
        ai2 ai2Var = (ai2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        ai2Var.getMessagesController().d0(ai2Var.N, user);
        ai2Var.z0(this.b);
        if (ai2Var.n != null && user != null && m41.a(ai2Var)) {
            m41.D(ai2Var, user, ai2Var.n.title).j();
        }
    }

    private final void f() {
        boolean z;
        boolean z2;
        boolean z3;
        zi3 zi3Var = (zi3) this.c;
        yi3 yi3Var = (yi3) this.d;
        reb rebVar = zi3Var.s;
        ArrayList arrayList = zi3Var.y;
        bm3 bm3Var = zi3Var.f0;
        if (bm3Var != null && bm3Var.getParentActivity() != null) {
            int i = yi3Var.b;
            ArrayList arrayList2 = new ArrayList();
            boolean z4 = false;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    long j = ((wi3) arrayList.get(i2)).c;
                    if (j != njc.h(zi3Var.f).n && rebVar.K(j)) {
                        z = false;
                        break;
                    }
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
            if (yi3Var.G && (!z || arrayList.size() == 1)) {
                arrayList2.add(Long.valueOf(yi3Var.F));
                z3 = false;
                z2 = true;
            } else if (!yi3Var.G && rebVar.K(yi3Var.F)) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long j2 = ((wi3) arrayList.get(i3)).c;
                    if (!yi3Var.G && rebVar.K(j2)) {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    if (j2 == yi3Var.F) {
                        i = arrayList2.size() - 1;
                    }
                }
                z2 = false;
                z3 = true;
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (rebVar.J(((wi3) arrayList.get(i4)).c)) {
                        arrayList2.add(Long.valueOf(((wi3) arrayList.get(i4)).c));
                    } else if (i4 <= i) {
                        i--;
                    }
                }
                z2 = false;
                z3 = false;
            }
            zkb orCreateStoryViewer = bm3Var.getOrCreateStoryViewer();
            orCreateStoryViewer.t(new gu(zi3Var, this.b, (byte) 13));
            Context context = zi3Var.getContext();
            zeb a = zeb.a(zi3Var.h);
            a.e = new c61((byte) 4, zi3Var, z2);
            if (zi3Var.b == 1) {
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
        bm3 bm3Var = (bm3) this.c;
        v40 v40Var = (v40) this.d;
        if (bm3Var.H.bot_admin_rights != null) {
            bm3Var.getMessagesController().e5(-this.b, bm3Var.getMessagesController().X1(Long.valueOf(bm3Var.I)), bm3Var.H.bot_admin_rights, null, false, bm3Var, true, true, null, v40Var, new nv2(v40Var, (byte) 24));
            return;
        }
        v40Var.run();
    }

    private final void h() {
        a35 a35Var = (a35) this.c;
        glc glcVar = (glc) this.d;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        a35Var.dismiss();
        if (glcVar != null) {
            glcVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        xe5 xe5Var = (xe5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        xe5Var.getClass();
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
        ue2 ue2Var = xe5Var.P2;
        if (ue2Var != null && i != 0) {
            HashMap hashMap = ue2Var.k;
            Long valueOf = Long.valueOf(this.b);
            ?? obj = new Object();
            obj.a = i;
            obj.b = true;
            obj.c = System.currentTimeMillis();
            hashMap.put(valueOf, obj);
            xe5Var.y0(true);
        }
    }

    private final void j() {
        ((y16) this.c).Jd(this.b, (TLRPC.Chat) this.d);
    }

    private final void k() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            kw1 ga = kw1.ga(l.longValue());
            S.presentFragment(ga);
            TLRPC.Chat M0 = xi7.s1(launchActivity.P).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                bm.g3(new r66(ga, this.b, M0, (byte) 0), 250L);
            }
        }
    }

    private final void l() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = LaunchActivity.C1;
        bm.f3(new ry5(launchActivity, ml7.a0(launchActivity.P).i0(this.b), (c76) this.d, (byte) 9));
    }

    private final void m() {
        qi6 qi6Var = (qi6) this.c;
        TLObject tLObject = (TLObject) this.d;
        if (qi6Var.F != null) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int i = 0;
            while (i < messages_messages.messages.size()) {
                if (!(messages_messages.messages.get(i).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                    messages_messages.messages.remove(i);
                    i--;
                }
                i++;
            }
            qi6Var.getMessagesStorage().o1(messages_messages.users, messages_messages.chats, true, true);
            qi6Var.getMessagesController().k4(messages_messages.users, false);
            qi6Var.getMessagesController().d4(messages_messages.chats, false);
            wn6 wn6Var = qi6Var.getLocationController().c;
            ArrayList<TLRPC.Message> arrayList = messages_messages.messages;
            long j = this.b;
            wn6Var.k(j, arrayList);
            qi6Var.getNotificationCenter().k(dv7.K4, Long.valueOf(j));
            qi6Var.k0(messages_messages.messages);
            qi6Var.getLocationController().j(qi6Var.m0);
            if (qi6Var.Q0 == null) {
                zh6 zh6Var = new zh6(qi6Var, (byte) 0);
                qi6Var.Q0 = zh6Var;
                bm.g3(zh6Var, 5000L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg2.run():void");
    }

    public tg2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
