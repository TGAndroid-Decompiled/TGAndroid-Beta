package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ojc implements rd9, td9 {
    public final pjc a;

    public ojc(pjc pjcVar) {
        this.a = pjcVar;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        long j;
        float f3;
        jjc jjcVar;
        pjc pjcVar = this.a;
        gs0 gs0Var = pjcVar.U1;
        fn7 fn7Var = pjcVar.Q1;
        HashSet hashSet = pjcVar.X1;
        if (view instanceof ksb) {
            ga5 ga5Var = pjcVar.n2;
            if (ga5Var != null) {
                ga5Var.run();
                pjcVar.dismiss();
            }
        } else if (view instanceof haa) {
            haa haaVar = (haa) view;
            TLRPC.User user = haaVar.getUser();
            TLRPC.Chat chat = haaVar.getChat();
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
                fkc fkcVar = pjcVar.p2;
                if (fkcVar != null) {
                    ii2 ii2Var = pjcVar.T1;
                    if (ii2Var != null && ii2Var.a.q) {
                        z = true;
                    }
                    fkcVar.a(Boolean.valueOf(z), hashSet);
                    pjcVar.p2 = null;
                }
                pjcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                pjcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == pjcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                pjcVar.Y0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                gs0Var.setVisibility(0);
                ViewPropertyAnimator animate = gs0Var.animate();
                float f4 = 0.0f;
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f3);
                if (isEmpty) {
                    f4 = ul.M(12.0f);
                }
                ViewPropertyAnimator duration = alpha.translationY(f4).setInterpolator(n63.h).setDuration(320L);
                if (isEmpty) {
                    jjcVar = new jjc(pjcVar, (byte) 1);
                } else {
                    jjcVar = null;
                }
                duration.withEndAction(jjcVar).start();
                q9a q9aVar = pjcVar.f2;
                boolean z4 = !z3;
                if (q9aVar.E != z4) {
                    q9aVar.E = z4;
                    ul.e0(q9aVar.f, new o9a(z4));
                }
            }
            pjcVar.T0();
            fn7Var.b(true, hashSet, new jjc(pjcVar, (byte) 2), null);
            pjcVar.b1(true, true);
            pjcVar.U0();
        }
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    public ojc(pjc pjcVar, a83 a83Var, int i) {
        this.a = pjcVar;
    }

    @Override
    public final void j() {
    }

    @Override
    public final void o(float f) {
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }

    @Override
    public final boolean mo5c(float f, float f2, int i, View view) {
        pjc pjcVar = this.a;
        gs0 gs0Var = pjcVar.U1;
        HashSet hashSet = pjcVar.X1;
        if (view instanceof haa) {
            haa haaVar = (haa) view;
            TLRPC.User user = haaVar.getUser();
            long j = user != null ? user.id : -haaVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                pjcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == pjcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                pjcVar.Y0();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                gs0Var.setVisibility(0);
                gs0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? ul.M(12.0f) : 0.0f).setInterpolator(n63.h).setDuration(320L).withEndAction(isEmpty ? new jjc(pjcVar, (byte) 6) : null).start();
                q9a q9aVar = pjcVar.f2;
                boolean z3 = !z2;
                if (q9aVar.E != z3) {
                    q9aVar.E = z3;
                    ul.e0(q9aVar.f, new o9a(z3));
                }
            }
            pjcVar.T0();
            pjcVar.Q1.b(true, hashSet, new jjc(pjcVar, (byte) 8), null);
            pjcVar.b1(true, true);
            pjcVar.U0();
            return true;
        }
        return false;
    }
}
