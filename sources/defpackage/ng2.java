package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class ng2 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public ng2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        l72 l72Var;
        n72 n72Var = (n72) this.c;
        l72 l72Var2 = (l72) this.d;
        o72 o72Var = n72Var.T;
        if (!o72Var.N.M1 && n72Var.H == this.b && (l72Var = n72Var.J) == l72Var2) {
            o72Var.b0 = l72Var;
            o72Var.e0 = l72Var.a.a;
            o72Var.c0 = false;
            n72Var.K = 0.0f;
            n72Var.invalidate();
            ValueAnimator valueAnimator = o72Var.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            o72Var.d0 = ofFloat;
            ofFloat.addUpdateListener(new j72(n72Var, (byte) 1));
            o72Var.d0.setDuration(200L);
            o72Var.d0.start();
            l72 l72Var3 = o72Var.b0;
            RectF e = l72Var3.e(l72Var3.c());
            RectF b = o72Var.b0.b();
            o72Var.V = (((o72Var.S - e.left) / e.width()) + 0.5f) / 2.0f;
            o72Var.U = (o72Var.T - e.top) / e.height();
            o72Var.W = b.width();
            o72Var.a0 = b.height();
            try {
                o72Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void b() {
        uh2 uh2Var = (uh2) this.c;
        qzc qzcVar = (qzc) this.d;
        uh2Var.getMessagesController().e0(uh2Var.Q, qzcVar);
        uh2Var.H0(this.b);
        if (uh2Var.n != null && qzcVar != null && u41.a(uh2Var)) {
            u41.D(uh2Var, qzcVar, uh2Var.n.title).j();
        }
    }

    private final void c() {
        ((pb3) this.c).g.d(laf.a((Exception) this.d, this.b));
    }

    private final void d() {
        boolean z;
        boolean z2;
        boolean z3;
        zj3 zj3Var = (zj3) this.c;
        yj3 yj3Var = (yj3) this.d;
        deb debVar = zj3Var.s;
        ArrayList arrayList = zj3Var.y;
        zm3 zm3Var = zj3Var.i0;
        if (zm3Var != null && zm3Var.getParentActivity() != null) {
            int i = yj3Var.b;
            ArrayList arrayList2 = new ArrayList();
            boolean z4 = false;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    long j = ((wj3) arrayList.get(i2)).c;
                    if (j != b6f.h(zj3Var.f).n && debVar.K(j)) {
                        z = false;
                        break;
                    }
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
            if (yj3Var.J && (!z || arrayList.size() == 1)) {
                arrayList2.add(Long.valueOf(yj3Var.I));
                z3 = false;
                z2 = true;
            } else if (!yj3Var.J && debVar.K(yj3Var.I)) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long j2 = ((wj3) arrayList.get(i3)).c;
                    if (!yj3Var.J && debVar.K(j2)) {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    if (j2 == yj3Var.I) {
                        i = arrayList2.size() - 1;
                    }
                }
                z2 = false;
                z3 = true;
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (debVar.J(((wj3) arrayList.get(i4)).c)) {
                        arrayList2.add(Long.valueOf(((wj3) arrayList.get(i4)).c));
                    } else if (i4 <= i) {
                        i--;
                    }
                }
                z2 = false;
                z3 = false;
            }
            qkb orCreateStoryViewer = zm3Var.getOrCreateStoryViewer();
            orCreateStoryViewer.u(new tu(zj3Var, this.b, (byte) 12));
            Context context = zj3Var.getContext();
            leb a = leb.a(zj3Var.h);
            a.e = new j61(zj3Var, z2, (byte) 4);
            if (zj3Var.b == 1) {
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
        zm3 zm3Var = (zm3) this.c;
        p50 p50Var = (p50) this.d;
        if (zm3Var.K.bot_admin_rights != null) {
            zm3Var.getMessagesController().k5(-this.b, zm3Var.getMessagesController().b2(Long.valueOf(zm3Var.L)), zm3Var.K.bot_admin_rights, null, false, zm3Var, true, true, null, p50Var, new zn2(p50Var, (byte) 25));
            return;
        }
        p50Var.run();
    }

    private final void f() {
        ((pm4) this.c).j.d(laf.a((Exception) this.d, this.b));
    }

    private final void g() {
        ((d15) this.d).d = null;
        ((g15) this.c).m(this.b);
    }

    private final void h() {
        w45 w45Var = (w45) this.c;
        d8f d8fVar = (d8f) this.d;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        w45Var.dismiss();
        if (d8fVar != null) {
            d8fVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        mg5 mg5Var = (mg5) this.c;
        ezc ezcVar = (ezc) this.d;
        mg5Var.getClass();
        zsc zscVar = ezcVar.update;
        int i = 0;
        if (zscVar instanceof gwc) {
            TLRPC.Message message = ((gwc) zscVar).message;
            if (message != null && (message.action instanceof gcc)) {
                i = message.id;
            }
        } else if (zscVar instanceof uvc) {
            i = ((uvc) zscVar).id;
        } else if (ezcVar.updates != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= ezcVar.updates.size()) {
                    break;
                }
                zsc zscVar2 = ezcVar.updates.get(i2);
                if (zscVar2 instanceof gwc) {
                    TLRPC.Message message2 = ((gwc) zscVar2).message;
                    if (message2 != null && (message2.action instanceof gcc)) {
                        i = message2.id;
                        break;
                    }
                    i2++;
                } else if (zscVar2 instanceof uvc) {
                    i = ((uvc) zscVar2).id;
                    break;
                } else {
                    i2++;
                }
            }
        }
        ne2 ne2Var = mg5Var.S2;
        if (ne2Var != null && i != 0) {
            HashMap hashMap = ne2Var.k;
            Long valueOf = Long.valueOf(this.b);
            ?? obj = new Object();
            obj.a = i;
            obj.b = true;
            obj.c = System.currentTimeMillis();
            hashMap.put(valueOf, obj);
            mg5Var.z0(true);
        }
    }

    private final void j() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e T = LaunchActivity.T();
        if (T != null) {
            yv1 ra = yv1.ra(l.longValue());
            T.presentFragment(ra);
            tub O0 = gj7.w1(launchActivity.S).O0(Long.valueOf(-l.longValue()));
            if (O0 != null) {
                nm.i3(new u76(ra, this.b, O0, (byte) 0), 250L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ng2.run():void");
    }

    public ng2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
