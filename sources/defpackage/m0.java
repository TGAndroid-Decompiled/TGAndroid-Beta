package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.m;
public final class m0 implements td, by7, m8, c03, rd9, tw7, uw7, lb6, t5a, u32, xr5, wjc, vj, p25 {
    public final byte a;
    public final Object b;

    public m0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        int i3;
        c80 c80Var = (c80) this.b;
        int i4 = i * 60;
        if (i == 0) {
            i3 = 71;
        } else {
            i3 = 70;
        }
        c80Var.p(i4, i3);
    }

    @Override
    public final void D(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void b(int i) {
        le leVar = (le) this.b;
        if (i == 0) {
            leVar.run();
        }
    }

    @Override
    public final void c(float r8, float r9, int r10, android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.c(float, float, int, android.view.View):void");
    }

    @Override
    public final void d(int i, ArrayList arrayList) {
        ul.f3(new c40((p1) this.b, arrayList, (byte) 4), 100L);
    }

    @Override
    public final void e(boolean z) {
        m mVar = (m) this.b;
        kx kxVar = mVar.M.L;
        if (kxVar != null) {
            mVar.h = true;
            kxVar.a(true);
        }
    }

    @Override
    public final void f(float f) {
        tu tuVar = (tu) this.b;
        k97 k97Var = tuVar.N;
        if (k97Var == null) {
            return;
        }
        k97Var.b0 = f;
        MediaController.z().k0(tuVar.N, f);
    }

    @Override
    public final void h(ww7 ww7Var, int i) {
        gj gjVar = (gj) this.b;
        try {
            if (i == 0) {
                gjVar.setText(fg6.M0(2131751392, null));
            } else {
                gjVar.setText(fg6.M0(2131745213, null));
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void i(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((k9) obj).a(j, true);
                return;
            default:
                ((m9) obj).b(j);
                return;
        }
    }

    @Override
    public final void j(int i) {
        boolean z;
        hh0 hh0Var = (hh0) this.b;
        t25 t25Var = hh0Var.a;
        h25 h25Var = hh0Var.g;
        if (Build.VERSION.SDK_INT >= 31 && h25Var != null) {
            if (hh0Var.l || t25.f().a) {
                if (v1e.a(i, 4) || v1e.a(i, 2)) {
                    d35 e = t25Var.e();
                    ViewGroup viewGroup = hh0Var.n;
                    if (viewGroup != null) {
                        e.b(viewGroup.getY(), hh0Var.m.getWidth(), hh0Var.n.getY() + hh0Var.n.getHeight());
                    }
                    h25Var.g(e);
                }
                h25Var.c = hh0Var.o;
                h25Var.d = hh0Var.m;
                if (t25Var.j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                h25Var.f(!z);
                int i2 = t25Var.k;
                int i3 = t25Var.l;
                h25Var.t = i2;
                h25Var.u = i3;
                h25Var.h();
                h25Var.e();
                Runnable runnable = hh0Var.j;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    @Override
    public final void l(KeyEvent keyEvent) {
        o8 o8Var;
        t7 t7Var = (t7) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = t7Var.d) != null && o8Var.isShowing()) {
            t7Var.d.d(true);
        }
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void q0() {
        cn cnVar = (cn) this.b;
        cnVar.b();
        cnVar.e();
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s0 s0Var = (s0) obj;
                p11 j = wdVar.j(-1, true, true);
                j.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(deletetone, new sc((byte) 0), new p(s0Var, j, wdVar, (byte) 2));
                return;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
            case 14:
            default:
                ((a00) obj).run();
                return;
            case 6:
                ec ecVar = (ec) obj;
                ecVar.getClass();
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = ecVar.getMessagesController().o1(ecVar.S);
                updatestarrefprogram.commission_permille = 0;
                wd wdVar2 = new wd(3, null, ecVar.getParentActivity());
                wdVar2.t(150L);
                ecVar.getConnectionsManager().sendRequest(updatestarrefprogram, new sb(ecVar, wdVar2, (byte) 0));
                return;
            case 7:
                ((rb) obj).run();
                return;
            case 9:
                ((bu) obj).run();
                return;
            case 10:
                ((hf) obj).run();
                return;
            case 11:
                ((jf) obj).run();
                return;
            case 12:
                ((lg3) obj).run();
                return;
            case 13:
                ((x72) obj).run();
                wdVar.dismiss();
                return;
            case 15:
                ((mg2) obj).run();
                return;
            case 16:
                ((ie7) obj).run();
                return;
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final boolean v(float f) {
        return false;
    }

    @Override
    public final defpackage.zad w0(android.view.View r22, defpackage.zad r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0.w0(android.view.View, zad):zad");
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                duration.addUpdateListener(new g0((qy) obj, (byte) 8));
                duration.start();
                return;
            default:
                gf0 gf0Var = (gf0) obj;
                if (z && !z2) {
                    gf0Var.b();
                    return;
                }
                return;
        }
    }

    private final void n(ImageReceiver imageReceiver) {
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void g(float f) {
    }

    @Override
    public final void s(boolean z) {
    }

    @Override
    public final void z() {
    }

    private final void k(int i, Drawable drawable) {
    }

    private final void m(int i, Drawable drawable) {
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
