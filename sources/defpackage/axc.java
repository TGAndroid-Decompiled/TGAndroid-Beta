package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class axc implements jo9, lo9 {
    public final bxc a;

    public axc(bxc bxcVar) {
        this.a = bxcVar;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        long j;
        float f3;
        vwc vwcVar;
        bxc bxcVar = this.a;
        au0 au0Var = bxcVar.X1;
        hw7 hw7Var = bxcVar.T1;
        HashSet hashSet = bxcVar.a2;
        if (view instanceof c5c) {
            ni5 ni5Var = bxcVar.q2;
            if (ni5Var != null) {
                ni5Var.run();
                bxcVar.dismiss();
            }
        } else if (view instanceof rla) {
            rla rlaVar = (rla) view;
            TLRPC.User user = rlaVar.getUser();
            TLRPC.Chat chat = rlaVar.getChat();
            if (user == null) {
                if (chat != null) {
                    j = -chat.id;
                } else {
                    return;
                }
            } else {
                j = user.id;
            }
            boolean z = false;
            if (hashSet.isEmpty()) {
                hashSet.add(Long.valueOf(j));
                dyc dycVar = bxcVar.s2;
                if (dycVar != null) {
                    fl2 fl2Var = bxcVar.W1;
                    if (fl2Var != null && fl2Var.a.q) {
                        z = true;
                    }
                    dycVar.a(Boolean.valueOf(z), hashSet);
                    bxcVar.s2 = null;
                }
                bxcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                bxcVar.g2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == bxcVar.X0() + 1) {
                hashSet.remove(Long.valueOf(j));
                bxcVar.Z0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                au0Var.setVisibility(0);
                ViewPropertyAnimator animate = au0Var.animate();
                float f4 = 0.0f;
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f3);
                if (isEmpty) {
                    f4 = cn.M(12.0f);
                }
                ViewPropertyAnimator duration = alpha.translationY(f4).setInterpolator(m93.h).setDuration(320L);
                if (isEmpty) {
                    vwcVar = new vwc(bxcVar, (byte) 1);
                } else {
                    vwcVar = null;
                }
                duration.withEndAction(vwcVar).start();
                ala alaVar = bxcVar.i2;
                boolean z4 = !z3;
                if (alaVar.H != z4) {
                    alaVar.H = z4;
                    cn.e0(alaVar.f, new yka(z4));
                }
            }
            bxcVar.U0();
            hw7Var.b(true, hashSet, new vwc(bxcVar, (byte) 2), null);
            bxcVar.c1(true, true);
            bxcVar.V0();
        }
    }

    public axc(bxc bxcVar, bb3 bb3Var, int i) {
        this.a = bxcVar;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void j(float f) {
    }

    @Override
    public final void x(View view, float f, float f2) {
    }

    @Override
    public final boolean mo4f(float f, float f2, int i, View view) {
        bxc bxcVar = this.a;
        au0 au0Var = bxcVar.X1;
        HashSet hashSet = bxcVar.a2;
        if (view instanceof rla) {
            rla rlaVar = (rla) view;
            TLRPC.User user = rlaVar.getUser();
            long j = user != null ? user.id : -rlaVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                bxcVar.g2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == bxcVar.X0() + 1) {
                hashSet.remove(Long.valueOf(j));
                bxcVar.Z0();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                au0Var.setVisibility(0);
                au0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? cn.M(12.0f) : 0.0f).setInterpolator(m93.h).setDuration(320L).withEndAction(isEmpty ? new vwc(bxcVar, (byte) 6) : null).start();
                ala alaVar = bxcVar.i2;
                boolean z3 = !z2;
                if (alaVar.H != z3) {
                    alaVar.H = z3;
                    cn.e0(alaVar.f, new yka(z3));
                }
            }
            bxcVar.U0();
            bxcVar.T1.b(true, hashSet, new vwc(bxcVar, (byte) 8), null);
            bxcVar.c1(true, true);
            bxcVar.V0();
            return true;
        }
        return false;
    }
}
