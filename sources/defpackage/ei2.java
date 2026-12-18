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
public final class ei2 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public ei2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        v82 v82Var;
        x82 x82Var = (x82) this.c;
        v82 v82Var2 = (v82) this.d;
        y82 y82Var = x82Var.T;
        if (!y82Var.N.M1 && x82Var.H == this.b && (v82Var = x82Var.J) == v82Var2) {
            y82Var.b0 = v82Var;
            y82Var.e0 = v82Var.a.a;
            y82Var.c0 = false;
            x82Var.K = 0.0f;
            x82Var.invalidate();
            ValueAnimator valueAnimator = y82Var.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            y82Var.d0 = ofFloat;
            ofFloat.addUpdateListener(new t82(x82Var, (byte) 1));
            y82Var.d0.setDuration(200L);
            y82Var.d0.start();
            v82 v82Var3 = y82Var.b0;
            RectF e = v82Var3.e(v82Var3.c());
            RectF b = y82Var.b0.b();
            y82Var.V = (((y82Var.S - e.left) / e.width()) + 0.5f) / 2.0f;
            y82Var.U = (y82Var.T - e.top) / e.height();
            y82Var.W = b.width();
            y82Var.a0 = b.height();
            try {
                y82Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void b() {
        mj2 mj2Var = (mj2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        mj2Var.getMessagesController().d0(mj2Var.Q, user);
        mj2Var.H0(this.b);
        if (mj2Var.n != null && user != null && d51.a(mj2Var)) {
            d51.D(mj2Var, user, mj2Var.n.title).j();
        }
    }

    private final void c() {
        ((qd3) this.c).g.c(kyc.a((Exception) this.d, this.b));
    }

    private final void d() {
        boolean z;
        boolean z2;
        boolean z3;
        zl3 zl3Var = (zl3) this.c;
        yl3 yl3Var = (yl3) this.d;
        vnb vnbVar = zl3Var.s;
        ArrayList arrayList = zl3Var.y;
        bp3 bp3Var = zl3Var.i0;
        if (bp3Var != null && bp3Var.getParentActivity() != null) {
            int i = yl3Var.b;
            ArrayList arrayList2 = new ArrayList();
            boolean z4 = false;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    long j = ((wl3) arrayList.get(i2)).c;
                    if (j != ztc.h(zl3Var.f).n && vnbVar.K(j)) {
                        z = false;
                        break;
                    }
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
            if (yl3Var.J && (!z || arrayList.size() == 1)) {
                arrayList2.add(Long.valueOf(yl3Var.I));
                z3 = false;
                z2 = true;
            } else if (!yl3Var.J && vnbVar.K(yl3Var.I)) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long j2 = ((wl3) arrayList.get(i3)).c;
                    if (!yl3Var.J && vnbVar.K(j2)) {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    if (j2 == yl3Var.I) {
                        i = arrayList2.size() - 1;
                    }
                }
                z2 = false;
                z3 = true;
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (vnbVar.J(((wl3) arrayList.get(i4)).c)) {
                        arrayList2.add(Long.valueOf(((wl3) arrayList.get(i4)).c));
                    } else if (i4 <= i) {
                        i--;
                    }
                }
                z2 = false;
                z3 = false;
            }
            kub orCreateStoryViewer = bp3Var.getOrCreateStoryViewer();
            orCreateStoryViewer.u(new ju(zl3Var, this.b, (byte) 13));
            Context context = zl3Var.getContext();
            dob a = dob.a(zl3Var.h);
            a.e = new t61((byte) 4, zl3Var, z2);
            if (zl3Var.b == 1) {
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
        bp3 bp3Var = (bp3) this.c;
        g50 g50Var = (g50) this.d;
        if (bp3Var.K.bot_admin_rights != null) {
            bp3Var.getMessagesController().e5(-this.b, bp3Var.getMessagesController().X1(Long.valueOf(bp3Var.L)), bp3Var.K.bot_admin_rights, null, false, bp3Var, true, true, null, g50Var, new lz2(g50Var, (byte) 22));
            return;
        }
        g50Var.run();
    }

    private final void f() {
        ((mp4) this.c).j.c(kyc.a((Exception) this.d, this.b));
    }

    private final void g() {
        ((f45) this.d).d = null;
        ((i45) this.c).m(this.b);
    }

    private final void h() {
        u75 u75Var = (u75) this.c;
        yvc yvcVar = (yvc) this.d;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        u75Var.dismiss();
        if (yvcVar != null) {
            yvcVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        rk5 rk5Var = (rk5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        rk5Var.getClass();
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
        bg2 bg2Var = rk5Var.S2;
        if (bg2Var != null && i != 0) {
            HashMap hashMap = bg2Var.k;
            Long valueOf = Long.valueOf(this.b);
            ?? obj = new Object();
            obj.a = i;
            obj.b = true;
            obj.c = System.currentTimeMillis();
            hashMap.put(valueOf, obj);
            rk5Var.x0(true);
        }
    }

    private final void j() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            zw1 ka = zw1.ka(l.longValue());
            S.presentFragment(ka);
            TLRPC.Chat M0 = ep7.s1(launchActivity.S).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                cm.g3(new rc6(ka, this.b, M0, (byte) 0), 250L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei2.run():void");
    }

    public ei2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
