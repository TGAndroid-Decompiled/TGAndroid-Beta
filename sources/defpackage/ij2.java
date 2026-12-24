package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class ij2 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public ij2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        s92 s92Var;
        u92 u92Var = (u92) this.c;
        s92 s92Var2 = (s92) this.d;
        v92 v92Var = u92Var.T;
        if (!v92Var.N.M1 && u92Var.H == this.b && (s92Var = u92Var.J) == s92Var2) {
            v92Var.b0 = s92Var;
            v92Var.e0 = s92Var.a.a;
            v92Var.c0 = false;
            u92Var.K = 0.0f;
            u92Var.invalidate();
            ValueAnimator valueAnimator = v92Var.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            v92Var.d0 = ofFloat;
            ofFloat.addUpdateListener(new q92(u92Var, (byte) 1));
            v92Var.d0.setDuration(200L);
            v92Var.d0.start();
            s92 s92Var3 = v92Var.b0;
            RectF e = s92Var3.e(s92Var3.c());
            RectF b = v92Var.b0.b();
            v92Var.V = (((v92Var.S - e.left) / e.width()) + 0.5f) / 2.0f;
            v92Var.U = (v92Var.T - e.top) / e.height();
            v92Var.W = b.width();
            v92Var.a0 = b.height();
            try {
                v92Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void b() {
        qk2 qk2Var = (qk2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        qk2Var.getMessagesController().d0(qk2Var.Q, user);
        qk2Var.H0(this.b);
        if (qk2Var.n != null && user != null && d61.a(qk2Var)) {
            d61.D(qk2Var, user, qk2Var.n.title).j();
        }
    }

    private final void c() {
        ((ue3) this.c).g.c(v0d.a((Exception) this.d, this.b));
    }

    private final void d() {
        boolean z;
        boolean z2;
        boolean z3;
        en3 en3Var = (en3) this.c;
        dn3 dn3Var = (dn3) this.d;
        upb upbVar = en3Var.s;
        ArrayList arrayList = en3Var.y;
        gq3 gq3Var = en3Var.i0;
        if (gq3Var != null && gq3Var.getParentActivity() != null) {
            int i = dn3Var.b;
            ArrayList arrayList2 = new ArrayList();
            boolean z4 = false;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    long j = ((bn3) arrayList.get(i2)).c;
                    if (j != hwc.h(en3Var.f).n && upbVar.K(j)) {
                        z = false;
                        break;
                    }
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
            if (dn3Var.J && (!z || arrayList.size() == 1)) {
                arrayList2.add(Long.valueOf(dn3Var.I));
                z3 = false;
                z2 = true;
            } else if (!dn3Var.J && upbVar.K(dn3Var.I)) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long j2 = ((bn3) arrayList.get(i3)).c;
                    if (!dn3Var.J && upbVar.K(j2)) {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    if (j2 == dn3Var.I) {
                        i = arrayList2.size() - 1;
                    }
                }
                z2 = false;
                z3 = true;
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (upbVar.J(((bn3) arrayList.get(i4)).c)) {
                        arrayList2.add(Long.valueOf(((bn3) arrayList.get(i4)).c));
                    } else if (i4 <= i) {
                        i--;
                    }
                }
                z2 = false;
                z3 = false;
            }
            lwb orCreateStoryViewer = gq3Var.getOrCreateStoryViewer();
            orCreateStoryViewer.u(new jv(en3Var, this.b, (byte) 13));
            Context context = en3Var.getContext();
            cqb a = cqb.a(en3Var.h);
            a.e = new t71((byte) 4, en3Var, z2);
            if (en3Var.b == 1) {
                z4 = true;
            }
            a.f = z4;
            a.h = z3;
            a.n = z2;
            a.r = true;
            orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
        }
    }

    private final void e() {
        gq3 gq3Var = (gq3) this.c;
        g60 g60Var = (g60) this.d;
        if (gq3Var.K.bot_admin_rights != null) {
            gq3Var.getMessagesController().i5(-this.b, gq3Var.getMessagesController().a2(Long.valueOf(gq3Var.L)), gq3Var.K.bot_admin_rights, null, false, gq3Var, true, true, null, g60Var, new wq2(g60Var, (byte) 25));
            return;
        }
        g60Var.run();
    }

    private final void f() {
        ((sq4) this.c).j.c(v0d.a((Exception) this.d, this.b));
    }

    private final void g() {
        ((j55) this.d).d = null;
        ((m55) this.c).m(this.b);
    }

    private final void h() {
        c95 c95Var = (c95) this.c;
        kyc kycVar = (kyc) this.d;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        c95Var.dismiss();
        if (kycVar != null) {
            kycVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        yl5 yl5Var = (yl5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        yl5Var.getClass();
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
        fh2 fh2Var = yl5Var.S2;
        if (fh2Var != null && i != 0) {
            HashMap hashMap = fh2Var.k;
            Long valueOf = Long.valueOf(this.b);
            ?? obj = new Object();
            obj.a = i;
            obj.b = true;
            obj.c = System.currentTimeMillis();
            hashMap.put(valueOf, obj);
            yl5Var.z0(true);
        }
    }

    private final void j() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e T = LaunchActivity.T();
        if (T != null) {
            yx1 na = yx1.na(l.longValue());
            T.presentFragment(na);
            TLRPC.Chat N0 = pq7.v1(launchActivity.S).N0(Long.valueOf(-l.longValue()));
            if (N0 != null) {
                cn.h3(new wd6(na, this.b, N0, (byte) 0), 250L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij2.run():void");
    }

    public ij2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
