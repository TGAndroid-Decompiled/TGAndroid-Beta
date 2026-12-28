package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.k;
public final class l0 implements re, c08, k8, vz2, ze9, b8f, pc, ty7, uy7, sd6, w6a, n32, du5, m7f, ok {
    public final byte a;
    public final Object b;

    public l0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new f0((kz) this.b, (byte) 10));
        duration.start();
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        int i3;
        b90 b90Var = (b90) this.b;
        int i4 = i * 60;
        if (i == 0) {
            i3 = 71;
        } else {
            i3 = 70;
        }
        b90Var.x(i4, i3);
    }

    @Override
    public final void J0() {
        vn vnVar = (vn) this.b;
        vnVar.b();
        vnVar.f();
    }

    @Override
    public final void a(int i, ArrayList arrayList) {
        nm.i3(new j20((o1) this.b, arrayList, (byte) 6), 100L);
    }

    @Override
    public final void c(int i) {
        wf wfVar = (wf) this.b;
        if (i == 0) {
            wfVar.run();
        }
    }

    @Override
    public final void d(boolean z) {
        k kVar = (k) this.b;
        ay ayVar = kVar.P.O;
        if (ayVar != null) {
            kVar.h = true;
            ayVar.a(true);
        }
    }

    @Override
    public final void e(float r8, float r9, int r10, android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.e(float, float, int, android.view.View):void");
    }

    @Override
    public final void f(wy7 wy7Var, int i) {
        ck ckVar = (ck) this.b;
        try {
            if (i == 0) {
                ckVar.setText(ki6.M0(2131751357, null));
            } else {
                ckVar.setText(ki6.M0(2131745096, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void g(float f) {
        kv kvVar = (kv) this.b;
        xa7 xa7Var = kvVar.Q;
        if (xa7Var == null) {
            return;
        }
        xa7Var.b0 = f;
        MediaController.x().f0(kvVar.Q, f);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        kc kcVar = (kc) this.b;
        d3f d3fVar = (d3f) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (!kcVar.k2 && d3fVar.d == 1) {
            Object obj3 = d3fVar.H;
            if (obj3 instanceof z4d) {
                z4d z4dVar = (z4d) obj3;
                kcVar.j2 = z4dVar;
                kcVar.f2.setText("");
                kcVar.Y0(false);
                kcVar.i2.i(ki6.a0(null, null, 2131754282, z4dVar.title), false, true);
                kcVar.Z0();
                kcVar.a2.j3.O(false);
                kcVar.Y1.b(1, true);
                nm.i3(new hc(kcVar, (byte) 1), 250L);
            }
        }
    }

    @Override
    public final void l(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((j9) obj).a(j, true);
                return;
            default:
                ((l9) obj).b(j);
                return;
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        m8 m8Var;
        r7 r7Var = (r7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = r7Var.d) != null && m8Var.isShowing()) {
            r7Var.d.d(true);
        }
    }

    @Override
    public final defpackage.g0g q1(android.view.View r22, defpackage.g0g r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.q1(android.view.View, g0g):g0g");
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                r0 r0Var = (r0) obj;
                d21 h = zeVar.h(-1, true, true);
                h.d();
                ?? tLMethod = new TLMethod();
                tLMethod.tone = ozh.b(r0Var.d2);
                ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(tLMethod, new lc((byte) 0), new p(r0Var, h, zeVar, (byte) 2));
                return;
            case 6:
                ((qb) obj).run();
                return;
            case 7:
                dc dcVar = (dc) obj;
                dcVar.getClass();
                ?? tLMethod2 = new TLMethod();
                tLMethod2.bot = dcVar.getMessagesController().s1(dcVar.V);
                tLMethod2.commission_permille = 0;
                ze zeVar2 = new ze(3, null, dcVar.getParentActivity());
                zeVar2.r(150L);
                dcVar.getConnectionsManager().sendRequest(tLMethod2, new rb(dcVar, zeVar2, (byte) 0));
                return;
            case 12:
                ((pg) obj).run();
                return;
            case 13:
                ((rg) obj).run();
                return;
            case 14:
                ((tu) obj).run();
                return;
            case 15:
                ((qh3) obj).run();
                return;
            case 16:
                ((r72) obj).run();
                zeVar.dismiss();
                return;
            case 18:
                ((kg2) obj).run();
                return;
            case 19:
                ((cf7) obj).run();
                return;
            default:
                ((v00) obj).run();
                return;
        }
    }

    @Override
    public final boolean y(float f) {
        return false;
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void B() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
