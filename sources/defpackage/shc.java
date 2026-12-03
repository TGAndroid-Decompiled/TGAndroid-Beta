package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class shc implements bc9, dc9 {
    public final thc a;

    public shc(thc thcVar) {
        this.a = thcVar;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        long j;
        float f3;
        nhc nhcVar;
        thc thcVar = this.a;
        bs0 bs0Var = thcVar.U1;
        om7 om7Var = thcVar.Q1;
        HashSet hashSet = thcVar.X1;
        if (view instanceof qqb) {
            s95 s95Var = thcVar.n2;
            if (s95Var != null) {
                s95Var.run();
                thcVar.dismiss();
            }
        } else if (view instanceof p8a) {
            p8a p8aVar = (p8a) view;
            TLRPC.User user = p8aVar.getUser();
            TLRPC.Chat chat = p8aVar.getChat();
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
                jic jicVar = thcVar.p2;
                if (jicVar != null) {
                    ei2 ei2Var = thcVar.T1;
                    if (ei2Var != null && ei2Var.a.q) {
                        z = true;
                    }
                    jicVar.a(Boolean.valueOf(z), hashSet);
                    thcVar.p2 = null;
                }
                thcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                thcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == thcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                thcVar.Y0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                bs0Var.setVisibility(0);
                ViewPropertyAnimator animate = bs0Var.animate();
                float f4 = 0.0f;
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f3);
                if (isEmpty) {
                    f4 = pl.M(12.0f);
                }
                ViewPropertyAnimator duration = alpha.translationY(f4).setInterpolator(k63.h).setDuration(320L);
                if (isEmpty) {
                    nhcVar = new nhc(thcVar, (byte) 1);
                } else {
                    nhcVar = null;
                }
                duration.withEndAction(nhcVar).start();
                y7a y7aVar = thcVar.f2;
                boolean z4 = !z3;
                if (y7aVar.E != z4) {
                    y7aVar.E = z4;
                    pl.e0(y7aVar.f, new w7a(z4));
                }
            }
            thcVar.T0();
            om7Var.b(true, hashSet, new nhc(thcVar, (byte) 2), null);
            thcVar.b1(true, true);
            thcVar.U0();
        }
    }

    public shc(thc thcVar, w73 w73Var, int i) {
        this.a = thcVar;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void l(float f) {
    }

    @Override
    public final void J(View view, float f, float f2) {
    }

    @Override
    public final boolean mo17h(float f, float f2, int i, View view) {
        thc thcVar = this.a;
        bs0 bs0Var = thcVar.U1;
        HashSet hashSet = thcVar.X1;
        if (view instanceof p8a) {
            p8a p8aVar = (p8a) view;
            TLRPC.User user = p8aVar.getUser();
            long j = user != null ? user.id : -p8aVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                thcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == thcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                thcVar.Y0();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                bs0Var.setVisibility(0);
                bs0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? pl.M(12.0f) : 0.0f).setInterpolator(k63.h).setDuration(320L).withEndAction(isEmpty ? new nhc(thcVar, (byte) 6) : null).start();
                y7a y7aVar = thcVar.f2;
                boolean z3 = !z2;
                if (y7aVar.E != z3) {
                    y7aVar.E = z3;
                    pl.e0(y7aVar.f, new w7a(z3));
                }
            }
            thcVar.T0();
            thcVar.Q1.b(true, hashSet, new nhc(thcVar, (byte) 8), null);
            thcVar.b1(true, true);
            thcVar.U0();
            return true;
        }
        return false;
    }
}
