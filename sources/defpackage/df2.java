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
public final class df2 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public df2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        cv1 cv1Var = ((mu1) this.c).a;
        i = ((e) cv1Var).currentAccount;
        ij.q0(eaa.B(i).p0(arrayList, this.b, false, false, true, 0, 0, null, -1, 0L, cv1Var.j7(), cv1Var.y5), null, cv1Var);
    }

    private final void b() {
        int i = ChatActivityEnterView.X7;
        ((ny1) this.d).run();
        t1f.c(((ChatActivityEnterView) this.c).R, this.b);
    }

    private final void c() {
        s12 s12Var = (s12) this.c;
        Context context = s12Var.getContext();
        a02 a02Var = new a02(s12Var, (byte) 15);
        ij.J(context, this.b, a02Var, (kqb) this.d);
    }

    private final void d() {
        f62 f62Var;
        h62 h62Var = (h62) this.c;
        f62 f62Var2 = (f62) this.d;
        i62 i62Var = h62Var.Q;
        if (!i62Var.r.J1 && h62Var.E == this.b && (f62Var = h62Var.G) == f62Var2) {
            i62Var.K = f62Var;
            i62Var.N = f62Var.a.a;
            i62Var.L = false;
            h62Var.H = 0.0f;
            h62Var.invalidate();
            ValueAnimator valueAnimator = i62Var.M;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            i62Var.M = ofFloat;
            ofFloat.addUpdateListener(new d62(h62Var, (byte) 1));
            i62Var.M.setDuration(200L);
            i62Var.M.start();
            f62 f62Var3 = i62Var.K;
            RectF e = f62Var3.e(f62Var3.c());
            RectF b = i62Var.K.b();
            i62Var.H = (((i62Var.E - e.left) / e.width()) + 0.5f) / 2.0f;
            i62Var.G = (i62Var.F - e.top) / e.height();
            i62Var.I = b.width();
            i62Var.J = b.height();
            try {
                i62Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void e() {
        kg2 kg2Var = (kg2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        kg2Var.getMessagesController().d0(kg2Var.N, user);
        kg2Var.y0(this.b);
        if (kg2Var.n != null && user != null && e31.a(kg2Var)) {
            e31.D(kg2Var, user, kg2Var.n.title).j();
        }
    }

    private final void f() {
        boolean z;
        boolean z2;
        boolean z3;
        yg3 yg3Var = (yg3) this.c;
        xg3 xg3Var = (xg3) this.d;
        s8b s8bVar = yg3Var.s;
        ArrayList arrayList = yg3Var.y;
        dk3 dk3Var = yg3Var.f0;
        if (dk3Var != null && dk3Var.getParentActivity() != null) {
            int i = xg3Var.b;
            ArrayList arrayList2 = new ArrayList();
            boolean z4 = false;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    long j = ((vg3) arrayList.get(i2)).c;
                    if (j != pdc.h(yg3Var.f).n && s8bVar.K(j)) {
                        z = false;
                        break;
                    }
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
            if (xg3Var.G && (!z || arrayList.size() == 1)) {
                arrayList2.add(Long.valueOf(xg3Var.F));
                z3 = false;
                z2 = true;
            } else if (!xg3Var.G && s8bVar.K(xg3Var.F)) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long j2 = ((vg3) arrayList.get(i3)).c;
                    if (!xg3Var.G && s8bVar.K(j2)) {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    if (j2 == xg3Var.F) {
                        i = arrayList2.size() - 1;
                    }
                }
                z2 = false;
                z3 = true;
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (s8bVar.J(((vg3) arrayList.get(i4)).c)) {
                        arrayList2.add(Long.valueOf(((vg3) arrayList.get(i4)).c));
                    } else if (i4 <= i) {
                        i--;
                    }
                }
                z2 = false;
                z3 = false;
            }
            cfb orCreateStoryViewer = dk3Var.getOrCreateStoryViewer();
            orCreateStoryViewer.t(new jt(yg3Var, this.b, (byte) 13));
            Context context = yg3Var.getContext();
            a9b a = a9b.a(yg3Var.h);
            a.e = new u41((byte) 4, yg3Var, z2);
            if (yg3Var.b == 1) {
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
        dk3 dk3Var = (dk3) this.c;
        n30 n30Var = (n30) this.d;
        if (dk3Var.H.bot_admin_rights != null) {
            dk3Var.getMessagesController().d5(-this.b, dk3Var.getMessagesController().X1(Long.valueOf(dk3Var.I)), dk3Var.H.bot_admin_rights, null, false, dk3Var, true, true, null, n30Var, new qt2(n30Var, (byte) 24));
            return;
        }
        n30Var.run();
    }

    private final void h() {
        vy4 vy4Var = (vy4) this.c;
        gfc gfcVar = (gfc) this.d;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        vy4Var.dismiss();
        if (gfcVar != null) {
            gfcVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        ha5 ha5Var = (ha5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        ha5Var.getClass();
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
        dd2 dd2Var = ha5Var.T2;
        if (dd2Var != null && i != 0) {
            HashMap hashMap = dd2Var.k;
            Long valueOf = Long.valueOf(this.b);
            ?? obj = new Object();
            obj.a = i;
            obj.b = true;
            obj.c = System.currentTimeMillis();
            hashMap.put(valueOf, obj);
            ha5Var.E0(true);
        }
    }

    private final void j() {
        ((jx5) this.c).Gd(this.b, (TLRPC.Chat) this.d);
    }

    private final void k() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            cv1 ga = cv1.ga(l.longValue());
            S.presentFragment(ga);
            TLRPC.Chat M0 = ce7.s1(launchActivity.P).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                gl.e3(new a26(ga, this.b, M0, (byte) 0), 250L);
            }
        }
    }

    private final void l() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = LaunchActivity.C1;
        gl.d3(new lt5(launchActivity, rg7.a0(launchActivity.P).i0(this.b), (l26) this.d, (byte) 10));
    }

    private final void m() {
        yd6 yd6Var = (yd6) this.c;
        TLObject tLObject = (TLObject) this.d;
        if (yd6Var.F != null) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int i = 0;
            while (i < messages_messages.messages.size()) {
                if (!(messages_messages.messages.get(i).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                    messages_messages.messages.remove(i);
                    i--;
                }
                i++;
            }
            yd6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
            yd6Var.getMessagesController().j4(messages_messages.users, false);
            yd6Var.getMessagesController().c4(messages_messages.chats, false);
            ej6 ej6Var = yd6Var.getLocationController().c;
            ArrayList<TLRPC.Message> arrayList = messages_messages.messages;
            long j = this.b;
            ej6Var.k(j, arrayList);
            yd6Var.getNotificationCenter().k(ep7.I4, Long.valueOf(j));
            yd6Var.i0(messages_messages.messages);
            yd6Var.getLocationController().j(yd6Var.m0);
            if (yd6Var.Q0 == null) {
                hd6 hd6Var = new hd6(yd6Var, (byte) 0);
                yd6Var.Q0 = hd6Var;
                gl.e3(hd6Var, 5000L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df2.run():void");
    }

    public df2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
