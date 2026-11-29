package defpackage;

import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.m;
public final class m0 implements fe, st7, k8, gz2, j99, pfc, pc, ks7, ls7, v86, j1a, i32, jp5, bfc, hk {
    public final byte a;
    public final Object b;

    public m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A() {
        pn pnVar = (pn) this.b;
        pnVar.b();
        pnVar.e();
    }

    @Override
    public final void G(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        zd zdVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                Drawable drawable = ActionBarLayout.w1;
                gs5 H0 = hm.H0(t5dVar, false);
                gs5 H02 = hm.H0(t5dVar, true);
                actionBarLayout.u1 = H0;
                actionBarLayout.v1 = H02;
                actionBarLayout.t1 = t5dVar;
                int childCount = actionBarLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    actionBarLayout.m(actionBarLayout.getChildAt(i), t5dVar);
                }
                return t5d.b;
            default:
                bj4 bj4Var = (bj4) obj;
                bj4Var.getClass();
                gs5 H03 = hm.H0(t5dVar, false);
                tc0 tc0Var = (tc0) bj4Var.d;
                if (tc0Var == view && (zdVar = tc0Var.b) != null) {
                    zdVar.setPadding(H03.a, H03.b, H03.c, H03.d);
                }
                return t5d.b;
        }
    }

    @Override
    public final void a(int i, ArrayList arrayList) {
        hm.d3(new x30((p1) this.b, arrayList, (byte) 5), 100L);
    }

    @Override
    public final void b(int i) {
        xe xeVar = (xe) this.b;
        if (i == 0) {
            xeVar.run();
        }
    }

    @Override
    public final void d(boolean z) {
        m mVar = (m) this.b;
        sx sxVar = mVar.M.L;
        if (sxVar != null) {
            mVar.h = true;
            sxVar.a(true);
        }
    }

    @Override
    public final void e(ns7 ns7Var, int i) {
        sj sjVar = (sj) this.b;
        try {
            if (i == 0) {
                sjVar.setText(nd6.M0(2131751367, null));
            } else {
                sjVar.setText(nd6.M0(2131745236, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void g(float f) {
        bv bvVar = (bv) this.b;
        s67 s67Var = bvVar.N;
        if (s67Var == null) {
            return;
        }
        s67Var.b0 = f;
        MediaController.z().k0(bvVar.N, f);
    }

    @Override
    public final void h(float r8, float r9, int r10, android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.h(float, float, int, android.view.View):void");
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        kc kcVar = (kc) this.b;
        ebc ebcVar = (ebc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (!kcVar.l2 && ebcVar.d == 1) {
            Object obj3 = ebcVar.H;
            if (obj3 instanceof TL_agent.agentProvider) {
                TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) obj3;
                kcVar.k2 = agentprovider;
                kcVar.g2.setText("");
                kcVar.d1(false);
                kcVar.j2.i(nd6.a0(null, null, 2131754290, agentprovider.title), false, true);
                kcVar.e1();
                kcVar.b2.g3.O(false);
                kcVar.Z1.b(1, true);
                hm.d3(new gc(kcVar, (byte) 1), 250L);
            }
        }
    }

    @Override
    public final boolean n(float f) {
        return false;
    }

    @Override
    public final void o(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((i9) obj).a(j, true);
                return;
            default:
                ((k9) obj).b(j);
                return;
        }
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        m8 m8Var;
        r7 r7Var = (r7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = r7Var.d) != null && m8Var.isShowing()) {
            r7Var.d.d(true);
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                l11 g = ieVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.e2);
                ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(deletetone, new lc((byte) 0), new p(s0Var, g, ieVar, (byte) 2));
                return;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
            case 9:
            case 11:
            case 17:
            default:
                ((vz) obj).run();
                return;
            case 6:
                cc ccVar = (cc) obj;
                ccVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = ccVar.getMessagesController().p1(ccVar.S);
                updatestarrefprogram.commission_permille = 0;
                ie ieVar2 = new ie(3, null, ccVar.getParentActivity());
                ieVar2.q(150L);
                ccVar.getConnectionsManager().sendRequest(updatestarrefprogram, new qb(ccVar, ieVar2, (byte) 0));
                return;
            case 7:
                ((pb) obj).run();
                return;
            case 10:
                ie ieVar3 = (ie) obj;
                DialogInterface.OnCancelListener onCancelListener = ieVar3.K;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(ieVar3);
                }
                ieVar3.dismiss();
                return;
            case 12:
                ((ju) obj).run();
                return;
            case 13:
                ((uf) obj).run();
                return;
            case 14:
                ((vf) obj).run();
                return;
            case 15:
                ((pf3) obj).run();
                return;
            case 16:
                ((h72) obj).run();
                ieVar.dismiss();
                return;
            case 18:
                ((xf2) obj).run();
                return;
            case 19:
                ((rb7) obj).run();
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 23:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new g0((yy) obj, (byte) 9));
                duration.start();
                return;
            default:
                df0 df0Var = (df0) obj;
                if (z && !z2) {
                    df0Var.a();
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        int i3;
        z70 z70Var = (z70) this.b;
        int i4 = i * 60;
        if (i == 0) {
            i3 = 71;
        } else {
            i3 = 70;
        }
        z70Var.D(i4, i3);
    }

    @Override
    public final void c() {
    }

    @Override
    public final void p() {
    }

    private final void s(ImageReceiver imageReceiver) {
    }

    private final void x(ImageReceiver imageReceiver) {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void k(boolean z) {
    }

    private final void f(int i, Drawable drawable) {
    }

    private final void j(int i, Drawable drawable) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
